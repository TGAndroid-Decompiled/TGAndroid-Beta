package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q81 extends m81 {
    public final ArrayList f;
    public final a91 h;

    public q81(a91 a91Var) {
        super(0);
        this.h = a91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        a91 a91Var = this.h;
        if (a91Var.h != null) {
            for (int i = 0; i < a91Var.h.b.size(); i++) {
                ?? maVar = new ma(1, true);
                maVar.c = (x71) a91Var.h.b.get(i);
                arrayList2.add(maVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (ef9Var.f == 1) {
            c81 c81Var = (c81) ef9Var.a;
            ArrayList arrayList = this.e;
            x71 x71Var = ((t81) arrayList.get(i)).c;
            a91 a91Var = this.h;
            TLObject b2 = a91Var.e.getMessagesController().b2(x71Var.a);
            x71 x71Var2 = c81Var.a;
            if (x71Var2 != null && x71Var2.a == x71Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (x71Var.a == Long.MAX_VALUE) {
                G = fg6.M0(2131752621, null);
                c81Var.getImageView().getAvatarDrawable().f(14);
                c81Var.getImageView().g(null, c81Var.getImageView().getAvatarDrawable());
            } else {
                gf0 imageView = c81Var.getImageView();
                if (imageView != null) {
                    G = ai3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2);
                } else {
                    G = ai3.G(null, null, b2);
                }
            }
            c81Var.a = x71Var;
            gf0 imageView2 = c81Var.getImageView();
            if ((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(ul.M(f));
            String j0 = ul.j0(x71Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = c81Var.c;
            textView.setText(yx3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            ao aoVar = c81Var.d;
            aoVar.c(j0, false, true);
            aoVar.setVisibility(0);
            c81Var.f = z2;
            c81Var.setWillNotDraw(!z2);
            c81Var.requestLayout();
            boolean contains = a91Var.h.l.contains(Long.valueOf(x71Var.a));
            if (c81Var.n == null) {
                if (!contains) {
                    return;
                }
                ii2 ii2Var = new ii2(21, c81Var.b, c81Var.getContext());
                c81Var.n = ii2Var;
                ii2Var.b(-1, svb.d6, svb.k7);
                c81Var.n.setDrawUnchecked(false);
                int i2 = 3;
                c81Var.n.setDrawBackgroundAsArc(3);
                ii2 ii2Var2 = c81Var.n;
                if (fg6.a0) {
                    i2 = 5;
                }
                c81Var.addView(ii2Var2, n0f.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            c81Var.n.a(contains, z);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        c81 c81Var = null;
        if (i == 1) {
            c81Var = new c81(this.h.getContext(), null);
        }
        return new ef9(c81Var);
    }
}
