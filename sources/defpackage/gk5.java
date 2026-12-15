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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gk5 extends wz0 {
    public final byte O1 = 0;
    public final LinearLayout P1;
    public rjc Q1;

    public gk5(Activity activity, yxb yxbVar, ty9 ty9Var) {
        super(activity, null, false, false, yxbVar);
        int i;
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = cyb.xi;
        paint.setColor(cyb.u0(i2, yxbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable H = cyb.H(bm.M(80.0f), cyb.u0(i2, yxbVar));
        azb M = ezb.M(i2);
        imageView.setBackground(H);
        ezb.j(imageView, H, M, null, yxbVar);
        frameLayout.addView(imageView, h3f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(hi6.M0(2131745465, null));
        textView.setTypeface(bm.o());
        int i3 = cyb.A6;
        ezb.X(textView, i3, yxbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, h3f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(hi6.M0(2131745466, null));
        ezb.X(textView2, i3, yxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, h3f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new j09(this, activity, 2131231868, hi6.M0(2131745473, null), (CharSequence) hi6.M0(2131745474, null)), h3f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = dlc.h(this.a).p();
        String M0 = hi6.M0(2131745470, null);
        if (p) {
            i = 2131745471;
        } else {
            i = 2131745472;
        }
        linearLayout.addView(new j09(this, activity, 2131231815, M0, (CharSequence) bm.G2(bm.Q2(hi6.M0(i, null), -1, 0, new hy6(this, p, ty9Var, (byte) 22), null), true)), h3f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        ezb.h(cyb.X6, yxbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(bm.M(24.0f), bm.M(20.0f), bm.M(24.0f), bm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(hi6.M0(2131745467, null));
        textView3.setTypeface(bm.o());
        ezb.X(textView3, i3, yxbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, h3f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = bm.J2(bm.V2(hi6.M0(2131745468, null)), bm.G2(bm.Q2(hi6.M0(2131745469, null), -1, 0, new iv9(this, (byte) 11), null), true), "%1$s");
        fd6 fd6Var = new fd6(activity, null);
        fd6Var.setText(J2);
        ezb.X(fd6Var, i3, yxbVar);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setGravity(1);
        fd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(fd6Var, h3f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        ezb.X(textView4, cyb.Bi, yxbVar);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(hi6.M0(2131745464, null));
        wv9 e = uxb.e(cyb.u0(i2, yxbVar), 24.0f);
        azb M2 = ezb.M(i2);
        azb e2 = ezb.e(i2);
        textView4.setBackground(e);
        ezb.j(textView4, e, M2, e2, yxbVar);
        textView4.setOnClickListener(new pu8(this, (byte) 17));
        linearLayout.addView(textView4, h3f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static i09 T0(Activity activity, TLObject tLObject, int i) {
        i09 i09Var = new i09(activity);
        i09Var.setRoundRadius(i / 2);
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.k(tLObject);
        i09Var.setImageDrawable(ad0Var);
        i09Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return i09Var;
    }

    public static gk5 U0(Context context, e eVar, yxb yxbVar, y0 y0Var) {
        gk5 gk5Var = new gk5(context, yxbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(gk5Var);
            }
            return gk5Var;
        }
        gk5Var.show();
        return gk5Var;
    }

    public static void V0(gw1 gw1Var, yxb yxbVar, Context context) {
        U0(context, gw1Var, yxbVar, null);
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        switch (this.O1) {
            case 0:
                rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new gy4(this, (byte) 10), this.H0);
                this.Q1 = rjcVar;
                rjcVar.r = false;
                return rjcVar;
            case 1:
                rjc rjcVar2 = new rjc(dg9Var, getContext(), this.a, 0, true, new fr8(this, (byte) 12), this.H0);
                this.Q1 = rjcVar2;
                return rjcVar2;
            case 2:
                rjc rjcVar3 = new rjc(dg9Var, getContext(), this.a, 0, true, new fr8(this, (byte) 17), this.H0);
                this.Q1 = rjcVar3;
                return rjcVar3;
            default:
                ga4 ga4Var = new ga4(dg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = ga4Var;
                return ga4Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return hi6.M0(2131754939, null);
            case 2:
                return hi6.M0(2131754939, null);
            default:
                return hi6.M0(2131750819, null);
        }
    }

    public gk5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        o8b o8bVar = new o8b(context, 70, 0);
        frameLayout.addView(o8bVar, h3f.c(-1.0f, -1));
        gx4 gx4Var = new gx4(context, 1, 2);
        ww4 ww4Var = gx4Var.b;
        ww4Var.z = cyb.Ok;
        ww4Var.A = cyb.Pk;
        ww4Var.b();
        gx4Var.setStarParticlesView(o8bVar);
        frameLayout.addView(gx4Var, h3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gx4Var.setPaused(false);
        linearLayout.addView(frameLayout, h3f.c(150.0f, -1));
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 20.0f);
        int i2 = cyb.d5;
        ezb.X(textView, i2, this.H0);
        ps9.p(textView, 17, null, 2131750819);
        TextView m = ct8.m(linearLayout, textView, h3f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        ezb.X(m, i2, this.H0);
        ps9.p(m, 17, null, 2131750818);
        linearLayout.addView(m, h3f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        o61 o61Var = new o61(this.H0, context, true);
        o61Var.i(hi6.M0(2131750828, null), false, true);
        o61Var.setOnClickListener(new vh3(this, (byte) 10));
        frameLayout2.addView(o61Var, h3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        ezb.h(cyb.b5, null, frameLayout2);
        this.b.addView(frameLayout2, h3f.e(-1, -2, 87));
        ((ga4) this.Q1).O(false);
    }

    public gk5(Activity activity, yxb yxbVar, TLRPC.User user, TLObject tLObject, pf2 pf2Var) {
        super(activity, null, false, false, 1, yxbVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        i09 T0 = T0(activity, user, bm.M(60.0f));
        i09 T02 = T0(activity, tLObject, bm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232066);
        ezb.s(imageView, cyb.t6, yxbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, h3f.o(60, 60));
        linearLayout2.addView(imageView, h3f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, h3f.o(60, 60));
        frameLayout.addView(linearLayout2, h3f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, h3f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(hi6.M0(2131749090, null));
        textView.setTextSize(1, 20.0f);
        int i = cyb.A6;
        ezb.X(textView, i, yxbVar);
        linearLayout.addView(textView, h3f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = si3.t(user);
        String t2 = si3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ps9.q(null, null, 2131749091, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, i, yxbVar);
        textView2.setLineSpacing(bm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, h3f.t(-1, -2, 17, 24, 0, 24, 29));
        o61 o61Var = new o61(yxbVar, activity, true);
        o61Var.f();
        o61Var.i(hi6.a0(null, null, 2131749089, t2), false, true);
        o61Var.setOnClickListener(new eh3(this, pf2Var, (byte) 29));
        linearLayout.addView(o61Var, h3f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        o61 o61Var2 = new o61(yxbVar, activity, true);
        o61Var2.f();
        o61Var2.e();
        o61Var2.i(hi6.a0(null, null, 2131749092, t), false, true);
        o61Var2.setOnClickListener(new qg5(this, (byte) 10));
        linearLayout.addView(o61Var2, h3f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        dg9 dg9Var = this.j1;
        int i2 = this.s0;
        dg9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public gk5(Context context, yxb yxbVar, y0 y0Var) {
        super(context, null, false, false, yxbVar);
        yxb yxbVar2;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new qa6(context, context), h3f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        ezb.s(imageView, cyb.g6, null, PorterDuff.Mode.SRC_IN);
        int i = cyb.c6;
        imageView.setBackground(cyb.c0(cyb.u0(i, yxbVar), 1, -1));
        imageView.setContentDescription(hi6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final gk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gk5 gk5Var = this.b;
                switch (b) {
                    case 0:
                        gk5Var.dismiss();
                        return;
                    default:
                        gk5Var.dismiss();
                        v11.u(gk5Var.getContext(), hi6.M0(2131746260, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, h3f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(hi6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            ezb.s(imageView2, cyb.l5, null, PorterDuff.Mode.SRC_ATOP);
            wv9 c0 = cyb.c0(cyb.v0(null, i, false), 1, -1);
            azb M = ezb.M(i);
            imageView2.setBackground(c0);
            ezb.j(imageView2, c0, null, M, null);
            yxbVar2 = yxbVar;
            imageView2.setOnClickListener(new wg(this, y0Var, yxbVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, h3f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            yxbVar2 = yxbVar;
        }
        linearLayout.addView(frameLayout, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131754335, null));
        textView.setTypeface(bm.o());
        ezb.X(textView, cyb.A6, yxbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, h3f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = hi6.M0(2131754337, null);
        int i2 = cyb.k6;
        linearLayout.addView(new j09(this, context, 2131230864, hi6.M0(2131754336, null), bm.Q2(M0, i2, 0, new Runnable(this) {
            public final gk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gk5 gk5Var = this.b;
                switch (b) {
                    case 0:
                        gk5Var.dismiss();
                        v11.u(gk5Var.getContext(), hi6.M0(2131746425, null));
                        return;
                    default:
                        gk5Var.dismiss();
                        v11.u(gk5Var.getContext(), hi6.M0(2131746260, null));
                        return;
                }
            }
        }, null)), h3f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new j09(this, context, 2131230866, hi6.M0(2131754338, null), hi6.M0(2131754339, null)), h3f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new j09(this, context, 2131230865, hi6.M0(2131754340, null), bm.Q2(hi6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final gk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gk5 gk5Var = this.b;
                switch (b) {
                    case 0:
                        gk5Var.dismiss();
                        v11.u(gk5Var.getContext(), hi6.M0(2131746425, null));
                        return;
                    default:
                        gk5Var.dismiss();
                        v11.u(gk5Var.getContext(), hi6.M0(2131746260, null));
                        return;
                }
            }
        }, null)), h3f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        mn9 mn9Var = new mn9(context, yxbVar2, fArr);
        o61 i3 = j4c.i(24, yxbVar2, context, true);
        i3.i(hi6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final gk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gk5 gk5Var = this.b;
                switch (b) {
                    case 0:
                        gk5Var.dismiss();
                        return;
                    default:
                        gk5Var.dismiss();
                        v11.u(gk5Var.getContext(), hi6.M0(2131746260, null));
                        return;
                }
            }
        });
        mn9Var.addView(i3, h3f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        mn9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(mn9Var, h3f.e(-1, 84, 87));
        dg9 dg9Var = this.j1;
        dg9Var.setPadding(dg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(76.0f));
        this.j1.setClipToPadding(false);
        ua8 ua8Var = new ua8(this, fArr, mn9Var, (byte) 29);
        this.j1.k(new zo7(ua8Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new bm1(ua8Var, (byte) 8));
        this.Q1.O(false);
    }
}
