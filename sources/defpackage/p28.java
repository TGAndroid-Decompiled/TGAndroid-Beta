package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class p28 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        q28 q28Var = (q28) view;
        TL_account.Passkey passkey = (TL_account.Passkey) accVar.H;
        View.OnClickListener onClickListener = accVar.E;
        trb trbVar = q28Var.d;
        FrameLayout frameLayout = q28Var.e;
        de0 de0Var = q28Var.f;
        q28Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            de0Var.setAnimatedEmojiDrawable(wl.m(q28Var.c, j, null, 3));
            frameLayout.setBackground(null);
            de0Var.setColorFilter(null);
            q28Var.a = false;
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        } else {
            int M = hl.M(4.0f);
            int i = xrb.G6;
            vsb.B(frameLayout, xrb.b0(M, xrb.p1(0.04f, xrb.v0(i, trbVar))), vsb.K(0.04f, i), trbVar);
            q28Var.a();
            de0Var.setImageResource(2131232040);
            de0Var.setScaleX(0.666f);
            de0Var.setScaleY(0.666f);
            de0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = q28Var.h;
        if (isEmpty) {
            textView.setText(xd6.M0(2131747347, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = q28Var.n;
        if (i2 != 0) {
            textView2.setText(xd6.a0(null, null, 2131747353, xd6.x(i2, false)));
        } else {
            textView2.setText(xd6.a0(null, null, 2131747366, xd6.x(passkey.date, false)));
        }
        q28Var.r.setOnClickListener(onClickListener);
        q28Var.s = z;
        q28Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new q28(i, trbVar, context);
    }
}
