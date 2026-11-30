package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class i18 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        j18 j18Var = (j18) view;
        TL_account.Passkey passkey = (TL_account.Passkey) tacVar.H;
        View.OnClickListener onClickListener = tacVar.E;
        kqb kqbVar = j18Var.d;
        FrameLayout frameLayout = j18Var.e;
        de0 de0Var = j18Var.f;
        j18Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            de0Var.setAnimatedEmojiDrawable(vl.m(j18Var.c, j, null, 3));
            frameLayout.setBackground(null);
            de0Var.setColorFilter(null);
            j18Var.a = false;
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        } else {
            int M = gl.M(4.0f);
            int i = pqb.G6;
            nrb.B(frameLayout, pqb.b0(M, pqb.p1(0.04f, pqb.v0(i, kqbVar))), nrb.K(0.04f, i), kqbVar);
            j18Var.a();
            de0Var.setImageResource(2131232040);
            de0Var.setScaleX(0.666f);
            de0Var.setScaleY(0.666f);
            de0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = j18Var.h;
        if (isEmpty) {
            textView.setText(sc6.M0(2131747347, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = j18Var.n;
        if (i2 != 0) {
            textView2.setText(sc6.a0(null, null, 2131747353, sc6.x(i2, false)));
        } else {
            textView2.setText(sc6.a0(null, null, 2131747366, sc6.x(passkey.date, false)));
        }
        j18Var.r.setOnClickListener(onClickListener);
        j18Var.s = z;
        j18Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new j18(i, kqbVar, context);
    }
}
