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
public final class ao2 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        float f;
        bo2 bo2Var = (bo2) view;
        boolean z3 = false;
        if (iicVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        bo2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) iicVar.H;
        TextView textView = bo2Var.d;
        TextView textView2 = bo2Var.c;
        mf0 mf0Var = bo2Var.b;
        tt5 tt5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(ii6.M0(2131742729, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = bo2.b(nftitem, "Model");
        String b3 = bo2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(ii6.V(null, null, 2131742727, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        tt5 c = bo2.c(nftitem, !bo2Var.f);
        int u0 = eyb.u0(eyb.s6, bo2Var.a);
        Drawable mutate = bo2Var.getContext().getResources().getDrawable(2131232871).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        if (bo2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable Y = eyb.Y(bm.M(f), eyb.p1(0.1f, u0));
        lp2 lp2Var = new lp2(Y, mutate);
        bo2Var.h = mutate;
        bo2Var.n = Y;
        bo2Var.r = u0;
        if (c != null) {
            if (bo2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    tt5Var = bo2.c(nftitem, true);
                }
                mf0Var.a.Z(c, "160_160", tt5Var, "100_100", lp2Var, 0L, null, nftitem, 0);
                mf0Var.f();
            } else {
                mf0Var.n(c, "46_46", lp2Var, nftitem);
            }
        } else {
            mf0Var.setImageDrawable(lp2Var);
        }
        if (z && !bo2Var.f) {
            z3 = true;
        }
        bo2Var.e = z3;
        bo2Var.updateColors();
        bo2Var.invalidate();
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (e(iicVar, iicVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) iicVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) iicVar2.H;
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
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new bo2(context, aybVar);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) iicVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) iicVar2.H;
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
