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
public final class fn2 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        float f;
        gn2 gn2Var = (gn2) view;
        boolean z3 = false;
        if (becVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        gn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) becVar.H;
        TextView textView = gn2Var.d;
        TextView textView2 = gn2Var.c;
        af0 af0Var = gn2Var.b;
        cr5 cr5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(of6.M0(2131742813, null));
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
            textView.setText(of6.V(null, null, 2131742811, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        cr5 c = gn2.c(nftitem, !gn2Var.f);
        int v0 = wtb.v0(wtb.y6, gn2Var.a);
        Drawable mutate = gn2Var.getContext().getResources().getDrawable(2131232864).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (gn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = wtb.b0(ol.M(f), wtb.p1(0.1f, v0));
        po2 po2Var = new po2(b0, mutate);
        gn2Var.h = mutate;
        gn2Var.n = b0;
        gn2Var.r = v0;
        if (c != null) {
            if (gn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    cr5Var = gn2.c(nftitem, true);
                }
                af0Var.a.Z(c, "160_160", cr5Var, "100_100", po2Var, 0L, null, nftitem, 0);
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
    public final boolean c(bec becVar, bec becVar2) {
        if (e(becVar, becVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) becVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) becVar2.H;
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
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new gn2(context, rtbVar);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) becVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) becVar2.H;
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
