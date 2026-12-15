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
public final class a5d extends LinearLayout {
    public final rxb a;
    public final TextView b;
    public final TextView c;
    public final dd6 d;
    public final gzc e;

    public a5d(Context context, rxb rxbVar, gzc gzcVar, gzc gzcVar2) {
        super(context);
        this.a = rxbVar;
        this.e = gzcVar2;
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = vxb.X5;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(i, rxbVar);
        int i2 = vxb.c6;
        Drawable W = vxb.W(u0, vxb.s(u02, vxb.u0(i2, rxbVar)), 20, 20);
        tyb M = xyb.M(i);
        tyb p = xyb.p(i, i2);
        frameLayout.setBackground(W);
        xyb.j(frameLayout, W, M, p, rxbVar);
        addView(frameLayout, x2f.o(-1, 72));
        frameLayout.addView(c5d.g(context, 44), x2f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, x2f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        xyb.X(textView, vxb.A6, rxbVar);
        linearLayout.addView(textView, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, x2f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        xyb.s(imageView, vxb.t6, rxbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, x2f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        dd6 dd6Var = new dd6(context, rxbVar);
        this.d = dd6Var;
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, vxb.v6, rxbVar);
        xyb.G(dd6Var, vxb.xi, rxbVar);
        addView(dd6Var, x2f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new c2d(gzcVar, (byte) 3));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = c5d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        rxb rxbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(fi6.a0(null, null, 2131742530, b));
            zs8.y(textView, vxb.t6, rxbVar, null, 2131742529);
        } else {
            textView2.setText(fi6.V(null, null, 2131742491, c.x(c5d.d(j2))));
            if (z) {
                zs8.y(textView, vxb.t6, rxbVar, null, 2131742484);
            } else {
                xyb.X(textView, vxb.dk, rxbVar);
                textView.setText(fi6.V(null, null, 2131742531, b, c5d.c(c5d.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = fi6.M0(2131742516, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = fi6.M0(2131742527, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = bm.J2(bm.Q2(fi6.M0(2131742517, null), vxb.xi, 0, this.e, rxbVar), c5d.c(c5d.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        dd6 dd6Var = this.d;
        dd6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        dd6Var.setVisibility(i);
    }
}
