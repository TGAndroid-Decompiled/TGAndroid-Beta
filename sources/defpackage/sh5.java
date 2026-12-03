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
public final class sh5 extends mz0 {
    public final byte O1 = 0;
    public final LinearLayout P1;
    public lfc Q1;

    public sh5(Activity activity, stb stbVar, zo9 zo9Var) {
        super(activity, null, false, false, stbVar);
        int i;
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = wtb.Fi;
        paint.setColor(wtb.v0(i2, stbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = wtb.K(pl.M(80.0f), wtb.v0(i2, stbVar));
        qub M = uub.M(i2);
        imageView.setBackground(K);
        uub.j(imageView, K, M, null, stbVar);
        frameLayout.addView(imageView, sye.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(qf6.M0(2131745538, null));
        textView.setTypeface(pl.o());
        int i3 = wtb.G6;
        uub.X(textView, i3, stbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(qf6.M0(2131745539, null));
        uub.X(textView2, i3, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, sye.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new sw8(this, activity, 2131231867, qf6.M0(2131745546, null), (CharSequence) qf6.M0(2131745547, null)), sye.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = ygc.h(this.a).p();
        String M0 = qf6.M0(2131745543, null);
        if (p) {
            i = 2131745544;
        } else {
            i = 2131745545;
        }
        linearLayout.addView(new sw8(this, activity, 2131231814, M0, (CharSequence) pl.F2(pl.P2(qf6.M0(i, null), -1, 0, new tv6(this, p, zo9Var, (byte) 21), null), true)), sye.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        uub.h(wtb.d7, stbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(pl.M(24.0f), pl.M(20.0f), pl.M(24.0f), pl.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(qf6.M0(2131745540, null));
        textView3.setTypeface(pl.o());
        uub.X(textView3, i3, stbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, sye.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder I2 = pl.I2(pl.U2(qf6.M0(2131745541, null)), pl.F2(pl.P2(qf6.M0(2131745542, null), -1, 0, new d1a(this, (byte) 0), null), true), "%1$s");
        oa6 oa6Var = new oa6(activity, null);
        oa6Var.setText(I2);
        uub.X(oa6Var, i3, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setGravity(1);
        oa6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        linearLayout.addView(oa6Var, sye.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(textView4, wtb.Ji, stbVar);
        textView4.setTypeface(pl.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(qf6.M0(2131745537, null));
        fg0 e = otb.e(wtb.v0(i2, stbVar), 24.0f);
        qub M2 = uub.M(i2);
        qub e2 = uub.e(i2);
        textView4.setBackground(e);
        uub.j(textView4, e, M2, e2, stbVar);
        textView4.setOnClickListener(new xs8(this, (byte) 14));
        linearLayout.addView(textView4, sye.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static rw8 T0(Activity activity, TLObject tLObject, int i) {
        rw8 rw8Var = new rw8(activity);
        rw8Var.setRoundRadius(i / 2);
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.k(tLObject);
        rw8Var.setImageDrawable(pc0Var);
        rw8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return rw8Var;
    }

    public static sh5 U0(Context context, e eVar, stb stbVar, y0 y0Var) {
        sh5 sh5Var = new sh5(context, stbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(sh5Var);
            }
            return sh5Var;
        }
        sh5Var.show();
        return sh5Var;
    }

    public static void V0(cw1 cw1Var, stb stbVar, Context context) {
        U0(context, cw1Var, stbVar, null);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        switch (this.O1) {
            case 0:
                lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new ax4(this, (byte) 10), this.H0);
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
                k94 k94Var = new k94(mc9Var, getContext(), this.a, 0, true, new ca2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = k94Var;
                return k94Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return qf6.M0(2131754939, null);
            case 2:
                return qf6.M0(2131754939, null);
            default:
                return qf6.M0(2131750817, null);
        }
    }

    public sh5(Context context) {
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
        frameLayout.addView(m4bVar, sye.c(-1.0f, -1));
        bw4 bw4Var = new bw4(context, 1, 2);
        rv4 rv4Var = bw4Var.b;
        rv4Var.z = wtb.Wk;
        rv4Var.A = wtb.Xk;
        rv4Var.b();
        bw4Var.setStarParticlesView(m4bVar);
        frameLayout.addView(bw4Var, sye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        bw4Var.setPaused(false);
        linearLayout.addView(frameLayout, sye.c(150.0f, -1));
        TextView textView = new TextView(context);
        zt2.s(textView, 1, 20.0f);
        int i2 = wtb.j5;
        uub.X(textView, i2, this.H0);
        ep9.p(textView, 17, null, 2131750817);
        TextView m = op8.m(linearLayout, textView, sye.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        uub.X(m, i2, this.H0);
        ep9.p(m, 17, null, 2131750816);
        linearLayout.addView(m, sye.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        b61 b61Var = new b61(this.H0, context, true);
        b61Var.i(qf6.M0(2131750826, null), false, true);
        b61Var.setOnClickListener(new lj3(this, (byte) 9));
        frameLayout2.addView(b61Var, sye.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        uub.h(wtb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, sye.e(-1, -2, 87));
        ((k94) this.Q1).O(false);
    }

    public sh5(Activity activity, stb stbVar, TLRPC.User user, TLObject tLObject, ze2 ze2Var) {
        super(activity, null, false, false, 1, stbVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        rw8 T0 = T0(activity, user, pl.M(60.0f));
        rw8 T02 = T0(activity, tLObject, pl.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232064);
        uub.s(imageView, wtb.z6, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, sye.o(60, 60));
        linearLayout2.addView(imageView, sye.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, sye.o(60, 60));
        frameLayout.addView(linearLayout2, sye.e(-2, -2, 17));
        linearLayout.addView(frameLayout, sye.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setText(qf6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = wtb.G6;
        uub.X(textView, i, stbVar);
        linearLayout.addView(textView, sye.t(-1, -2, 17, 20, 0, 20, 6));
        String t = vh3.t(user);
        String t2 = vh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ep9.q(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, i, stbVar);
        textView2.setLineSpacing(pl.M(2.66f), 1.0f);
        linearLayout.addView(textView2, sye.t(-1, -2, 17, 24, 0, 24, 29));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.f();
        b61Var.i(qf6.a0(null, null, 2131749114, t2), false, true);
        b61Var.setOnClickListener(new jg3(this, ze2Var, (byte) 26));
        linearLayout.addView(b61Var, sye.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        b61 b61Var2 = new b61(stbVar, activity, true);
        b61Var2.f();
        b61Var2.e();
        b61Var2.i(qf6.a0(null, null, 2131749117, t), false, true);
        b61Var2.setOnClickListener(new oe5(this, (byte) 7));
        linearLayout.addView(b61Var2, sye.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        mc9 mc9Var = this.j1;
        int i2 = this.s0;
        mc9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public sh5(Context context, stb stbVar, y0 y0Var) {
        super(context, null, false, false, stbVar);
        stb stbVar2;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new z76(context, context), sye.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        uub.s(imageView, wtb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = wtb.i6;
        imageView.setBackground(wtb.f0(wtb.v0(i, stbVar), 1, -1));
        imageView.setContentDescription(qf6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final sh5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sh5 sh5Var = this.b;
                switch (b) {
                    case 0:
                        sh5Var.dismiss();
                        return;
                    default:
                        sh5Var.dismiss();
                        l11.u(sh5Var.getContext(), qf6.M0(2131746332, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, sye.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(qf6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            uub.s(imageView2, wtb.r5, null, PorterDuff.Mode.SRC_ATOP);
            fg0 f0 = wtb.f0(wtb.w0(null, i, false), 1, -1);
            qub M = uub.M(i);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M, null);
            stbVar2 = stbVar;
            imageView2.setOnClickListener(new kg(this, y0Var, stbVar, imageView2, (byte) 16));
            frameLayout.addView(imageView2, sye.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            stbVar2 = stbVar;
        }
        linearLayout.addView(frameLayout, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131754335, null));
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, stbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = qf6.M0(2131754337, null);
        int i2 = wtb.q6;
        linearLayout.addView(new sw8(this, context, 2131230864, qf6.M0(2131754336, null), pl.P2(M0, i2, 0, new Runnable(this) {
            public final sh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sh5 sh5Var = this.b;
                switch (b) {
                    case 0:
                        sh5Var.dismiss();
                        l11.u(sh5Var.getContext(), qf6.M0(2131746497, null));
                        return;
                    default:
                        sh5Var.dismiss();
                        l11.u(sh5Var.getContext(), qf6.M0(2131746332, null));
                        return;
                }
            }
        }, null)), sye.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new sw8(this, context, 2131230866, qf6.M0(2131754338, null), qf6.M0(2131754339, null)), sye.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new sw8(this, context, 2131230865, qf6.M0(2131754340, null), pl.P2(qf6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final sh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sh5 sh5Var = this.b;
                switch (b) {
                    case 0:
                        sh5Var.dismiss();
                        l11.u(sh5Var.getContext(), qf6.M0(2131746497, null));
                        return;
                    default:
                        sh5Var.dismiss();
                        l11.u(sh5Var.getContext(), qf6.M0(2131746332, null));
                        return;
                }
            }
        }, null)), sye.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        ck9 ck9Var = new ck9(context, stbVar2, fArr);
        b61 i3 = zzb.i(24, stbVar2, context, true);
        i3.i(qf6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final sh5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sh5 sh5Var = this.b;
                switch (b) {
                    case 0:
                        sh5Var.dismiss();
                        return;
                    default:
                        sh5Var.dismiss();
                        l11.u(sh5Var.getContext(), qf6.M0(2131746332, null));
                        return;
                }
            }
        });
        ck9Var.addView(i3, sye.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        ck9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(ck9Var, sye.e(-1, 84, 87));
        mc9 mc9Var = this.j1;
        mc9Var.setPadding(mc9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), pl.M(76.0f));
        this.j1.setClipToPadding(false);
        bb8 bb8Var = new bb8(this, fArr, ck9Var, (byte) 25);
        this.j1.j(new mu7(bb8Var, (byte) 15));
        this.j1.addOnLayoutChangeListener(new rl1(bb8Var, (byte) 7));
        this.Q1.O(false);
    }
}
