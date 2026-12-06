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
public final class gi5 extends rz0 {
    public final byte O1 = 2;
    public final LinearLayout P1;
    public hhc Q1;

    public gi5(Activity activity, nvb nvbVar, b4a b4aVar) {
        super(activity, null, false, false, nvbVar);
        int i;
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = svb.Di;
        paint.setColor(svb.w0(i2, nvbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(ul.M(6.0f) + this.s0, 0, ul.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = svb.K(ul.M(80.0f), svb.w0(i2, nvbVar));
        mwb M = qwb.M(i2);
        imageView.setBackground(K);
        qwb.j(imageView, K, M, null, nvbVar);
        frameLayout.addView(imageView, n0f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(fg6.M0(2131745498, null));
        textView.setTypeface(ul.o());
        int i3 = svb.G6;
        qwb.X(textView, i3, nvbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, n0f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(fg6.M0(2131745499, null));
        qwb.X(textView2, i3, nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, n0f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new gy8(this, activity, 2131231867, fg6.M0(2131745506, null), (CharSequence) fg6.M0(2131745507, null)), n0f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = uic.h(this.a).p();
        String M0 = fg6.M0(2131745503, null);
        if (p) {
            i = 2131745504;
        } else {
            i = 2131745505;
        }
        linearLayout.addView(new gy8(this, activity, 2131231814, M0, (CharSequence) ul.F2(ul.P2(fg6.M0(i, null), -1, 0, new jw6(this, p, b4aVar, (byte) 22), null), true)), n0f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        qwb.h(svb.d7, nvbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(ul.M(24.0f), ul.M(20.0f), ul.M(24.0f), ul.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(fg6.M0(2131745500, null));
        textView3.setTypeface(ul.o());
        qwb.X(textView3, i3, nvbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, n0f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder I2 = ul.I2(ul.U2(fg6.M0(2131745501, null)), ul.F2(ul.P2(fg6.M0(2131745502, null), -1, 0, new lx9(this, (byte) 4), null), true), "%1$s");
        db6 db6Var = new db6(activity, null);
        db6Var.setText(I2);
        qwb.X(db6Var, i3, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setGravity(1);
        db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
        linearLayout.addView(db6Var, n0f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(textView4, svb.Hi, nvbVar);
        textView4.setTypeface(ul.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(fg6.M0(2131745497, null));
        kg0 e = jvb.e(svb.w0(i2, nvbVar), 24.0f);
        mwb M2 = qwb.M(i2);
        mwb e2 = qwb.e(i2);
        textView4.setBackground(e);
        qwb.j(textView4, e, M2, e2, nvbVar);
        textView4.setOnClickListener(new gu8(this, (byte) 15));
        linearLayout.addView(textView4, n0f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static fy8 T0(Activity activity, TLObject tLObject, int i) {
        fy8 fy8Var = new fy8(activity);
        fy8Var.setRoundRadius(i / 2);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        fy8Var.setImageDrawable(uc0Var);
        fy8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return fy8Var;
    }

    public static gi5 U0(Context context, e eVar, nvb nvbVar, y0 y0Var) {
        gi5 gi5Var = new gi5(context, nvbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(gi5Var);
            }
            return gi5Var;
        }
        gi5Var.show();
        return gi5Var;
    }

    public static void V0(gw1 gw1Var, nvb nvbVar, Context context) {
        U0(context, gw1Var, nvbVar, null);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        switch (this.O1) {
            case 0:
                hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new ox4(this, (byte) 10), this.H0);
                this.Q1 = hhcVar;
                hhcVar.r = false;
                return hhcVar;
            case 1:
                hhc hhcVar2 = new hhc(ce9Var, getContext(), this.a, 0, true, new hp8(this, (byte) 12), this.H0);
                this.Q1 = hhcVar2;
                return hhcVar2;
            case 2:
                hhc hhcVar3 = new hhc(ce9Var, getContext(), this.a, 0, true, new hp8(this, (byte) 17), this.H0);
                this.Q1 = hhcVar3;
                return hhcVar3;
            default:
                n94 n94Var = new n94(ce9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = n94Var;
                return n94Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return fg6.M0(2131754939, null);
            case 2:
                return fg6.M0(2131754939, null);
            default:
                return fg6.M0(2131750818, null);
        }
    }

    public gi5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        F();
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        h6b h6bVar = new h6b(context, 70, 0);
        frameLayout.addView(h6bVar, n0f.c(-1.0f, -1));
        ow4 ow4Var = new ow4(context, 1, 2);
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        ow4Var.setStarParticlesView(h6bVar);
        frameLayout.addView(ow4Var, n0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ow4Var.setPaused(false);
        linearLayout.addView(frameLayout, n0f.c(150.0f, -1));
        TextView textView = new TextView(context);
        gu2.s(textView, 1, 20.0f);
        int i2 = svb.j5;
        qwb.X(textView, i2, this.H0);
        to9.q(textView, 17, null, 2131750818);
        TextView m = er8.m(linearLayout, textView, n0f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        qwb.X(m, i2, this.H0);
        to9.q(m, 17, null, 2131750817);
        linearLayout.addView(m, n0f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        g61 g61Var = new g61(this.H0, context, true);
        g61Var.i(fg6.M0(2131750827, null), false, true);
        g61Var.setOnClickListener(new qj3(this, (byte) 9));
        frameLayout2.addView(g61Var, n0f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        qwb.h(svb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, n0f.e(-1, -2, 87));
        ((n94) this.Q1).O(false);
    }

    public gi5(Activity activity, nvb nvbVar, TLRPC.User user, TLObject tLObject, df2 df2Var) {
        super(activity, null, false, false, 1, nvbVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        fy8 T0 = T0(activity, user, ul.M(60.0f));
        fy8 T02 = T0(activity, tLObject, ul.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232064);
        qwb.s(imageView, svb.z6, nvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, n0f.o(60, 60));
        linearLayout2.addView(imageView, n0f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, n0f.o(60, 60));
        frameLayout.addView(linearLayout2, n0f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, n0f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setText(fg6.M0(2131749116, null));
        textView.setTextSize(1, 20.0f);
        int i = svb.G6;
        qwb.X(textView, i, nvbVar);
        linearLayout.addView(textView, n0f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = ai3.t(user);
        String t2 = ai3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        to9.r(null, null, 2131749117, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, i, nvbVar);
        textView2.setLineSpacing(ul.M(2.66f), 1.0f);
        linearLayout.addView(textView2, n0f.t(-1, -2, 17, 24, 0, 24, 29));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.f();
        g61Var.i(fg6.a0(null, null, 2131749115, t2), false, true);
        g61Var.setOnClickListener(new og3(this, df2Var, (byte) 27));
        linearLayout.addView(g61Var, n0f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        g61 g61Var2 = new g61(nvbVar, activity, true);
        g61Var2.f();
        g61Var2.e();
        g61Var2.i(fg6.a0(null, null, 2131749118, t), false, true);
        g61Var2.setOnClickListener(new bf5(this, (byte) 7));
        linearLayout.addView(g61Var2, n0f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        ce9 ce9Var = this.j1;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public gi5(Context context, nvb nvbVar, y0 y0Var) {
        super(context, null, false, false, nvbVar);
        nvb nvbVar2;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(ul.M(6.0f) + this.s0, 0, ul.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new o86(context, context), n0f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        qwb.s(imageView, svb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = svb.i6;
        imageView.setBackground(svb.f0(svb.w0(i, nvbVar), 1, -1));
        imageView.setContentDescription(fg6.M0(2131751999, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final gi5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gi5 gi5Var = this.b;
                switch (b) {
                    case 0:
                        gi5Var.dismiss();
                        return;
                    default:
                        gi5Var.dismiss();
                        q11.u(gi5Var.getContext(), fg6.M0(2131746293, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, n0f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(fg6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            qwb.s(imageView2, svb.r5, null, PorterDuff.Mode.SRC_ATOP);
            kg0 f0 = svb.f0(svb.x0(null, i, false), 1, -1);
            mwb M = qwb.M(i);
            imageView2.setBackground(f0);
            qwb.j(imageView2, f0, null, M, null);
            nvbVar2 = nvbVar;
            imageView2.setOnClickListener(new qg(this, y0Var, nvbVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, n0f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            nvbVar2 = nvbVar;
        }
        linearLayout.addView(frameLayout, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131754335, null));
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, nvbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, n0f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = fg6.M0(2131754337, null);
        int i2 = svb.q6;
        linearLayout.addView(new gy8(this, context, 2131230864, fg6.M0(2131754336, null), ul.P2(M0, i2, 0, new Runnable(this) {
            public final gi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gi5 gi5Var = this.b;
                switch (b) {
                    case 0:
                        gi5Var.dismiss();
                        q11.u(gi5Var.getContext(), fg6.M0(2131746458, null));
                        return;
                    default:
                        gi5Var.dismiss();
                        q11.u(gi5Var.getContext(), fg6.M0(2131746293, null));
                        return;
                }
            }
        }, null)), n0f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new gy8(this, context, 2131230866, fg6.M0(2131754338, null), fg6.M0(2131754339, null)), n0f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new gy8(this, context, 2131230865, fg6.M0(2131754340, null), ul.P2(fg6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final gi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gi5 gi5Var = this.b;
                switch (b) {
                    case 0:
                        gi5Var.dismiss();
                        q11.u(gi5Var.getContext(), fg6.M0(2131746458, null));
                        return;
                    default:
                        gi5Var.dismiss();
                        q11.u(gi5Var.getContext(), fg6.M0(2131746293, null));
                        return;
                }
            }
        }, null)), n0f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        tl9 tl9Var = new tl9(context, nvbVar2, fArr);
        g61 i3 = pvb.i(24, nvbVar2, context, true);
        i3.i(fg6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final gi5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gi5 gi5Var = this.b;
                switch (b) {
                    case 0:
                        gi5Var.dismiss();
                        return;
                    default:
                        gi5Var.dismiss();
                        q11.u(gi5Var.getContext(), fg6.M0(2131746293, null));
                        return;
                }
            }
        });
        tl9Var.addView(i3, n0f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        tl9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(tl9Var, n0f.e(-1, 84, 87));
        ce9 ce9Var = this.j1;
        ce9Var.setPadding(ce9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), ul.M(76.0f));
        this.j1.setClipToPadding(false);
        ic8 ic8Var = new ic8(this, fArr, tl9Var, (byte) 26);
        this.j1.j(new wr7(ic8Var, (byte) 16));
        this.j1.addOnLayoutChangeListener(new wl1(ic8Var, (byte) 7));
        this.Q1.O(false);
    }
}
