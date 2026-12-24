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
public final class fq2 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        float f;
        gq2 gq2Var = (gq2) view;
        boolean z3 = false;
        if (htcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        gq2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) htcVar.H;
        TextView textView = gq2Var.d;
        TextView textView2 = gq2Var.c;
        yg0 yg0Var = gq2Var.b;
        xz5 xz5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(xo6.M0(2131742616, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = gq2.b(nftitem, "Model");
        String b3 = gq2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(xo6.V(null, null, 2131742614, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        xz5 c = gq2.c(nftitem, !gq2Var.f);
        int u0 = l8c.u0(l8c.s6, gq2Var.a);
        Drawable mutate = gq2Var.getContext().getResources().getDrawable(2131232876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        if (gq2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable Z = l8c.Z(cn.M(f), l8c.q1(0.1f, u0));
        sr2 sr2Var = new sr2(Z, mutate);
        gq2Var.h = mutate;
        gq2Var.n = Z;
        gq2Var.r = u0;
        if (c != null) {
            if (gq2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    xz5Var = gq2.c(nftitem, true);
                }
                yg0Var.a.Y(c, "160_160", xz5Var, "100_100", sr2Var, 0L, null, nftitem, 0);
                yg0Var.f();
            } else {
                yg0Var.m(c, "46_46", sr2Var, nftitem);
            }
        } else {
            yg0Var.setImageDrawable(sr2Var);
        }
        if (z && !gq2Var.f) {
            z3 = true;
        }
        gq2Var.e = z3;
        gq2Var.updateColors();
        gq2Var.invalidate();
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (e(htcVar, htcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) htcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) htcVar2.H;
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
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new gq2(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) htcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) htcVar2.H;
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
