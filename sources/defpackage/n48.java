package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class n48 extends d01 implements a38 {
    public final m48 k1;
    public final tj9 l1;
    public qhe m1;

    public n48(Context context, boolean z, qhe qheVar) {
        super(context, false);
        int i;
        this.m1 = qheVar;
        LinearLayout j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624206, 46, 46, null);
        imageView.d();
        int M = an.M(72.0f);
        int i2 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.v0(null, i2, false));
        msd M2 = qsd.M(i2);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, null);
        frameLayout.addView((View) imageView, tzg.e(72, 72, 17));
        m48 m48Var = new m48(context);
        this.k1 = m48Var;
        frameLayout.addView(m48Var, tzg.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        m48Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final n48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n48 n48Var = this.b;
                switch (b) {
                    case 0:
                        tj9 tj9Var = n48Var.l1;
                        if (!tj9Var.b()) {
                            tj9Var.setProgress(0.0f);
                            tj9Var.d();
                            return;
                        }
                        return;
                    default:
                        qhe qheVar2 = n48Var.m1;
                        if (qheVar2 != null) {
                            qheVar2.a(Boolean.TRUE);
                            n48Var.m1 = null;
                        }
                        n48Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, tzg.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = ord.d5;
        qsd.X(textView, i3, null);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(qo6.M0(2131747451, null));
        textView.setPadding(an.M(30.0f), 0, an.M(30.0f), 0);
        j.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        qsd.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(qo6.M0(2131747452, null));
        textView2.setPadding(an.M(30.0f), an.M(10.0f), an.M(30.0f), an.M(21.0f));
        j.addView(textView2, tzg.o(-1, -2));
        j.addView(new b6(2131232240, context, qo6.M0(2131747455, null)), tzg.o(-1, -2));
        j.addView(new b6(2131232236, context, qo6.M0(2131747454, null)), tzg.o(-1, -2));
        j.addView(new b6(2131232122, context, qo6.M0(2131747453, null)), tzg.o(-1, -2));
        this.Q = j;
        G(ord.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747449;
        } else {
            i = 2131747450;
        }
        textView3.setText(qo6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 14.0f);
        qsd.X(textView3, ord.Bi, null);
        e4a e = grd.e(ord.v0(null, i2, false), 24.0f);
        msd M3 = qsd.M(i2);
        msd e2 = qsd.e(i2);
        textView3.setBackground(e);
        qsd.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final n48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n48 n48Var = this.b;
                switch (b) {
                    case 0:
                        tj9 tj9Var = n48Var.l1;
                        if (!tj9Var.b()) {
                            tj9Var.setProgress(0.0f);
                            tj9Var.d();
                            return;
                        }
                        return;
                    default:
                        qhe qheVar2 = n48Var.m1;
                        if (qheVar2 != null) {
                            qheVar2.a(Boolean.TRUE);
                            n48Var.m1 = null;
                        }
                        n48Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, tzg.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                e38.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = kq7.g1().getLong("askNotificationsAfter", -1L);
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
        long j = kq7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        kq7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kq7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += at7.b0(i5).O;
                }
                if (this.k1.a(i4)) {
                    tj9 tj9Var = this.l1;
                    if (!tj9Var.b()) {
                        tj9Var.setProgress(0.0f);
                        tj9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        qhe qheVar = this.m1;
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                e38.f(i).n(this, 2);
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
