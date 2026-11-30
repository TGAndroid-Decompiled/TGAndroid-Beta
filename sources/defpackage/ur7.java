package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ur7 extends nx0 implements hq7 {
    public final tr7 l1;
    public final s59 m1;
    public ngc n1;

    public ur7(Context context, boolean z, ngc ngcVar) {
        super(context, false);
        int i;
        this.n1 = ngcVar;
        LinearLayout i2 = jl9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624191, 46, 46, null);
        imageView.d();
        int M = hl.M(72.0f);
        int i3 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.w0(null, i3, false));
        rsb M2 = vsb.M(i3);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, rwe.e(72, 72, 17));
        tr7 tr7Var = new tr7(context);
        this.l1 = tr7Var;
        frameLayout.addView(tr7Var, rwe.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        tr7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ur7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ur7 ur7Var = this.b;
                switch (b) {
                    case 0:
                        s59 s59Var = ur7Var.m1;
                        if (!s59Var.b()) {
                            s59Var.setProgress(0.0f);
                            s59Var.d();
                            return;
                        }
                        return;
                    default:
                        ngc ngcVar2 = ur7Var.n1;
                        if (ngcVar2 != null) {
                            ngcVar2.a(Boolean.TRUE);
                            ur7Var.n1 = null;
                        }
                        ur7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, rwe.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = xrb.j5;
        vsb.X(textView, i4, null);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(xd6.M0(2131747605, null));
        textView.setPadding(hl.M(30.0f), 0, hl.M(30.0f), 0);
        i2.addView(textView, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        vsb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(xd6.M0(2131747606, null));
        textView2.setPadding(hl.M(30.0f), hl.M(10.0f), hl.M(30.0f), hl.M(21.0f));
        i2.addView(textView2, rwe.o(-1, -2));
        i2.addView(new b6(2131232233, context, xd6.M0(2131747609, null)), rwe.o(-1, -2));
        i2.addView(new b6(2131232229, context, xd6.M0(2131747608, null)), rwe.o(-1, -2));
        i2.addView(new b6(2131232115, context, xd6.M0(2131747607, null)), rwe.o(-1, -2));
        this.O = i2;
        L(xrb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747603;
        } else {
            i = 2131747604;
        }
        textView3.setText(xd6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(hl.o());
        textView3.setTextSize(1, 14.0f);
        vsb.X(textView3, xrb.Ji, null);
        hf0 e = prb.e(xrb.w0(null, i3, false), 24.0f);
        rsb M3 = vsb.M(i3);
        rsb e2 = vsb.e(i3);
        textView3.setBackground(e);
        vsb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ur7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ur7 ur7Var = this.b;
                switch (b) {
                    case 0:
                        s59 s59Var = ur7Var.m1;
                        if (!s59Var.b()) {
                            s59Var.setProgress(0.0f);
                            s59Var.d();
                            return;
                        }
                        return;
                    default:
                        ngc ngcVar2 = ur7Var.n1;
                        if (ngcVar2 != null) {
                            ngcVar2.a(Boolean.TRUE);
                            ur7Var.n1 = null;
                        }
                        ur7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, rwe.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                lq7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void E0() {
        long j = ef7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ef7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean F0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = ef7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = ef7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += uh7.a0(i5).L;
                }
                if (this.l1.a(i4)) {
                    s59 s59Var = this.m1;
                    if (!s59Var.b()) {
                        s59Var.setProgress(0.0f);
                        s59Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ngc ngcVar = this.n1;
        if (ngcVar != null) {
            ngcVar.a(Boolean.FALSE);
            this.n1 = null;
            E0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                lq7.f(i).n(this, 2);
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
