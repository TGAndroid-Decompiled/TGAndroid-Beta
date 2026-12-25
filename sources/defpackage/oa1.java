package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oa1 extends ka1 {
    public final ArrayList f;
    public final ya1 h;

    public oa1(ya1 ya1Var) {
        super(0);
        this.h = ya1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ya1 ya1Var = this.h;
        if (ya1Var.h != null) {
            for (int i = 0; i < ya1Var.h.b.size(); i++) {
                ?? naVar = new na(1, true);
                naVar.c = (u91) ya1Var.h.b.get(i);
                arrayList2.add(naVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (vo9Var.f == 1) {
            aa1 aa1Var = (aa1) vo9Var.a;
            ArrayList arrayList = this.e;
            u91 u91Var = ((ra1) arrayList.get(i)).c;
            ya1 ya1Var = this.h;
            TLObject f2 = ya1Var.e.getMessagesController().f2(u91Var.a);
            u91 u91Var2 = aa1Var.a;
            if (u91Var2 != null && u91Var2.a == u91Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (u91Var.a == Long.MAX_VALUE) {
                G = uo6.M0(2131752590, null);
                aa1Var.getImageView().getAvatarDrawable().f(14);
                aa1Var.getImageView().g(null, aa1Var.getImageView().getAvatarDrawable());
            } else {
                yg0 imageView = aa1Var.getImageView();
                if (imageView != null) {
                    G = im3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), f2);
                } else {
                    G = im3.G(null, null, f2);
                }
            }
            aa1Var.a = u91Var;
            yg0 imageView2 = aa1Var.getImageView();
            if ((f2 instanceof TLRPC.Chat) && ((TLRPC.Chat) f2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(cn.M(f));
            String j0 = cn.j0(u91Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = aa1Var.c;
            textView.setText(s24.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            kp kpVar = aa1Var.d;
            kpVar.c(j0, false, true);
            kpVar.setVisibility(0);
            aa1Var.f = z2;
            aa1Var.setWillNotDraw(!z2);
            aa1Var.requestLayout();
            boolean contains = ya1Var.h.l.contains(Long.valueOf(u91Var.a));
            if (aa1Var.n == null) {
                if (!contains) {
                    return;
                }
                dl2 dl2Var = new dl2(21, aa1Var.b, aa1Var.getContext());
                aa1Var.n = dl2Var;
                dl2Var.b(-1, d7c.X5, d7c.e7);
                aa1Var.n.setDrawUnchecked(false);
                int i2 = 3;
                aa1Var.n.setDrawBackgroundAsArc(3);
                dl2 dl2Var2 = aa1Var.n;
                if (uo6.a0) {
                    i2 = 5;
                }
                aa1Var.addView(dl2Var2, eff.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            aa1Var.n.a(contains, z);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        aa1 aa1Var = null;
        if (i == 1) {
            aa1Var = new aa1(this.h.getContext(), null);
        }
        return new vo9(aa1Var);
    }
}
