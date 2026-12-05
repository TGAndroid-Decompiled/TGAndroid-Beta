package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class av7 extends ly0 implements nt7 {
    public final zu7 h1;
    public final x89 i1;
    public fkc j1;

    public av7(Context context, boolean z, fkc fkcVar) {
        super(context, false);
        int i;
        this.j1 = fkcVar;
        LinearLayout i2 = io9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624191, 46, 46, null);
        imageView.d();
        int M = pl.M(72.0f);
        int i3 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.w0(null, i3, false));
        fwb M2 = jwb.M(i3);
        imageView.setBackground(K);
        jwb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, j0f.e(72, 72, 17));
        zu7 zu7Var = new zu7(context);
        this.h1 = zu7Var;
        frameLayout.addView(zu7Var, j0f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        zu7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final av7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                av7 av7Var = this.b;
                switch (b) {
                    case 0:
                        x89 x89Var = av7Var.i1;
                        if (!x89Var.b()) {
                            x89Var.setProgress(0.0f);
                            x89Var.d();
                            return;
                        }
                        return;
                    default:
                        fkc fkcVar2 = av7Var.j1;
                        if (fkcVar2 != null) {
                            fkcVar2.a(Boolean.TRUE);
                            av7Var.j1 = null;
                        }
                        av7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, j0f.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = lvb.j5;
        jwb.X(textView, i4, null);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ag6.M0(2131747560, null));
        textView.setPadding(pl.M(30.0f), 0, pl.M(30.0f), 0);
        i2.addView(textView, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        jwb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ag6.M0(2131747561, null));
        textView2.setPadding(pl.M(30.0f), pl.M(10.0f), pl.M(30.0f), pl.M(21.0f));
        i2.addView(textView2, j0f.o(-1, -2));
        i2.addView(new b6(2131232233, context, ag6.M0(2131747564, null)), j0f.o(-1, -2));
        i2.addView(new b6(2131232229, context, ag6.M0(2131747563, null)), j0f.o(-1, -2));
        i2.addView(new b6(2131232115, context, ag6.M0(2131747562, null)), j0f.o(-1, -2));
        this.N = i2;
        H(lvb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747558;
        } else {
            i = 2131747559;
        }
        textView3.setText(ag6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(pl.o());
        textView3.setTextSize(1, 14.0f);
        jwb.X(textView3, lvb.Ji, null);
        fg0 e = dvb.e(lvb.w0(null, i3, false), 24.0f);
        fwb M3 = jwb.M(i3);
        fwb e2 = jwb.e(i3);
        textView3.setBackground(e);
        jwb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final av7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                av7 av7Var = this.b;
                switch (b) {
                    case 0:
                        x89 x89Var = av7Var.i1;
                        if (!x89Var.b()) {
                            x89Var.setProgress(0.0f);
                            x89Var.d();
                            return;
                        }
                        return;
                    default:
                        fkc fkcVar2 = av7Var.j1;
                        if (fkcVar2 != null) {
                            fkcVar2.a(Boolean.TRUE);
                            av7Var.j1 = null;
                        }
                        av7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, j0f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                rt7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = kh7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        kh7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = kh7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = kh7.u5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += ak7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    x89 x89Var = this.i1;
                    if (!x89Var.b()) {
                        x89Var.setProgress(0.0f);
                        x89Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        fkc fkcVar = this.j1;
        if (fkcVar != null) {
            fkcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                rt7.f(i).n(this, 2);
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
