package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mw7 extends vy0 implements zu7 {
    public final lw7 h1;
    public final la9 i1;
    public glc j1;

    public mw7(Context context, boolean z, glc glcVar) {
        super(context, false);
        int i;
        this.j1 = glcVar;
        LinearLayout j = op9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = bm.M(72.0f);
        int i2 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.x0(null, i2, false));
        hxb M2 = lxb.M(i2);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, k1f.e(72, 72, 17));
        lw7 lw7Var = new lw7(context);
        this.h1 = lw7Var;
        frameLayout.addView(lw7Var, k1f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        lw7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final mw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mw7 mw7Var = this.b;
                switch (b) {
                    case 0:
                        la9 la9Var = mw7Var.i1;
                        if (!la9Var.b()) {
                            la9Var.setProgress(0.0f);
                            la9Var.d();
                            return;
                        }
                        return;
                    default:
                        glc glcVar2 = mw7Var.j1;
                        if (glcVar2 != null) {
                            glcVar2.a(Boolean.TRUE);
                            mw7Var.j1 = null;
                        }
                        mw7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, k1f.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = nwb.j5;
        lxb.X(textView, i3, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(kh6.M0(2131747552, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        j.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        lxb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(kh6.M0(2131747553, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        j.addView(textView2, k1f.o(-1, -2));
        j.addView(new b6(2131232235, context, kh6.M0(2131747556, null)), k1f.o(-1, -2));
        j.addView(new b6(2131232231, context, kh6.M0(2131747555, null)), k1f.o(-1, -2));
        j.addView(new b6(2131232117, context, kh6.M0(2131747554, null)), k1f.o(-1, -2));
        this.N = j;
        I(nwb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747550;
        } else {
            i = 2131747551;
        }
        textView3.setText(kh6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        lxb.X(textView3, nwb.Hi, null);
        pg0 e = ewb.e(nwb.x0(null, i2, false), 24.0f);
        hxb M3 = lxb.M(i2);
        hxb e2 = lxb.e(i2);
        textView3.setBackground(e);
        lxb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final mw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mw7 mw7Var = this.b;
                switch (b) {
                    case 0:
                        la9 la9Var = mw7Var.i1;
                        if (!la9Var.b()) {
                            la9Var.setProgress(0.0f);
                            la9Var.d();
                            return;
                        }
                        return;
                    default:
                        glc glcVar2 = mw7Var.j1;
                        if (glcVar2 != null) {
                            glcVar2.a(Boolean.TRUE);
                            mw7Var.j1 = null;
                        }
                        mw7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, k1f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                dv7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = xi7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        xi7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = xi7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = xi7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += ml7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    la9 la9Var = this.i1;
                    if (!la9Var.b()) {
                        la9Var.setProgress(0.0f);
                        la9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        glc glcVar = this.j1;
        if (glcVar != null) {
            glcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                dv7.f(i).n(this, 2);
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
