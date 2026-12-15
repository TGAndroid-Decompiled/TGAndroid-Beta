package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class b88 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        c88 c88Var = (c88) view;
        TL_account.Passkey passkey = (TL_account.Passkey) kicVar.H;
        View.OnClickListener onClickListener = kicVar.E;
        cyb cybVar = c88Var.d;
        FrameLayout frameLayout = c88Var.e;
        mf0 mf0Var = c88Var.f;
        c88Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            mf0Var.setAnimatedEmojiDrawable(qm.m(c88Var.c, j, null, 3));
            frameLayout.setBackground(null);
            mf0Var.setColorFilter(null);
            c88Var.a = false;
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = gyb.A6;
            izb.B(frameLayout, gyb.Y(M, gyb.p1(0.04f, gyb.u0(i, cybVar))), izb.K(0.04f, i), cybVar);
            c88Var.a();
            mf0Var.setImageResource(2131232042);
            mf0Var.setScaleX(0.666f);
            mf0Var.setScaleY(0.666f);
            mf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = c88Var.h;
        if (isEmpty) {
            textView.setText(ki6.M0(2131747270, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = c88Var.n;
        if (i2 != 0) {
            textView2.setText(ki6.a0(null, null, 2131747276, ki6.x(i2, false)));
        } else {
            textView2.setText(ki6.a0(null, null, 2131747289, ki6.x(passkey.date, false)));
        }
        c88Var.r.setOnClickListener(onClickListener);
        c88Var.s = z;
        c88Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new c88(i, cybVar, context);
    }
}
