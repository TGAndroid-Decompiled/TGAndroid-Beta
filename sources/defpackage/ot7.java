package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ot7 extends ky0 implements as7 {
    public final nt7 h1;
    public final o79 i1;
    public qic j1;

    public ot7(Context context, boolean z, qic qicVar) {
        super(context, false);
        int i;
        this.j1 = qicVar;
        LinearLayout j = dn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624191, 46, 46, null);
        imageView.d();
        int M = ol.M(72.0f);
        int i2 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.w0(null, i2, false));
        rub M2 = vub.M(i2);
        imageView.setBackground(K);
        vub.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, tye.e(72, 72, 17));
        nt7 nt7Var = new nt7(context);
        this.h1 = nt7Var;
        frameLayout.addView(nt7Var, tye.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        nt7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ot7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ot7 ot7Var = this.b;
                switch (b) {
                    case 0:
                        o79 o79Var = ot7Var.i1;
                        if (!o79Var.b()) {
                            o79Var.setProgress(0.0f);
                            o79Var.d();
                            return;
                        }
                        return;
                    default:
                        qic qicVar2 = ot7Var.j1;
                        if (qicVar2 != null) {
                            qicVar2.a(Boolean.TRUE);
                            ot7Var.j1 = null;
                        }
                        ot7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, tye.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = xtb.j5;
        vub.X(textView, i3, null);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(pf6.M0(2131747600, null));
        textView.setPadding(ol.M(30.0f), 0, ol.M(30.0f), 0);
        j.addView(textView, tye.o(-1, -2));
        TextView textView2 = new TextView(context);
        vub.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(pf6.M0(2131747601, null));
        textView2.setPadding(ol.M(30.0f), ol.M(10.0f), ol.M(30.0f), ol.M(21.0f));
        j.addView(textView2, tye.o(-1, -2));
        j.addView(new b6(2131232233, context, pf6.M0(2131747604, null)), tye.o(-1, -2));
        j.addView(new b6(2131232229, context, pf6.M0(2131747603, null)), tye.o(-1, -2));
        j.addView(new b6(2131232115, context, pf6.M0(2131747602, null)), tye.o(-1, -2));
        this.N = j;
        I(xtb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747598;
        } else {
            i = 2131747599;
        }
        textView3.setText(pf6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 14.0f);
        vub.X(textView3, xtb.Ji, null);
        eg0 e = otb.e(xtb.w0(null, i2, false), 24.0f);
        rub M3 = vub.M(i2);
        rub e2 = vub.e(i2);
        textView3.setBackground(e);
        vub.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ot7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ot7 ot7Var = this.b;
                switch (b) {
                    case 0:
                        o79 o79Var = ot7Var.i1;
                        if (!o79Var.b()) {
                            o79Var.setProgress(0.0f);
                            o79Var.d();
                            return;
                        }
                        return;
                    default:
                        qic qicVar2 = ot7Var.j1;
                        if (qicVar2 != null) {
                            qicVar2.a(Boolean.TRUE);
                            ot7Var.j1 = null;
                        }
                        ot7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, tye.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                es7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = zg7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        zg7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = zg7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = zg7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += pj7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    o79 o79Var = this.i1;
                    if (!o79Var.b()) {
                        o79Var.setProgress(0.0f);
                        o79Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        qic qicVar = this.j1;
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                es7.f(i).n(this, 2);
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
