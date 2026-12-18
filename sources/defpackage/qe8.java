package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class qe8 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        re8 re8Var = (re8) view;
        TL_account.Passkey passkey = (TL_account.Passkey) zqcVar.H;
        View.OnClickListener onClickListener = zqcVar.E;
        f6c f6cVar = re8Var.d;
        FrameLayout frameLayout = re8Var.e;
        xf0 xf0Var = re8Var.f;
        re8Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            xf0Var.setAnimatedEmojiDrawable(rm.m(re8Var.c, j, null, 3));
            frameLayout.setBackground(null);
            xf0Var.setColorFilter(null);
            re8Var.a = false;
            xf0Var.setScaleX(1.0f);
            xf0Var.setScaleY(1.0f);
        } else {
            int M = cm.M(4.0f);
            int i = j6c.A6;
            m7c.B(frameLayout, j6c.Y(M, j6c.p1(0.04f, j6c.u0(i, f6cVar))), m7c.K(0.04f, i), f6cVar);
            re8Var.a();
            xf0Var.setImageResource(2131232046);
            xf0Var.setScaleX(0.666f);
            xf0Var.setScaleY(0.666f);
            xf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = re8Var.h;
        if (isEmpty) {
            textView.setText(on6.M0(2131747234, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = re8Var.n;
        if (i2 != 0) {
            textView2.setText(on6.a0(null, null, 2131747240, on6.x(i2, false)));
        } else {
            textView2.setText(on6.a0(null, null, 2131747253, on6.x(passkey.date, false)));
        }
        re8Var.r.setOnClickListener(onClickListener);
        re8Var.s = z;
        re8Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new re8(i, f6cVar, context);
    }
}
