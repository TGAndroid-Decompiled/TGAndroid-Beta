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
public final class jn2 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        float f;
        kn2 kn2Var = (kn2) view;
        boolean z3 = false;
        if (yfcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        kn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yfcVar.H;
        TextView textView = kn2Var.d;
        TextView textView2 = kn2Var.c;
        gf0 gf0Var = kn2Var.b;
        sr5 sr5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(fg6.M0(2131742769, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = kn2.b(nftitem, "Model");
        String b3 = kn2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(fg6.V(null, null, 2131742767, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        sr5 c = kn2.c(nftitem, !kn2Var.f);
        int w0 = svb.w0(svb.y6, kn2Var.a);
        Drawable mutate = kn2Var.getContext().getResources().getDrawable(2131232868).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        if (kn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = svb.b0(ul.M(f), svb.r1(0.1f, w0));
        uo2 uo2Var = new uo2(b0, mutate);
        kn2Var.h = mutate;
        kn2Var.n = b0;
        kn2Var.r = w0;
        if (c != null) {
            if (kn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    sr5Var = kn2.c(nftitem, true);
                }
                gf0Var.a.Z(c, "160_160", sr5Var, "100_100", uo2Var, 0L, null, nftitem, 0);
                gf0Var.f();
            } else {
                gf0Var.n(c, "46_46", uo2Var, nftitem);
            }
        } else {
            gf0Var.setImageDrawable(uo2Var);
        }
        if (z && !kn2Var.f) {
            z3 = true;
        }
        kn2Var.e = z3;
        kn2Var.updateColors();
        kn2Var.invalidate();
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (e(yfcVar, yfcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yfcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yfcVar2.H;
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
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new kn2(context, nvbVar);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yfcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yfcVar2.H;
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
