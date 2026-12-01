package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class us7 extends yx0 implements gr7 {
    public final ts7 h1;
    public final r69 i1;
    public phc j1;

    public us7(Context context, boolean z, phc phcVar) {
        super(context, false);
        int i;
        this.j1 = phcVar;
        LinearLayout i2 = jm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624191, 46, 46, null);
        imageView.d();
        int M = gl.M(72.0f);
        int i3 = zsb.Fi;
        ShapeDrawable K = zsb.K(M, zsb.w0(null, i3, false));
        ttb M2 = xtb.M(i3);
        imageView.setBackground(K);
        xtb.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, rxe.e(72, 72, 17));
        ts7 ts7Var = new ts7(context);
        this.h1 = ts7Var;
        frameLayout.addView(ts7Var, rxe.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ts7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final us7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                us7 us7Var = this.b;
                switch (b) {
                    case 0:
                        r69 r69Var = us7Var.i1;
                        if (!r69Var.b()) {
                            r69Var.setProgress(0.0f);
                            r69Var.d();
                            return;
                        }
                        return;
                    default:
                        phc phcVar2 = us7Var.j1;
                        if (phcVar2 != null) {
                            phcVar2.a(Boolean.TRUE);
                            us7Var.j1 = null;
                        }
                        us7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, rxe.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = zsb.j5;
        xtb.X(textView, i4, null);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ue6.M0(2131747605, null));
        textView.setPadding(gl.M(30.0f), 0, gl.M(30.0f), 0);
        i2.addView(textView, rxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        xtb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ue6.M0(2131747606, null));
        textView2.setPadding(gl.M(30.0f), gl.M(10.0f), gl.M(30.0f), gl.M(21.0f));
        i2.addView(textView2, rxe.o(-1, -2));
        i2.addView(new b6(2131232233, context, ue6.M0(2131747609, null)), rxe.o(-1, -2));
        i2.addView(new b6(2131232229, context, ue6.M0(2131747608, null)), rxe.o(-1, -2));
        i2.addView(new b6(2131232115, context, ue6.M0(2131747607, null)), rxe.o(-1, -2));
        this.N = i2;
        I(zsb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747603;
        } else {
            i = 2131747604;
        }
        textView3.setText(ue6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        xtb.X(textView3, zsb.Ji, null);
        rf0 e = rsb.e(zsb.w0(null, i3, false), 24.0f);
        ttb M3 = xtb.M(i3);
        ttb e2 = xtb.e(i3);
        textView3.setBackground(e);
        xtb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final us7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                us7 us7Var = this.b;
                switch (b) {
                    case 0:
                        r69 r69Var = us7Var.i1;
                        if (!r69Var.b()) {
                            r69Var.setProgress(0.0f);
                            r69Var.d();
                            return;
                        }
                        return;
                    default:
                        phc phcVar2 = us7Var.j1;
                        if (phcVar2 != null) {
                            phcVar2.a(Boolean.TRUE);
                            us7Var.j1 = null;
                        }
                        us7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, rxe.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                kr7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = fg7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        fg7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = fg7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = fg7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += ui7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    r69 r69Var = this.i1;
                    if (!r69Var.b()) {
                        r69Var.setProgress(0.0f);
                        r69Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        phc phcVar = this.j1;
        if (phcVar != null) {
            phcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                kr7.f(i).n(this, 2);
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
