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
public final class nk5 extends d01 {
    public final byte R1 = 0;
    public final LinearLayout S1;
    public f8f T1;

    public nk5(Activity activity, ule uleVar, po9 po9Var) {
        super((Context) activity, (e) null, false, false, uleVar);
        int i;
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = yle.xi;
        paint.setColor(yle.u0(i2, uleVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231610);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = yle.I(nm.M(80.0f), yle.u0(i2, uleVar));
        wme M = ane.M(i2);
        imageView.setBackground(I);
        ane.j(imageView, I, M, null, uleVar);
        frameLayout.addView(imageView, euh.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(fj6.M0(2131745354, null));
        textView.setTypeface(nm.o());
        int i3 = yle.A6;
        ane.X(textView, i3, uleVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, euh.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(fj6.M0(2131745355, null));
        ane.X(textView2, i3, uleVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, euh.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new sn8(this, activity, 2131231873, fj6.M0(2131745362, null), (CharSequence) fj6.M0(2131745363, null)), euh.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = t9f.h(this.a).p();
        String M0 = fj6.M0(2131745359, null);
        if (p) {
            i = 2131745360;
        } else {
            i = 2131745361;
        }
        linearLayout.addView(new sn8(this, activity, 2131231820, M0, (CharSequence) nm.I2(nm.S2(fj6.M0(i, null), -1, 0, new kz6(this, p, po9Var, (byte) 23), null), true)), euh.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        ane.h(yle.X6, uleVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(nm.M(24.0f), nm.M(20.0f), nm.M(24.0f), nm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(fj6.M0(2131745356, null));
        textView3.setTypeface(nm.o());
        ane.X(textView3, i3, uleVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, euh.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder L2 = nm.L2(nm.X2(fj6.M0(2131745357, null)), nm.I2(nm.S2(fj6.M0(2131745358, null), -1, 0, new um9(this, (byte) 23), null), true), "%1$s");
        od6 od6Var = new od6(activity, null);
        od6Var.setText(L2);
        ane.X(od6Var, i3, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(1);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(od6Var, euh.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        ane.X(textView4, yle.Bi, uleVar);
        textView4.setTypeface(nm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(fj6.M0(2131745353, null));
        qw9 e = qle.e(yle.u0(i2, uleVar), 24.0f);
        wme M2 = ane.M(i2);
        wme e2 = ane.e(i2);
        textView4.setBackground(e);
        ane.j(textView4, e, M2, e2, uleVar);
        textView4.setOnClickListener(new xs8(this, (byte) 20));
        linearLayout.addView(textView4, euh.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static k19 U0(Activity activity, TLObject tLObject, int i) {
        k19 k19Var = new k19(activity);
        k19Var.setRoundRadius(i / 2);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        k19Var.setImageDrawable(sd0Var);
        k19Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return k19Var;
    }

    public static nk5 V0(Context context, e eVar, ule uleVar, x0 x0Var) {
        nk5 nk5Var = new nk5(context, uleVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(nk5Var);
            }
            return nk5Var;
        }
        nk5Var.show();
        return nk5Var;
    }

    public static void W0(yv1 yv1Var, ule uleVar, Context context) {
        V0(context, yv1Var, uleVar, null);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        switch (this.R1) {
            case 0:
                f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new jz4(this, (byte) 10), this.K0);
                this.T1 = f8fVar;
                f8fVar.r = false;
                return f8fVar;
            case 1:
                f8f f8fVar2 = new f8f(ch9Var, getContext(), this.a, 0, true, new ps8(this, (byte) 12), this.K0);
                this.T1 = f8fVar2;
                return f8fVar2;
            default:
                f8f f8fVar3 = new f8f(ch9Var, getContext(), this.a, 0, true, new ps8(this, (byte) 17), this.K0);
                this.T1 = f8fVar3;
                return f8fVar3;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return fj6.M0(2131754939, null);
            default:
                return fj6.M0(2131754939, null);
        }
    }

    public nk5(Activity activity, ule uleVar, k2d k2dVar, TLObject tLObject, ef2 ef2Var) {
        super(activity, null, false, false, 1, uleVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        k19 U0 = U0(activity, k2dVar, nm.M(60.0f));
        k19 U02 = U0(activity, tLObject, nm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232071);
        ane.s(imageView, yle.t6, uleVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, euh.o(60, 60));
        linearLayout2.addView(imageView, euh.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, euh.o(60, 60));
        frameLayout.addView(linearLayout2, euh.e(-2, -2, 17));
        linearLayout.addView(frameLayout, euh.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(fj6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = yle.A6;
        ane.X(textView, i, uleVar);
        linearLayout.addView(textView, euh.t(-1, -2, 17, 20, 0, 20, 6));
        String t = gj3.t(k2dVar);
        String t2 = gj3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        y69.q(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, i, uleVar);
        textView2.setLineSpacing(nm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, euh.t(-1, -2, 17, 24, 0, 24, 29));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.f();
        w61Var.i(fj6.a0(null, null, 2131749010, t2), false, true);
        w61Var.setOnClickListener(new vh3(this, ef2Var, (byte) 29));
        linearLayout.addView(w61Var, euh.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        w61 w61Var2 = new w61(uleVar, activity, true);
        w61Var2.f();
        w61Var2.e();
        w61Var2.i(fj6.a0(null, null, 2131749013, t), false, true);
        w61Var2.setOnClickListener(new t35(this, (byte) 13));
        linearLayout.addView(w61Var2, euh.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        ch9 ch9Var = this.m1;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public nk5(Context context, ule uleVar, x0 x0Var) {
        super(context, (e) null, false, false, uleVar);
        ule uleVar2;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new bb6(context, context), euh.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        ane.s(imageView, yle.g6, null, PorterDuff.Mode.SRC_IN);
        int i = yle.c6;
        imageView.setBackground(yle.d0(yle.u0(i, uleVar), 1, -1));
        imageView.setContentDescription(fj6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final nk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk5 nk5Var = this.b;
                switch (b) {
                    case 0:
                        nk5Var.dismiss();
                        return;
                    default:
                        nk5Var.dismiss();
                        f21.u(nk5Var.getContext(), fj6.M0(2131746149, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, euh.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231253));
            imageView2.setContentDescription(fj6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            ane.s(imageView2, yle.l5, null, PorterDuff.Mode.SRC_ATOP);
            qw9 d0 = yle.d0(yle.v0(null, i, false), 1, -1);
            wme M = ane.M(i);
            imageView2.setBackground(d0);
            ane.j(imageView2, d0, null, M, null);
            uleVar2 = uleVar;
            imageView2.setOnClickListener(new th(this, x0Var, uleVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, euh.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            uleVar2 = uleVar;
        }
        linearLayout.addView(frameLayout, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131754335, null));
        textView.setTypeface(nm.o());
        ane.X(textView, yle.A6, uleVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, euh.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = fj6.M0(2131754337, null);
        int i2 = yle.k6;
        linearLayout.addView(new sn8(this, context, 2131230864, fj6.M0(2131754336, null), nm.S2(M0, i2, 0, new Runnable(this) {
            public final nk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nk5 nk5Var = this.b;
                switch (b) {
                    case 0:
                        nk5Var.dismiss();
                        f21.u(nk5Var.getContext(), fj6.M0(2131746314, null));
                        return;
                    default:
                        nk5Var.dismiss();
                        f21.u(nk5Var.getContext(), fj6.M0(2131746149, null));
                        return;
                }
            }
        }, null)), euh.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new sn8(this, context, 2131230866, fj6.M0(2131754338, null), fj6.M0(2131754339, null)), euh.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new sn8(this, context, 2131230865, fj6.M0(2131754340, null), nm.S2(fj6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final nk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nk5 nk5Var = this.b;
                switch (b) {
                    case 0:
                        nk5Var.dismiss();
                        f21.u(nk5Var.getContext(), fj6.M0(2131746314, null));
                        return;
                    default:
                        nk5Var.dismiss();
                        f21.u(nk5Var.getContext(), fj6.M0(2131746149, null));
                        return;
                }
            }
        }, null)), euh.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        mo9 mo9Var = new mo9(context, uleVar2, fArr);
        w61 h = mob.h(24, uleVar2, context, true);
        h.i(fj6.M0(2131754342, null), false, true);
        h.setOnClickListener(new View.OnClickListener(this) {
            public final nk5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk5 nk5Var = this.b;
                switch (b) {
                    case 0:
                        nk5Var.dismiss();
                        return;
                    default:
                        nk5Var.dismiss();
                        f21.u(nk5Var.getContext(), fj6.M0(2131746149, null));
                        return;
                }
            }
        });
        mo9Var.addView(h, euh.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        mo9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(mo9Var, euh.e(-1, 84, 87));
        ch9 ch9Var = this.m1;
        ch9Var.setPadding(ch9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), nm.M(76.0f));
        this.m1.setClipToPadding(false);
        e49 e49Var = new e49(this, fArr, mo9Var, (byte) 8);
        this.m1.l(new xd7(e49Var, (byte) 19));
        this.m1.addOnLayoutChangeListener(new fm1(e49Var, (byte) 8));
        this.T1.O(false);
    }
}
