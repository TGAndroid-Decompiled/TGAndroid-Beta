package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class pia extends FrameLayout implements e8c {
    public ShapeDrawable H;
    public int I;
    public final xja J;
    public final xja K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final sp3 d;
    public final View e;
    public final jea f;
    public final g10 h;
    public mja n;
    public float r;
    public ValueAnimator s;
    public hy9 w;
    public boolean x;
    public boolean y;

    public pia(xja xjaVar, Context context, boolean z) {
        super(context);
        h8c h8cVar = xjaVar.d1;
        this.K = xjaVar;
        this.J = xjaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            n9c.h(l8c.A8, h8cVar, this);
        }
        int M = cn.M(18.0f);
        int i = l8c.tf;
        Drawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        frameLayout.setBackground(Z);
        n9c.j(frameLayout, Z, M2, null, h8cVar);
        frameLayout.setClipToOutline(true);
        tk tkVar = d5d.a;
        frameLayout.setOutlineProvider(new b5d(0, cn.M(18.0f)));
        addView(frameLayout, mgf.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        jea jeaVar = new jea();
        this.f = jeaVar;
        jeaVar.c(0, false, false);
        int i2 = l8c.vf;
        jeaVar.a(l8c.u0(i2, h8cVar));
        imageView.setImageDrawable(jeaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final pia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pia piaVar = this.b;
                switch (b) {
                    case 0:
                        g10 g10Var = piaVar.h;
                        if (piaVar.f.k == 1) {
                            g10Var.setText("");
                            piaVar.J.u(null, true, false);
                            mja mjaVar = piaVar.n;
                            if (mjaVar != null) {
                                mjaVar.Q1(null);
                                piaVar.n.R1(true, true);
                                piaVar.n.O1();
                            }
                            g10Var.clearAnimation();
                            g10Var.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            piaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        xja xjaVar2 = piaVar.J;
                        if (!xjaVar2.s()) {
                            xjaVar2.o();
                            piaVar.h.requestFocus();
                            xjaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        g10 g10Var2 = piaVar.h;
                        g10Var2.setText("");
                        piaVar.J.u(null, true, false);
                        mja mjaVar2 = piaVar.n;
                        if (mjaVar2 != null) {
                            mjaVar2.Q1(null);
                            piaVar.n.R1(true, true);
                        }
                        g10Var2.clearAnimation();
                        g10Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        piaVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, mgf.e(36, 36, 51));
        sp3 sp3Var = new sp3(this, context, z);
        this.d = sp3Var;
        frameLayout.addView(sp3Var, mgf.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        g10 g10Var = new g10(this, context, h8cVar, (byte) 3);
        this.h = g10Var;
        g10Var.addTextChangedListener(new os6(this, (byte) 13));
        g10Var.setBackground(null);
        g10Var.setPadding(0, 0, cn.M(4.0f), 0);
        g10Var.setTextSize(1, 16.0f);
        g10Var.setHint(xo6.M0(2131745395, null));
        n9c.D(g10Var, i2, h8cVar);
        n9c.X(g10Var, l8c.A6, h8cVar);
        g10Var.setImeOptions(268435459);
        n9c.l(g10Var, 30, l8c.vi, h8cVar);
        g10Var.setCursorSize(cn.M(20.0f));
        g10Var.setGravity(19);
        g10Var.setCursorWidth(1.5f);
        g10Var.setMaxLines(1);
        g10Var.setSingleLine(true);
        g10Var.setLines(1);
        g10Var.setTranslationY(cn.M(-1.0f));
        sp3Var.addView(g10Var, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = y50.e(context, 2131231236);
            n9c.x(this, e, i, h8cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            sp3Var.addView(view, mgf.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final pia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pia piaVar = this.b;
                switch (b) {
                    case 0:
                        g10 g10Var2 = piaVar.h;
                        if (piaVar.f.k == 1) {
                            g10Var2.setText("");
                            piaVar.J.u(null, true, false);
                            mja mjaVar = piaVar.n;
                            if (mjaVar != null) {
                                mjaVar.Q1(null);
                                piaVar.n.R1(true, true);
                                piaVar.n.O1();
                            }
                            g10Var2.clearAnimation();
                            g10Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            piaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        xja xjaVar2 = piaVar.J;
                        if (!xjaVar2.s()) {
                            xjaVar2.o();
                            piaVar.h.requestFocus();
                            xjaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        g10 g10Var22 = piaVar.h;
                        g10Var22.setText("");
                        piaVar.J.u(null, true, false);
                        mja mjaVar2 = piaVar.n;
                        if (mjaVar2 != null) {
                            mjaVar2.Q1(null);
                            piaVar.n.R1(true, true);
                        }
                        g10Var22.clearAnimation();
                        g10Var22.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        piaVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, cn.M(15.0f));
        j9c M3 = n9c.M(i3);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M3, h8cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final pia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pia piaVar = this.b;
                switch (b) {
                    case 0:
                        g10 g10Var2 = piaVar.h;
                        if (piaVar.f.k == 1) {
                            g10Var2.setText("");
                            piaVar.J.u(null, true, false);
                            mja mjaVar = piaVar.n;
                            if (mjaVar != null) {
                                mjaVar.Q1(null);
                                piaVar.n.R1(true, true);
                                piaVar.n.O1();
                            }
                            g10Var2.clearAnimation();
                            g10Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            piaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        xja xjaVar2 = piaVar.J;
                        if (!xjaVar2.s()) {
                            xjaVar2.o();
                            piaVar.h.requestFocus();
                            xjaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        g10 g10Var22 = piaVar.h;
                        g10Var22.setText("");
                        piaVar.J.u(null, true, false);
                        mja mjaVar2 = piaVar.n;
                        if (mjaVar2 != null) {
                            mjaVar2.Q1(null);
                            piaVar.n.R1(true, true);
                        }
                        g10Var22.clearAnimation();
                        g10Var22.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        piaVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, mgf.e(36, 36, 53));
        if (!cv5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.y8));
    }

    public final void b(boolean z) {
        float f;
        if (z == this.x) {
            return;
        }
        this.x = z;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new mia(this, (byte) 1));
        this.s.setDuration(120L);
        this.s.setInterpolator(m93.h);
        this.s.start();
    }

    public final void c(boolean z) {
        hy9 hy9Var = this.w;
        if (z) {
            if (hy9Var == null) {
                hy9 hy9Var2 = new hy9(this, (byte) 28);
                this.w = hy9Var2;
                cn.h3(hy9Var2, 340L);
                return;
            }
            return;
        }
        if (hy9Var != null) {
            cn.r(hy9Var);
            this.w = null;
        }
        cn.T3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        mja mjaVar;
        mja mjaVar2;
        jea jeaVar = this.f;
        byte b = jeaVar.k;
        g10 g10Var = this.h;
        int i = 2;
        if (b == 2 && ((g10Var.length() != 0 || ((mjaVar2 = this.n) != null && mjaVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (g10Var.length() <= 0 && ((mjaVar = this.n) == null || mjaVar.z3 <= 0.5f || (!mjaVar.u3 && mjaVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        jeaVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = xo6.M0(2131754874, null);
        }
        imageView.setContentDescription(str);
        if (r6 != 0) {
            i = 1;
        }
        imageView.setImportantForAccessibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float y;
        xja xjaVar = this.K;
        p89 p89Var = xjaVar.k0;
        pia piaVar = xjaVar.j0;
        yia yiaVar = xjaVar.b0;
        if (yiaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = p89Var.getX() + piaVar.getX();
            float y2 = p89Var.getY() + piaVar.getY();
            lb2 lb2Var = (lb2) yiaVar;
            ga3 ga3Var = (ga3) lb2Var.b;
            fa3 fa3Var = ga3Var.a;
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            am9 delegate = ((bm9) lb2Var.c).getDelegate();
            float x2 = fa3Var.getX() + x;
            if (ga3Var.z == 1) {
                y = fa3Var.getY() - cn.m;
            } else {
                y = fa3Var.getY() + ga3Var.c.getY();
            }
            delegate.H(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(52.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.K.b0 != null) {
                invalidate();
            }
        }
    }

    @Override
    public final void updateColors() {
        FrameLayout frameLayout;
        h8c h8cVar = this.J.d1;
        try {
            jea jeaVar = this.f;
            if (jeaVar != null) {
                jeaVar.a(l8c.u0(l8c.vf, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int q1 = l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar));
            if (this.H != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.H;
                if (background == shapeDrawable) {
                    if (q1 != this.I) {
                        l8c.B1(q1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.I = q1;
                }
            }
            ShapeDrawable Z = l8c.Z(cn.M(18.0f), q1);
            this.H = Z;
            frameLayout.setBackground(Z);
            this.I = q1;
        }
    }
}
