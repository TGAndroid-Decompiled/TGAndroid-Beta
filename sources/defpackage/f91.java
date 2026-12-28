package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class f91 extends b91 {
    public final ArrayList f;
    public final p91 h;

    public f91(p91 p91Var) {
        super(0);
        this.h = p91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        p91 p91Var = this.h;
        if (p91Var.h != null) {
            for (int i = 0; i < p91Var.h.b.size(); i++) {
                ?? laVar = new la(1, true);
                laVar.c = (l81) p91Var.h.b.get(i);
                arrayList2.add(laVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (kg9Var.f == 1) {
            r81 r81Var = (r81) kg9Var.a;
            ArrayList arrayList = this.e;
            l81 l81Var = ((i91) arrayList.get(i)).c;
            p91 p91Var = this.h;
            TLObject f2 = p91Var.e.getMessagesController().f2(l81Var.a);
            l81 l81Var2 = r81Var.a;
            if (l81Var2 != null && l81Var2.a == l81Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (l81Var.a == Long.MAX_VALUE) {
                G = ki6.M0(2131752590, null);
                r81Var.getImageView().getAvatarDrawable().f(14);
                r81Var.getImageView().g(null, r81Var.getImageView().getAvatarDrawable());
            } else {
                cg0 imageView = r81Var.getImageView();
                if (imageView != null) {
                    G = fj3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2);
                } else {
                    G = fj3.G(null, null, f2);
                }
            }
            r81Var.a = l81Var;
            cg0 imageView2 = r81Var.getImageView();
            if ((f2 instanceof tub) && ((tub) f2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(nm.M(f));
            String j0 = nm.j0(l81Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = r81Var.c;
            textView.setText(nz3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            vo voVar = r81Var.d;
            voVar.c(j0, false, true);
            voVar.setVisibility(0);
            r81Var.f = z2;
            r81Var.setWillNotDraw(!z2);
            r81Var.requestLayout();
            boolean contains = p91Var.h.l.contains(Long.valueOf(l81Var.a));
            if (r81Var.n == null) {
                if (!contains) {
                    return;
                }
                ji2 ji2Var = new ji2(21, r81Var.b, r81Var.getContext());
                r81Var.n = ji2Var;
                ji2Var.b(-1, aje.X5, aje.e7);
                r81Var.n.setDrawUnchecked(false);
                int i2 = 3;
                r81Var.n.setDrawBackgroundAsArc(3);
                ji2 ji2Var2 = r81Var.n;
                if (ki6.a0) {
                    i2 = 5;
                }
                r81Var.addView(ji2Var2, nqh.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            r81Var.n.a(contains, z);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        r81 r81Var = null;
        if (i == 1) {
            r81Var = new r81(this.h.getContext(), null);
        }
        return new kg9(r81Var);
    }
}
