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
public final class ai5 extends mz0 {
    public final byte O1 = 0;
    public final LinearLayout P1;
    public ahc Q1;

    public ai5(Activity activity, hvb hvbVar, r3a r3aVar) {
        super(activity, null, false, false, hvbVar);
        int i;
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = lvb.Fi;
        paint.setColor(lvb.v0(i2, hvbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = lvb.K(pl.M(80.0f), lvb.v0(i2, hvbVar));
        fwb M = jwb.M(i2);
        imageView.setBackground(K);
        jwb.j(imageView, K, M, null, hvbVar);
        frameLayout.addView(imageView, j0f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(ag6.M0(2131745497, null));
        textView.setTypeface(pl.o());
        int i3 = lvb.G6;
        jwb.X(textView, i3, hvbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, j0f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(ag6.M0(2131745498, null));
        jwb.X(textView2, i3, hvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, j0f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new yx8(this, activity, 2131231867, ag6.M0(2131745505, null), (CharSequence) ag6.M0(2131745506, null)), j0f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = nic.h(this.a).p();
        String M0 = ag6.M0(2131745502, null);
        if (p) {
            i = 2131745503;
        } else {
            i = 2131745504;
        }
        linearLayout.addView(new yx8(this, activity, 2131231814, M0, (CharSequence) pl.F2(pl.P2(ag6.M0(i, null), -1, 0, new dw6(this, p, r3aVar, (byte) 21), null), true)), j0f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        jwb.h(lvb.d7, hvbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(pl.M(24.0f), pl.M(20.0f), pl.M(24.0f), pl.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(ag6.M0(2131745499, null));
        textView3.setTypeface(pl.o());
        jwb.X(textView3, i3, hvbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, j0f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder I2 = pl.I2(pl.U2(ag6.M0(2131745500, null)), pl.F2(pl.P2(ag6.M0(2131745501, null), -1, 0, new ax9(this, (byte) 4), null), true), "%1$s");
        ya6 ya6Var = new ya6(activity, null);
        ya6Var.setText(I2);
        jwb.X(ya6Var, i3, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setGravity(1);
        ya6Var.setLineSpacing(pl.M(2.0f), 1.0f);
        linearLayout.addView(ya6Var, j0f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(textView4, lvb.Ji, hvbVar);
        textView4.setTypeface(pl.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(ag6.M0(2131745496, null));
        fg0 e = dvb.e(lvb.v0(i2, hvbVar), 24.0f);
        fwb M2 = jwb.M(i2);
        fwb e2 = jwb.e(i2);
        textView4.setBackground(e);
        jwb.j(textView4, e, M2, e2, hvbVar);
        textView4.setOnClickListener(new au8(this, (byte) 15));
        linearLayout.addView(textView4, j0f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static xx8 T0(Activity activity, TLObject tLObject, int i) {
        xx8 xx8Var = new xx8(activity);
        xx8Var.setRoundRadius(i / 2);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        xx8Var.setImageDrawable(pc0Var);
        xx8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return xx8Var;
    }

    public static ai5 U0(Context context, e eVar, hvb hvbVar, y0 y0Var) {
        ai5 ai5Var = new ai5(context, hvbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(ai5Var);
            }
            return ai5Var;
        }
        ai5Var.show();
        return ai5Var;
    }

    public static void V0(bw1 bw1Var, hvb hvbVar, Context context) {
        U0(context, bw1Var, hvbVar, null);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        switch (this.O1) {
            case 0:
                ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new ix4(this, (byte) 10), this.H0);
                this.Q1 = ahcVar;
                ahcVar.r = false;
                return ahcVar;
            case 1:
                ahc ahcVar2 = new ahc(td9Var, getContext(), this.a, 0, true, new zo8(this, (byte) 12), this.H0);
                this.Q1 = ahcVar2;
                return ahcVar2;
            case 2:
                ahc ahcVar3 = new ahc(td9Var, getContext(), this.a, 0, true, new zo8(this, (byte) 17), this.H0);
                this.Q1 = ahcVar3;
                return ahcVar3;
            default:
                j94 j94Var = new j94(td9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 28), this.H0, (byte) 0);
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
                return ag6.M0(2131754939, null);
            case 2:
                return ag6.M0(2131754939, null);
            default:
                return ag6.M0(2131750817, null);
        }
    }

    public ai5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        F();
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        y5b y5bVar = new y5b(context, 70, 0);
        frameLayout.addView(y5bVar, j0f.c(-1.0f, -1));
        jw4 jw4Var = new jw4(context, 1, 2);
        zv4 zv4Var = jw4Var.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        jw4Var.setStarParticlesView(y5bVar);
        frameLayout.addView(jw4Var, j0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        jw4Var.setPaused(false);
        linearLayout.addView(frameLayout, j0f.c(150.0f, -1));
        TextView textView = new TextView(context);
        zt2.s(textView, 1, 20.0f);
        int i2 = lvb.j5;
        jwb.X(textView, i2, this.H0);
        io9.p(textView, 17, null, 2131750817);
        TextView m = xq8.m(linearLayout, textView, j0f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        jwb.X(m, i2, this.H0);
        io9.p(m, 17, null, 2131750816);
        linearLayout.addView(m, j0f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        b61 b61Var = new b61(this.H0, context, true);
        b61Var.i(ag6.M0(2131750826, null), false, true);
        b61Var.setOnClickListener(new kj3(this, (byte) 9));
        frameLayout2.addView(b61Var, j0f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        jwb.h(lvb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, j0f.e(-1, -2, 87));
        ((j94) this.Q1).O(false);
    }

    public ai5(Activity activity, hvb hvbVar, TLRPC.User user, TLObject tLObject, ye2 ye2Var) {
        super(activity, null, false, false, 1, hvbVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        xx8 T0 = T0(activity, user, pl.M(60.0f));
        xx8 T02 = T0(activity, tLObject, pl.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232064);
        jwb.s(imageView, lvb.z6, hvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, j0f.o(60, 60));
        linearLayout2.addView(imageView, j0f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, j0f.o(60, 60));
        frameLayout.addView(linearLayout2, j0f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, j0f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setText(ag6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = lvb.G6;
        jwb.X(textView, i, hvbVar);
        linearLayout.addView(textView, j0f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = uh3.t(user);
        String t2 = uh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        io9.q(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, i, hvbVar);
        textView2.setLineSpacing(pl.M(2.66f), 1.0f);
        linearLayout.addView(textView2, j0f.t(-1, -2, 17, 24, 0, 24, 29));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.f();
        b61Var.i(ag6.a0(null, null, 2131749114, t2), false, true);
        b61Var.setOnClickListener(new ig3(this, ye2Var, (byte) 27));
        linearLayout.addView(b61Var, j0f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        b61 b61Var2 = new b61(hvbVar, activity, true);
        b61Var2.f();
        b61Var2.e();
        b61Var2.i(ag6.a0(null, null, 2131749117, t), false, true);
        b61Var2.setOnClickListener(new ve5(this, (byte) 7));
        linearLayout.addView(b61Var2, j0f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        td9 td9Var = this.j1;
        int i2 = this.s0;
        td9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public ai5(Context context, hvb hvbVar, y0 y0Var) {
        super(context, null, false, false, hvbVar);
        hvb hvbVar2;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new j86(context, context), j0f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        jwb.s(imageView, lvb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = lvb.i6;
        imageView.setBackground(lvb.f0(lvb.v0(i, hvbVar), 1, -1));
        imageView.setContentDescription(ag6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ai5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ai5 ai5Var = this.b;
                switch (b) {
                    case 0:
                        ai5Var.dismiss();
                        return;
                    default:
                        ai5Var.dismiss();
                        l11.u(ai5Var.getContext(), ag6.M0(2131746292, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, j0f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(ag6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            jwb.s(imageView2, lvb.r5, null, PorterDuff.Mode.SRC_ATOP);
            fg0 f0 = lvb.f0(lvb.w0(null, i, false), 1, -1);
            fwb M = jwb.M(i);
            imageView2.setBackground(f0);
            jwb.j(imageView2, f0, null, M, null);
            hvbVar2 = hvbVar;
            imageView2.setOnClickListener(new kg(this, y0Var, hvbVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, j0f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            hvbVar2 = hvbVar;
        }
        linearLayout.addView(frameLayout, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131754335, null));
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, hvbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, j0f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = ag6.M0(2131754337, null);
        int i2 = lvb.q6;
        linearLayout.addView(new yx8(this, context, 2131230864, ag6.M0(2131754336, null), pl.P2(M0, i2, 0, new Runnable(this) {
            public final ai5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ai5 ai5Var = this.b;
                switch (b) {
                    case 0:
                        ai5Var.dismiss();
                        l11.u(ai5Var.getContext(), ag6.M0(2131746457, null));
                        return;
                    default:
                        ai5Var.dismiss();
                        l11.u(ai5Var.getContext(), ag6.M0(2131746292, null));
                        return;
                }
            }
        }, null)), j0f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new yx8(this, context, 2131230866, ag6.M0(2131754338, null), ag6.M0(2131754339, null)), j0f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new yx8(this, context, 2131230865, ag6.M0(2131754340, null), pl.P2(ag6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final ai5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ai5 ai5Var = this.b;
                switch (b) {
                    case 0:
                        ai5Var.dismiss();
                        l11.u(ai5Var.getContext(), ag6.M0(2131746457, null));
                        return;
                    default:
                        ai5Var.dismiss();
                        l11.u(ai5Var.getContext(), ag6.M0(2131746292, null));
                        return;
                }
            }
        }, null)), j0f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        il9 il9Var = new il9(context, hvbVar2, fArr);
        b61 i3 = wub.i(24, hvbVar2, context, true);
        i3.i(ag6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final ai5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ai5 ai5Var = this.b;
                switch (b) {
                    case 0:
                        ai5Var.dismiss();
                        return;
                    default:
                        ai5Var.dismiss();
                        l11.u(ai5Var.getContext(), ag6.M0(2131746292, null));
                        return;
                }
            }
        });
        il9Var.addView(i3, j0f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        il9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(il9Var, j0f.e(-1, 84, 87));
        td9 td9Var = this.j1;
        td9Var.setPadding(td9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), pl.M(76.0f));
        this.j1.setClipToPadding(false);
        bc8 bc8Var = new bc8(this, fArr, il9Var, (byte) 26);
        this.j1.j(new qr7(bc8Var, (byte) 16));
        this.j1.addOnLayoutChangeListener(new ql1(bc8Var, (byte) 7));
        this.Q1.O(false);
    }
}
