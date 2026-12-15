package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class dx7 extends vy0 implements qv7 {
    public final cx7 h1;
    public final jb9 i1;
    public cnc j1;

    public dx7(Context context, boolean z, cnc cncVar) {
        super(context, false);
        int i;
        this.j1 = cncVar;
        LinearLayout i2 = ss9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = bm.M(72.0f);
        int i3 = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.v0(null, i3, false));
        ezb M2 = izb.M(i3);
        imageView.setBackground(H);
        izb.j(imageView, H, M2, null, null);
        frameLayout.addView((View) imageView, l3f.e(72, 72, 17));
        cx7 cx7Var = new cx7(context);
        this.h1 = cx7Var;
        frameLayout.addView(cx7Var, l3f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        cx7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final dx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dx7 dx7Var = this.b;
                switch (b) {
                    case 0:
                        jb9 jb9Var = dx7Var.i1;
                        if (!jb9Var.b()) {
                            jb9Var.setProgress(0.0f);
                            jb9Var.d();
                            return;
                        }
                        return;
                    default:
                        cnc cncVar2 = dx7Var.j1;
                        if (cncVar2 != null) {
                            cncVar2.a(Boolean.TRUE);
                            dx7Var.j1 = null;
                        }
                        dx7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, l3f.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = gyb.d5;
        izb.X(textView, i4, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ki6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i2.addView(textView, l3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        izb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ki6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i2.addView(textView2, l3f.o(-1, -2));
        i2.addView(new b6(2131232235, context, ki6.M0(2131747532, null)), l3f.o(-1, -2));
        i2.addView(new b6(2131232231, context, ki6.M0(2131747531, null)), l3f.o(-1, -2));
        i2.addView(new b6(2131232117, context, ki6.M0(2131747530, null)), l3f.o(-1, -2));
        this.N = i2;
        I(gyb.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747526;
        } else {
            i = 2131747527;
        }
        textView3.setText(ki6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        izb.X(textView3, gyb.Bi, null);
        zv9 e = yxb.e(gyb.v0(null, i3, false), 24.0f);
        ezb M3 = izb.M(i3);
        ezb e2 = izb.e(i3);
        textView3.setBackground(e);
        izb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final dx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dx7 dx7Var = this.b;
                switch (b) {
                    case 0:
                        jb9 jb9Var = dx7Var.i1;
                        if (!jb9Var.b()) {
                            jb9Var.setProgress(0.0f);
                            jb9Var.d();
                            return;
                        }
                        return;
                    default:
                        cnc cncVar2 = dx7Var.j1;
                        if (cncVar2 != null) {
                            cncVar2.a(Boolean.TRUE);
                            dx7Var.j1 = null;
                        }
                        dx7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, l3f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                uv7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = oj7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        oj7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = oj7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = oj7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += cm7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    jb9 jb9Var = this.i1;
                    if (!jb9Var.b()) {
                        jb9Var.setProgress(0.0f);
                        jb9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        cnc cncVar = this.j1;
        if (cncVar != null) {
            cncVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                uv7.f(i).n(this, 2);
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
