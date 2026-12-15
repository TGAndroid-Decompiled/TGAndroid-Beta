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
public final class ek5 extends wz0 {
    public final byte O1 = 0;
    public final LinearLayout P1;
    public kjc Q1;

    public ek5(Activity activity, rxb rxbVar, ty9 ty9Var) {
        super(activity, null, false, false, rxbVar);
        int i;
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = vxb.xi;
        paint.setColor(vxb.u0(i2, rxbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable H = vxb.H(bm.M(80.0f), vxb.u0(i2, rxbVar));
        tyb M = xyb.M(i2);
        imageView.setBackground(H);
        xyb.j(imageView, H, M, null, rxbVar);
        frameLayout.addView(imageView, x2f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(fi6.M0(2131745465, null));
        textView.setTypeface(bm.o());
        int i3 = vxb.A6;
        xyb.X(textView, i3, rxbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, x2f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(fi6.M0(2131745466, null));
        xyb.X(textView2, i3, rxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, x2f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new e09(this, activity, 2131231868, fi6.M0(2131745473, null), (CharSequence) fi6.M0(2131745474, null)), x2f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = wkc.h(this.a).p();
        String M0 = fi6.M0(2131745470, null);
        if (p) {
            i = 2131745471;
        } else {
            i = 2131745472;
        }
        linearLayout.addView(new e09(this, activity, 2131231815, M0, (CharSequence) bm.G2(bm.Q2(fi6.M0(i, null), -1, 0, new ey6(this, p, ty9Var, (byte) 22), null), true)), x2f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        xyb.h(vxb.X6, rxbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(bm.M(24.0f), bm.M(20.0f), bm.M(24.0f), bm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(fi6.M0(2131745467, null));
        textView3.setTypeface(bm.o());
        xyb.X(textView3, i3, rxbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, x2f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = bm.J2(bm.V2(fi6.M0(2131745468, null)), bm.G2(bm.Q2(fi6.M0(2131745469, null), -1, 0, new fv9(this, (byte) 11), null), true), "%1$s");
        dd6 dd6Var = new dd6(activity, null);
        dd6Var.setText(J2);
        xyb.X(dd6Var, i3, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setGravity(1);
        dd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(dd6Var, x2f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        xyb.X(textView4, vxb.Bi, rxbVar);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(fi6.M0(2131745464, null));
        tv9 e = nxb.e(vxb.u0(i2, rxbVar), 24.0f);
        tyb M2 = xyb.M(i2);
        tyb e2 = xyb.e(i2);
        textView4.setBackground(e);
        xyb.j(textView4, e, M2, e2, rxbVar);
        textView4.setOnClickListener(new mu8(this, (byte) 17));
        linearLayout.addView(textView4, x2f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static d09 T0(Activity activity, TLObject tLObject, int i) {
        d09 d09Var = new d09(activity);
        d09Var.setRoundRadius(i / 2);
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.k(tLObject);
        d09Var.setImageDrawable(ad0Var);
        d09Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return d09Var;
    }

    public static ek5 U0(Context context, e eVar, rxb rxbVar, y0 y0Var) {
        ek5 ek5Var = new ek5(context, rxbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(ek5Var);
            }
            return ek5Var;
        }
        ek5Var.show();
        return ek5Var;
    }

    public static void V0(gw1 gw1Var, rxb rxbVar, Context context) {
        U0(context, gw1Var, rxbVar, null);
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        switch (this.O1) {
            case 0:
                kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new ey4(this, (byte) 10), this.H0);
                this.Q1 = kjcVar;
                kjcVar.r = false;
                return kjcVar;
            case 1:
                kjc kjcVar2 = new kjc(ag9Var, getContext(), this.a, 0, true, new cr8(this, (byte) 12), this.H0);
                this.Q1 = kjcVar2;
                return kjcVar2;
            case 2:
                kjc kjcVar3 = new kjc(ag9Var, getContext(), this.a, 0, true, new cr8(this, (byte) 17), this.H0);
                this.Q1 = kjcVar3;
                return kjcVar3;
            default:
                ea4 ea4Var = new ea4(ag9Var, getContext(), this.a, 0, true, new la2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = ea4Var;
                return ea4Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return fi6.M0(2131754939, null);
            case 2:
                return fi6.M0(2131754939, null);
            default:
                return fi6.M0(2131750819, null);
        }
    }

    public ek5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        ag9 ag9Var = this.j1;
        int i = this.s0;
        ag9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        l8b l8bVar = new l8b(context, 70, 0);
        frameLayout.addView(l8bVar, x2f.c(-1.0f, -1));
        ex4 ex4Var = new ex4(context, 1, 2);
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        ex4Var.setStarParticlesView(l8bVar);
        frameLayout.addView(ex4Var, x2f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ex4Var.setPaused(false);
        linearLayout.addView(frameLayout, x2f.c(150.0f, -1));
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 20.0f);
        int i2 = vxb.d5;
        xyb.X(textView, i2, this.H0);
        ms9.p(textView, 17, null, 2131750819);
        TextView m = zs8.m(linearLayout, textView, x2f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        xyb.X(m, i2, this.H0);
        ms9.p(m, 17, null, 2131750818);
        linearLayout.addView(m, x2f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        o61 o61Var = new o61(this.H0, context, true);
        o61Var.i(fi6.M0(2131750828, null), false, true);
        o61Var.setOnClickListener(new vh3(this, (byte) 10));
        frameLayout2.addView(o61Var, x2f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        xyb.h(vxb.b5, null, frameLayout2);
        this.b.addView(frameLayout2, x2f.e(-1, -2, 87));
        ((ea4) this.Q1).O(false);
    }

    public ek5(Activity activity, rxb rxbVar, TLRPC.User user, TLObject tLObject, pf2 pf2Var) {
        super(activity, null, false, false, 1, rxbVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        d09 T0 = T0(activity, user, bm.M(60.0f));
        d09 T02 = T0(activity, tLObject, bm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232066);
        xyb.s(imageView, vxb.t6, rxbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, x2f.o(60, 60));
        linearLayout2.addView(imageView, x2f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, x2f.o(60, 60));
        frameLayout.addView(linearLayout2, x2f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, x2f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(fi6.M0(2131749090, null));
        textView.setTextSize(1, 20.0f);
        int i = vxb.A6;
        xyb.X(textView, i, rxbVar);
        linearLayout.addView(textView, x2f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = ri3.t(user);
        String t2 = ri3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ms9.q(null, null, 2131749091, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        xyb.X(textView2, i, rxbVar);
        textView2.setLineSpacing(bm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, x2f.t(-1, -2, 17, 24, 0, 24, 29));
        o61 o61Var = new o61(rxbVar, activity, true);
        o61Var.f();
        o61Var.i(fi6.a0(null, null, 2131749089, t2), false, true);
        o61Var.setOnClickListener(new eh3(this, pf2Var, (byte) 29));
        linearLayout.addView(o61Var, x2f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        o61 o61Var2 = new o61(rxbVar, activity, true);
        o61Var2.f();
        o61Var2.e();
        o61Var2.i(fi6.a0(null, null, 2131749092, t), false, true);
        o61Var2.setOnClickListener(new og5(this, (byte) 10));
        linearLayout.addView(o61Var2, x2f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        ag9 ag9Var = this.j1;
        int i2 = this.s0;
        ag9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public ek5(Context context, rxb rxbVar, y0 y0Var) {
        super(context, null, false, false, rxbVar);
        rxb rxbVar2;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new oa6(context, context), x2f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        xyb.s(imageView, vxb.g6, null, PorterDuff.Mode.SRC_IN);
        int i = vxb.c6;
        imageView.setBackground(vxb.c0(vxb.u0(i, rxbVar), 1, -1));
        imageView.setContentDescription(fi6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ek5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ek5 ek5Var = this.b;
                switch (b) {
                    case 0:
                        ek5Var.dismiss();
                        return;
                    default:
                        ek5Var.dismiss();
                        v11.u(ek5Var.getContext(), fi6.M0(2131746260, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, x2f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(fi6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            xyb.s(imageView2, vxb.l5, null, PorterDuff.Mode.SRC_ATOP);
            tv9 c0 = vxb.c0(vxb.v0(null, i, false), 1, -1);
            tyb M = xyb.M(i);
            imageView2.setBackground(c0);
            xyb.j(imageView2, c0, null, M, null);
            rxbVar2 = rxbVar;
            imageView2.setOnClickListener(new wg(this, y0Var, rxbVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, x2f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            rxbVar2 = rxbVar;
        }
        linearLayout.addView(frameLayout, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131754335, null));
        textView.setTypeface(bm.o());
        xyb.X(textView, vxb.A6, rxbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, x2f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = fi6.M0(2131754337, null);
        int i2 = vxb.k6;
        linearLayout.addView(new e09(this, context, 2131230864, fi6.M0(2131754336, null), bm.Q2(M0, i2, 0, new Runnable(this) {
            public final ek5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ek5 ek5Var = this.b;
                switch (b) {
                    case 0:
                        ek5Var.dismiss();
                        v11.u(ek5Var.getContext(), fi6.M0(2131746425, null));
                        return;
                    default:
                        ek5Var.dismiss();
                        v11.u(ek5Var.getContext(), fi6.M0(2131746260, null));
                        return;
                }
            }
        }, null)), x2f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new e09(this, context, 2131230866, fi6.M0(2131754338, null), fi6.M0(2131754339, null)), x2f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new e09(this, context, 2131230865, fi6.M0(2131754340, null), bm.Q2(fi6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final ek5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ek5 ek5Var = this.b;
                switch (b) {
                    case 0:
                        ek5Var.dismiss();
                        v11.u(ek5Var.getContext(), fi6.M0(2131746425, null));
                        return;
                    default:
                        ek5Var.dismiss();
                        v11.u(ek5Var.getContext(), fi6.M0(2131746260, null));
                        return;
                }
            }
        }, null)), x2f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        jn9 jn9Var = new jn9(context, rxbVar2, fArr);
        o61 i3 = c4c.i(24, rxbVar2, context, true);
        i3.i(fi6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final ek5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ek5 ek5Var = this.b;
                switch (b) {
                    case 0:
                        ek5Var.dismiss();
                        return;
                    default:
                        ek5Var.dismiss();
                        v11.u(ek5Var.getContext(), fi6.M0(2131746260, null));
                        return;
                }
            }
        });
        jn9Var.addView(i3, x2f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        jn9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(jn9Var, x2f.e(-1, 84, 87));
        ag9 ag9Var = this.j1;
        ag9Var.setPadding(ag9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(76.0f));
        this.j1.setClipToPadding(false);
        ra8 ra8Var = new ra8(this, fArr, jn9Var, (byte) 29);
        this.j1.k(new wo7(ra8Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new bm1(ra8Var, (byte) 8));
        this.Q1.O(false);
    }
}
