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
public final class in2 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        float f;
        jn2 jn2Var = (jn2) view;
        boolean z3 = false;
        if (d3fVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        jn2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) d3fVar.H;
        TextView textView = jn2Var.d;
        TextView textView2 = jn2Var.c;
        cg0 cg0Var = jn2Var.b;
        yt5 yt5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(ki6.M0(2131742619, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = jn2.b(nftitem, "Model");
        String b3 = jn2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(ki6.V(null, null, 2131742617, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        yt5 c = jn2.c(nftitem, !jn2Var.f);
        int u0 = aje.u0(aje.s6, jn2Var.a);
        Drawable mutate = jn2Var.getContext().getResources().getDrawable(2131232876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        if (jn2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable Z = aje.Z(nm.M(f), aje.q1(0.1f, u0));
        vo2 vo2Var = new vo2(Z, mutate);
        jn2Var.h = mutate;
        jn2Var.n = Z;
        jn2Var.r = u0;
        if (c != null) {
            if (jn2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    yt5Var = jn2.c(nftitem, true);
                }
                cg0Var.a.X(c, "160_160", yt5Var, "100_100", vo2Var, 0L, null, nftitem, 0);
                cg0Var.f();
            } else {
                cg0Var.m(c, "46_46", vo2Var, nftitem);
            }
        } else {
            cg0Var.setImageDrawable(vo2Var);
        }
        if (z && !jn2Var.f) {
            z3 = true;
        }
        jn2Var.e = z3;
        jn2Var.updateColors();
        jn2Var.invalidate();
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (e(d3fVar, d3fVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) d3fVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) d3fVar2.H;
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
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new jn2(context, wieVar);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) d3fVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) d3fVar2.H;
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
