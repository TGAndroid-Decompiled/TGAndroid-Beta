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
public final class oha extends FrameLayout implements w6c {
    public ShapeDrawable H;
    public int I;
    public final xia J;
    public final xia K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final qp3 d;
    public final View e;
    public final jda f;
    public final g10 h;
    public mia n;
    public float r;
    public ValueAnimator s;
    public kia w;
    public boolean x;
    public boolean y;

    public oha(xia xiaVar, Context context, boolean z) {
        super(context);
        z6c z6cVar = xiaVar.d1;
        this.K = xiaVar;
        this.J = xiaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            f8c.h(d7c.A8, z6cVar, this);
        }
        int M = cn.M(18.0f);
        int i = d7c.tf;
        Drawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        frameLayout.setBackground(Z);
        f8c.j(frameLayout, Z, M2, null, z6cVar);
        frameLayout.setClipToOutline(true);
        tk tkVar = s3d.a;
        frameLayout.setOutlineProvider(new q3d(0, cn.M(18.0f)));
        addView(frameLayout, eff.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        jda jdaVar = new jda();
        this.f = jdaVar;
        jdaVar.c(0, false, false);
        int i2 = d7c.vf;
        jdaVar.a(d7c.u0(i2, z6cVar));
        imageView.setImageDrawable(jdaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final oha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oha ohaVar = this.b;
                switch (b) {
                    case 0:
                        g10 g10Var = ohaVar.h;
                        if (ohaVar.f.k == 1) {
                            g10Var.setText("");
                            ohaVar.J.u(null, true, false);
                            mia miaVar = ohaVar.n;
                            if (miaVar != null) {
                                miaVar.R1(null);
                                ohaVar.n.S1(true, true);
                                ohaVar.n.P1();
                            }
                            g10Var.clearAnimation();
                            g10Var.animate().translationX(0.0f).setInterpolator(k93.h).start();
                            ohaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        xia xiaVar2 = ohaVar.J;
                        if (!xiaVar2.s()) {
                            xiaVar2.o();
                            ohaVar.h.requestFocus();
                            xiaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        g10 g10Var2 = ohaVar.h;
                        g10Var2.setText("");
                        ohaVar.J.u(null, true, false);
                        mia miaVar2 = ohaVar.n;
                        if (miaVar2 != null) {
                            miaVar2.R1(null);
                            ohaVar.n.S1(true, true);
                        }
                        g10Var2.clearAnimation();
                        g10Var2.animate().translationX(0.0f).setInterpolator(k93.h).start();
                        ohaVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, eff.e(36, 36, 51));
        qp3 qp3Var = new qp3(this, context, z);
        this.d = qp3Var;
        frameLayout.addView(qp3Var, eff.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        g10 g10Var = new g10(this, context, z6cVar, (byte) 3);
        this.h = g10Var;
        g10Var.addTextChangedListener(new ms6(this, (byte) 13));
        g10Var.setBackground(null);
        g10Var.setPadding(0, 0, cn.M(4.0f), 0);
        g10Var.setTextSize(1, 16.0f);
        g10Var.setHint(uo6.M0(2131745398, null));
        f8c.D(g10Var, i2, z6cVar);
        f8c.X(g10Var, d7c.A6, z6cVar);
        g10Var.setImeOptions(268435459);
        f8c.l(g10Var, 30, d7c.vi, z6cVar);
        g10Var.setCursorSize(cn.M(20.0f));
        g10Var.setGravity(19);
        g10Var.setCursorWidth(1.5f);
        g10Var.setMaxLines(1);
        g10Var.setSingleLine(true);
        g10Var.setLines(1);
        g10Var.setTranslationY(cn.M(-1.0f));
        qp3Var.addView(g10Var, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = y50.e(context, 2131231236);
            f8c.x(this, e, i, z6cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            qp3Var.addView(view, eff.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final oha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                oha ohaVar = this.b;
                switch (b) {
                    case 0:
                        g10 g10Var2 = ohaVar.h;
                        if (ohaVar.f.k == 1) {
                            g10Var2.setText("");
                            ohaVar.J.u(null, true, false);
                            mia miaVar = ohaVar.n;
                            if (miaVar != null) {
                                miaVar.R1(null);
                                ohaVar.n.S1(true, true);
                                ohaVar.n.P1();
                            }
                            g10Var2.clearAnimation();
                            g10Var2.animate().translationX(0.0f).setInterpolator(k93.h).start();
                            ohaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        xia xiaVar2 = ohaVar.J;
                        if (!xiaVar2.s()) {
                            xiaVar2.o();
                            ohaVar.h.requestFocus();
                            xiaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        g10 g10Var22 = ohaVar.h;
                        g10Var22.setText("");
                        ohaVar.J.u(null, true, false);
                        mia miaVar2 = ohaVar.n;
                        if (miaVar2 != null) {
                            miaVar2.R1(null);
                            ohaVar.n.S1(true, true);
                        }
                        g10Var22.clearAnimation();
                        g10Var22.animate().translationX(0.0f).setInterpolator(k93.h).start();
                        ohaVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, cn.M(15.0f));
        b8c M3 = f8c.M(i3);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M3, z6cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final oha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                oha ohaVar = this.b;
                switch (b) {
                    case 0:
                        g10 g10Var2 = ohaVar.h;
                        if (ohaVar.f.k == 1) {
                            g10Var2.setText("");
                            ohaVar.J.u(null, true, false);
                            mia miaVar = ohaVar.n;
                            if (miaVar != null) {
                                miaVar.R1(null);
                                ohaVar.n.S1(true, true);
                                ohaVar.n.P1();
                            }
                            g10Var2.clearAnimation();
                            g10Var2.animate().translationX(0.0f).setInterpolator(k93.h).start();
                            ohaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        xia xiaVar2 = ohaVar.J;
                        if (!xiaVar2.s()) {
                            xiaVar2.o();
                            ohaVar.h.requestFocus();
                            xiaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        g10 g10Var22 = ohaVar.h;
                        g10Var22.setText("");
                        ohaVar.J.u(null, true, false);
                        mia miaVar2 = ohaVar.n;
                        if (miaVar2 != null) {
                            miaVar2.R1(null);
                            ohaVar.n.S1(true, true);
                        }
                        g10Var22.clearAnimation();
                        g10Var22.animate().translationX(0.0f).setInterpolator(k93.h).start();
                        ohaVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, eff.e(36, 36, 53));
        if (!yu5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.y8));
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
        ofFloat.addUpdateListener(new nfa(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(k93.h);
        this.s.start();
    }

    public final void c(boolean z) {
        kia kiaVar = this.w;
        if (z) {
            if (kiaVar == null) {
                kia kiaVar2 = new kia(this, (byte) 0);
                this.w = kiaVar2;
                cn.h3(kiaVar2, 340L);
                return;
            }
            return;
        }
        if (kiaVar != null) {
            cn.r(kiaVar);
            this.w = null;
        }
        cn.T3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        mia miaVar;
        mia miaVar2;
        jda jdaVar = this.f;
        byte b = jdaVar.k;
        g10 g10Var = this.h;
        int i = 2;
        if (b == 2 && ((g10Var.length() != 0 || ((miaVar2 = this.n) != null && miaVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (g10Var.length() <= 0 && ((miaVar = this.n) == null || miaVar.z3 <= 0.5f || (!miaVar.u3 && miaVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        jdaVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = uo6.M0(2131754874, null);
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
        xia xiaVar = this.K;
        s79 s79Var = xiaVar.k0;
        oha ohaVar = xiaVar.j0;
        xha xhaVar = xiaVar.b0;
        if (xhaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = s79Var.getX() + ohaVar.getX();
            float y2 = s79Var.getY() + ohaVar.getY();
            jb2 jb2Var = (jb2) xhaVar;
            ea3 ea3Var = (ea3) jb2Var.b;
            da3 da3Var = ea3Var.a;
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            al9 delegate = ((bl9) jb2Var.c).getDelegate();
            float x2 = da3Var.getX() + x;
            if (ea3Var.z == 1) {
                y = da3Var.getY() - cn.m;
            } else {
                y = da3Var.getY() + ea3Var.c.getY();
            }
            delegate.H(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (yu5.b(this)) {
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
        z6c z6cVar = this.J.d1;
        try {
            jda jdaVar = this.f;
            if (jdaVar != null) {
                jdaVar.a(d7c.u0(d7c.vf, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int q1 = d7c.q1(0.06f, d7c.u0(d7c.y8, z6cVar));
            if (this.H != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.H;
                if (background == shapeDrawable) {
                    if (q1 != this.I) {
                        d7c.B1(q1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.I = q1;
                }
            }
            ShapeDrawable Z = d7c.Z(cn.M(18.0f), q1);
            this.H = Z;
            frameLayout.setBackground(Z);
            this.I = q1;
        }
    }
}
