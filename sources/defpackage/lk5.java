package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class lk5 extends d01 {
    public final byte R1 = 2;
    public final LinearLayout S1;
    public o4f T1;

    public lk5(Activity activity, wie wieVar, or9 or9Var) {
        super((Context) activity, (e) null, false, false, wieVar);
        int i;
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = aje.xi;
        paint.setColor(aje.u0(i2, wieVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231610);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = aje.I(nm.M(80.0f), aje.u0(i2, wieVar));
        yje M = cke.M(i2);
        imageView.setBackground(I);
        cke.j(imageView, I, M, null, wieVar);
        frameLayout.addView(imageView, nqh.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(ki6.M0(2131745387, null));
        textView.setTypeface(nm.o());
        int i3 = aje.A6;
        cke.X(textView, i3, wieVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, nqh.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(ki6.M0(2131745388, null));
        cke.X(textView2, i3, wieVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, nqh.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new am8(this, activity, 2131231873, ki6.M0(2131745395, null), (CharSequence) ki6.M0(2131745396, null)), nqh.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = b6f.h(this.a).p();
        String M0 = ki6.M0(2131745392, null);
        if (p) {
            i = 2131745393;
        } else {
            i = 2131745394;
        }
        linearLayout.addView(new am8(this, activity, 2131231820, M0, (CharSequence) nm.I2(nm.S2(ki6.M0(i, null), -1, 0, new dy6(this, p, or9Var, (byte) 23), null), true)), nqh.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        cke.h(aje.X6, wieVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(nm.M(24.0f), nm.M(20.0f), nm.M(24.0f), nm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(ki6.M0(2131745389, null));
        textView3.setTypeface(nm.o());
        cke.X(textView3, i3, wieVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, nqh.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder L2 = nm.L2(nm.X2(ki6.M0(2131745390, null)), nm.I2(nm.S2(ki6.M0(2131745391, null), -1, 0, new vm9(this, (byte) 21), null), true), "%1$s");
        kd6 kd6Var = new kd6(activity, null);
        kd6Var.setText(L2);
        cke.X(kd6Var, i3, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(1);
        kd6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(kd6Var, nqh.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(textView4, aje.Bi, wieVar);
        textView4.setTypeface(nm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(ki6.M0(2131745386, null));
        wu9 e = sie.e(aje.u0(i2, wieVar), 24.0f);
        yje M2 = cke.M(i2);
        yje e2 = cke.e(i2);
        textView4.setBackground(e);
        cke.j(textView4, e, M2, e2, wieVar);
        textView4.setOnClickListener(new fr8(this, (byte) 20));
        linearLayout.addView(textView4, nqh.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static tz8 U0(Activity activity, TLObject tLObject, int i) {
        tz8 tz8Var = new tz8(activity);
        tz8Var.setRoundRadius(i / 2);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        tz8Var.setImageDrawable(sd0Var);
        tz8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return tz8Var;
    }

    public static lk5 V0(Context context, e eVar, wie wieVar, x0 x0Var) {
        lk5 lk5Var = new lk5(context, wieVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(lk5Var);
            }
            return lk5Var;
        }
        lk5Var.show();
        return lk5Var;
    }

    public static void W0(yv1 yv1Var, wie wieVar, Context context) {
        V0(context, yv1Var, wieVar, null);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        switch (this.R1) {
            case 0:
                o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new iz4(this, (byte) 10), this.K0);
                this.T1 = o4fVar;
                o4fVar.r = false;
                return o4fVar;
            case 1:
                o4f o4fVar2 = new o4f(kf9Var, getContext(), this.a, 0, true, new xq8(this, (byte) 12), this.K0);
                this.T1 = o4fVar2;
                return o4fVar2;
            default:
                o4f o4fVar3 = new o4f(kf9Var, getContext(), this.a, 0, true, new xq8(this, (byte) 17), this.K0);
                this.T1 = o4fVar3;
                return o4fVar3;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return ki6.M0(2131754939, null);
            default:
                return ki6.M0(2131754939, null);
        }
    }

    public lk5(Activity activity, wie wieVar, qzc qzcVar, TLObject tLObject, df2 df2Var) {
        super(activity, null, false, false, 1, wieVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        tz8 U0 = U0(activity, qzcVar, nm.M(60.0f));
        tz8 U02 = U0(activity, tLObject, nm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232071);
        cke.s(imageView, aje.t6, wieVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, nqh.o(60, 60));
        linearLayout2.addView(imageView, nqh.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, nqh.o(60, 60));
        frameLayout.addView(linearLayout2, nqh.e(-2, -2, 17));
        linearLayout.addView(frameLayout, nqh.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(ki6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = aje.A6;
        cke.X(textView, i, wieVar);
        linearLayout.addView(textView, nqh.t(-1, -2, 17, 20, 0, 20, 6));
        String t = fj3.t(qzcVar);
        String t2 = fj3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        g59.q(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, i, wieVar);
        textView2.setLineSpacing(nm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, nqh.t(-1, -2, 17, 24, 0, 24, 29));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.f();
        v61Var.i(ki6.a0(null, null, 2131749010, t2), false, true);
        v61Var.setOnClickListener(new uh3(this, df2Var, (byte) 29));
        linearLayout.addView(v61Var, nqh.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        v61 v61Var2 = new v61(wieVar, activity, true);
        v61Var2.f();
        v61Var2.e();
        v61Var2.i(ki6.a0(null, null, 2131749013, t), false, true);
        v61Var2.setOnClickListener(new s35(this, (byte) 13));
        linearLayout.addView(v61Var2, nqh.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        kf9 kf9Var = this.m1;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public lk5(Context context, wie wieVar, x0 x0Var) {
        super(context, (e) null, false, false, wieVar);
        wie wieVar2;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new xa6(context, context), nqh.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        cke.s(imageView, aje.g6, null, PorterDuff.Mode.SRC_IN);
        int i = aje.c6;
        imageView.setBackground(aje.d0(aje.u0(i, wieVar), 1, -1));
        imageView.setContentDescription(ki6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final lk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lk5 lk5Var = this.b;
                switch (b) {
                    case 0:
                        lk5Var.dismiss();
                        return;
                    default:
                        lk5Var.dismiss();
                        e21.u(lk5Var.getContext(), ki6.M0(2131746182, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, nqh.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231253));
            imageView2.setContentDescription(ki6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            cke.s(imageView2, aje.l5, null, PorterDuff.Mode.SRC_ATOP);
            wu9 d0 = aje.d0(aje.v0(null, i, false), 1, -1);
            yje M = cke.M(i);
            imageView2.setBackground(d0);
            cke.j(imageView2, d0, null, M, null);
            wieVar2 = wieVar;
            imageView2.setOnClickListener(new th(this, x0Var, wieVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, nqh.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            wieVar2 = wieVar;
        }
        linearLayout.addView(frameLayout, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131754335, null));
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, wieVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, nqh.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = ki6.M0(2131754337, null);
        int i2 = aje.k6;
        linearLayout.addView(new am8(this, context, 2131230864, ki6.M0(2131754336, null), nm.S2(M0, i2, 0, new Runnable(this) {
            public final lk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                lk5 lk5Var = this.b;
                switch (b) {
                    case 0:
                        lk5Var.dismiss();
                        e21.u(lk5Var.getContext(), ki6.M0(2131746347, null));
                        return;
                    default:
                        lk5Var.dismiss();
                        e21.u(lk5Var.getContext(), ki6.M0(2131746182, null));
                        return;
                }
            }
        }, null)), nqh.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new am8(this, context, 2131230866, ki6.M0(2131754338, null), ki6.M0(2131754339, null)), nqh.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new am8(this, context, 2131230865, ki6.M0(2131754340, null), nm.S2(ki6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final lk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                lk5 lk5Var = this.b;
                switch (b) {
                    case 0:
                        lk5Var.dismiss();
                        e21.u(lk5Var.getContext(), ki6.M0(2131746347, null));
                        return;
                    default:
                        lk5Var.dismiss();
                        e21.u(lk5Var.getContext(), ki6.M0(2131746182, null));
                        return;
                }
            }
        }, null)), nqh.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        tm9 tm9Var = new tm9(context, wieVar2, fArr);
        v61 h = emb.h(24, wieVar2, context, true);
        h.i(ki6.M0(2131754342, null), false, true);
        h.setOnClickListener(new View.OnClickListener(this) {
            public final lk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lk5 lk5Var = this.b;
                switch (b) {
                    case 0:
                        lk5Var.dismiss();
                        return;
                    default:
                        lk5Var.dismiss();
                        e21.u(lk5Var.getContext(), ki6.M0(2131746182, null));
                        return;
                }
            }
        });
        tm9Var.addView(h, nqh.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        tm9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(tm9Var, nqh.e(-1, 84, 87));
        kf9 kf9Var = this.m1;
        kf9Var.setPadding(kf9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), nm.M(76.0f));
        this.m1.setClipToPadding(false);
        d89 d89Var = new d89(this, fArr, tm9Var, (byte) 6);
        this.m1.l(new rc7(d89Var, (byte) 19));
        this.m1.addOnLayoutChangeListener(new em1(d89Var, (byte) 8));
        this.T1.O(false);
    }
}
