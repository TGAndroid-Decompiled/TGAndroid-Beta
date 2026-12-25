package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class ef8 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ff8 ff8Var = (ff8) view;
        TL_account.Passkey passkey = (TL_account.Passkey) yrcVar.H;
        View.OnClickListener onClickListener = yrcVar.E;
        z6c z6cVar = ff8Var.d;
        FrameLayout frameLayout = ff8Var.e;
        yg0 yg0Var = ff8Var.f;
        ff8Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            yg0Var.setAnimatedEmojiDrawable(rn.m(ff8Var.c, j, null, 3));
            frameLayout.setBackground(null);
            yg0Var.setColorFilter(null);
            ff8Var.a = false;
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        } else {
            int M = cn.M(4.0f);
            int i = d7c.A6;
            f8c.B(frameLayout, d7c.Z(M, d7c.q1(0.04f, d7c.u0(i, z6cVar))), f8c.K(0.04f, i), z6cVar);
            ff8Var.a();
            yg0Var.setImageResource(2131232047);
            yg0Var.setScaleX(0.666f);
            yg0Var.setScaleY(0.666f);
            yg0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = ff8Var.h;
        if (isEmpty) {
            textView.setText(uo6.M0(2131747193, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = ff8Var.n;
        if (i2 != 0) {
            textView2.setText(uo6.a0(null, null, 2131747199, uo6.x(i2, false)));
        } else {
            textView2.setText(uo6.a0(null, null, 2131747212, uo6.x(passkey.date, false)));
        }
        ff8Var.r.setOnClickListener(onClickListener);
        ff8Var.s = z;
        ff8Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ff8(i, z6cVar, context);
    }
}
