package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gu7 extends sy0 implements ss7 {
    public final fu7 k1;
    public final d79 l1;
    public yjf m1;

    public gu7(Context context, boolean z, yjf yjfVar) {
        super(context, false);
        int i;
        this.m1 = yjfVar;
        LinearLayout j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624206, 46, 46, null);
        imageView.d();
        int M = pm.M(72.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.v0(null, i2, false));
        xve M2 = bwe.M(i2);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, null);
        frameLayout.addView((View) imageView, g2i.e(72, 72, 17));
        fu7 fu7Var = new fu7(context);
        this.k1 = fu7Var;
        frameLayout.addView(fu7Var, g2i.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        fu7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final gu7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gu7 gu7Var = this.b;
                switch (b) {
                    case 0:
                        d79 d79Var = gu7Var.l1;
                        if (!d79Var.b()) {
                            d79Var.setProgress(0.0f);
                            d79Var.d();
                            return;
                        }
                        return;
                    default:
                        yjf yjfVar2 = gu7Var.m1;
                        if (yjfVar2 != null) {
                            yjfVar2.a(Boolean.TRUE);
                            gu7Var.m1 = null;
                        }
                        gu7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, g2i.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = ave.d5;
        bwe.X(textView, i3, null);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(rf6.M0(2131747418, null));
        textView.setPadding(pm.M(30.0f), 0, pm.M(30.0f), 0);
        j.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        bwe.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(rf6.M0(2131747419, null));
        textView2.setPadding(pm.M(30.0f), pm.M(10.0f), pm.M(30.0f), pm.M(21.0f));
        j.addView(textView2, g2i.o(-1, -2));
        j.addView(new c6(2131232240, context, rf6.M0(2131747422, null)), g2i.o(-1, -2));
        j.addView(new c6(2131232236, context, rf6.M0(2131747421, null)), g2i.o(-1, -2));
        j.addView(new c6(2131232122, context, rf6.M0(2131747420, null)), g2i.o(-1, -2));
        this.Q = j;
        F(ave.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747416;
        } else {
            i = 2131747417;
        }
        textView3.setText(rf6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 14.0f);
        bwe.X(textView3, ave.Bi, null);
        rq9 e = sue.e(ave.v0(null, i2, false), 24.0f);
        xve M3 = bwe.M(i2);
        xve e2 = bwe.e(i2);
        textView3.setBackground(e);
        bwe.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final gu7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gu7 gu7Var = this.b;
                switch (b) {
                    case 0:
                        d79 d79Var = gu7Var.l1;
                        if (!d79Var.b()) {
                            d79Var.setProgress(0.0f);
                            d79Var.d();
                            return;
                        }
                        return;
                    default:
                        yjf yjfVar2 = gu7Var.m1;
                        if (yjfVar2 != null) {
                            yjfVar2.a(Boolean.TRUE);
                            gu7Var.m1 = null;
                        }
                        gu7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, g2i.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                ws7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = gg7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        gg7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = gg7.g1().getLong("askNotificationsAfter", -1L);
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
            int i3 = gg7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += wi7.c0(i5).O;
                }
                if (this.k1.a(i4)) {
                    d79 d79Var = this.l1;
                    if (!d79Var.b()) {
                        d79Var.setProgress(0.0f);
                        d79Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yjf yjfVar = this.m1;
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
            this.m1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ws7.f(i).n(this, 2);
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
