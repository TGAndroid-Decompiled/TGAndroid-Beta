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
public final class f0d extends LinearLayout {
    public final atb a;
    public final TextView b;
    public final TextView c;
    public final t96 d;
    public final luc e;

    public f0d(Context context, atb atbVar, luc lucVar, luc lucVar2) {
        super(context);
        this.a = atbVar;
        this.e = lucVar2;
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = etb.d6;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(i, atbVar);
        int i2 = etb.i6;
        Drawable Z = etb.Z(v0, etb.v(v02, etb.v0(i2, atbVar)), 20, 20);
        ytb M = cub.M(i);
        ytb p = cub.p(i, i2);
        frameLayout.setBackground(Z);
        cub.j(frameLayout, Z, M, p, atbVar);
        addView(frameLayout, vxe.o(-1, 72));
        frameLayout.addView(h0d.f(context, 44), vxe.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, vxe.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        cub.X(textView, etb.G6, atbVar);
        linearLayout.addView(textView, vxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, vxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        cub.s(imageView, etb.z6, atbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, vxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        t96 t96Var = new t96(context, atbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 14.0f);
        cub.X(t96Var, etb.B6, atbVar);
        cub.G(t96Var, etb.Fi, atbVar);
        addView(t96Var, vxe.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new nxa(lucVar, (byte) 29));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = h0d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        atb atbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ue6.a0(null, null, 2131742615, b));
            zo8.x(textView, etb.z6, atbVar, null, 2131742614);
        } else {
            textView2.setText(ue6.V(null, null, 2131742579, c.x(h0d.d(j2))));
            if (z) {
                zo8.x(textView, etb.z6, atbVar, null, 2131742572);
            } else {
                cub.X(textView, etb.lk, atbVar);
                textView.setText(ue6.V(null, null, 2131742616, b, h0d.c(h0d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ue6.M0(2131742601, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ue6.M0(2131742612, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = gl.H2(gl.O2(ue6.M0(2131742602, null), etb.Fi, 0, this.e, atbVar), h0d.c(h0d.j(walletstakinginfo.apr, max)), "%1$s");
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
