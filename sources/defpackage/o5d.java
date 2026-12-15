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
public final class o5d extends LinearLayout {
    public final cyb a;
    public final TextView b;
    public final TextView c;
    public final id6 d;
    public final tzc e;

    public o5d(Context context, cyb cybVar, tzc tzcVar, tzc tzcVar2) {
        super(context);
        this.a = cybVar;
        this.e = tzcVar2;
        setOrientation(1);
        setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = gyb.X5;
        int u0 = gyb.u0(i, cybVar);
        int u02 = gyb.u0(i, cybVar);
        int i2 = gyb.c6;
        Drawable W = gyb.W(u0, gyb.s(u02, gyb.u0(i2, cybVar)), 20, 20);
        ezb M = izb.M(i);
        ezb p = izb.p(i, i2);
        frameLayout.setBackground(W);
        izb.j(frameLayout, W, M, p, cybVar);
        addView(frameLayout, l3f.o(-1, 72));
        frameLayout.addView(q5d.g(context, 44), l3f.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, l3f.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        izb.X(textView, gyb.A6, cybVar);
        linearLayout.addView(textView, l3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, l3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230878);
        izb.s(imageView, gyb.t6, cybVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        id6 id6Var = new id6(context, cybVar);
        this.d = id6Var;
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, gyb.v6, cybVar);
        izb.G(id6Var, gyb.xi, cybVar);
        addView(id6Var, l3f.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new q2d(tzcVar, (byte) 3));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        boolean z2;
        String b = q5d.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        int i = 0;
        if (j2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cyb cybVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (!z2) {
            textView2.setText(ki6.a0(null, null, 2131742530, b));
            ft8.y(textView, gyb.t6, cybVar, null, 2131742529);
        } else {
            textView2.setText(ki6.V(null, null, 2131742491, c.x(q5d.d(j2))));
            if (z) {
                ft8.y(textView, gyb.t6, cybVar, null, 2131742484);
            } else {
                izb.X(textView, gyb.dk, cybVar);
                textView.setText(ki6.V(null, null, 2131742531, b, q5d.c(q5d.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        }
        if (walletstakinginfo.halted) {
            charSequence = ki6.M0(2131742516, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = ki6.M0(2131742527, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = bm.J2(bm.Q2(ki6.M0(2131742517, null), gyb.xi, 0, this.e, cybVar), q5d.c(q5d.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        id6 id6Var = this.d;
        id6Var.setText(charSequence);
        if (charSequence == null) {
            i = 8;
        }
        id6Var.setVisibility(i);
    }
}
