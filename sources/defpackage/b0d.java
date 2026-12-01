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
public final class b0d extends LinearLayout {
    public final vsb a;
    public final TextView b;
    public final TextView c;
    public final t96 d;
    public final guc e;

    public b0d(Context context, vsb vsbVar, guc gucVar, guc gucVar2) {
        super(context);
        this.a = vsbVar;
        this.e = gucVar2;
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = zsb.d6;
        int v0 = zsb.v0(i, vsbVar);
        int v02 = zsb.v0(i, vsbVar);
        int i2 = zsb.i6;
        Drawable Z = zsb.Z(v0, zsb.v(v02, zsb.v0(i2, vsbVar)), 20, 20);
        ttb M = xtb.M(i);
        ttb p = xtb.p(i, i2);
        frameLayout.setBackground(Z);
        xtb.j(frameLayout, Z, M, p, vsbVar);
        addView(frameLayout, rxe.o(-1, 72));
        frameLayout.addView(d0d.f(context, 44), rxe.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, rxe.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        xtb.X(textView, zsb.G6, vsbVar);
        linearLayout.addView(textView, rxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, rxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        xtb.s(imageView, zsb.z6, vsbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, rxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        t96 t96Var = new t96(context, vsbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 14.0f);
        xtb.X(t96Var, zsb.B6, vsbVar);
        xtb.G(t96Var, zsb.Fi, vsbVar);
        addView(t96Var, rxe.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new jxa(gucVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = d0d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vsb vsbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ue6.a0(null, null, 2131742620, b));
            vo8.x(textView, zsb.z6, vsbVar, null, 2131742619);
        } else {
            textView2.setText(ue6.V(null, null, 2131742584, c.x(d0d.d(j2))));
            if (z) {
                vo8.x(textView, zsb.z6, vsbVar, null, 2131742577);
            } else {
                xtb.X(textView, zsb.lk, vsbVar);
                textView.setText(ue6.V(null, null, 2131742621, b, d0d.c(d0d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ue6.M0(2131742606, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ue6.M0(2131742617, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = gl.H2(gl.O2(ue6.M0(2131742607, null), zsb.Fi, 0, this.e, vsbVar), d0d.c(d0d.j(walletstakinginfo.apr, max)), "%1$s");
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
