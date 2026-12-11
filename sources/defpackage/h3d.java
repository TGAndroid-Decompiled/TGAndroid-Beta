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
public final class h3d extends LinearLayout {
    public final ewb a;
    public final TextView b;
    public final TextView c;
    public final hc6 d;
    public final nxc e;

    public h3d(Context context, ewb ewbVar, nxc nxcVar, nxc nxcVar2) {
        super(context);
        this.a = ewbVar;
        this.e = nxcVar2;
        setOrientation(1);
        setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = jwb.d6;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(i, ewbVar);
        int i2 = jwb.i6;
        Drawable Z = jwb.Z(w0, jwb.v(w02, jwb.w0(i2, ewbVar)), 20, 20);
        dxb M = hxb.M(i);
        dxb p = hxb.p(i, i2);
        frameLayout.setBackground(Z);
        hxb.j(frameLayout, Z, M, p, ewbVar);
        addView(frameLayout, b1f.o(-1, 72));
        frameLayout.addView(j3d.f(context, 44), b1f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, b1f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, ewbVar);
        linearLayout.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        hxb.s(imageView, jwb.z6, ewbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        hc6 hc6Var = new hc6(context, ewbVar);
        this.d = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, jwb.B6, ewbVar);
        hxb.G(hc6Var, jwb.Di, ewbVar);
        addView(hc6Var, b1f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new sxc(nxcVar, (byte) 5));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = j3d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ewb ewbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(jh6.a0(null, null, 2131742547, b));
            zr8.x(textView, jwb.z6, ewbVar, null, 2131742546);
        } else {
            textView2.setText(jh6.V(null, null, 2131742511, c.x(j3d.d(j2))));
            if (z) {
                zr8.x(textView, jwb.z6, ewbVar, null, 2131742504);
            } else {
                hxb.X(textView, jwb.jk, ewbVar);
                textView.setText(jh6.V(null, null, 2131742548, b, j3d.c(j3d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = jh6.M0(2131742533, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = jh6.M0(2131742544, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = am.J2(am.Q2(jh6.M0(2131742534, null), jwb.Di, 0, this.e, ewbVar), j3d.c(j3d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        hc6 hc6Var = this.d;
        hc6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        hc6Var.setVisibility(i);
    }
}
