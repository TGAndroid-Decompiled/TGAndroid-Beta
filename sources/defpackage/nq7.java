package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class nq7 extends nx0 implements ap7 {
    public final mq7 l1;
    public final m49 m1;
    public gfc n1;

    public nq7(Context context, boolean z, gfc gfcVar) {
        super(context, false);
        int i;
        this.n1 = gfcVar;
        LinearLayout j = ck9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624191, 46, 46, null);
        imageView.d();
        int M = gl.M(72.0f);
        int i2 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.w0(null, i2, false));
        jrb M2 = nrb.M(i2);
        imageView.setBackground(K);
        nrb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, que.e(72, 72, 17));
        mq7 mq7Var = new mq7(context);
        this.l1 = mq7Var;
        frameLayout.addView(mq7Var, que.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        mq7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final nq7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nq7 nq7Var = this.b;
                switch (b) {
                    case 0:
                        m49 m49Var = nq7Var.m1;
                        if (!m49Var.b()) {
                            m49Var.setProgress(0.0f);
                            m49Var.d();
                            return;
                        }
                        return;
                    default:
                        gfc gfcVar2 = nq7Var.n1;
                        if (gfcVar2 != null) {
                            gfcVar2.a(Boolean.TRUE);
                            nq7Var.n1 = null;
                        }
                        nq7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, que.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = pqb.j5;
        nrb.X(textView, i3, null);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(sc6.M0(2131747605, null));
        textView.setPadding(gl.M(30.0f), 0, gl.M(30.0f), 0);
        j.addView(textView, que.o(-1, -2));
        TextView textView2 = new TextView(context);
        nrb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(sc6.M0(2131747606, null));
        textView2.setPadding(gl.M(30.0f), gl.M(10.0f), gl.M(30.0f), gl.M(21.0f));
        j.addView(textView2, que.o(-1, -2));
        j.addView(new b6(2131232233, context, sc6.M0(2131747609, null)), que.o(-1, -2));
        j.addView(new b6(2131232229, context, sc6.M0(2131747608, null)), que.o(-1, -2));
        j.addView(new b6(2131232115, context, sc6.M0(2131747607, null)), que.o(-1, -2));
        this.O = j;
        L(pqb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747603;
        } else {
            i = 2131747604;
        }
        textView3.setText(sc6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        nrb.X(textView3, pqb.Ji, null);
        hf0 e = gqb.e(pqb.w0(null, i2, false), 24.0f);
        jrb M3 = nrb.M(i2);
        jrb e2 = nrb.e(i2);
        textView3.setBackground(e);
        nrb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final nq7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nq7 nq7Var = this.b;
                switch (b) {
                    case 0:
                        m49 m49Var = nq7Var.m1;
                        if (!m49Var.b()) {
                            m49Var.setProgress(0.0f);
                            m49Var.d();
                            return;
                        }
                        return;
                    default:
                        gfc gfcVar2 = nq7Var.n1;
                        if (gfcVar2 != null) {
                            gfcVar2.a(Boolean.TRUE);
                            nq7Var.n1 = null;
                        }
                        nq7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, que.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                ep7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void E0() {
        long j = ce7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ce7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean F0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = ce7.e1().getLong("askNotificationsAfter", -1L);
            if (j != -2) {
                if (j < 0 || System.currentTimeMillis() >= j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ce7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += rg7.a0(i5).L;
                }
                if (this.l1.a(i4)) {
                    m49 m49Var = this.m1;
                    if (!m49Var.b()) {
                        m49Var.setProgress(0.0f);
                        m49Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        gfc gfcVar = this.n1;
        if (gfcVar != null) {
            gfcVar.a(Boolean.FALSE);
            this.n1 = null;
            E0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ep7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
