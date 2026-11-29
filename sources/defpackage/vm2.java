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
public final class vm2 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        float f;
        wm2 wm2Var = (wm2) view;
        boolean z3 = false;
        if (ebcVar.v == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        wm2Var.setGrid(z2);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) ebcVar.H;
        TextView textView = wm2Var.d;
        TextView textView2 = wm2Var.c;
        df0 df0Var = wm2Var.b;
        ep5 ep5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(nd6.M0(2131742795, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new CharacterStyle(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = wm2.b(nftitem, "Model");
        String b3 = wm2.b(nftitem, "Backdrop");
        if (!TextUtils.isEmpty(b2) && !TextUtils.isEmpty(b3)) {
            textView.setText(nd6.V(null, null, 2131742793, b2, b3));
        } else {
            textView.setText(nftitem.description);
        }
        ep5 c = wm2.c(nftitem, !wm2Var.f);
        int v0 = brb.v0(brb.y6, wm2Var.a);
        Drawable mutate = wm2Var.getContext().getResources().getDrawable(2131232861).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        if (wm2Var.f) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        ShapeDrawable b0 = brb.b0(hm.L(f), brb.p1(0.1f, v0));
        go2 go2Var = new go2(b0, mutate);
        wm2Var.h = mutate;
        wm2Var.n = b0;
        wm2Var.r = v0;
        if (c != null) {
            if (wm2Var.f) {
                if (nftitem.image_small != null && nftitem.image != null) {
                    ep5Var = wm2.c(nftitem, true);
                }
                df0Var.a.Z(c, "160_160", ep5Var, "100_100", go2Var, 0L, null, nftitem, 0);
                df0Var.f();
            } else {
                df0Var.n(c, "46_46", go2Var, nftitem);
            }
        } else {
            df0Var.setImageDrawable(go2Var);
        }
        if (z && !wm2Var.f) {
            z3 = true;
        }
        wm2Var.e = z3;
        wm2Var.updateColors();
        wm2Var.invalidate();
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (e(ebcVar, ebcVar2)) {
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) ebcVar.H;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) ebcVar2.H;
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
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new wm2(context, wqbVar);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) ebcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) ebcVar2.H;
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
