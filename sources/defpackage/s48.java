package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class s48 extends i01 implements f38 {
    public final r48 k1;
    public final yj9 l1;
    public kyc m1;

    public s48(Context context, boolean z, kyc kycVar) {
        super(context, false);
        int i;
        this.m1 = kycVar;
        LinearLayout j = dg9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624206, 46, 46, null);
        imageView.d();
        int M = cn.M(72.0f);
        int i2 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.v0(null, i2, false));
        j9c M2 = n9c.M(i2);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, null);
        frameLayout.addView((View) imageView, mgf.e(72, 72, 17));
        r48 r48Var = new r48(context);
        this.k1 = r48Var;
        frameLayout.addView(r48Var, mgf.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        r48Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final s48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s48 s48Var = this.b;
                switch (b) {
                    case 0:
                        yj9 yj9Var = s48Var.l1;
                        if (!yj9Var.b()) {
                            yj9Var.setProgress(0.0f);
                            yj9Var.d();
                            return;
                        }
                        return;
                    default:
                        kyc kycVar2 = s48Var.m1;
                        if (kycVar2 != null) {
                            kycVar2.a(Boolean.TRUE);
                            s48Var.m1 = null;
                        }
                        s48Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, mgf.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = l8c.d5;
        n9c.X(textView, i3, null);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(xo6.M0(2131747448, null));
        textView.setPadding(cn.M(30.0f), 0, cn.M(30.0f), 0);
        j.addView(textView, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        n9c.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(xo6.M0(2131747449, null));
        textView2.setPadding(cn.M(30.0f), cn.M(10.0f), cn.M(30.0f), cn.M(21.0f));
        j.addView(textView2, mgf.o(-1, -2));
        j.addView(new b6(2131232240, context, xo6.M0(2131747452, null)), mgf.o(-1, -2));
        j.addView(new b6(2131232236, context, xo6.M0(2131747451, null)), mgf.o(-1, -2));
        j.addView(new b6(2131232122, context, xo6.M0(2131747450, null)), mgf.o(-1, -2));
        this.Q = j;
        H(l8c.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747446;
        } else {
            i = 2131747447;
        }
        textView3.setText(xo6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 14.0f);
        n9c.X(textView3, l8c.Bi, null);
        l4a e = d8c.e(l8c.v0(null, i2, false), 24.0f);
        j9c M3 = n9c.M(i2);
        j9c e2 = n9c.e(i2);
        textView3.setBackground(e);
        n9c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final s48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s48 s48Var = this.b;
                switch (b) {
                    case 0:
                        yj9 yj9Var = s48Var.l1;
                        if (!yj9Var.b()) {
                            yj9Var.setProgress(0.0f);
                            yj9Var.d();
                            return;
                        }
                        return;
                    default:
                        kyc kycVar2 = s48Var.m1;
                        if (kycVar2 != null) {
                            kycVar2.a(Boolean.TRUE);
                            s48Var.m1 = null;
                        }
                        s48Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, mgf.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                j38.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = pq7.f1().getLong("askNotificationsAfter", -1L);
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
        long j = pq7.f1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        pq7.f1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pq7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += et7.a0(i5).O;
                }
                if (this.k1.a(i4)) {
                    yj9 yj9Var = this.l1;
                    if (!yj9Var.b()) {
                        yj9Var.setProgress(0.0f);
                        yj9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        kyc kycVar = this.m1;
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                j38.f(i).n(this, 2);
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
