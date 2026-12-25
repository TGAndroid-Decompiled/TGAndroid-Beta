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
public final class bhd extends LinearLayout {
    public final z6c a;
    public final TextView b;
    public final TextView c;
    public final tj6 d;
    public final gbd e;

    public bhd(Context context, z6c z6cVar, gbd gbdVar, gbd gbdVar2) {
        super(context);
        this.a = z6cVar;
        this.e = gbdVar2;
        setOrientation(1);
        setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = d7c.X5;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(i, z6cVar);
        int i2 = d7c.c6;
        Drawable X = d7c.X(u0, d7c.s(u02, d7c.u0(i2, z6cVar)), 20, 20);
        b8c M = f8c.M(i);
        b8c p = f8c.p(i, i2);
        frameLayout.setBackground(X);
        f8c.j(frameLayout, X, M, p, z6cVar);
        addView(frameLayout, eff.o(-1, 72));
        frameLayout.addView(dhd.g(context, 44), eff.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, eff.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, z6cVar);
        linearLayout.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        f8c.s(imageView, d7c.t6, z6cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.d = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, d7c.v6, z6cVar);
        f8c.G(tj6Var, d7c.xi, z6cVar);
        addView(tj6Var, eff.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new wmc(gbdVar, (byte) 8));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = dhd.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z6c z6cVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(uo6.a0(null, null, 2131742419, b));
            k09.y(textView, d7c.t6, z6cVar, null, 2131742418);
        } else {
            textView2.setText(uo6.V(null, null, 2131742380, c.z(dhd.d(j2))));
            if (z) {
                k09.y(textView, d7c.t6, z6cVar, null, 2131742373);
            } else {
                f8c.X(textView, d7c.dk, z6cVar);
                textView.setText(uo6.V(null, null, 2131742420, b, dhd.c(dhd.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = uo6.M0(2131742405, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = uo6.M0(2131742416, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = cn.K2(cn.R2(uo6.M0(2131742406, null), d7c.xi, 0, this.e, z6cVar), dhd.c(dhd.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        tj6 tj6Var = this.d;
        tj6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        tj6Var.setVisibility(i);
    }
}
