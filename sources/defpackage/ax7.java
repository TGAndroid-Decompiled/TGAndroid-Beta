package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ax7 extends vy0 implements nv7 {
    public final zw7 h1;
    public final gb9 i1;
    public xmc j1;

    public ax7(Context context, boolean z, xmc xmcVar) {
        super(context, false);
        int i;
        this.j1 = xmcVar;
        LinearLayout i2 = ps9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = bm.M(72.0f);
        int i3 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.v0(null, i3, false));
        azb M2 = ezb.M(i3);
        imageView.setBackground(H);
        ezb.j(imageView, H, M2, null, null);
        frameLayout.addView((View) imageView, h3f.e(72, 72, 17));
        zw7 zw7Var = new zw7(context);
        this.h1 = zw7Var;
        frameLayout.addView(zw7Var, h3f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        zw7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ax7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ax7 ax7Var = this.b;
                switch (b) {
                    case 0:
                        gb9 gb9Var = ax7Var.i1;
                        if (!gb9Var.b()) {
                            gb9Var.setProgress(0.0f);
                            gb9Var.d();
                            return;
                        }
                        return;
                    default:
                        xmc xmcVar2 = ax7Var.j1;
                        if (xmcVar2 != null) {
                            xmcVar2.a(Boolean.TRUE);
                            ax7Var.j1 = null;
                        }
                        ax7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, h3f.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = cyb.d5;
        ezb.X(textView, i4, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(hi6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i2.addView(textView, h3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        ezb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(hi6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i2.addView(textView2, h3f.o(-1, -2));
        i2.addView(new b6(2131232235, context, hi6.M0(2131747532, null)), h3f.o(-1, -2));
        i2.addView(new b6(2131232231, context, hi6.M0(2131747531, null)), h3f.o(-1, -2));
        i2.addView(new b6(2131232117, context, hi6.M0(2131747530, null)), h3f.o(-1, -2));
        this.N = i2;
        I(cyb.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747526;
        } else {
            i = 2131747527;
        }
        textView3.setText(hi6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        ezb.X(textView3, cyb.Bi, null);
        wv9 e = uxb.e(cyb.v0(null, i3, false), 24.0f);
        azb M3 = ezb.M(i3);
        azb e2 = ezb.e(i3);
        textView3.setBackground(e);
        ezb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ax7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ax7 ax7Var = this.b;
                switch (b) {
                    case 0:
                        gb9 gb9Var = ax7Var.i1;
                        if (!gb9Var.b()) {
                            gb9Var.setProgress(0.0f);
                            gb9Var.d();
                            return;
                        }
                        return;
                    default:
                        xmc xmcVar2 = ax7Var.j1;
                        if (xmcVar2 != null) {
                            xmcVar2.a(Boolean.TRUE);
                            ax7Var.j1 = null;
                        }
                        ax7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, h3f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                rv7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = lj7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        lj7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = lj7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = lj7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += zl7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    gb9 gb9Var = this.i1;
                    if (!gb9Var.b()) {
                        gb9Var.setProgress(0.0f);
                        gb9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xmc xmcVar = this.j1;
        if (xmcVar != null) {
            xmcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                rv7.f(i).n(this, 2);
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
