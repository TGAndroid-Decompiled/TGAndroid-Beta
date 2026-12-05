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
public final class fn2 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        float f;
        gn2 gn2Var = (gn2) view;
        boolean z3 = false;
        if (rfcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        gn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) rfcVar.H;
        TextView textView = gn2Var.d;
        TextView textView2 = gn2Var.c;
        bf0 bf0Var = gn2Var.b;
        lr5 lr5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(ag6.M0(2131742768, null));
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
            textView.setText(ag6.V(null, null, 2131742766, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        lr5 c = gn2.c(nftitem, !gn2Var.f);
        int v0 = lvb.v0(lvb.y6, gn2Var.a);
        Drawable mutate = gn2Var.getContext().getResources().getDrawable(2131232868).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (gn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = lvb.b0(pl.M(f), lvb.p1(0.1f, v0));
        qo2 qo2Var = new qo2(b0, mutate);
        gn2Var.h = mutate;
        gn2Var.n = b0;
        gn2Var.r = v0;
        if (c != null) {
            if (gn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    lr5Var = gn2.c(nftitem, true);
                }
                bf0Var.a.Z(c, "160_160", lr5Var, "100_100", qo2Var, 0L, null, nftitem, 0);
                bf0Var.f();
            } else {
                bf0Var.n(c, "46_46", qo2Var, nftitem);
            }
        } else {
            bf0Var.setImageDrawable(qo2Var);
        }
        if (z && !gn2Var.f) {
            z3 = true;
        }
        gn2Var.e = z3;
        gn2Var.updateColors();
        gn2Var.invalidate();
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (e(rfcVar, rfcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) rfcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) rfcVar2.H;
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
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new gn2(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) rfcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) rfcVar2.H;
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
