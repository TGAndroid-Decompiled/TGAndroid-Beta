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
public final class fn2 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        float f;
        gn2 gn2Var = (gn2) view;
        boolean z3 = false;
        if (cecVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        gn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
        TextView textView = gn2Var.d;
        TextView textView2 = gn2Var.c;
        af0 af0Var = gn2Var.b;
        dr5 dr5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(pf6.M0(2131742813, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = gn2.b(nftitem, "Model");
        String b3 = gn2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(pf6.V(null, null, 2131742811, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        dr5 c = gn2.c(nftitem, !gn2Var.f);
        int v0 = xtb.v0(xtb.y6, gn2Var.a);
        Drawable mutate = gn2Var.getContext().getResources().getDrawable(2131232864).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (gn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = xtb.b0(ol.M(f), xtb.p1(0.1f, v0));
        po2 po2Var = new po2(b0, mutate);
        gn2Var.h = mutate;
        gn2Var.n = b0;
        gn2Var.r = v0;
        if (c != null) {
            if (gn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    dr5Var = gn2.c(nftitem, true);
                }
                af0Var.a.Z(c, "160_160", dr5Var, "100_100", po2Var, 0L, null, nftitem, 0);
                af0Var.f();
            } else {
                af0Var.n(c, "46_46", po2Var, nftitem);
            }
        } else {
            af0Var.setImageDrawable(po2Var);
        }
        if (z && !gn2Var.f) {
            z3 = true;
        }
        gn2Var.e = z3;
        gn2Var.updateColors();
        gn2Var.invalidate();
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (e(cecVar, cecVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) cecVar2.H;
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
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new gn2(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) cecVar2.H;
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
