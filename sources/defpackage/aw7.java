package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class aw7 extends vy0 implements nu7 {
    public final zv7 h1;
    public final ca9 i1;
    public xkc j1;

    public aw7(Context context, boolean z, xkc xkcVar) {
        super(context, false);
        int i;
        this.j1 = xkcVar;
        LinearLayout j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = am.M(72.0f);
        int i2 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.x0(null, i2, false));
        dxb M2 = hxb.M(i2);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, b1f.e(72, 72, 17));
        zv7 zv7Var = new zv7(context);
        this.h1 = zv7Var;
        frameLayout.addView(zv7Var, b1f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        zv7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final aw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aw7 aw7Var = this.b;
                switch (b) {
                    case 0:
                        ca9 ca9Var = aw7Var.i1;
                        if (!ca9Var.b()) {
                            ca9Var.setProgress(0.0f);
                            ca9Var.d();
                            return;
                        }
                        return;
                    default:
                        xkc xkcVar2 = aw7Var.j1;
                        if (xkcVar2 != null) {
                            xkcVar2.a(Boolean.TRUE);
                            aw7Var.j1 = null;
                        }
                        aw7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, b1f.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = jwb.j5;
        hxb.X(textView, i3, null);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(jh6.M0(2131747544, null));
        textView.setPadding(am.M(30.0f), 0, am.M(30.0f), 0);
        j.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        hxb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(jh6.M0(2131747545, null));
        textView2.setPadding(am.M(30.0f), am.M(10.0f), am.M(30.0f), am.M(21.0f));
        j.addView(textView2, b1f.o(-1, -2));
        j.addView(new b6(2131232235, context, jh6.M0(2131747548, null)), b1f.o(-1, -2));
        j.addView(new b6(2131232231, context, jh6.M0(2131747547, null)), b1f.o(-1, -2));
        j.addView(new b6(2131232117, context, jh6.M0(2131747546, null)), b1f.o(-1, -2));
        this.N = j;
        H(jwb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747542;
        } else {
            i = 2131747543;
        }
        textView3.setText(jh6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(am.o());
        textView3.setTextSize(1, 14.0f);
        hxb.X(textView3, jwb.Hi, null);
        pg0 e = awb.e(jwb.x0(null, i2, false), 24.0f);
        dxb M3 = hxb.M(i2);
        dxb e2 = hxb.e(i2);
        textView3.setBackground(e);
        hxb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final aw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aw7 aw7Var = this.b;
                switch (b) {
                    case 0:
                        ca9 ca9Var = aw7Var.i1;
                        if (!ca9Var.b()) {
                            ca9Var.setProgress(0.0f);
                            ca9Var.d();
                            return;
                        }
                        return;
                    default:
                        xkc xkcVar2 = aw7Var.j1;
                        if (xkcVar2 != null) {
                            xkcVar2.a(Boolean.TRUE);
                            aw7Var.j1 = null;
                        }
                        aw7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, b1f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                ru7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = li7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        li7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = li7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = li7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += zk7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    ca9 ca9Var = this.i1;
                    if (!ca9Var.b()) {
                        ca9Var.setProgress(0.0f);
                        ca9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xkc xkcVar = this.j1;
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ru7.f(i).n(this, 2);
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
