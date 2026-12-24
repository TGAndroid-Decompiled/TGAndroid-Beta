package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class eg8 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        fg8 fg8Var = (fg8) view;
        TL_account.Passkey passkey = (TL_account.Passkey) htcVar.H;
        View.OnClickListener onClickListener = htcVar.E;
        h8c h8cVar = fg8Var.d;
        FrameLayout frameLayout = fg8Var.e;
        yg0 yg0Var = fg8Var.f;
        fg8Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            yg0Var.setAnimatedEmojiDrawable(rn.m(fg8Var.c, j, null, 3));
            frameLayout.setBackground(null);
            yg0Var.setColorFilter(null);
            fg8Var.a = false;
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        } else {
            int M = cn.M(4.0f);
            int i = l8c.A6;
            n9c.B(frameLayout, l8c.Z(M, l8c.q1(0.04f, l8c.u0(i, h8cVar))), n9c.K(0.04f, i), h8cVar);
            fg8Var.a();
            yg0Var.setImageResource(2131232047);
            yg0Var.setScaleX(0.666f);
            yg0Var.setScaleY(0.666f);
            yg0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = fg8Var.h;
        if (isEmpty) {
            textView.setText(xo6.M0(2131747190, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = fg8Var.n;
        if (i2 != 0) {
            textView2.setText(xo6.a0(null, null, 2131747196, xo6.x(i2, false)));
        } else {
            textView2.setText(xo6.a0(null, null, 2131747209, xo6.x(passkey.date, false)));
        }
        fg8Var.r.setOnClickListener(onClickListener);
        fg8Var.s = z;
        fg8Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fg8(i, h8cVar, context);
    }
}
