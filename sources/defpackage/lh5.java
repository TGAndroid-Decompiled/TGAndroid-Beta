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
public final class lh5 extends sz0 {
    public final byte R1 = 2;
    public final LinearLayout S1;
    public kgf T1;

    public lh5(Activity activity, wue wueVar, cj9 cj9Var) {
        super((Context) activity, (e) null, false, false, wueVar);
        int i;
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = ave.xi;
        paint.setColor(ave.u0(i2, wueVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231610);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = ave.I(pm.M(80.0f), ave.u0(i2, wueVar));
        xve M = bwe.M(i2);
        imageView.setBackground(I);
        bwe.j(imageView, I, M, null, wueVar);
        frameLayout.addView(imageView, g2i.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(rf6.M0(2131745354, null));
        textView.setTypeface(pm.o());
        int i3 = ave.A6;
        bwe.X(textView, i3, wueVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, g2i.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(rf6.M0(2131745355, null));
        bwe.X(textView2, i3, wueVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, g2i.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new yi8(this, activity, 2131231873, rf6.M0(2131745362, null), (CharSequence) rf6.M0(2131745363, null)), g2i.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = zhf.h(this.a).p();
        String M0 = rf6.M0(2131745359, null);
        if (p) {
            i = 2131745360;
        } else {
            i = 2131745361;
        }
        linearLayout.addView(new yi8(this, activity, 2131231820, M0, (CharSequence) pm.I2(pm.S2(rf6.M0(i, null), -1, 0, new pv6(this, p, cj9Var, (byte) 23), null), true)), g2i.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        bwe.h(ave.X6, wueVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(pm.M(24.0f), pm.M(20.0f), pm.M(24.0f), pm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(rf6.M0(2131745356, null));
        textView3.setTypeface(pm.o());
        bwe.X(textView3, i3, wueVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, g2i.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder L2 = pm.L2(pm.X2(rf6.M0(2131745357, null)), pm.I2(pm.S2(rf6.M0(2131745358, null), -1, 0, new jj9(this, (byte) 20), null), true), "%1$s");
        aa6 aa6Var = new aa6(activity, null);
        aa6Var.setText(L2);
        bwe.X(aa6Var, i3, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setGravity(1);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(aa6Var, g2i.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(textView4, ave.Bi, wueVar);
        textView4.setTypeface(pm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(rf6.M0(2131745353, null));
        rq9 e = sue.e(ave.u0(i2, wueVar), 24.0f);
        xve M2 = bwe.M(i2);
        xve e2 = bwe.e(i2);
        textView4.setBackground(e);
        bwe.j(textView4, e, M2, e2, wueVar);
        textView4.setOnClickListener(new bo8(this, (byte) 20));
        linearLayout.addView(textView4, g2i.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static iw8 U0(Activity activity, TLObject tLObject, int i) {
        iw8 iw8Var = new iw8(activity);
        iw8Var.setRoundRadius(i / 2);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        iw8Var.setImageDrawable(nd0Var);
        iw8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return iw8Var;
    }

    public static lh5 V0(Context context, e eVar, wue wueVar, x0 x0Var) {
        lh5 lh5Var = new lh5(context, wueVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(lh5Var);
            }
            return lh5Var;
        }
        lh5Var.show();
        return lh5Var;
    }

    public static void W0(wu1 wu1Var, wue wueVar, Context context) {
        V0(context, wu1Var, wueVar, null);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        switch (this.R1) {
            case 0:
                kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new tw4(this, (byte) 10), this.K0);
                this.T1 = kgfVar;
                kgfVar.r = false;
                return kgfVar;
            case 1:
                kgf kgfVar2 = new kgf(rb9Var, getContext(), this.a, 0, true, new un8(this, (byte) 12), this.K0);
                this.T1 = kgfVar2;
                return kgfVar2;
            default:
                kgf kgfVar3 = new kgf(rb9Var, getContext(), this.a, 0, true, new un8(this, (byte) 17), this.K0);
                this.T1 = kgfVar3;
                return kgfVar3;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return rf6.M0(2131754939, null);
            default:
                return rf6.M0(2131754939, null);
        }
    }

    public lh5(Activity activity, wue wueVar, s8d s8dVar, TLObject tLObject, ud2 ud2Var) {
        super(activity, null, false, false, 1, wueVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        iw8 U0 = U0(activity, s8dVar, pm.M(60.0f));
        iw8 U02 = U0(activity, tLObject, pm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232071);
        bwe.s(imageView, ave.t6, wueVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, g2i.o(60, 60));
        linearLayout2.addView(imageView, g2i.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, g2i.o(60, 60));
        frameLayout.addView(linearLayout2, g2i.e(-2, -2, 17));
        linearLayout.addView(frameLayout, g2i.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(rf6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = ave.A6;
        bwe.X(textView, i, wueVar);
        linearLayout.addView(textView, g2i.t(-1, -2, 17, 20, 0, 20, 6));
        String t = nth.t(s8dVar);
        String t2 = nth.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        dd8.p(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, i, wueVar);
        textView2.setLineSpacing(pm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, g2i.t(-1, -2, 17, 24, 0, 24, 29));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.f();
        k61Var.i(rf6.a0(null, null, 2131749010, t2), false, true);
        k61Var.setOnClickListener(new ug3(this, ud2Var, (byte) 28));
        linearLayout.addView(k61Var, g2i.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        k61 k61Var2 = new k61(wueVar, activity, true);
        k61Var2.f();
        k61Var2.e();
        k61Var2.i(rf6.a0(null, null, 2131749013, t), false, true);
        k61Var2.setOnClickListener(new c15(this, (byte) 13));
        linearLayout.addView(k61Var2, g2i.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public lh5(Context context, wue wueVar, x0 x0Var) {
        super(context, (e) null, false, false, wueVar);
        wue wueVar2;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new q76(context, context), g2i.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        bwe.s(imageView, ave.g6, null, PorterDuff.Mode.SRC_IN);
        int i = ave.c6;
        imageView.setBackground(ave.d0(ave.u0(i, wueVar), 1, -1));
        imageView.setContentDescription(rf6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final lh5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lh5 lh5Var = this.b;
                switch (b) {
                    case 0:
                        lh5Var.dismiss();
                        return;
                    default:
                        lh5Var.dismiss();
                        j4h.u(lh5Var.getContext(), rf6.M0(2131746149, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, g2i.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231253));
            imageView2.setContentDescription(rf6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            bwe.s(imageView2, ave.l5, null, PorterDuff.Mode.SRC_ATOP);
            rq9 d0 = ave.d0(ave.v0(null, i, false), 1, -1);
            xve M = bwe.M(i);
            imageView2.setBackground(d0);
            bwe.j(imageView2, d0, null, M, null);
            wueVar2 = wueVar;
            imageView2.setOnClickListener(new vh(this, x0Var, wueVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, g2i.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            wueVar2 = wueVar;
        }
        linearLayout.addView(frameLayout, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131754335, null));
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, wueVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, g2i.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = rf6.M0(2131754337, null);
        int i2 = ave.k6;
        linearLayout.addView(new yi8(this, context, 2131230864, rf6.M0(2131754336, null), pm.S2(M0, i2, 0, new Runnable(this) {
            public final lh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                lh5 lh5Var = this.b;
                switch (b) {
                    case 0:
                        lh5Var.dismiss();
                        j4h.u(lh5Var.getContext(), rf6.M0(2131746314, null));
                        return;
                    default:
                        lh5Var.dismiss();
                        j4h.u(lh5Var.getContext(), rf6.M0(2131746149, null));
                        return;
                }
            }
        }, null)), g2i.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new yi8(this, context, 2131230866, rf6.M0(2131754338, null), rf6.M0(2131754339, null)), g2i.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new yi8(this, context, 2131230865, rf6.M0(2131754340, null), pm.S2(rf6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final lh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                lh5 lh5Var = this.b;
                switch (b) {
                    case 0:
                        lh5Var.dismiss();
                        j4h.u(lh5Var.getContext(), rf6.M0(2131746314, null));
                        return;
                    default:
                        lh5Var.dismiss();
                        j4h.u(lh5Var.getContext(), rf6.M0(2131746149, null));
                        return;
                }
            }
        }, null)), g2i.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        zi9 zi9Var = new zi9(context, wueVar2, fArr);
        k61 i3 = loa.i(24, wueVar2, context, true);
        i3.i(rf6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final lh5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lh5 lh5Var = this.b;
                switch (b) {
                    case 0:
                        lh5Var.dismiss();
                        return;
                    default:
                        lh5Var.dismiss();
                        j4h.u(lh5Var.getContext(), rf6.M0(2131746149, null));
                        return;
                }
            }
        });
        zi9Var.addView(i3, g2i.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.v0;
        zi9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(zi9Var, g2i.e(-1, 84, 87));
        rb9 rb9Var = this.m1;
        rb9Var.setPadding(rb9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), pm.M(76.0f));
        this.m1.setClipToPadding(false);
        yy8 yy8Var = new yy8(this, fArr, zi9Var, (byte) 8);
        this.m1.l(new q87(yy8Var, (byte) 20));
        this.m1.addOnLayoutChangeListener(new ml1(yy8Var, (byte) 8));
        this.T1.O(false);
    }
}
