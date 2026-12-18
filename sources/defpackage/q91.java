package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q91 extends l91 {
    public final ArrayList f;
    public final aa1 h;

    public q91(aa1 aa1Var) {
        super(0);
        this.h = aa1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        aa1 aa1Var = this.h;
        if (aa1Var.h != null) {
            for (int i = 0; i < aa1Var.h.b.size(); i++) {
                ?? naVar = new na(1, true);
                naVar.c = (w81) aa1Var.h.b.get(i);
                arrayList2.add(naVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (co9Var.f == 1) {
            b91 b91Var = (b91) co9Var.a;
            ArrayList arrayList = this.e;
            w81 w81Var = ((t91) arrayList.get(i)).c;
            aa1 aa1Var = this.h;
            TLObject b2 = aa1Var.e.getMessagesController().b2(w81Var.a);
            w81 w81Var2 = b91Var.a;
            if (w81Var2 != null && w81Var2.a == w81Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (w81Var.a == Long.MAX_VALUE) {
                G = on6.M0(2131752622, null);
                b91Var.getImageView().getAvatarDrawable().f(14);
                b91Var.getImageView().g(null, b91Var.getImageView().getAvatarDrawable());
            } else {
                xf0 imageView = b91Var.getImageView();
                if (imageView != null) {
                    G = gl3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2);
                } else {
                    G = gl3.G(null, null, b2);
                }
            }
            b91Var.a = w81Var;
            xf0 imageView2 = b91Var.getImageView();
            if ((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(cm.M(f));
            String j0 = cm.j0(w81Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = b91Var.c;
            textView.setText(m14.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            ko koVar = b91Var.d;
            koVar.c(j0, false, true);
            koVar.setVisibility(0);
            b91Var.f = z2;
            b91Var.setWillNotDraw(!z2);
            b91Var.requestLayout();
            boolean contains = aa1Var.h.l.contains(Long.valueOf(w81Var.a));
            if (b91Var.n == null) {
                if (!contains) {
                    return;
                }
                ck2 ck2Var = new ck2(21, b91Var.b, b91Var.getContext());
                b91Var.n = ck2Var;
                ck2Var.b(-1, j6c.X5, j6c.e7);
                b91Var.n.setDrawUnchecked(false);
                int i2 = 3;
                b91Var.n.setDrawBackgroundAsArc(3);
                ck2 ck2Var2 = b91Var.n;
                if (on6.a0) {
                    i2 = 5;
                }
                b91Var.addView(ck2Var2, zdf.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            b91Var.n.a(contains, z);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        b91 b91Var = null;
        if (i == 1) {
            b91Var = new b91(this.h.getContext(), null);
        }
        return new co9(b91Var);
    }
}
