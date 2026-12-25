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
public final class dq2 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        float f;
        eq2 eq2Var = (eq2) view;
        boolean z3 = false;
        if (yrcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        eq2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yrcVar.H;
        TextView textView = eq2Var.d;
        TextView textView2 = eq2Var.c;
        yg0 yg0Var = eq2Var.b;
        tz5 tz5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(uo6.M0(2131742619, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = eq2.b(nftitem, "Model");
        String b3 = eq2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(uo6.V(null, null, 2131742617, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        tz5 c = eq2.c(nftitem, !eq2Var.f);
        int u0 = d7c.u0(d7c.s6, eq2Var.a);
        Drawable mutate = eq2Var.getContext().getResources().getDrawable(2131232876).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        if (eq2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable Z = d7c.Z(cn.M(f), d7c.q1(0.1f, u0));
        qr2 qr2Var = new qr2(Z, mutate);
        eq2Var.h = mutate;
        eq2Var.n = Z;
        eq2Var.r = u0;
        if (c != null) {
            if (eq2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    tz5Var = eq2.c(nftitem, true);
                }
                yg0Var.a.Y(c, "160_160", tz5Var, "100_100", qr2Var, 0L, null, nftitem, 0);
                yg0Var.f();
            } else {
                yg0Var.m(c, "46_46", qr2Var, nftitem);
            }
        } else {
            yg0Var.setImageDrawable(qr2Var);
        }
        if (z && !eq2Var.f) {
            z3 = true;
        }
        eq2Var.e = z3;
        eq2Var.updateColors();
        eq2Var.invalidate();
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (e(yrcVar, yrcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yrcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yrcVar2.H;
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
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new eq2(context, z6cVar);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yrcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yrcVar2.H;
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
