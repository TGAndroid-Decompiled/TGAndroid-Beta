package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class a1d extends LinearLayout {
    public final stb a;
    public final TextView b;
    public final TextView c;
    public final na6 d;
    public final gvc e;

    public a1d(Context context, stb stbVar, gvc gvcVar, gvc gvcVar2) {
        super(context);
        this.a = stbVar;
        this.e = gvcVar2;
        setOrientation(1);
        setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = xtb.d6;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(i, stbVar);
        int i2 = xtb.i6;
        Drawable Z = xtb.Z(v0, xtb.v(v02, xtb.v0(i2, stbVar)), 20, 20);
        rub M = vub.M(i);
        rub p = vub.p(i, i2);
        frameLayout.setBackground(Z);
        vub.j(frameLayout, Z, M, p, stbVar);
        addView(frameLayout, tye.o(-1, 72));
        frameLayout.addView(c1d.f(context, 44), tye.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, tye.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ol.o());
        vub.X(textView, xtb.G6, stbVar);
        linearLayout.addView(textView, tye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, tye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        vub.s(imageView, xtb.z6, stbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, tye.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        na6 na6Var = new na6(context, stbVar);
        this.d = na6Var;
        na6Var.setTextSize(1, 14.0f);
        vub.X(na6Var, xtb.B6, stbVar);
        vub.G(na6Var, xtb.Fi, stbVar);
        addView(na6Var, tye.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new gya(gvcVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = c1d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        stb stbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(pf6.a0(null, null, 2131742614, b));
            op8.x(textView, xtb.z6, stbVar, null, 2131742613);
        } else {
            textView2.setText(pf6.V(null, null, 2131742578, c.x(c1d.d(j2))));
            if (z) {
                op8.x(textView, xtb.z6, stbVar, null, 2131742571);
            } else {
                vub.X(textView, xtb.lk, stbVar);
                textView.setText(pf6.V(null, null, 2131742615, b, c1d.c(c1d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = pf6.M0(2131742600, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = pf6.M0(2131742611, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = ol.H2(ol.O2(pf6.M0(2131742601, null), xtb.Fi, 0, this.e, stbVar), c1d.c(c1d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        na6 na6Var = this.d;
        na6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        na6Var.setVisibility(i);
    }
}
