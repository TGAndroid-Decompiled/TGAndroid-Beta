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
public final class k97 extends FrameLayout implements vsb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final tc0 d;
    public final dra e;
    public final int f;
    public final boolean h;
    public final sm4 n;
    public boolean r;
    public stb s;
    public int w;

    public k97(Context context, int i, a87 a87Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!a87Var.g4() && !a87.Q4(a87Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        sm4 sm4Var = new sm4(context, null);
        this.n = sm4Var;
        sm4Var.e(ctb.G8, ctb.i6, -1);
        sm4Var.setViewType(13);
        sm4Var.setIsSingleCell(false);
        addView(sm4Var, uxe.c(-1.0f, -2));
        dra draVar = new dra(context);
        this.e = draVar;
        draVar.setTextSize(16);
        draVar.setEllipsizeByGradient(true);
        draVar.setRightPadding(gl.M(62.0f));
        addView(draVar, uxe.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.d = tc0Var;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, uxe.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        aub.W(draVar, ctb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = a87Var.e1();
        tL_messages_getMessageReadParticipants.peer = fg7.s1(i).j1(a87.B0(a87Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, uxe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        aub.x(this, mutate, ctb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        tc0Var.setAlpha(0.0f);
        draVar.setAlpha(0.0f);
        TLRPC.Peer peer = a87Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new fg(this, j, i, chat));
        int w0 = ctb.w0(null, ctb.I5, false);
        this.w = w0;
        setBackground(ctb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final tb9 a() {
        stb stbVar = this.s;
        if (stbVar != null) {
            return stbVar;
        }
        stb stbVar2 = new stb(getContext(), null, (byte) 9);
        this.s = stbVar2;
        getContext();
        stbVar2.setLayoutManager(new b86());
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
        dra draVar = this.e;
        draVar.setRightPadding(M);
        tc0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            draVar.l(pw2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            draVar.l(ve6.M0(2131747847, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            draVar.l(ve6.G(arrayList2.size(), str, new Object[0]), false);
        }
        draVar.animate().alpha(1.0f).setDuration(220L).start();
        tc0Var.animate().alpha(1.0f).setDuration(220L).start();
        sm4 sm4Var = this.n;
        sm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new fh4(sm4Var)).start();
        stb stbVar = this.s;
        if (stbVar != null) {
            stbVar.getAdapter();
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
        sm4 sm4Var = this.n;
        if (sm4Var.getVisibility() != 0) {
            z = false;
        }
        dra draVar = this.e;
        draVar.setVisibility(8);
        if (z) {
            sm4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            sm4Var.getLayoutParams().width = getMeasuredWidth();
            sm4Var.setVisibility(0);
        }
        draVar.setVisibility(0);
        draVar.getLayoutParams().width = getMeasuredWidth() - gl.M(40.0f);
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
            int w0 = ctb.w0(null, ctb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                ctb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
