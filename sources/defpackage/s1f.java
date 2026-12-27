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
public final class s1f extends LinearLayout {
    public final krd a;
    public final TextView b;
    public final TextView c;
    public final pj6 d;
    public final xve e;

    public s1f(Context context, krd krdVar, xve xveVar, xve xveVar2) {
        super(context);
        this.a = krdVar;
        this.e = xveVar2;
        setOrientation(1);
        setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = ord.X5;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(i, krdVar);
        int i2 = ord.c6;
        Drawable X = ord.X(u0, ord.s(u02, ord.u0(i2, krdVar)), 20, 20);
        msd M = qsd.M(i);
        msd p = qsd.p(i, i2);
        frameLayout.setBackground(X);
        qsd.j(frameLayout, X, M, p, krdVar);
        addView(frameLayout, tzg.o(-1, 72));
        frameLayout.addView(u1f.g(context, 44), tzg.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, tzg.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, krdVar);
        linearLayout.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        qsd.s(imageView, ord.t6, krdVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        pj6 pj6Var = new pj6(context, krdVar);
        this.d = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, ord.v6, krdVar);
        qsd.G(pj6Var, ord.xi, krdVar);
        addView(pj6Var, tzg.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new i7e(xveVar, (byte) 8));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = u1f.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        krd krdVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(qo6.a0(null, null, 2131742419, b));
            g19.y(textView, ord.t6, krdVar, null, 2131742418);
        } else {
            textView2.setText(qo6.V(null, null, 2131742380, c.z(u1f.d(j2))));
            if (z) {
                g19.y(textView, ord.t6, krdVar, null, 2131742373);
            } else {
                qsd.X(textView, ord.dk, krdVar);
                textView.setText(qo6.V(null, null, 2131742420, b, u1f.c(u1f.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = qo6.M0(2131742405, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = qo6.M0(2131742416, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = an.L2(an.S2(qo6.M0(2131742406, null), ord.xi, 0, this.e, krdVar), u1f.c(u1f.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        pj6 pj6Var = this.d;
        pj6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        pj6Var.setVisibility(i);
    }
}
