package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hv7 extends qy0 implements ut7 {
    public final gv7 h1;
    public final g99 i1;
    public mkc j1;

    public hv7(Context context, boolean z, mkc mkcVar) {
        super(context, false);
        int i;
        this.j1 = mkcVar;
        LinearLayout j = to9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = ul.M(72.0f);
        int i2 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.x0(null, i2, false));
        mwb M2 = qwb.M(i2);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, n0f.e(72, 72, 17));
        gv7 gv7Var = new gv7(context);
        this.h1 = gv7Var;
        frameLayout.addView(gv7Var, n0f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        gv7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final hv7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hv7 hv7Var = this.b;
                switch (b) {
                    case 0:
                        g99 g99Var = hv7Var.i1;
                        if (!g99Var.b()) {
                            g99Var.setProgress(0.0f);
                            g99Var.d();
                            return;
                        }
                        return;
                    default:
                        mkc mkcVar2 = hv7Var.j1;
                        if (mkcVar2 != null) {
                            mkcVar2.a(Boolean.TRUE);
                            hv7Var.j1 = null;
                        }
                        hv7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, n0f.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = svb.j5;
        qwb.X(textView, i3, null);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(fg6.M0(2131747561, null));
        textView.setPadding(ul.M(30.0f), 0, ul.M(30.0f), 0);
        j.addView(textView, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        qwb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(fg6.M0(2131747562, null));
        textView2.setPadding(ul.M(30.0f), ul.M(10.0f), ul.M(30.0f), ul.M(21.0f));
        j.addView(textView2, n0f.o(-1, -2));
        j.addView(new b6(2131232233, context, fg6.M0(2131747565, null)), n0f.o(-1, -2));
        j.addView(new b6(2131232229, context, fg6.M0(2131747564, null)), n0f.o(-1, -2));
        j.addView(new b6(2131232115, context, fg6.M0(2131747563, null)), n0f.o(-1, -2));
        this.N = j;
        H(svb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747559;
        } else {
            i = 2131747560;
        }
        textView3.setText(fg6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(ul.o());
        textView3.setTextSize(1, 14.0f);
        qwb.X(textView3, svb.Hi, null);
        kg0 e = jvb.e(svb.x0(null, i2, false), 24.0f);
        mwb M3 = qwb.M(i2);
        mwb e2 = qwb.e(i2);
        textView3.setBackground(e);
        qwb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final hv7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hv7 hv7Var = this.b;
                switch (b) {
                    case 0:
                        g99 g99Var = hv7Var.i1;
                        if (!g99Var.b()) {
                            g99Var.setProgress(0.0f);
                            g99Var.d();
                            return;
                        }
                        return;
                    default:
                        mkc mkcVar2 = hv7Var.j1;
                        if (mkcVar2 != null) {
                            mkcVar2.a(Boolean.TRUE);
                            hv7Var.j1 = null;
                        }
                        hv7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, n0f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                yt7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = qh7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        qh7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = qh7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = qh7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += gk7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    g99 g99Var = this.i1;
                    if (!g99Var.b()) {
                        g99Var.setProgress(0.0f);
                        g99Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        mkc mkcVar = this.j1;
        if (mkcVar != null) {
            mkcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                yt7.f(i).n(this, 2);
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
