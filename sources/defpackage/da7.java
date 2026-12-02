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
public final class da7 extends FrameLayout implements ptb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final gd0 d;
    public final ura e;
    public final int f;
    public final boolean h;
    public final ln4 n;
    public boolean r;
    public nub s;
    public int w;

    public da7(Context context, int i, t87 t87Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!t87Var.g4() && !t87.Q4(t87Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        ln4 ln4Var = new ln4(context, null);
        this.n = ln4Var;
        ln4Var.e(xtb.G8, xtb.i6, -1);
        ln4Var.setViewType(13);
        ln4Var.setIsSingleCell(false);
        addView(ln4Var, tye.c(-1.0f, -2));
        ura uraVar = new ura(context);
        this.e = uraVar;
        uraVar.setTextSize(16);
        uraVar.setEllipsizeByGradient(true);
        uraVar.setRightPadding(ol.M(62.0f));
        addView(uraVar, tye.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        gd0 gd0Var = new gd0(context, false);
        this.d = gd0Var;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(22.0f));
        addView(gd0Var, tye.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        vub.W(uraVar, xtb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = t87Var.e1();
        tL_messages_getMessageReadParticipants.peer = zg7.s1(i).j1(t87.B0(t87Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, tye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        vub.x(this, mutate, xtb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        gd0Var.setAlpha(0.0f);
        uraVar.setAlpha(0.0f);
        TLRPC.Peer peer = t87Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ng(this, j, i, chat));
        int w0 = xtb.w0(null, xtb.I5, false);
        this.w = w0;
        setBackground(xtb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final mc9 a() {
        nub nubVar = this.s;
        if (nubVar != null) {
            return nubVar;
        }
        nub nubVar2 = new nub(getContext(), null, (byte) 9);
        this.s = nubVar2;
        getContext();
        nubVar2.setLayoutManager(new v86());
        this.s.i(new wr(this, (byte) 6));
        this.s.setAdapter(new ly0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        boolean z;
        gd0 gd0Var;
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
            gd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                gd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                gd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            gd0Var.setTranslationX(ol.M(24.0f));
        } else if (arrayList.size() == 2) {
            gd0Var.setTranslationX(ol.M(12.0f));
        } else {
            gd0Var.setTranslationX(0.0f);
        }
        int M = ol.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        ura uraVar = this.e;
        uraVar.setRightPadding(M);
        gd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            uraVar.l(ix2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            uraVar.l(pf6.M0(2131747842, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            uraVar.l(pf6.G(arrayList2.size(), str, new Object[0]), false);
        }
        uraVar.animate().alpha(1.0f).setDuration(220L).start();
        gd0Var.animate().alpha(1.0f).setDuration(220L).start();
        ln4 ln4Var = this.n;
        ln4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ai4(ln4Var)).start();
        nub nubVar = this.s;
        if (nubVar != null) {
            nubVar.getAdapter();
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
        ln4 ln4Var = this.n;
        if (ln4Var.getVisibility() != 0) {
            z = false;
        }
        ura uraVar = this.e;
        uraVar.setVisibility(8);
        if (z) {
            ln4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            ln4Var.getLayoutParams().width = getMeasuredWidth();
            ln4Var.setVisibility(0);
        }
        uraVar.setVisibility(0);
        uraVar.getLayoutParams().width = getMeasuredWidth() - ol.M(40.0f);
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
            int w0 = xtb.w0(null, xtb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                xtb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
