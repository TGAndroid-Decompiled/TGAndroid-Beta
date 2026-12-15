package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class v78 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        w78 w78Var = (w78) view;
        TL_account.Passkey passkey = (TL_account.Passkey) zhcVar.H;
        View.OnClickListener onClickListener = zhcVar.E;
        rxb rxbVar = w78Var.d;
        FrameLayout frameLayout = w78Var.e;
        mf0 mf0Var = w78Var.f;
        w78Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            mf0Var.setAnimatedEmojiDrawable(qm.m(w78Var.c, j, null, 3));
            frameLayout.setBackground(null);
            mf0Var.setColorFilter(null);
            w78Var.a = false;
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = vxb.A6;
            xyb.B(frameLayout, vxb.Y(M, vxb.p1(0.04f, vxb.u0(i, rxbVar))), xyb.K(0.04f, i), rxbVar);
            w78Var.a();
            mf0Var.setImageResource(2131232042);
            mf0Var.setScaleX(0.666f);
            mf0Var.setScaleY(0.666f);
            mf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = w78Var.h;
        if (isEmpty) {
            textView.setText(fi6.M0(2131747270, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = w78Var.n;
        if (i2 != 0) {
            textView2.setText(fi6.a0(null, null, 2131747276, fi6.x(i2, false)));
        } else {
            textView2.setText(fi6.a0(null, null, 2131747289, fi6.x(passkey.date, false)));
        }
        w78Var.r.setOnClickListener(onClickListener);
        w78Var.s = z;
        w78Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new w78(i, rxbVar, context);
    }
}
