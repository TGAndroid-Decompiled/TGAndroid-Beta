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
public final class kid extends LinearLayout {
    public final h8c a;
    public final TextView b;
    public final TextView c;
    public final vj6 d;
    public final pcd e;

    public kid(Context context, h8c h8cVar, pcd pcdVar, pcd pcdVar2) {
        super(context);
        this.a = h8cVar;
        this.e = pcdVar2;
        setOrientation(1);
        setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = l8c.X5;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(i, h8cVar);
        int i2 = l8c.c6;
        Drawable X = l8c.X(u0, l8c.s(u02, l8c.u0(i2, h8cVar)), 20, 20);
        j9c M = n9c.M(i);
        j9c p = n9c.p(i, i2);
        frameLayout.setBackground(X);
        n9c.j(frameLayout, X, M, p, h8cVar);
        addView(frameLayout, mgf.o(-1, 72));
        frameLayout.addView(mid.g(context, 44), mgf.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, mgf.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        n9c.X(textView, l8c.A6, h8cVar);
        linearLayout.addView(textView, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, mgf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        n9c.s(imageView, l8c.t6, h8cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        vj6 vj6Var = new vj6(context, h8cVar);
        this.d = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, l8c.v6, h8cVar);
        n9c.G(vj6Var, l8c.xi, h8cVar);
        addView(vj6Var, mgf.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new hpc(pcdVar, (byte) 7));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = mid.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        h8c h8cVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(xo6.a0(null, null, 2131742416, b));
            j19.y(textView, l8c.t6, h8cVar, null, 2131742415);
        } else {
            textView2.setText(xo6.V(null, null, 2131742377, c.z(mid.d(j2))));
            if (z) {
                j19.y(textView, l8c.t6, h8cVar, null, 2131742370);
            } else {
                n9c.X(textView, l8c.dk, h8cVar);
                textView.setText(xo6.V(null, null, 2131742417, b, mid.c(mid.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = xo6.M0(2131742402, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = xo6.M0(2131742413, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = cn.K2(cn.R2(xo6.M0(2131742403, null), l8c.xi, 0, this.e, h8cVar), mid.c(mid.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        vj6 vj6Var = this.d;
        vj6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        vj6Var.setVisibility(i);
    }
}
