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
public final class p2d extends LinearLayout {
    public final hvb a;
    public final TextView b;
    public final TextView c;
    public final ya6 d;
    public final wwc e;

    public p2d(Context context, hvb hvbVar, wwc wwcVar, wwc wwcVar2) {
        super(context);
        this.a = hvbVar;
        this.e = wwcVar2;
        setOrientation(1);
        setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = lvb.d6;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(i, hvbVar);
        int i2 = lvb.i6;
        Drawable Z = lvb.Z(v0, lvb.v(v02, lvb.v0(i2, hvbVar)), 20, 20);
        fwb M = jwb.M(i);
        fwb p = jwb.p(i, i2);
        frameLayout.setBackground(Z);
        jwb.j(frameLayout, Z, M, p, hvbVar);
        addView(frameLayout, j0f.o(-1, 72));
        frameLayout.addView(r2d.f(context, 44), j0f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, j0f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, hvbVar);
        linearLayout.addView(textView, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, j0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        jwb.s(imageView, lvb.z6, hvbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        ya6 ya6Var = new ya6(context, hvbVar);
        this.d = ya6Var;
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, lvb.B6, hvbVar);
        jwb.G(ya6Var, lvb.Fi, hvbVar);
        addView(ya6Var, j0f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new o2d(wwcVar, (byte) 0));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = r2d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hvb hvbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ag6.a0(null, null, 2131742569, b));
            xq8.x(textView, lvb.z6, hvbVar, null, 2131742568);
        } else {
            textView2.setText(ag6.V(null, null, 2131742533, c.x(r2d.d(j2))));
            if (z) {
                xq8.x(textView, lvb.z6, hvbVar, null, 2131742526);
            } else {
                jwb.X(textView, lvb.lk, hvbVar);
                textView.setText(ag6.V(null, null, 2131742570, b, r2d.c(r2d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ag6.M0(2131742555, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ag6.M0(2131742566, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = pl.I2(pl.P2(ag6.M0(2131742556, null), lvb.Fi, 0, this.e, hvbVar), r2d.c(r2d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        ya6 ya6Var = this.d;
        ya6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        ya6Var.setVisibility(i);
    }
}
