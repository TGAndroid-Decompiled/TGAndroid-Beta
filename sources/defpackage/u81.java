package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class u81 extends q81 {
    public final ArrayList f;
    public final e91 h;

    public u81(e91 e91Var) {
        super(0);
        this.h = e91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        e91 e91Var = this.h;
        if (e91Var.h != null) {
            for (int i = 0; i < e91Var.h.b.size(); i++) {
                ?? naVar = new na(1, true);
                naVar.c = (a81) e91Var.h.b.get(i);
                arrayList2.add(naVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (rc9Var.f == 1) {
            g81 g81Var = (g81) rc9Var.a;
            ArrayList arrayList = this.e;
            a81 a81Var = ((x81) arrayList.get(i)).c;
            e91 e91Var = this.h;
            TLObject f2 = e91Var.e.getMessagesController().f2(a81Var.a);
            a81 a81Var2 = g81Var.a;
            if (a81Var2 != null && a81Var2.a == a81Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (a81Var.a == Long.MAX_VALUE) {
                G = rf6.M0(2131752590, null);
                g81Var.getImageView().getAvatarDrawable().f(14);
                g81Var.getImageView().g(null, g81Var.getImageView().getAvatarDrawable());
            } else {
                wf0 imageView = g81Var.getImageView();
                if (imageView != null) {
                    G = nth.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2);
                } else {
                    G = nth.G(null, null, f2);
                }
            }
            g81Var.a = a81Var;
            wf0 imageView2 = g81Var.getImageView();
            if ((f2 instanceof iqb) && ((iqb) f2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(pm.M(f));
            String j0 = pm.j0(a81Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = g81Var.c;
            textView.setText(wx3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            xo xoVar = g81Var.d;
            xoVar.c(j0, false, true);
            xoVar.setVisibility(0);
            g81Var.f = z2;
            g81Var.setWillNotDraw(!z2);
            g81Var.requestLayout();
            boolean contains = e91Var.h.l.contains(Long.valueOf(a81Var.a));
            if (g81Var.n == null) {
                if (!contains) {
                    return;
                }
                xg2 xg2Var = new xg2(21, g81Var.b, g81Var.getContext());
                g81Var.n = xg2Var;
                xg2Var.b(-1, ave.X5, ave.e7);
                g81Var.n.setDrawUnchecked(false);
                int i2 = 3;
                g81Var.n.setDrawBackgroundAsArc(3);
                xg2 xg2Var2 = g81Var.n;
                if (rf6.a0) {
                    i2 = 5;
                }
                g81Var.addView(xg2Var2, g2i.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            g81Var.n.a(contains, z);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        g81 g81Var = null;
        if (i == 1) {
            g81Var = new g81(this.h.getContext(), null);
        }
        return new rc9(g81Var);
    }
}
