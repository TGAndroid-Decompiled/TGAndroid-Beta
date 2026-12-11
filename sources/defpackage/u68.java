package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class u68 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        v68 v68Var = (v68) view;
        TL_account.Passkey passkey = (TL_account.Passkey) ggcVar.H;
        View.OnClickListener onClickListener = ggcVar.E;
        ewb ewbVar = v68Var.d;
        FrameLayout frameLayout = v68Var.e;
        lf0 lf0Var = v68Var.f;
        v68Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            lf0Var.setAnimatedEmojiDrawable(pm.m(v68Var.c, j, null, 3));
            frameLayout.setBackground(null);
            lf0Var.setColorFilter(null);
            v68Var.a = false;
            lf0Var.setScaleX(1.0f);
            lf0Var.setScaleY(1.0f);
        } else {
            int M = am.M(4.0f);
            int i = jwb.G6;
            hxb.B(frameLayout, jwb.b0(M, jwb.r1(0.04f, jwb.w0(i, ewbVar))), hxb.K(0.04f, i), ewbVar);
            v68Var.a();
            lf0Var.setImageResource(2131232042);
            lf0Var.setScaleX(0.666f);
            lf0Var.setScaleY(0.666f);
            lf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = v68Var.h;
        if (isEmpty) {
            textView.setText(jh6.M0(2131747286, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = v68Var.n;
        if (i2 != 0) {
            textView2.setText(jh6.a0(null, null, 2131747292, jh6.x(i2, false)));
        } else {
            textView2.setText(jh6.a0(null, null, 2131747305, jh6.x(passkey.date, false)));
        }
        v68Var.r.setOnClickListener(onClickListener);
        v68Var.s = z;
        v68Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new v68(i, ewbVar, context);
    }
}
