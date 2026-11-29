package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n81 extends i81 {
    public final ArrayList f;
    public final x81 h;

    public n81(x81 x81Var) {
        super(0);
        this.h = x81Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        x81 x81Var = this.h;
        if (x81Var.h != null) {
            for (int i = 0; i < x81Var.h.b.size(); i++) {
                ?? kaVar = new ka(1, true);
                kaVar.c = (t71) x81Var.h.b.get(i);
                arrayList2.add(kaVar);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        String G;
        float f;
        boolean z2;
        if (xa9Var.f == 1) {
            y71 y71Var = (y71) xa9Var.a;
            ArrayList arrayList = this.e;
            t71 t71Var = ((q81) arrayList.get(i)).c;
            x81 x81Var = this.h;
            TLObject c2 = x81Var.e.getMessagesController().c2(t71Var.a);
            t71 t71Var2 = y71Var.a;
            if (t71Var2 != null && t71Var2.a == t71Var.a) {
                z = true;
            } else {
                z = false;
            }
            if (t71Var.a == Long.MAX_VALUE) {
                G = nd6.M0(2131752596, null);
                y71Var.getImageView().getAvatarDrawable().f(14);
                y71Var.getImageView().g(null, y71Var.getImageView().getAvatarDrawable());
            } else {
                df0 imageView = y71Var.getImageView();
                if (imageView != null) {
                    G = fh3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), c2);
                } else {
                    G = fh3.G(null, null, c2);
                }
            }
            y71Var.a = t71Var;
            df0 imageView2 = y71Var.getImageView();
            if ((c2 instanceof TLRPC.Chat) && ((TLRPC.Chat) c2).forum) {
                f = 12.0f;
            } else {
                f = 19.0f;
            }
            imageView2.setRoundRadius(hm.L(f));
            String i0 = hm.i0(t71Var.c, false, false);
            if (i < arrayList.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            TextView textView = y71Var.c;
            textView.setText(uw3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            jo joVar = y71Var.d;
            joVar.c(i0, false, true);
            joVar.setVisibility(0);
            y71Var.f = z2;
            y71Var.setWillNotDraw(!z2);
            y71Var.requestLayout();
            boolean contains = x81Var.h.l.contains(Long.valueOf(t71Var.a));
            if (y71Var.n == null) {
                if (!contains) {
                    return;
                }
                vh2 vh2Var = new vh2(21, y71Var.b, y71Var.getContext());
                y71Var.n = vh2Var;
                vh2Var.b(-1, brb.d6, brb.k7);
                y71Var.n.setDrawUnchecked(false);
                int i2 = 3;
                y71Var.n.setDrawBackgroundAsArc(3);
                vh2 vh2Var2 = y71Var.n;
                if (nd6.a0) {
                    i2 = 5;
                }
                y71Var.addView(vh2Var2, dve.d(24, 24.0f, i2 | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            y71Var.n.a(contains, z);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        y71 y71Var = null;
        if (i == 1) {
            y71Var = new y71(this.h.getContext(), null);
        }
        return new xa9(y71Var);
    }
}
