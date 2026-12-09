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
public final class r3d extends LinearLayout {
    public final iwb a;
    public final TextView b;
    public final TextView c;
    public final ic6 d;
    public final wxc e;

    public r3d(Context context, iwb iwbVar, wxc wxcVar, wxc wxcVar2) {
        super(context);
        this.a = iwbVar;
        this.e = wxcVar2;
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = nwb.d6;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(i, iwbVar);
        int i2 = nwb.i6;
        Drawable Z = nwb.Z(w0, nwb.v(w02, nwb.w0(i2, iwbVar)), 20, 20);
        hxb M = lxb.M(i);
        hxb p = lxb.p(i, i2);
        frameLayout.setBackground(Z);
        lxb.j(frameLayout, Z, M, p, iwbVar);
        addView(frameLayout, k1f.o(-1, 72));
        frameLayout.addView(t3d.f(context, 44), k1f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        lxb.X(textView, nwb.G6, iwbVar);
        linearLayout.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, k1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        lxb.s(imageView, nwb.z6, iwbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        ic6 ic6Var = new ic6(context, iwbVar);
        this.d = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, nwb.B6, iwbVar);
        lxb.G(ic6Var, nwb.Di, iwbVar);
        addView(ic6Var, k1f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new s0d(wxcVar, (byte) 3));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = t3d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        iwb iwbVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(kh6.a0(null, null, 2131742561, b));
            js8.x(textView, nwb.z6, iwbVar, null, 2131742560);
        } else {
            textView2.setText(kh6.V(null, null, 2131742525, c.x(t3d.d(j2))));
            if (z) {
                js8.x(textView, nwb.z6, iwbVar, null, 2131742518);
            } else {
                lxb.X(textView, nwb.jk, iwbVar);
                textView.setText(kh6.V(null, null, 2131742562, b, t3d.c(t3d.j(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = kh6.M0(2131742547, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = kh6.M0(2131742558, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = bm.J2(bm.Q2(kh6.M0(2131742548, null), nwb.Di, 0, this.e, iwbVar), t3d.c(t3d.j(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        ic6 ic6Var = this.d;
        ic6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        ic6Var.setVisibility(i);
    }
}
