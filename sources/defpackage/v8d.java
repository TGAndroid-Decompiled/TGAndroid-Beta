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
public final class v8d extends LinearLayout {
    public final k0c a;
    public final TextView b;
    public final TextView c;
    public final ud6 d;
    public final a3d e;

    public v8d(Context context, k0c k0cVar, a3d a3dVar, a3d a3dVar2) {
        super(context);
        this.a = k0cVar;
        this.e = a3dVar2;
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = p0c.X5;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(i, k0cVar);
        int i2 = p0c.c6;
        Drawable X = p0c.X(u0, p0c.s(u02, p0c.u0(i2, k0cVar)), 20, 20);
        n1c M = r1c.M(i);
        n1c p = r1c.p(i, i2);
        frameLayout.setBackground(X);
        r1c.j(frameLayout, X, M, p, k0cVar);
        addView(frameLayout, o6f.o(-1, 72));
        frameLayout.addView(x8d.g(context, 44), o6f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, o6f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, k0cVar);
        linearLayout.addView(textView, o6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, o6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        r1c.s(imageView, p0c.t6, k0cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, o6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        ud6 ud6Var = new ud6(context, k0cVar);
        this.d = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, p0c.v6, k0cVar);
        r1c.G(ud6Var, p0c.xi, k0cVar);
        addView(ud6Var, o6f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new umc(a3dVar, (byte) 6));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = x8d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        k0c k0cVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(wi6.a0(null, null, 2131742447, b));
            vu8.y(textView, p0c.t6, k0cVar, null, 2131742446);
        } else {
            textView2.setText(wi6.V(null, null, 2131742408, c.z(x8d.d(j2))));
            if (z) {
                vu8.y(textView, p0c.t6, k0cVar, null, 2131742401);
            } else {
                r1c.X(textView, p0c.dk, k0cVar);
                textView.setText(wi6.V(null, null, 2131742448, b, x8d.c(x8d.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = wi6.M0(2131742433, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = wi6.M0(2131742444, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = bm.K2(bm.R2(wi6.M0(2131742434, null), p0c.xi, 0, this.e, k0cVar), x8d.c(x8d.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        ud6 ud6Var = this.d;
        ud6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        ud6Var.setVisibility(i);
    }
}
