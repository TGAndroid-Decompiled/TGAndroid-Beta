package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class e88 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        f88 f88Var = (f88) view;
        uhc uhcVar = (uhc) d3fVar.H;
        View.OnClickListener onClickListener = d3fVar.E;
        wie wieVar = f88Var.d;
        FrameLayout frameLayout = f88Var.e;
        cg0 cg0Var = f88Var.f;
        f88Var.w = uhcVar.id;
        long j = uhcVar.software_emoji_id;
        if (j != 0) {
            cg0Var.setAnimatedEmojiDrawable(cn.m(f88Var.c, j, null, 3));
            frameLayout.setBackground(null);
            cg0Var.setColorFilter(null);
            f88Var.a = false;
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        } else {
            int M = nm.M(4.0f);
            int i = aje.A6;
            cke.B(frameLayout, aje.Z(M, aje.q1(0.04f, aje.u0(i, wieVar))), cke.K(0.04f, i), wieVar);
            f88Var.a();
            cg0Var.setImageResource(2131232047);
            cg0Var.setScaleX(0.666f);
            cg0Var.setScaleY(0.666f);
            cg0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(uhcVar.name);
        TextView textView = f88Var.h;
        if (isEmpty) {
            textView.setText(ki6.M0(2131747193, null));
        } else {
            textView.setText(uhcVar.name);
        }
        int i2 = uhcVar.last_usage_date;
        TextView textView2 = f88Var.n;
        if (i2 != 0) {
            textView2.setText(ki6.a0(null, null, 2131747199, ki6.x(i2, false)));
        } else {
            textView2.setText(ki6.a0(null, null, 2131747212, ki6.x(uhcVar.date, false)));
        }
        f88Var.r.setOnClickListener(onClickListener);
        f88Var.s = z;
        f88Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new f88(i, wieVar, context);
    }
}
