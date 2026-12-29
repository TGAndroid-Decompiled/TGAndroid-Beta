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
public final class jn2 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        float f;
        kn2 kn2Var = (kn2) view;
        boolean z3 = false;
        if (v6fVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        kn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) v6fVar.H;
        TextView textView = kn2Var.d;
        TextView textView2 = kn2Var.c;
        cg0 cg0Var = kn2Var.b;
        au5 au5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(fj6.M0(2131742584, null));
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
            textView.setText(fj6.V(null, null, 2131742582, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        au5 c = kn2.c(nftitem, !kn2Var.f);
        int u0 = yle.u0(yle.s6, kn2Var.a);
        Drawable mutate = kn2Var.getContext().getResources().getDrawable(2131232876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        if (kn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable Z = yle.Z(nm.M(f), yle.q1(0.1f, u0));
        wo2 wo2Var = new wo2(Z, mutate);
        kn2Var.h = mutate;
        kn2Var.n = Z;
        kn2Var.r = u0;
        if (c != null) {
            if (kn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    au5Var = kn2.c(nftitem, true);
                }
                cg0Var.a.X(c, "160_160", au5Var, "100_100", wo2Var, 0L, null, nftitem, 0);
                cg0Var.f();
            } else {
                cg0Var.m(c, "46_46", wo2Var, nftitem);
            }
        } else {
            cg0Var.setImageDrawable(wo2Var);
        }
        if (z && !kn2Var.f) {
            z3 = true;
        }
        kn2Var.e = z3;
        kn2Var.updateColors();
        kn2Var.invalidate();
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (e(v6fVar, v6fVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) v6fVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) v6fVar2.H;
            if (nftitem != nftitem2) {
                if (nftitem == null || nftitem2 == null || !Objects.equals(nftitem.name, nftitem2.name) || !Objects.equals(nftitem.image, nftitem2.image) || !Objects.equals(nftitem.image_small, nftitem2.image_small) || !Objects.equals(nftitem.description, nftitem2.description) || !Objects.equals(nftitem.attributes, nftitem2.attributes) || nftitem.extra != nftitem2.extra) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new kn2(context, uleVar);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) v6fVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) v6fVar2.H;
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
