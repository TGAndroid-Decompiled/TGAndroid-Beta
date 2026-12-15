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
public final class k5d extends LinearLayout {
    public final yxb a;
    public final TextView b;
    public final TextView c;
    public final fd6 d;
    public final pzc e;

    public k5d(Context context, yxb yxbVar, pzc pzcVar, pzc pzcVar2) {
        super(context);
        this.a = yxbVar;
        this.e = pzcVar2;
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = cyb.X5;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(i, yxbVar);
        int i2 = cyb.c6;
        Drawable W = cyb.W(u0, cyb.s(u02, cyb.u0(i2, yxbVar)), 20, 20);
        azb M = ezb.M(i);
        azb p = ezb.p(i, i2);
        frameLayout.setBackground(W);
        ezb.j(frameLayout, W, M, p, yxbVar);
        addView(frameLayout, h3f.o(-1, 72));
        frameLayout.addView(m5d.g(context, 44), h3f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, h3f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        ezb.X(textView, cyb.A6, yxbVar);
        linearLayout.addView(textView, h3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, h3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        ezb.s(imageView, cyb.t6, yxbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, h3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        fd6 fd6Var = new fd6(context, yxbVar);
        this.d = fd6Var;
        fd6Var.setTextSize(1, 14.0f);
        ezb.X(fd6Var, cyb.v6, yxbVar);
        ezb.G(fd6Var, cyb.xi, yxbVar);
        addView(fd6Var, h3f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new l2d(pzcVar, (byte) 3));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = m5d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        yxb yxbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(hi6.a0(null, null, 2131742530, b));
            ct8.y(textView, cyb.t6, yxbVar, null, 2131742529);
        } else {
            textView2.setText(hi6.V(null, null, 2131742491, c.x(m5d.d(j2))));
            if (z) {
                ct8.y(textView, cyb.t6, yxbVar, null, 2131742484);
            } else {
                ezb.X(textView, cyb.dk, yxbVar);
                textView.setText(hi6.V(null, null, 2131742531, b, m5d.c(m5d.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = hi6.M0(2131742516, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = hi6.M0(2131742527, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = bm.J2(bm.Q2(hi6.M0(2131742517, null), cyb.xi, 0, this.e, yxbVar), m5d.c(m5d.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        fd6 fd6Var = this.d;
        fd6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        fd6Var.setVisibility(i);
    }
}
