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
public final class uk5 extends sz0 {
    public final byte O1 = 2;
    public final LinearLayout P1;
    public jmc Q1;

    public uk5(Activity activity, k0c k0cVar, ay9 ay9Var) {
        super((Context) activity, (e) null, false, false, k0cVar);
        int i;
        F();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = p0c.xi;
        paint.setColor(p0c.u0(i2, k0cVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231609);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = p0c.I(bm.M(80.0f), p0c.u0(i2, k0cVar));
        n1c M = r1c.M(i2);
        imageView.setBackground(I);
        r1c.j(imageView, I, M, null, k0cVar);
        frameLayout.addView(imageView, n6f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(wi6.M0(2131745415, null));
        textView.setTypeface(bm.o());
        int i3 = p0c.A6;
        r1c.X(textView, i3, k0cVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, n6f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(wi6.M0(2131745416, null));
        r1c.X(textView2, i3, k0cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, n6f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new y19(this, activity, 2131231872, wi6.M0(2131745423, null), (CharSequence) wi6.M0(2131745424, null)), n6f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = znc.h(this.a).p();
        String M0 = wi6.M0(2131745420, null);
        if (p) {
            i = 2131745421;
        } else {
            i = 2131745422;
        }
        linearLayout.addView(new y19(this, activity, 2131231819, M0, (CharSequence) bm.H2(bm.R2(wi6.M0(i, null), -1, 0, new kz6(this, p, ay9Var, (byte) 22), null), true)), n6f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        r1c.h(p0c.X6, k0cVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(bm.M(24.0f), bm.M(20.0f), bm.M(24.0f), bm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(wi6.M0(2131745417, null));
        textView3.setTypeface(bm.o());
        r1c.X(textView3, i3, k0cVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, n6f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder K2 = bm.K2(bm.W2(wi6.M0(2131745418, null)), bm.H2(bm.R2(wi6.M0(2131745419, null), -1, 0, new gx9(this, (byte) 11), null), true), "%1$s");
        ud6 ud6Var = new ud6(activity, null);
        ud6Var.setText(K2);
        r1c.X(ud6Var, i3, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(1);
        ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(ud6Var, n6f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(textView4, p0c.Bi, k0cVar);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(wi6.M0(2131745414, null));
        tx9 e = g0c.e(p0c.u0(i2, k0cVar), 24.0f);
        n1c M2 = r1c.M(i2);
        n1c e2 = r1c.e(i2);
        textView4.setBackground(e);
        r1c.j(textView4, e, M2, e2, k0cVar);
        textView4.setOnClickListener(new aw8(this, (byte) 18));
        linearLayout.addView(textView4, n6f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static x19 U0(Activity activity, TLObject tLObject, int i) {
        x19 x19Var = new x19(activity);
        x19Var.setRoundRadius(i / 2);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        x19Var.setImageDrawable(ad0Var);
        x19Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return x19Var;
    }

    public static uk5 V0(Context context, e eVar, k0c k0cVar, y0 y0Var) {
        uk5 uk5Var = new uk5(context, k0cVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(uk5Var);
            }
            return uk5Var;
        }
        uk5Var.show();
        return uk5Var;
    }

    public static void W0(zv1 zv1Var, k0c k0cVar, Context context) {
        V0(context, zv1Var, k0cVar, null);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        switch (this.O1) {
            case 0:
                jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new ny4(this, (byte) 10), this.H0);
                this.Q1 = jmcVar;
                jmcVar.r = false;
                return jmcVar;
            case 1:
                jmc jmcVar2 = new jmc(bi9Var, getContext(), this.a, 0, true, new ys8(this, (byte) 12), this.H0);
                this.Q1 = jmcVar2;
                return jmcVar2;
            case 2:
                jmc jmcVar3 = new jmc(bi9Var, getContext(), this.a, 0, true, new ys8(this, (byte) 17), this.H0);
                this.Q1 = jmcVar3;
                return jmcVar3;
            default:
                ea4 ea4Var = new ea4(bi9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = ea4Var;
                return ea4Var;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return wi6.M0(2131754939, null);
            case 2:
                return wi6.M0(2131754939, null);
            default:
                return wi6.M0(2131750816, null);
        }
    }

    public uk5(Context context) {
        super(context, (e) null, false, false, (k0c) null);
        this.q1 = 0.1f;
        F();
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        lab labVar = new lab(context, 70, 0);
        frameLayout.addView(labVar, n6f.c(-1.0f, -1));
        ox4 ox4Var = new ox4(context, 1, 2);
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        ox4Var.setStarParticlesView(labVar);
        frameLayout.addView(ox4Var, n6f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ox4Var.setPaused(false);
        linearLayout.addView(frameLayout, n6f.c(150.0f, -1));
        TextView textView = new TextView(context);
        xu2.r(textView, 1, 20.0f);
        int i2 = p0c.d5;
        r1c.X(textView, i2, this.H0);
        nu9.q(textView, 17, null, 2131750816);
        TextView j = nu9.j(linearLayout, textView, n6f.t(-2, -2, 1, 0, 2, 0, 0), context);
        j.setTextSize(1, 14.0f);
        r1c.X(j, i2, this.H0);
        nu9.q(j, 17, null, 2131750815);
        linearLayout.addView(j, n6f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        l61 l61Var = new l61(this.H0, context, true);
        l61Var.i(wi6.M0(2131750825, null), false, true);
        l61Var.setOnClickListener(new th3(this, (byte) 10));
        frameLayout2.addView(l61Var, n6f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        r1c.h(p0c.b5, null, frameLayout2);
        this.b.addView(frameLayout2, n6f.e(-1, -2, 87));
        ((ea4) this.Q1).O(false);
    }

    public uk5(Activity activity, k0c k0cVar, TLRPC.User user, TLObject tLObject, pf2 pf2Var) {
        super(activity, null, false, false, 1, k0cVar);
        F();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        x19 U0 = U0(activity, user, bm.M(60.0f));
        x19 U02 = U0(activity, tLObject, bm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232070);
        r1c.s(imageView, p0c.t6, k0cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, n6f.o(60, 60));
        linearLayout2.addView(imageView, n6f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, n6f.o(60, 60));
        frameLayout.addView(linearLayout2, n6f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, n6f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(wi6.M0(2131749041, null));
        textView.setTextSize(1, 20.0f);
        int i = p0c.A6;
        r1c.X(textView, i, k0cVar);
        linearLayout.addView(textView, n6f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = qi3.t(user);
        String t2 = qi3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        nu9.r(null, null, 2131749042, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, i, k0cVar);
        textView2.setLineSpacing(bm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, n6f.t(-1, -2, 17, 24, 0, 24, 29));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.f();
        l61Var.i(wi6.a0(null, null, 2131749040, t2), false, true);
        l61Var.setOnClickListener(new bh3(this, pf2Var, (byte) 29));
        linearLayout.addView(l61Var, n6f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        l61 l61Var2 = new l61(k0cVar, activity, true);
        l61Var2.f();
        l61Var2.e();
        l61Var2.i(wi6.a0(null, null, 2131749043, t), false, true);
        l61Var2.setOnClickListener(new uf5(this, (byte) 11));
        linearLayout.addView(l61Var2, n6f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        bi9 bi9Var = this.j1;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public uk5(Context context, k0c k0cVar, y0 y0Var) {
        super(context, (e) null, false, false, k0cVar);
        k0c k0cVar2;
        F();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new fb6(context, context), n6f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231277);
        r1c.s(imageView, p0c.g6, null, PorterDuff.Mode.SRC_IN);
        int i = p0c.c6;
        imageView.setBackground(p0c.d0(p0c.u0(i, k0cVar), 1, -1));
        imageView.setContentDescription(wi6.M0(2131751997, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final uk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uk5 uk5Var = this.b;
                switch (b) {
                    case 0:
                        uk5Var.dismiss();
                        return;
                    default:
                        uk5Var.dismiss();
                        s11.u(uk5Var.getContext(), wi6.M0(2131746210, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, n6f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231252));
            imageView2.setContentDescription(wi6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            r1c.s(imageView2, p0c.l5, null, PorterDuff.Mode.SRC_ATOP);
            tx9 d0 = p0c.d0(p0c.v0(null, i, false), 1, -1);
            n1c M = r1c.M(i);
            imageView2.setBackground(d0);
            r1c.j(imageView2, d0, null, M, null);
            k0cVar2 = k0cVar;
            imageView2.setOnClickListener(new wg(this, y0Var, k0cVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, n6f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            k0cVar2 = k0cVar;
        }
        linearLayout.addView(frameLayout, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131754335, null));
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, k0cVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, n6f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = wi6.M0(2131754337, null);
        int i2 = p0c.k6;
        linearLayout.addView(new y19(this, context, 2131230864, wi6.M0(2131754336, null), bm.R2(M0, i2, 0, new Runnable(this) {
            public final uk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                uk5 uk5Var = this.b;
                switch (b) {
                    case 0:
                        uk5Var.dismiss();
                        s11.u(uk5Var.getContext(), wi6.M0(2131746375, null));
                        return;
                    default:
                        uk5Var.dismiss();
                        s11.u(uk5Var.getContext(), wi6.M0(2131746210, null));
                        return;
                }
            }
        }, null)), n6f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new y19(this, context, 2131230866, wi6.M0(2131754338, null), wi6.M0(2131754339, null)), n6f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new y19(this, context, 2131230865, wi6.M0(2131754340, null), bm.R2(wi6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final uk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                uk5 uk5Var = this.b;
                switch (b) {
                    case 0:
                        uk5Var.dismiss();
                        s11.u(uk5Var.getContext(), wi6.M0(2131746375, null));
                        return;
                    default:
                        uk5Var.dismiss();
                        s11.u(uk5Var.getContext(), wi6.M0(2131746210, null));
                        return;
                }
            }
        }, null)), n6f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        lp9 lp9Var = new lp9(context, k0cVar2, fArr);
        l61 i3 = m0c.i(24, k0cVar2, context, true);
        i3.i(wi6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final uk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uk5 uk5Var = this.b;
                switch (b) {
                    case 0:
                        uk5Var.dismiss();
                        return;
                    default:
                        uk5Var.dismiss();
                        s11.u(uk5Var.getContext(), wi6.M0(2131746210, null));
                        return;
                }
            }
        });
        lp9Var.addView(i3, n6f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        lp9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(lp9Var, n6f.e(-1, 84, 87));
        bi9 bi9Var = this.j1;
        bi9Var.setPadding(bi9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(76.0f));
        this.j1.setClipToPadding(false);
        za9 za9Var = new za9(this, fArr, lp9Var, (byte) 5);
        this.j1.l(new eq7(za9Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new yl1(za9Var, (byte) 8));
        this.Q1.O(false);
    }
}
