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
public final class rh5 extends lz0 {
    public final byte O1 = 2;
    public final LinearLayout P1;
    public lfc Q1;

    public rh5(Activity activity, stb stbVar, ap9 ap9Var) {
        super(activity, null, false, false, stbVar);
        int i;
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = xtb.Fi;
        paint.setColor(xtb.v0(i2, stbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = xtb.K(ol.M(80.0f), xtb.v0(i2, stbVar));
        rub M = vub.M(i2);
        imageView.setBackground(K);
        vub.j(imageView, K, M, null, stbVar);
        frameLayout.addView(imageView, tye.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(pf6.M0(2131745540, null));
        textView.setTypeface(ol.o());
        int i3 = xtb.G6;
        vub.X(textView, i3, stbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, tye.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(pf6.M0(2131745541, null));
        vub.X(textView2, i3, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, tye.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new sw8(this, activity, 2131231867, pf6.M0(2131745548, null), (CharSequence) pf6.M0(2131745549, null)), tye.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = ygc.h(this.a).p();
        String M0 = pf6.M0(2131745545, null);
        if (p) {
            i = 2131745546;
        } else {
            i = 2131745547;
        }
        linearLayout.addView(new sw8(this, activity, 2131231814, M0, (CharSequence) ol.E2(ol.O2(pf6.M0(i, null), -1, 0, new sv6(this, p, ap9Var, (byte) 21), null), true)), tye.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        vub.h(xtb.d7, stbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(ol.M(24.0f), ol.M(20.0f), ol.M(24.0f), ol.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(pf6.M0(2131745542, null));
        textView3.setTypeface(ol.o());
        vub.X(textView3, i3, stbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, tye.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder H2 = ol.H2(ol.T2(pf6.M0(2131745543, null)), ol.E2(ol.O2(pf6.M0(2131745544, null), -1, 0, new ua9(this, (byte) 29), null), true), "%1$s");
        na6 na6Var = new na6(activity, null);
        na6Var.setText(H2);
        vub.X(na6Var, i3, stbVar);
        vub.G(na6Var, xtb.Xc, stbVar);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setGravity(1);
        na6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        linearLayout.addView(na6Var, tye.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        vub.X(textView4, xtb.Ji, stbVar);
        textView4.setTypeface(ol.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(pf6.M0(2131745539, null));
        eg0 e = otb.e(xtb.v0(i2, stbVar), 24.0f);
        rub M2 = vub.M(i2);
        rub e2 = vub.e(i2);
        textView4.setBackground(e);
        vub.j(textView4, e, M2, e2, stbVar);
        textView4.setOnClickListener(new xs8(this, (byte) 14));
        linearLayout.addView(textView4, tye.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static rw8 T0(Activity activity, TLObject tLObject, int i) {
        rw8 rw8Var = new rw8(activity);
        rw8Var.setRoundRadius(i / 2);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.k(tLObject);
        rw8Var.setImageDrawable(oc0Var);
        rw8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return rw8Var;
    }

    public static rh5 U0(Context context, e eVar, stb stbVar, y0 y0Var) {
        rh5 rh5Var = new rh5(context, stbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(rh5Var);
            }
            return rh5Var;
        }
        rh5Var.show();
        return rh5Var;
    }

    public static void V0(bw1 bw1Var, stb stbVar, Context context) {
        U0(context, bw1Var, stbVar, null);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        switch (this.O1) {
            case 0:
                lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new zw4(this, (byte) 10), this.H0);
                this.Q1 = lfcVar;
                lfcVar.r = false;
                return lfcVar;
            case 1:
                lfc lfcVar2 = new lfc(mc9Var, getContext(), this.a, 0, true, new rn8(this, (byte) 11), this.H0);
                this.Q1 = lfcVar2;
                return lfcVar2;
            case 2:
                lfc lfcVar3 = new lfc(mc9Var, getContext(), this.a, 0, true, new rn8(this, (byte) 16), this.H0);
                this.Q1 = lfcVar3;
                return lfcVar3;
            default:
                j94 j94Var = new j94(mc9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = j94Var;
                return j94Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return pf6.M0(2131754939, null);
            case 2:
                return pf6.M0(2131754939, null);
            default:
                return pf6.M0(2131750817, null);
        }
    }

    public rh5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        F();
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        m4b m4bVar = new m4b(context, 70, 0);
        frameLayout.addView(m4bVar, tye.c(-1.0f, -1));
        aw4 aw4Var = new aw4(context, 1, 2);
        qv4 qv4Var = aw4Var.b;
        qv4Var.z = xtb.Wk;
        qv4Var.A = xtb.Xk;
        qv4Var.b();
        aw4Var.setStarParticlesView(m4bVar);
        frameLayout.addView(aw4Var, tye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        aw4Var.setPaused(false);
        linearLayout.addView(frameLayout, tye.c(150.0f, -1));
        TextView textView = new TextView(context);
        wt2.t(textView, 1, 20.0f);
        int i2 = xtb.j5;
        vub.X(textView, i2, this.H0);
        dn9.q(textView, 17, null, 2131750817);
        TextView m = op8.m(linearLayout, textView, tye.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        vub.X(m, i2, this.H0);
        dn9.q(m, 17, null, 2131750816);
        linearLayout.addView(m, tye.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        a61 a61Var = new a61(this.H0, context, true);
        a61Var.i(pf6.M0(2131750826, null), false, true);
        a61Var.setOnClickListener(new kj3(this, (byte) 9));
        frameLayout2.addView(a61Var, tye.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        vub.h(xtb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, tye.e(-1, -2, 87));
        ((j94) this.Q1).O(false);
    }

    public rh5(Activity activity, stb stbVar, TLRPC.User user, TLObject tLObject, ye2 ye2Var) {
        super(activity, null, false, false, 1, stbVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        rw8 T0 = T0(activity, user, ol.M(60.0f));
        rw8 T02 = T0(activity, tLObject, ol.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232064);
        vub.s(imageView, xtb.z6, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, tye.o(60, 60));
        linearLayout2.addView(imageView, tye.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, tye.o(60, 60));
        frameLayout.addView(linearLayout2, tye.e(-2, -2, 17));
        linearLayout.addView(frameLayout, tye.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setText(pf6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = xtb.G6;
        vub.X(textView, i, stbVar);
        linearLayout.addView(textView, tye.t(-1, -2, 17, 20, 0, 20, 6));
        String t = uh3.t(user);
        String t2 = uh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        dn9.r(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, i, stbVar);
        textView2.setLineSpacing(ol.M(2.66f), 1.0f);
        linearLayout.addView(textView2, tye.t(-1, -2, 17, 24, 0, 24, 29));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.f();
        a61Var.i(pf6.a0(null, null, 2131749114, t2), false, true);
        a61Var.setOnClickListener(new ig3(this, ye2Var, (byte) 26));
        linearLayout.addView(a61Var, tye.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        a61 a61Var2 = new a61(stbVar, activity, true);
        a61Var2.f();
        a61Var2.e();
        a61Var2.i(pf6.a0(null, null, 2131749117, t), false, true);
        a61Var2.setOnClickListener(new ne5(this, (byte) 7));
        linearLayout.addView(a61Var2, tye.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public rh5(Context context, stb stbVar, y0 y0Var) {
        super(context, null, false, false, stbVar);
        stb stbVar2;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new y76(context, context), tye.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        vub.s(imageView, xtb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = xtb.i6;
        imageView.setBackground(xtb.f0(xtb.v0(i, stbVar), 1, -1));
        imageView.setContentDescription(pf6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final rh5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rh5 rh5Var = this.b;
                switch (b) {
                    case 0:
                        rh5Var.dismiss();
                        return;
                    default:
                        rh5Var.dismiss();
                        k11.u(rh5Var.getContext(), pf6.M0(2131746332, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, tye.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(pf6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            vub.s(imageView2, xtb.r5, null, PorterDuff.Mode.SRC_ATOP);
            eg0 f0 = xtb.f0(xtb.w0(null, i, false), 1, -1);
            rub M = vub.M(i);
            imageView2.setBackground(f0);
            vub.j(imageView2, f0, null, M, null);
            stbVar2 = stbVar;
            imageView2.setOnClickListener(new jg(this, y0Var, stbVar, imageView2, (byte) 16));
            frameLayout.addView(imageView2, tye.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            stbVar2 = stbVar;
        }
        linearLayout.addView(frameLayout, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131754335, null));
        textView.setTypeface(ol.o());
        vub.X(textView, xtb.G6, stbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, tye.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = pf6.M0(2131754337, null);
        int i2 = xtb.q6;
        linearLayout.addView(new sw8(this, context, 2131230864, pf6.M0(2131754336, null), ol.O2(M0, i2, 0, new Runnable(this) {
            public final rh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rh5 rh5Var = this.b;
                switch (b) {
                    case 0:
                        rh5Var.dismiss();
                        k11.u(rh5Var.getContext(), pf6.M0(2131746497, null));
                        return;
                    default:
                        rh5Var.dismiss();
                        k11.u(rh5Var.getContext(), pf6.M0(2131746332, null));
                        return;
                }
            }
        }, null)), tye.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new sw8(this, context, 2131230866, pf6.M0(2131754338, null), pf6.M0(2131754339, null)), tye.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new sw8(this, context, 2131230865, pf6.M0(2131754340, null), ol.O2(pf6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final rh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rh5 rh5Var = this.b;
                switch (b) {
                    case 0:
                        rh5Var.dismiss();
                        k11.u(rh5Var.getContext(), pf6.M0(2131746497, null));
                        return;
                    default:
                        rh5Var.dismiss();
                        k11.u(rh5Var.getContext(), pf6.M0(2131746332, null));
                        return;
                }
            }
        }, null)), tye.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        ck9 ck9Var = new ck9(context, stbVar2, fArr);
        a61 i3 = utb.i(24, stbVar2, context, true);
        i3.i(pf6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final rh5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rh5 rh5Var = this.b;
                switch (b) {
                    case 0:
                        rh5Var.dismiss();
                        return;
                    default:
                        rh5Var.dismiss();
                        k11.u(rh5Var.getContext(), pf6.M0(2131746332, null));
                        return;
                }
            }
        });
        ck9Var.addView(i3, tye.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        ck9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(ck9Var, tye.e(-1, 84, 87));
        mc9 mc9Var = this.j1;
        mc9Var.setPadding(mc9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), ol.M(76.0f));
        this.j1.setClipToPadding(false);
        bb8 bb8Var = new bb8(this, fArr, ck9Var, (byte) 25);
        this.j1.j(new mu7(bb8Var, (byte) 15));
        this.j1.addOnLayoutChangeListener(new ql1(bb8Var, (byte) 6));
        this.Q1.O(false);
    }
}
