package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e38 extends jz0 implements r18 {
    public final d38 k1;
    public final ei9 l1;
    public yvc m1;

    public e38(Context context, boolean z, yvc yvcVar) {
        super(context, false);
        int i;
        this.m1 = yvcVar;
        LinearLayout k = le9.k(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624205, 46, 46, null);
        imageView.d();
        int M = cm.M(72.0f);
        int i2 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.v0(null, i2, false));
        i7c M2 = m7c.M(i2);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, null);
        frameLayout.addView((View) imageView, zdf.e(72, 72, 17));
        d38 d38Var = new d38(context);
        this.k1 = d38Var;
        frameLayout.addView(d38Var, zdf.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        d38Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final e38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e38 e38Var = this.b;
                switch (b) {
                    case 0:
                        ei9 ei9Var = e38Var.l1;
                        if (!ei9Var.b()) {
                            ei9Var.setProgress(0.0f);
                            ei9Var.d();
                            return;
                        }
                        return;
                    default:
                        yvc yvcVar2 = e38Var.m1;
                        if (yvcVar2 != null) {
                            yvcVar2.a(Boolean.TRUE);
                            e38Var.m1 = null;
                        }
                        e38Var.dismiss();
                        return;
                }
            }
        });
        k.addView(frameLayout, zdf.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = j6c.d5;
        m7c.X(textView, i3, null);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(on6.M0(2131747492, null));
        textView.setPadding(cm.M(30.0f), 0, cm.M(30.0f), 0);
        k.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        m7c.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(on6.M0(2131747493, null));
        textView2.setPadding(cm.M(30.0f), cm.M(10.0f), cm.M(30.0f), cm.M(21.0f));
        k.addView(textView2, zdf.o(-1, -2));
        k.addView(new b6(2131232239, context, on6.M0(2131747496, null)), zdf.o(-1, -2));
        k.addView(new b6(2131232235, context, on6.M0(2131747495, null)), zdf.o(-1, -2));
        k.addView(new b6(2131232121, context, on6.M0(2131747494, null)), zdf.o(-1, -2));
        this.Q = k;
        G(j6c.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747490;
        } else {
            i = 2131747491;
        }
        textView3.setText(on6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(cm.o());
        textView3.setTextSize(1, 14.0f);
        m7c.X(textView3, j6c.Bi, null);
        w2a e = b6c.e(j6c.v0(null, i2, false), 24.0f);
        i7c M3 = m7c.M(i2);
        i7c e2 = m7c.e(i2);
        textView3.setBackground(e);
        m7c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final e38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e38 e38Var = this.b;
                switch (b) {
                    case 0:
                        ei9 ei9Var = e38Var.l1;
                        if (!ei9Var.b()) {
                            ei9Var.setProgress(0.0f);
                            ei9Var.d();
                            return;
                        }
                        return;
                    default:
                        yvc yvcVar2 = e38Var.m1;
                        if (yvcVar2 != null) {
                            yvcVar2.a(Boolean.TRUE);
                            e38Var.m1 = null;
                        }
                        e38Var.dismiss();
                        return;
                }
            }
        });
        k.addView(textView3, zdf.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                v18.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void x0() {
        long j = ep7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ep7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean y0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = ep7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = ep7.z5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += sr7.a0(i5).O;
                }
                if (this.k1.a(i4)) {
                    ei9 ei9Var = this.l1;
                    if (!ei9Var.b()) {
                        ei9Var.setProgress(0.0f);
                        ei9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yvc yvcVar = this.m1;
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
            this.m1 = null;
            x0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                v18.f(i).n(this, 2);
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
