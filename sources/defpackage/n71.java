package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n71 extends j71 {
    public final ArrayList f;
    public final x71 h;

    public n71(x71 x71Var) {
        super(0);
        this.h = x71Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        x71 x71Var = this.h;
        if (x71Var.h != null) {
            for (int i = 0; i < x71Var.h.b.size(); i++) {
                ?? kaVar = new ka(1, true);
                kaVar.c = (u61) x71Var.h.b.get(i);
                arrayList2.add(kaVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (ub9Var.f == 1) {
            z61 z61Var = (z61) ub9Var.a;
            ArrayList arrayList = this.e;
            u61 u61Var = ((q71) arrayList.get(i)).c;
            x71 x71Var = this.h;
            TLObject b2 = x71Var.e.getMessagesController().b2(u61Var.a);
            u61 u61Var2 = z61Var.a;
            if (u61Var2 != null && u61Var2.a == u61Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (u61Var.a == Long.MAX_VALUE) {
                G = xd6.M0(2131752620, null);
                z61Var.getImageView().getAvatarDrawable().f(14);
                z61Var.getImageView().g(null, z61Var.getImageView().getAvatarDrawable());
            } else {
                de0 imageView = z61Var.getImageView();
                if (imageView != null) {
                    G = ig3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2);
                } else {
                    G = ig3.G(null, null, b2);
                }
            }
            z61Var.a = u61Var;
            de0 imageView2 = z61Var.getImageView();
            if ((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(hl.M(f));
            String j0 = hl.j0(u61Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = z61Var.c;
            textView.setText(bw3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            in inVar = z61Var.d;
            inVar.c(j0, false, true);
            inVar.setVisibility(0);
            z61Var.f = z2;
            z61Var.setWillNotDraw(!z2);
            z61Var.requestLayout();
            boolean contains = x71Var.h.l.contains(Long.valueOf(u61Var.a));
            if (z61Var.n == null) {
                if (!contains) {
                    return;
                }
                yg2 yg2Var = new yg2(21, z61Var.b, z61Var.getContext());
                z61Var.n = yg2Var;
                yg2Var.b(-1, xrb.d6, xrb.k7);
                z61Var.n.setDrawUnchecked(false);
                int i2 = 3;
                z61Var.n.setDrawBackgroundAsArc(3);
                yg2 yg2Var2 = z61Var.n;
                if (xd6.a0) {
                    i2 = 5;
                }
                z61Var.addView(yg2Var2, rwe.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            z61Var.n.a(contains, z);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        z61 z61Var = null;
        if (i == 1) {
            z61Var = new z61(this.h.getContext(), null);
        }
        return new ub9(z61Var);
    }
}
