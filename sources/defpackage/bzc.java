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
public final class bzc extends LinearLayout {
    public final trb a;
    public final TextView b;
    public final TextView c;
    public final v86 d;
    public final gtc e;

    public bzc(Context context, trb trbVar, gtc gtcVar, gtc gtcVar2) {
        super(context);
        this.a = trbVar;
        this.e = gtcVar2;
        setOrientation(1);
        setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = xrb.d6;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(i, trbVar);
        int i2 = xrb.i6;
        Drawable Z = xrb.Z(v0, xrb.v(v02, xrb.v0(i2, trbVar)), 20, 20);
        rsb M = vsb.M(i);
        rsb p = vsb.p(i, i2);
        frameLayout.setBackground(Z);
        vsb.j(frameLayout, Z, M, p, trbVar);
        addView(frameLayout, rwe.o(-1, 72));
        frameLayout.addView(dzc.f(context, 44), rwe.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, rwe.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, trbVar);
        linearLayout.addView(textView, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, rwe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        vsb.s(imageView, xrb.z6, trbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        v86 v86Var = new v86(context, trbVar);
        this.d = v86Var;
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, xrb.B6, trbVar);
        vsb.G(v86Var, xrb.Fi, trbVar);
        addView(v86Var, rwe.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new iwa(gtcVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = dzc.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        trb trbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(xd6.a0(null, null, 2131742620, b));
            tn8.x(textView, xrb.z6, trbVar, null, 2131742619);
        } else {
            textView2.setText(xd6.V(null, null, 2131742584, c.x(dzc.d(j2))));
            if (z) {
                tn8.x(textView, xrb.z6, trbVar, null, 2131742577);
            } else {
                vsb.X(textView, xrb.lk, trbVar);
                textView.setText(xd6.V(null, null, 2131742621, b, dzc.c(dzc.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = xd6.M0(2131742606, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = xd6.M0(2131742617, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = hl.H2(hl.O2(xd6.M0(2131742607, null), xrb.Fi, 0, this.e, trbVar), dzc.c(dzc.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        v86 v86Var = this.d;
        v86Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        v86Var.setVisibility(i);
    }
}
