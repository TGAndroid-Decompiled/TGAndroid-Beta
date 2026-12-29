package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class oy7 extends dz0 implements ax7 {
    public final ny7 k1;
    public final lc9 l1;
    public ubf m1;

    public oy7(Context context, boolean z, ubf ubfVar) {
        super(context, false);
        int i;
        this.m1 = ubfVar;
        LinearLayout j = y69.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624206, 46, 46, null);
        imageView.d();
        int M = nm.M(72.0f);
        int i2 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.v0(null, i2, false));
        wme M2 = ane.M(i2);
        imageView.setBackground(I);
        ane.j(imageView, I, M2, null, null);
        frameLayout.addView((View) imageView, euh.e(72, 72, 17));
        ny7 ny7Var = new ny7(context);
        this.k1 = ny7Var;
        frameLayout.addView(ny7Var, euh.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ny7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final oy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oy7 oy7Var = this.b;
                switch (b) {
                    case 0:
                        lc9 lc9Var = oy7Var.l1;
                        if (!lc9Var.b()) {
                            lc9Var.setProgress(0.0f);
                            lc9Var.d();
                            return;
                        }
                        return;
                    default:
                        ubf ubfVar2 = oy7Var.m1;
                        if (ubfVar2 != null) {
                            ubfVar2.a(Boolean.TRUE);
                            oy7Var.m1 = null;
                        }
                        oy7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, euh.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = yle.d5;
        ane.X(textView, i3, null);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(fj6.M0(2131747418, null));
        textView.setPadding(nm.M(30.0f), 0, nm.M(30.0f), 0);
        j.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        ane.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(fj6.M0(2131747419, null));
        textView2.setPadding(nm.M(30.0f), nm.M(10.0f), nm.M(30.0f), nm.M(21.0f));
        j.addView(textView2, euh.o(-1, -2));
        j.addView(new a6(2131232240, context, fj6.M0(2131747422, null)), euh.o(-1, -2));
        j.addView(new a6(2131232236, context, fj6.M0(2131747421, null)), euh.o(-1, -2));
        j.addView(new a6(2131232122, context, fj6.M0(2131747420, null)), euh.o(-1, -2));
        this.Q = j;
        F(yle.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747416;
        } else {
            i = 2131747417;
        }
        textView3.setText(fj6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 14.0f);
        ane.X(textView3, yle.Bi, null);
        qw9 e = qle.e(yle.v0(null, i2, false), 24.0f);
        wme M3 = ane.M(i2);
        wme e2 = ane.e(i2);
        textView3.setBackground(e);
        ane.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final oy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oy7 oy7Var = this.b;
                switch (b) {
                    case 0:
                        lc9 lc9Var = oy7Var.l1;
                        if (!lc9Var.b()) {
                            lc9Var.setProgress(0.0f);
                            lc9Var.d();
                            return;
                        }
                        return;
                    default:
                        ubf ubfVar2 = oy7Var.m1;
                        if (ubfVar2 != null) {
                            ubfVar2.a(Boolean.TRUE);
                            oy7Var.m1 = null;
                        }
                        oy7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, euh.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                ex7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = mk7.g1().getLong("askNotificationsAfter", -1L);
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
        long j = mk7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        mk7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mk7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += cn7.c0(i5).O;
                }
                if (this.k1.a(i4)) {
                    lc9 lc9Var = this.l1;
                    if (!lc9Var.b()) {
                        lc9Var.setProgress(0.0f);
                        lc9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ubf ubfVar = this.m1;
        if (ubfVar != null) {
            ubfVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ex7.f(i).n(this, 2);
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
