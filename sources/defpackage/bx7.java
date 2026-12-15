package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bx7 extends vy0 implements ov7 {
    public final ax7 h1;
    public final hb9 i1;
    public zmc j1;

    public bx7(Context context, boolean z, zmc zmcVar) {
        super(context, false);
        int i;
        this.j1 = zmcVar;
        LinearLayout i2 = qs9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = bm.M(72.0f);
        int i3 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.v0(null, i3, false));
        czb M2 = gzb.M(i3);
        imageView.setBackground(H);
        gzb.j(imageView, H, M2, null, null);
        frameLayout.addView((View) imageView, j3f.e(72, 72, 17));
        ax7 ax7Var = new ax7(context);
        this.h1 = ax7Var;
        frameLayout.addView(ax7Var, j3f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ax7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final bx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bx7 bx7Var = this.b;
                switch (b) {
                    case 0:
                        hb9 hb9Var = bx7Var.i1;
                        if (!hb9Var.b()) {
                            hb9Var.setProgress(0.0f);
                            hb9Var.d();
                            return;
                        }
                        return;
                    default:
                        zmc zmcVar2 = bx7Var.j1;
                        if (zmcVar2 != null) {
                            zmcVar2.a(Boolean.TRUE);
                            bx7Var.j1 = null;
                        }
                        bx7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, j3f.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = eyb.d5;
        gzb.X(textView, i4, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ii6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i2.addView(textView, j3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        gzb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ii6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i2.addView(textView2, j3f.o(-1, -2));
        i2.addView(new b6(2131232235, context, ii6.M0(2131747532, null)), j3f.o(-1, -2));
        i2.addView(new b6(2131232231, context, ii6.M0(2131747531, null)), j3f.o(-1, -2));
        i2.addView(new b6(2131232117, context, ii6.M0(2131747530, null)), j3f.o(-1, -2));
        this.N = i2;
        I(eyb.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747526;
        } else {
            i = 2131747527;
        }
        textView3.setText(ii6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        gzb.X(textView3, eyb.Bi, null);
        xv9 e = wxb.e(eyb.v0(null, i3, false), 24.0f);
        czb M3 = gzb.M(i3);
        czb e2 = gzb.e(i3);
        textView3.setBackground(e);
        gzb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final bx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bx7 bx7Var = this.b;
                switch (b) {
                    case 0:
                        hb9 hb9Var = bx7Var.i1;
                        if (!hb9Var.b()) {
                            hb9Var.setProgress(0.0f);
                            hb9Var.d();
                            return;
                        }
                        return;
                    default:
                        zmc zmcVar2 = bx7Var.j1;
                        if (zmcVar2 != null) {
                            zmcVar2.a(Boolean.TRUE);
                            bx7Var.j1 = null;
                        }
                        bx7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, j3f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                sv7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = mj7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        mj7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = mj7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = mj7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += am7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    hb9 hb9Var = this.i1;
                    if (!hb9Var.b()) {
                        hb9Var.setProgress(0.0f);
                        hb9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        zmc zmcVar = this.j1;
        if (zmcVar != null) {
            zmcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                sv7.f(i).n(this, 2);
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
