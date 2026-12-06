package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class a68 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        b68 b68Var = (b68) view;
        TL_account.Passkey passkey = (TL_account.Passkey) yfcVar.H;
        View.OnClickListener onClickListener = yfcVar.E;
        nvb nvbVar = b68Var.d;
        FrameLayout frameLayout = b68Var.e;
        gf0 gf0Var = b68Var.f;
        b68Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            gf0Var.setAnimatedEmojiDrawable(jm.m(b68Var.c, j, null, 3));
            frameLayout.setBackground(null);
            gf0Var.setColorFilter(null);
            b68Var.a = false;
            gf0Var.setScaleX(1.0f);
            gf0Var.setScaleY(1.0f);
        } else {
            int M = ul.M(4.0f);
            int i = svb.G6;
            qwb.B(frameLayout, svb.b0(M, svb.r1(0.04f, svb.w0(i, nvbVar))), qwb.K(0.04f, i), nvbVar);
            b68Var.a();
            gf0Var.setImageResource(2131232040);
            gf0Var.setScaleX(0.666f);
            gf0Var.setScaleY(0.666f);
            gf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = b68Var.h;
        if (isEmpty) {
            textView.setText(fg6.M0(2131747303, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = b68Var.n;
        if (i2 != 0) {
            textView2.setText(fg6.a0(null, null, 2131747309, fg6.x(i2, false)));
        } else {
            textView2.setText(fg6.a0(null, null, 2131747322, fg6.x(passkey.date, false)));
        }
        b68Var.r.setOnClickListener(onClickListener);
        b68Var.s = z;
        b68Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new b68(i, nvbVar, context);
    }
}
