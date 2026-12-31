package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class l58 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        m58 m58Var = (m58) view;
        tmc tmcVar = (tmc) affVar.H;
        View.OnClickListener onClickListener = affVar.E;
        wue wueVar = m58Var.d;
        FrameLayout frameLayout = m58Var.e;
        wf0 wf0Var = m58Var.f;
        m58Var.w = tmcVar.id;
        long j = tmcVar.software_emoji_id;
        if (j != 0) {
            wf0Var.setAnimatedEmojiDrawable(en.m(m58Var.c, j, null, 3));
            frameLayout.setBackground(null);
            wf0Var.setColorFilter(null);
            m58Var.a = false;
            wf0Var.setScaleX(1.0f);
            wf0Var.setScaleY(1.0f);
        } else {
            int M = pm.M(4.0f);
            int i = ave.A6;
            bwe.B(frameLayout, ave.Z(M, ave.q1(0.04f, ave.u0(i, wueVar))), bwe.K(0.04f, i), wueVar);
            m58Var.a();
            wf0Var.setImageResource(2131232047);
            wf0Var.setScaleX(0.666f);
            wf0Var.setScaleY(0.666f);
            wf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(tmcVar.name);
        TextView textView = m58Var.h;
        if (isEmpty) {
            textView.setText(rf6.M0(2131747160, null));
        } else {
            textView.setText(tmcVar.name);
        }
        int i2 = tmcVar.last_usage_date;
        TextView textView2 = m58Var.n;
        if (i2 != 0) {
            textView2.setText(rf6.a0(null, null, 2131747166, rf6.x(i2, false)));
        } else {
            textView2.setText(rf6.a0(null, null, 2131747179, rf6.x(tmcVar.date, false)));
        }
        m58Var.r.setOnClickListener(onClickListener);
        m58Var.s = z;
        m58Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new m58(i, wueVar, context);
    }
}
