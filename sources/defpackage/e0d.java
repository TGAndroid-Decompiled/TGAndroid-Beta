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
public final class e0d extends LinearLayout {
    public final ysb a;
    public final TextView b;
    public final TextView c;
    public final t96 d;
    public final juc e;

    public e0d(Context context, ysb ysbVar, juc jucVar, juc jucVar2) {
        super(context);
        this.a = ysbVar;
        this.e = jucVar2;
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = ctb.d6;
        int v0 = ctb.v0(i, ysbVar);
        int v02 = ctb.v0(i, ysbVar);
        int i2 = ctb.i6;
        Drawable Z = ctb.Z(v0, ctb.v(v02, ctb.v0(i2, ysbVar)), 20, 20);
        wtb M = aub.M(i);
        wtb p = aub.p(i, i2);
        frameLayout.setBackground(Z);
        aub.j(frameLayout, Z, M, p, ysbVar);
        addView(frameLayout, uxe.o(-1, 72));
        frameLayout.addView(g0d.f(context, 44), uxe.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, uxe.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, ysbVar);
        linearLayout.addView(textView, uxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, uxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        aub.s(imageView, ctb.z6, ysbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, uxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        t96 t96Var = new t96(context, ysbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, ctb.B6, ysbVar);
        aub.G(t96Var, ctb.Fi, ysbVar);
        addView(t96Var, uxe.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new mxa(jucVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = g0d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ysb ysbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ve6.a0(null, null, 2131742620, b));
            yo8.x(textView, ctb.z6, ysbVar, null, 2131742619);
        } else {
            textView2.setText(ve6.V(null, null, 2131742584, c.x(g0d.d(j2))));
            if (z) {
                yo8.x(textView, ctb.z6, ysbVar, null, 2131742577);
            } else {
                aub.X(textView, ctb.lk, ysbVar);
                textView.setText(ve6.V(null, null, 2131742621, b, g0d.c(g0d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ve6.M0(2131742606, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ve6.M0(2131742617, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = gl.H2(gl.O2(ve6.M0(2131742607, null), ctb.Fi, 0, this.e, ysbVar), g0d.c(g0d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        t96 t96Var = this.d;
        t96Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        t96Var.setVisibility(i);
    }
}
