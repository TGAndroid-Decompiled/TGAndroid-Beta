package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class t38 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        u38 u38Var = (u38) view;
        TL_account.Passkey passkey = (TL_account.Passkey) hdcVar.H;
        View.OnClickListener onClickListener = hdcVar.E;
        atb atbVar = u38Var.d;
        FrameLayout frameLayout = u38Var.e;
        ne0 ne0Var = u38Var.f;
        u38Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            ne0Var.setAnimatedEmojiDrawable(vl.m(u38Var.c, j, null, 3));
            frameLayout.setBackground(null);
            ne0Var.setColorFilter(null);
            u38Var.a = false;
            ne0Var.setScaleX(1.0f);
            ne0Var.setScaleY(1.0f);
        } else {
            int M = gl.M(4.0f);
            int i = etb.G6;
            cub.B(frameLayout, etb.b0(M, etb.p1(0.04f, etb.v0(i, atbVar))), cub.K(0.04f, i), atbVar);
            u38Var.a();
            ne0Var.setImageResource(2131232040);
            ne0Var.setScaleX(0.666f);
            ne0Var.setScaleY(0.666f);
            ne0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = u38Var.h;
        if (isEmpty) {
            textView.setText(ue6.M0(2131747342, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = u38Var.n;
        if (i2 != 0) {
            textView2.setText(ue6.a0(null, null, 2131747348, ue6.x(i2, false)));
        } else {
            textView2.setText(ue6.a0(null, null, 2131747361, ue6.x(passkey.date, false)));
        }
        u38Var.r.setOnClickListener(onClickListener);
        u38Var.s = z;
        u38Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new u38(i, atbVar, context);
    }
}
