package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class t58 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        u58 u58Var = (u58) view;
        TL_account.Passkey passkey = (TL_account.Passkey) rfcVar.H;
        View.OnClickListener onClickListener = rfcVar.E;
        hvb hvbVar = u58Var.d;
        FrameLayout frameLayout = u58Var.e;
        bf0 bf0Var = u58Var.f;
        u58Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            bf0Var.setAnimatedEmojiDrawable(em.m(u58Var.c, j, null, 3));
            frameLayout.setBackground(null);
            bf0Var.setColorFilter(null);
            u58Var.a = false;
            bf0Var.setScaleX(1.0f);
            bf0Var.setScaleY(1.0f);
        } else {
            int M = pl.M(4.0f);
            int i = lvb.G6;
            jwb.B(frameLayout, lvb.b0(M, lvb.p1(0.04f, lvb.v0(i, hvbVar))), jwb.K(0.04f, i), hvbVar);
            u58Var.a();
            bf0Var.setImageResource(2131232040);
            bf0Var.setScaleX(0.666f);
            bf0Var.setScaleY(0.666f);
            bf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = u58Var.h;
        if (isEmpty) {
            textView.setText(ag6.M0(2131747302, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = u58Var.n;
        if (i2 != 0) {
            textView2.setText(ag6.a0(null, null, 2131747308, ag6.x(i2, false)));
        } else {
            textView2.setText(ag6.a0(null, null, 2131747321, ag6.x(passkey.date, false)));
        }
        u58Var.r.setOnClickListener(onClickListener);
        u58Var.s = z;
        u58Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new u58(i, hvbVar, context);
    }
}
