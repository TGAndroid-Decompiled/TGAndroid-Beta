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
public final class m5d extends LinearLayout {
    public final ayb a;
    public final TextView b;
    public final TextView c;
    public final gd6 d;
    public final rzc e;

    public m5d(Context context, ayb aybVar, rzc rzcVar, rzc rzcVar2) {
        super(context);
        this.a = aybVar;
        this.e = rzcVar2;
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = eyb.X5;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(i, aybVar);
        int i2 = eyb.c6;
        Drawable W = eyb.W(u0, eyb.s(u02, eyb.u0(i2, aybVar)), 20, 20);
        czb M = gzb.M(i);
        czb p = gzb.p(i, i2);
        frameLayout.setBackground(W);
        gzb.j(frameLayout, W, M, p, aybVar);
        addView(frameLayout, j3f.o(-1, 72));
        frameLayout.addView(o5d.g(context, 44), j3f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, j3f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        gzb.X(textView, eyb.A6, aybVar);
        linearLayout.addView(textView, j3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, j3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        gzb.s(imageView, eyb.t6, aybVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, j3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        gd6 gd6Var = new gd6(context, aybVar);
        this.d = gd6Var;
        gd6Var.setTextSize(1, 14.0f);
        gzb.X(gd6Var, eyb.v6, aybVar);
        gzb.G(gd6Var, eyb.xi, aybVar);
        addView(gd6Var, j3f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new n2d(rzcVar, (byte) 3));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = o5d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ayb aybVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ii6.a0(null, null, 2131742530, b));
            dt8.y(textView, eyb.t6, aybVar, null, 2131742529);
        } else {
            textView2.setText(ii6.V(null, null, 2131742491, c.x(o5d.d(j2))));
            if (z) {
                dt8.y(textView, eyb.t6, aybVar, null, 2131742484);
            } else {
                gzb.X(textView, eyb.dk, aybVar);
                textView.setText(ii6.V(null, null, 2131742531, b, o5d.c(o5d.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ii6.M0(2131742516, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ii6.M0(2131742527, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = bm.J2(bm.Q2(ii6.M0(2131742517, null), eyb.xi, 0, this.e, aybVar), o5d.c(o5d.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        gd6 gd6Var = this.d;
        gd6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        gd6Var.setVisibility(i);
    }
}
