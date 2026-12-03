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
public final class a1d extends LinearLayout {
    public final stb a;
    public final TextView b;
    public final TextView c;
    public final oa6 d;
    public final gvc e;

    public a1d(Context context, stb stbVar, gvc gvcVar, gvc gvcVar2) {
        super(context);
        this.a = stbVar;
        this.e = gvcVar2;
        setOrientation(1);
        setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = wtb.d6;
        int v0 = wtb.v0(i, stbVar);
        int v02 = wtb.v0(i, stbVar);
        int i2 = wtb.i6;
        Drawable Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i2, stbVar)), 20, 20);
        qub M = uub.M(i);
        qub p = uub.p(i, i2);
        frameLayout.setBackground(Z);
        uub.j(frameLayout, Z, M, p, stbVar);
        addView(frameLayout, sye.o(-1, 72));
        frameLayout.addView(c1d.f(context, 44), sye.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, stbVar);
        linearLayout.addView(textView, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        uub.s(imageView, wtb.z6, stbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        oa6 oa6Var = new oa6(context, stbVar);
        this.d = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        uub.X(oa6Var, wtb.B6, stbVar);
        uub.G(oa6Var, wtb.Fi, stbVar);
        addView(oa6Var, sye.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new gya(gvcVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = c1d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        stb stbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(qf6.a0(null, null, 2131742612, b));
            op8.x(textView, wtb.z6, stbVar, null, 2131742611);
        } else {
            textView2.setText(qf6.V(null, null, 2131742576, c.x(c1d.d(j2))));
            if (z) {
                op8.x(textView, wtb.z6, stbVar, null, 2131742569);
            } else {
                uub.X(textView, wtb.lk, stbVar);
                textView.setText(qf6.V(null, null, 2131742613, b, c1d.c(c1d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = qf6.M0(2131742598, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = qf6.M0(2131742609, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = pl.I2(pl.P2(qf6.M0(2131742599, null), wtb.Fi, 0, this.e, stbVar), c1d.c(c1d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        oa6 oa6Var = this.d;
        oa6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        oa6Var.setVisibility(i);
    }
}
