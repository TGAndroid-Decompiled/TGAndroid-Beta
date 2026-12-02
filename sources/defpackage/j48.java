package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class j48 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        k48 k48Var = (k48) view;
        TL_account.Passkey passkey = (TL_account.Passkey) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        stb stbVar = k48Var.d;
        FrameLayout frameLayout = k48Var.e;
        af0 af0Var = k48Var.f;
        k48Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            af0Var.setAnimatedEmojiDrawable(dm.m(k48Var.c, j, null, 3));
            frameLayout.setBackground(null);
            af0Var.setColorFilter(null);
            k48Var.a = false;
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        } else {
            int M = ol.M(4.0f);
            int i = xtb.G6;
            vub.B(frameLayout, xtb.b0(M, xtb.p1(0.04f, xtb.v0(i, stbVar))), vub.K(0.04f, i), stbVar);
            k48Var.a();
            af0Var.setImageResource(2131232040);
            af0Var.setScaleX(0.666f);
            af0Var.setScaleY(0.666f);
            af0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = k48Var.h;
        if (isEmpty) {
            textView.setText(pf6.M0(2131747342, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = k48Var.n;
        if (i2 != 0) {
            textView2.setText(pf6.a0(null, null, 2131747348, pf6.x(i2, false)));
        } else {
            textView2.setText(pf6.a0(null, null, 2131747361, pf6.x(passkey.date, false)));
        }
        k48Var.r.setOnClickListener(onClickListener);
        k48Var.s = z;
        k48Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new k48(i, stbVar, context);
    }
}
