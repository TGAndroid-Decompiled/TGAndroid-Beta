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
public final class rm2 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        float f;
        sm2 sm2Var = (sm2) view;
        boolean z3 = false;
        if (cdcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        sm2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cdcVar.H;
        TextView textView = sm2Var.d;
        TextView textView2 = sm2Var.c;
        ne0 ne0Var = sm2Var.b;
        iq5 iq5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(ue6.M0(2131742819, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = sm2.b(nftitem, "Model");
        String b3 = sm2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(ue6.V(null, null, 2131742817, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        iq5 c = sm2.c(nftitem, !sm2Var.f);
        int v0 = zsb.v0(zsb.y6, sm2Var.a);
        Drawable mutate = sm2Var.getContext().getResources().getDrawable(2131232863).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (sm2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = zsb.b0(gl.M(f), zsb.p1(0.1f, v0));
        co2 co2Var = new co2(b0, mutate);
        sm2Var.h = mutate;
        sm2Var.n = b0;
        sm2Var.r = v0;
        if (c != null) {
            if (sm2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    iq5Var = sm2.c(nftitem, true);
                }
                ne0Var.a.Z(c, "160_160", iq5Var, "100_100", co2Var, 0L, null, nftitem, 0);
                ne0Var.f();
            } else {
                ne0Var.n(c, "46_46", co2Var, nftitem);
            }
        } else {
            ne0Var.setImageDrawable(co2Var);
        }
        if (z && !sm2Var.f) {
            z3 = true;
        }
        sm2Var.e = z3;
        sm2Var.updateColors();
        sm2Var.invalidate();
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (e(cdcVar, cdcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cdcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) cdcVar2.H;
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
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new sm2(context, vsbVar);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cdcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) cdcVar2.H;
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
