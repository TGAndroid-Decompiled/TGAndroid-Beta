package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qa1 extends ma1 {
    public final ArrayList f;
    public final ab1 h;

    public qa1(ab1 ab1Var) {
        super(0);
        this.h = ab1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ab1 ab1Var = this.h;
        if (ab1Var.h != null) {
            for (int i = 0; i < ab1Var.h.b.size(); i++) {
                ?? naVar = new na(1, true);
                naVar.c = (w91) ab1Var.h.b.get(i);
                arrayList2.add(naVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (vp9Var.f == 1) {
            ca1 ca1Var = (ca1) vp9Var.a;
            ArrayList arrayList = this.e;
            w91 w91Var = ((ta1) arrayList.get(i)).c;
            ab1 ab1Var = this.h;
            TLObject e2 = ab1Var.e.getMessagesController().e2(w91Var.a);
            w91 w91Var2 = ca1Var.a;
            if (w91Var2 != null && w91Var2.a == w91Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (w91Var.a == Long.MAX_VALUE) {
                G = xo6.M0(2131752590, null);
                ca1Var.getImageView().getAvatarDrawable().f(14);
                ca1Var.getImageView().g(null, ca1Var.getImageView().getAvatarDrawable());
            } else {
                yg0 imageView = ca1Var.getImageView();
                if (imageView != null) {
                    G = km3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), e2);
                } else {
                    G = km3.G(null, null, e2);
                }
            }
            ca1Var.a = w91Var;
            yg0 imageView2 = ca1Var.getImageView();
            if ((e2 instanceof TLRPC.Chat) && ((TLRPC.Chat) e2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(cn.M(f));
            String j0 = cn.j0(w91Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = ca1Var.c;
            textView.setText(u24.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            kp kpVar = ca1Var.d;
            kpVar.c(j0, false, true);
            kpVar.setVisibility(0);
            ca1Var.f = z2;
            ca1Var.setWillNotDraw(!z2);
            ca1Var.requestLayout();
            boolean contains = ab1Var.h.l.contains(Long.valueOf(w91Var.a));
            if (ca1Var.n == null) {
                if (!contains) {
                    return;
                }
                fl2 fl2Var = new fl2(21, ca1Var.b, ca1Var.getContext());
                ca1Var.n = fl2Var;
                fl2Var.b(-1, l8c.X5, l8c.e7);
                ca1Var.n.setDrawUnchecked(false);
                int i2 = 3;
                ca1Var.n.setDrawBackgroundAsArc(3);
                fl2 fl2Var2 = ca1Var.n;
                if (xo6.a0) {
                    i2 = 5;
                }
                ca1Var.addView(fl2Var2, mgf.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            ca1Var.n.a(contains, z);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ca1 ca1Var = null;
        if (i == 1) {
            ca1Var = new ca1(this.h.getContext(), null);
        }
        return new vp9(ca1Var);
    }
}
