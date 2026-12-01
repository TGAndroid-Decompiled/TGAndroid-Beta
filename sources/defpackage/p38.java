package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class p38 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        q38 q38Var = (q38) view;
        TL_account.Passkey passkey = (TL_account.Passkey) cdcVar.H;
        View.OnClickListener onClickListener = cdcVar.E;
        vsb vsbVar = q38Var.d;
        FrameLayout frameLayout = q38Var.e;
        ne0 ne0Var = q38Var.f;
        q38Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            ne0Var.setAnimatedEmojiDrawable(vl.m(q38Var.c, j, null, 3));
            frameLayout.setBackground(null);
            ne0Var.setColorFilter(null);
            q38Var.a = false;
            ne0Var.setScaleX(1.0f);
            ne0Var.setScaleY(1.0f);
        } else {
            int M = gl.M(4.0f);
            int i = zsb.G6;
            xtb.B(frameLayout, zsb.b0(M, zsb.p1(0.04f, zsb.v0(i, vsbVar))), xtb.K(0.04f, i), vsbVar);
            q38Var.a();
            ne0Var.setImageResource(2131232040);
            ne0Var.setScaleX(0.666f);
            ne0Var.setScaleY(0.666f);
            ne0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = q38Var.h;
        if (isEmpty) {
            textView.setText(ue6.M0(2131747347, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = q38Var.n;
        if (i2 != 0) {
            textView2.setText(ue6.a0(null, null, 2131747353, ue6.x(i2, false)));
        } else {
            textView2.setText(ue6.a0(null, null, 2131747366, ue6.x(passkey.date, false)));
        }
        q38Var.r.setOnClickListener(onClickListener);
        q38Var.s = z;
        q38Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new q38(i, vsbVar, context);
    }
}
