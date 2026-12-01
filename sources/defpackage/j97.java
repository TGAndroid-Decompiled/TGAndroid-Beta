package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j97 extends FrameLayout implements ssb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final tc0 d;
    public final ara e;
    public final int f;
    public final boolean h;
    public final rm4 n;
    public boolean r;
    public ptb s;
    public int w;

    public j97(Context context, int i, z77 z77Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!z77Var.g4() && !z77.Q4(z77Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        rm4 rm4Var = new rm4(context, null);
        this.n = rm4Var;
        rm4Var.e(zsb.G8, zsb.i6, -1);
        rm4Var.setViewType(13);
        rm4Var.setIsSingleCell(false);
        addView(rm4Var, rxe.c(-1.0f, -2));
        ara araVar = new ara(context);
        this.e = araVar;
        araVar.setTextSize(16);
        araVar.setEllipsizeByGradient(true);
        araVar.setRightPadding(gl.M(62.0f));
        addView(araVar, rxe.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.d = tc0Var;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, rxe.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        xtb.W(araVar, zsb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = z77Var.e1();
        tL_messages_getMessageReadParticipants.peer = fg7.s1(i).j1(z77.B0(z77Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, rxe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        xtb.x(this, mutate, zsb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        tc0Var.setAlpha(0.0f);
        araVar.setAlpha(0.0f);
        TLRPC.Peer peer = z77Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new fg(this, j, i, chat));
        int w0 = zsb.w0(null, zsb.I5, false);
        this.w = w0;
        setBackground(zsb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final qb9 a() {
        ptb ptbVar = this.s;
        if (ptbVar != null) {
            return ptbVar;
        }
        ptb ptbVar2 = new ptb(getContext(), null, (byte) 9);
        this.s = ptbVar2;
        getContext();
        ptbVar2.setLayoutManager(new a86());
        this.s.i(new jr(this, (byte) 6));
        this.s.setAdapter(new zx0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        boolean z;
        tc0 tc0Var;
        String str;
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        setEnabled(z);
        int i = 0;
        while (true) {
            tc0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                tc0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                tc0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            tc0Var.setTranslationX(gl.M(24.0f));
        } else if (arrayList.size() == 2) {
            tc0Var.setTranslationX(gl.M(12.0f));
        } else {
            tc0Var.setTranslationX(0.0f);
        }
        int M = gl.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        ara araVar = this.e;
        araVar.setRightPadding(M);
        tc0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            araVar.l(pw2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            araVar.l(ue6.M0(2131747847, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            araVar.l(ue6.G(arrayList2.size(), str, new Object[0]), false);
        }
        araVar.animate().alpha(1.0f).setDuration(220L).start();
        tc0Var.animate().alpha(1.0f).setDuration(220L).start();
        rm4 rm4Var = this.n;
        rm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new eh4(rm4Var)).start();
        ptb ptbVar = this.s;
        if (ptbVar != null) {
            ptbVar.getAdapter();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        boolean z = true;
        this.r = true;
        rm4 rm4Var = this.n;
        if (rm4Var.getVisibility() != 0) {
            z = false;
        }
        ara araVar = this.e;
        araVar.setVisibility(8);
        if (z) {
            rm4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            rm4Var.getLayoutParams().width = getMeasuredWidth();
            rm4Var.setVisibility(0);
        }
        araVar.setVisibility(0);
        araVar.getLayoutParams().width = getMeasuredWidth() - gl.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = zsb.w0(null, zsb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                zsb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
