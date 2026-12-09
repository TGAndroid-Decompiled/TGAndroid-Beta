package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_wallet;
public final class on2 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        float f;
        pn2 pn2Var = (pn2) view;
        boolean z3 = false;
        if (sgcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        pn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) sgcVar.H;
        TextView textView = pn2Var.d;
        TextView textView2 = pn2Var.c;
        lf0 lf0Var = pn2Var.b;
        ws5 ws5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(kh6.M0(2131742760, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = pn2.b(nftitem, "Model");
        String b3 = pn2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(kh6.V(null, null, 2131742758, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        ws5 c = pn2.c(nftitem, !pn2Var.f);
        int w0 = nwb.w0(nwb.y6, pn2Var.a);
        Drawable mutate = pn2Var.getContext().getResources().getDrawable(2131232871).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        if (pn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = nwb.b0(bm.M(f), nwb.r1(0.1f, w0));
        zo2 zo2Var = new zo2(b0, mutate);
        pn2Var.h = mutate;
        pn2Var.n = b0;
        pn2Var.r = w0;
        if (c != null) {
            if (pn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    ws5Var = pn2.c(nftitem, true);
                }
                lf0Var.a.Z(c, "160_160", ws5Var, "100_100", zo2Var, 0L, null, nftitem, 0);
                lf0Var.f();
            } else {
                lf0Var.n(c, "46_46", zo2Var, nftitem);
            }
        } else {
            lf0Var.setImageDrawable(zo2Var);
        }
        if (z && !pn2Var.f) {
            z3 = true;
        }
        pn2Var.e = z3;
        pn2Var.updateColors();
        pn2Var.invalidate();
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (e(sgcVar, sgcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) sgcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) sgcVar2.H;
            if (nftitem != nftitem2) {
                if (nftitem == null || nftitem2 == null || !Objects.equals(nftitem.name, nftitem2.name) || !Objects.equals(nftitem.image, nftitem2.image) || !Objects.equals(nftitem.image_small, nftitem2.image_small) || !Objects.equals(nftitem.description, nftitem2.description) || !Objects.equals(nftitem.attributes, nftitem2.attributes) || !Objects.equals(nftitem.extra, nftitem2.extra)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new pn2(context, iwbVar);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) sgcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) sgcVar2.H;
        if (nftitem != null && nftitem2 != null) {
            return TextUtils.equals(nftitem.address, nftitem2.address);
        }
        if (nftitem == nftitem2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
