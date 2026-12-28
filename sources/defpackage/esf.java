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
public final class esf extends LinearLayout {
    public final wie a;
    public final TextView b;
    public final TextView c;
    public final kd6 d;
    public final kmf e;

    public esf(Context context, wie wieVar, kmf kmfVar, kmf kmfVar2) {
        super(context);
        this.a = wieVar;
        this.e = kmfVar2;
        setOrientation(1);
        setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = aje.X5;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(i, wieVar);
        int i2 = aje.c6;
        Drawable X = aje.X(u0, aje.s(u02, aje.u0(i2, wieVar)), 20, 20);
        yje M = cke.M(i);
        yje p = cke.p(i, i2);
        frameLayout.setBackground(X);
        cke.j(frameLayout, X, M, p, wieVar);
        addView(frameLayout, nqh.o(-1, 72));
        frameLayout.addView(gsf.g(context, 44), nqh.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, nqh.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, wieVar);
        linearLayout.addView(textView, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, nqh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        cke.s(imageView, aje.t6, wieVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        kd6 kd6Var = new kd6(context, wieVar);
        this.d = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, aje.v6, wieVar);
        cke.G(kd6Var, aje.xi, wieVar);
        addView(kd6Var, nqh.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new kye(kmfVar, (byte) 8));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = gsf.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wie wieVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ki6.a0(null, null, 2131742419, b));
            vs8.y(textView, aje.t6, wieVar, null, 2131742418);
        } else {
            textView2.setText(ki6.V(null, null, 2131742380, c.z(gsf.d(j2))));
            if (z) {
                vs8.y(textView, aje.t6, wieVar, null, 2131742373);
            } else {
                cke.X(textView, aje.dk, wieVar);
                textView.setText(ki6.V(null, null, 2131742420, b, gsf.c(gsf.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ki6.M0(2131742405, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ki6.M0(2131742416, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = nm.L2(nm.S2(ki6.M0(2131742406, null), aje.xi, 0, this.e, wieVar), gsf.c(gsf.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        kd6 kd6Var = this.d;
        kd6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        kd6Var.setVisibility(i);
    }
}
