package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gy7 extends ry0 implements tw7 {
    public final fy7 h1;
    public final fd9 i1;
    public cqc j1;

    public gy7(Context context, boolean z, cqc cqcVar) {
        super(context, false);
        int i;
        this.j1 = cqcVar;
        LinearLayout i2 = nu9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624193, 46, 46, null);
        imageView.d();
        int M = bm.M(72.0f);
        int i3 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.v0(null, i3, false));
        n1c M2 = r1c.M(i3);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, null);
        frameLayout.addView((View) imageView, n6f.e(72, 72, 17));
        fy7 fy7Var = new fy7(context);
        this.h1 = fy7Var;
        frameLayout.addView(fy7Var, n6f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        fy7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final gy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gy7 gy7Var = this.b;
                switch (b) {
                    case 0:
                        fd9 fd9Var = gy7Var.i1;
                        if (!fd9Var.b()) {
                            fd9Var.setProgress(0.0f);
                            fd9Var.d();
                            return;
                        }
                        return;
                    default:
                        cqc cqcVar2 = gy7Var.j1;
                        if (cqcVar2 != null) {
                            cqcVar2.a(Boolean.TRUE);
                            gy7Var.j1 = null;
                        }
                        gy7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, n6f.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = p0c.d5;
        r1c.X(textView, i4, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(wi6.M0(2131747479, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i2.addView(textView, n6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        r1c.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(wi6.M0(2131747480, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i2.addView(textView2, n6f.o(-1, -2));
        i2.addView(new b6(2131232239, context, wi6.M0(2131747483, null)), n6f.o(-1, -2));
        i2.addView(new b6(2131232235, context, wi6.M0(2131747482, null)), n6f.o(-1, -2));
        i2.addView(new b6(2131232121, context, wi6.M0(2131747481, null)), n6f.o(-1, -2));
        this.N = i2;
        H(p0c.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747477;
        } else {
            i = 2131747478;
        }
        textView3.setText(wi6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        r1c.X(textView3, p0c.Bi, null);
        tx9 e = g0c.e(p0c.v0(null, i3, false), 24.0f);
        n1c M3 = r1c.M(i3);
        n1c e2 = r1c.e(i3);
        textView3.setBackground(e);
        r1c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final gy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gy7 gy7Var = this.b;
                switch (b) {
                    case 0:
                        fd9 fd9Var = gy7Var.i1;
                        if (!fd9Var.b()) {
                            fd9Var.setProgress(0.0f);
                            fd9Var.d();
                            return;
                        }
                        return;
                    default:
                        cqc cqcVar2 = gy7Var.j1;
                        if (cqcVar2 != null) {
                            cqcVar2.a(Boolean.TRUE);
                            gy7Var.j1 = null;
                        }
                        gy7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, n6f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                xw7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = pk7.e1().getLong("askNotificationsAfter", -1L);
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

    public static void z0() {
        long j = pk7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        pk7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pk7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += en7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    fd9 fd9Var = this.i1;
                    if (!fd9Var.b()) {
                        fd9Var.setProgress(0.0f);
                        fd9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        cqc cqcVar = this.j1;
        if (cqcVar != null) {
            cqcVar.a(Boolean.FALSE);
            this.j1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                xw7.f(i).n(this, 2);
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
