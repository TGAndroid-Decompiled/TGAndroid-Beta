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
public final class b87 extends FrameLayout implements tqb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final jd0 d;
    public final yoa e;
    public final int f;
    public final boolean h;
    public final xl4 n;
    public boolean r;
    public srb s;
    public int w;

    public b87(Context context, int i, s67 s67Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!s67Var.g4() && !s67.Q4(s67Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        xl4 xl4Var = new xl4(context, null);
        this.n = xl4Var;
        xl4Var.e(brb.G8, brb.i6, -1);
        xl4Var.setViewType(13);
        xl4Var.setIsSingleCell(false);
        addView(xl4Var, dve.c(-1.0f, -2));
        yoa yoaVar = new yoa(context);
        this.e = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.setRightPadding(hm.L(62.0f));
        addView(yoaVar, dve.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        jd0 jd0Var = new jd0(context, false);
        this.d = jd0Var;
        jd0Var.setStyle(11);
        jd0Var.setAvatarsTextSize(hm.L(22.0f));
        addView(jd0Var, dve.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        asb.W(yoaVar, brb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = s67Var.e1();
        tL_messages_getMessageReadParticipants.peer = ye7.t1(i).k1(s67.B0(s67Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, dve.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232304;
        } else {
            i2 = 2131232362;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        asb.x(this, mutate, brb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        jd0Var.setAlpha(0.0f);
        yoaVar.setAlpha(0.0f);
        TLRPC.Peer peer = s67Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new gh(this, j, i, chat));
        int w0 = brb.w0(null, brb.I5, false);
        this.w = w0;
        setBackground(brb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final u99 a() {
        srb srbVar = this.s;
        if (srbVar != null) {
            return srbVar;
        }
        srb srbVar2 = new srb(getContext(), null, (byte) 9);
        this.s = srbVar2;
        getContext();
        srbVar2.setLayoutManager(new v66());
        this.s.i(new ks(this, (byte) 6));
        this.s.setAdapter(new ny0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        boolean z;
        jd0 jd0Var;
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
            jd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                jd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                jd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            jd0Var.setTranslationX(hm.L(24.0f));
        } else if (arrayList.size() == 2) {
            jd0Var.setTranslationX(hm.L(12.0f));
        } else {
            jd0Var.setTranslationX(0.0f);
        }
        int L = hm.L((Math.min(2, arrayList.size() - 1) * 12) + 38);
        yoa yoaVar = this.e;
        yoaVar.setRightPadding(L);
        jd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            yoaVar.l(rw2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            yoaVar.l(nd6.M0(2131747823, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            yoaVar.l(nd6.G(arrayList2.size(), str, new Object[0]), false);
        }
        yoaVar.animate().alpha(1.0f).setDuration(220L).start();
        jd0Var.animate().alpha(1.0f).setDuration(220L).start();
        xl4 xl4Var = this.n;
        xl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new kg4(xl4Var)).start();
        srb srbVar = this.s;
        if (srbVar != null) {
            srbVar.getAdapter();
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
        xl4 xl4Var = this.n;
        if (xl4Var.getVisibility() != 0) {
            z = false;
        }
        yoa yoaVar = this.e;
        yoaVar.setVisibility(8);
        if (z) {
            xl4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            xl4Var.getLayoutParams().width = getMeasuredWidth();
            xl4Var.setVisibility(0);
        }
        yoaVar.setVisibility(0);
        yoaVar.getLayoutParams().width = getMeasuredWidth() - hm.L(40.0f);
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
            int w0 = brb.w0(null, brb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                brb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
