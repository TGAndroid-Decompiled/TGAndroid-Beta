package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class f78 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        g78 g78Var = (g78) view;
        TL_account.Passkey passkey = (TL_account.Passkey) sgcVar.H;
        View.OnClickListener onClickListener = sgcVar.E;
        iwb iwbVar = g78Var.d;
        FrameLayout frameLayout = g78Var.e;
        lf0 lf0Var = g78Var.f;
        g78Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            lf0Var.setAnimatedEmojiDrawable(qm.m(g78Var.c, j, null, 3));
            frameLayout.setBackground(null);
            lf0Var.setColorFilter(null);
            g78Var.a = false;
            lf0Var.setScaleX(1.0f);
            lf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = nwb.G6;
            lxb.B(frameLayout, nwb.b0(M, nwb.r1(0.04f, nwb.w0(i, iwbVar))), lxb.K(0.04f, i), iwbVar);
            g78Var.a();
            lf0Var.setImageResource(2131232042);
            lf0Var.setScaleX(0.666f);
            lf0Var.setScaleY(0.666f);
            lf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = g78Var.h;
        if (isEmpty) {
            textView.setText(kh6.M0(2131747294, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = g78Var.n;
        if (i2 != 0) {
            textView2.setText(kh6.a0(null, null, 2131747300, kh6.x(i2, false)));
        } else {
            textView2.setText(kh6.a0(null, null, 2131747313, kh6.x(passkey.date, false)));
        }
        g78Var.r.setOnClickListener(onClickListener);
        g78Var.s = z;
        g78Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new g78(i, iwbVar, context);
    }
}
