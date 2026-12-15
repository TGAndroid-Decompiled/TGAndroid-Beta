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
public final class hk5 extends wz0 {
    public final byte O1 = 0;
    public final LinearLayout P1;
    public tjc Q1;

    public hk5(Activity activity, ayb aybVar, uy9 uy9Var) {
        super(activity, null, false, false, aybVar);
        int i;
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = eyb.xi;
        paint.setColor(eyb.u0(i2, aybVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable H = eyb.H(bm.M(80.0f), eyb.u0(i2, aybVar));
        czb M = gzb.M(i2);
        imageView.setBackground(H);
        gzb.j(imageView, H, M, null, aybVar);
        frameLayout.addView(imageView, j3f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(ii6.M0(2131745465, null));
        textView.setTypeface(bm.o());
        int i3 = eyb.A6;
        gzb.X(textView, i3, aybVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, j3f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(ii6.M0(2131745466, null));
        gzb.X(textView2, i3, aybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, j3f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new k09(this, activity, 2131231868, ii6.M0(2131745473, null), (CharSequence) ii6.M0(2131745474, null)), j3f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = glc.h(this.a).p();
        String M0 = ii6.M0(2131745470, null);
        if (p) {
            i = 2131745471;
        } else {
            i = 2131745472;
        }
        linearLayout.addView(new k09(this, activity, 2131231815, M0, (CharSequence) bm.G2(bm.Q2(ii6.M0(i, null), -1, 0, new iy6(this, p, uy9Var, (byte) 22), null), true)), j3f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        gzb.h(eyb.X6, aybVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(bm.M(24.0f), bm.M(20.0f), bm.M(24.0f), bm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(ii6.M0(2131745467, null));
        textView3.setTypeface(bm.o());
        gzb.X(textView3, i3, aybVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, j3f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = bm.J2(bm.V2(ii6.M0(2131745468, null)), bm.G2(bm.Q2(ii6.M0(2131745469, null), -1, 0, new jv9(this, (byte) 11), null), true), "%1$s");
        gd6 gd6Var = new gd6(activity, null);
        gd6Var.setText(J2);
        gzb.X(gd6Var, i3, aybVar);
        gzb.G(gd6Var, eyb.Rc, aybVar);
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setGravity(1);
        gd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(gd6Var, j3f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        gzb.X(textView4, eyb.Bi, aybVar);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(ii6.M0(2131745464, null));
        xv9 e = wxb.e(eyb.u0(i2, aybVar), 24.0f);
        czb M2 = gzb.M(i2);
        czb e2 = gzb.e(i2);
        textView4.setBackground(e);
        gzb.j(textView4, e, M2, e2, aybVar);
        textView4.setOnClickListener(new qu8(this, (byte) 17));
        linearLayout.addView(textView4, j3f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static j09 T0(Activity activity, TLObject tLObject, int i) {
        j09 j09Var = new j09(activity);
        j09Var.setRoundRadius(i / 2);
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.k(tLObject);
        j09Var.setImageDrawable(ad0Var);
        j09Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return j09Var;
    }

    public static hk5 U0(Context context, e eVar, ayb aybVar, y0 y0Var) {
        hk5 hk5Var = new hk5(context, aybVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(hk5Var);
            }
            return hk5Var;
        }
        hk5Var.show();
        return hk5Var;
    }

    public static void V0(gw1 gw1Var, ayb aybVar, Context context) {
        U0(context, gw1Var, aybVar, null);
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        switch (this.O1) {
            case 0:
                tjc tjcVar = new tjc(this.j1, getContext(), this.a, 0, true, new hy4(this, (byte) 10), this.H0);
                this.Q1 = tjcVar;
                tjcVar.r = false;
                return tjcVar;
            case 1:
                tjc tjcVar2 = new tjc(eg9Var, getContext(), this.a, 0, true, new gr8(this, (byte) 12), this.H0);
                this.Q1 = tjcVar2;
                return tjcVar2;
            case 2:
                tjc tjcVar3 = new tjc(eg9Var, getContext(), this.a, 0, true, new gr8(this, (byte) 17), this.H0);
                this.Q1 = tjcVar3;
                return tjcVar3;
            default:
                ha4 ha4Var = new ha4(eg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = ha4Var;
                return ha4Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return ii6.M0(2131754939, null);
            case 2:
                return ii6.M0(2131754939, null);
            default:
                return ii6.M0(2131750819, null);
        }
    }

    public hk5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        eg9 eg9Var = this.j1;
        int i = this.s0;
        eg9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        p8b p8bVar = new p8b(context, 70, 0);
        frameLayout.addView(p8bVar, j3f.c(-1.0f, -1));
        hx4 hx4Var = new hx4(context, 1, 2);
        xw4 xw4Var = hx4Var.b;
        xw4Var.z = eyb.Ok;
        xw4Var.A = eyb.Pk;
        xw4Var.b();
        hx4Var.setStarParticlesView(p8bVar);
        frameLayout.addView(hx4Var, j3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        hx4Var.setPaused(false);
        linearLayout.addView(frameLayout, j3f.c(150.0f, -1));
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 20.0f);
        int i2 = eyb.d5;
        gzb.X(textView, i2, this.H0);
        qs9.p(textView, 17, null, 2131750819);
        TextView m = dt8.m(linearLayout, textView, j3f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        gzb.X(m, i2, this.H0);
        qs9.p(m, 17, null, 2131750818);
        linearLayout.addView(m, j3f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        o61 o61Var = new o61(this.H0, context, true);
        o61Var.i(ii6.M0(2131750828, null), false, true);
        o61Var.setOnClickListener(new vh3(this, (byte) 10));
        frameLayout2.addView(o61Var, j3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        gzb.h(eyb.b5, null, frameLayout2);
        this.b.addView(frameLayout2, j3f.e(-1, -2, 87));
        ((ha4) this.Q1).O(false);
    }

    public hk5(Activity activity, ayb aybVar, TLRPC.User user, TLObject tLObject, pf2 pf2Var) {
        super(activity, null, false, false, 1, aybVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        j09 T0 = T0(activity, user, bm.M(60.0f));
        j09 T02 = T0(activity, tLObject, bm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232066);
        gzb.s(imageView, eyb.t6, aybVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, j3f.o(60, 60));
        linearLayout2.addView(imageView, j3f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, j3f.o(60, 60));
        frameLayout.addView(linearLayout2, j3f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, j3f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(ii6.M0(2131749090, null));
        textView.setTextSize(1, 20.0f);
        int i = eyb.A6;
        gzb.X(textView, i, aybVar);
        linearLayout.addView(textView, j3f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = si3.t(user);
        String t2 = si3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        qs9.q(null, null, 2131749091, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, i, aybVar);
        textView2.setLineSpacing(bm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, j3f.t(-1, -2, 17, 24, 0, 24, 29));
        o61 o61Var = new o61(aybVar, activity, true);
        o61Var.f();
        o61Var.i(ii6.a0(null, null, 2131749089, t2), false, true);
        o61Var.setOnClickListener(new eh3(this, pf2Var, (byte) 29));
        linearLayout.addView(o61Var, j3f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        o61 o61Var2 = new o61(aybVar, activity, true);
        o61Var2.f();
        o61Var2.e();
        o61Var2.i(ii6.a0(null, null, 2131749092, t), false, true);
        o61Var2.setOnClickListener(new rg5(this, (byte) 10));
        linearLayout.addView(o61Var2, j3f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        eg9 eg9Var = this.j1;
        int i2 = this.s0;
        eg9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public hk5(Context context, ayb aybVar, y0 y0Var) {
        super(context, null, false, false, aybVar);
        ayb aybVar2;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new ra6(context, context), j3f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        gzb.s(imageView, eyb.g6, null, PorterDuff.Mode.SRC_IN);
        int i = eyb.c6;
        imageView.setBackground(eyb.c0(eyb.u0(i, aybVar), 1, -1));
        imageView.setContentDescription(ii6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final hk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hk5 hk5Var = this.b;
                switch (b) {
                    case 0:
                        hk5Var.dismiss();
                        return;
                    default:
                        hk5Var.dismiss();
                        v11.u(hk5Var.getContext(), ii6.M0(2131746260, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, j3f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(ii6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            gzb.s(imageView2, eyb.l5, null, PorterDuff.Mode.SRC_ATOP);
            xv9 c0 = eyb.c0(eyb.v0(null, i, false), 1, -1);
            czb M = gzb.M(i);
            imageView2.setBackground(c0);
            gzb.j(imageView2, c0, null, M, null);
            aybVar2 = aybVar;
            imageView2.setOnClickListener(new wg(this, y0Var, aybVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, j3f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            aybVar2 = aybVar;
        }
        linearLayout.addView(frameLayout, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131754335, null));
        textView.setTypeface(bm.o());
        gzb.X(textView, eyb.A6, aybVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, j3f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = ii6.M0(2131754337, null);
        int i2 = eyb.k6;
        linearLayout.addView(new k09(this, context, 2131230864, ii6.M0(2131754336, null), bm.Q2(M0, i2, 0, new Runnable(this) {
            public final hk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                hk5 hk5Var = this.b;
                switch (b) {
                    case 0:
                        hk5Var.dismiss();
                        v11.u(hk5Var.getContext(), ii6.M0(2131746425, null));
                        return;
                    default:
                        hk5Var.dismiss();
                        v11.u(hk5Var.getContext(), ii6.M0(2131746260, null));
                        return;
                }
            }
        }, null)), j3f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new k09(this, context, 2131230866, ii6.M0(2131754338, null), ii6.M0(2131754339, null)), j3f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new k09(this, context, 2131230865, ii6.M0(2131754340, null), bm.Q2(ii6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final hk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                hk5 hk5Var = this.b;
                switch (b) {
                    case 0:
                        hk5Var.dismiss();
                        v11.u(hk5Var.getContext(), ii6.M0(2131746425, null));
                        return;
                    default:
                        hk5Var.dismiss();
                        v11.u(hk5Var.getContext(), ii6.M0(2131746260, null));
                        return;
                }
            }
        }, null)), j3f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        nn9 nn9Var = new nn9(context, aybVar2, fArr);
        o61 i3 = l4c.i(24, aybVar2, context, true);
        i3.i(ii6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final hk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hk5 hk5Var = this.b;
                switch (b) {
                    case 0:
                        hk5Var.dismiss();
                        return;
                    default:
                        hk5Var.dismiss();
                        v11.u(hk5Var.getContext(), ii6.M0(2131746260, null));
                        return;
                }
            }
        });
        nn9Var.addView(i3, j3f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        nn9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(nn9Var, j3f.e(-1, 84, 87));
        eg9 eg9Var = this.j1;
        eg9Var.setPadding(eg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(76.0f));
        this.j1.setClipToPadding(false);
        va8 va8Var = new va8(this, fArr, nn9Var, (byte) 29);
        this.j1.k(new ap7(va8Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new bm1(va8Var, (byte) 8));
        this.Q1.O(false);
    }
}
