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
public final class f9a extends FrameLayout implements zxb {
    public ShapeDrawable E;
    public int F;
    public final paa G;
    public final paa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final am3 d;
    public final View e;
    public final d5a f;
    public final a00 h;
    public caa n;
    public float r;
    public ValueAnimator s;
    public du9 w;
    public boolean x;
    public boolean y;

    public f9a(paa paaVar, Context context, boolean z) {
        super(context);
        cyb cybVar = paaVar.a1;
        this.H = paaVar;
        this.G = paaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            izb.h(gyb.A8, cybVar, this);
        }
        int M = bm.M(18.0f);
        int i = gyb.tf;
        Drawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        frameLayout.setBackground(Y);
        izb.j(frameLayout, Y, M2, null, cybVar);
        frameLayout.setClipToOutline(true);
        sj sjVar = lsc.a;
        frameLayout.setOutlineProvider(new jsc(0, bm.M(18.0f)));
        addView(frameLayout, l3f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        d5a d5aVar = new d5a();
        this.f = d5aVar;
        d5aVar.c(0, false, false);
        int i2 = gyb.vf;
        d5aVar.a(gyb.u0(i2, cybVar));
        imageView.setImageDrawable(d5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var = f9aVar.h;
                        if (f9aVar.f.k == 1) {
                            a00Var.setText("");
                            f9aVar.G.v(null, true, false);
                            caa caaVar = f9aVar.n;
                            if (caaVar != null) {
                                caaVar.P1(null);
                                f9aVar.n.Q1(true, true);
                                f9aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            f9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        paa paaVar2 = f9aVar.G;
                        if (!paaVar2.t()) {
                            paaVar2.p();
                            f9aVar.h.requestFocus();
                            paaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var2 = f9aVar.h;
                        a00Var2.setText("");
                        f9aVar.G.v(null, true, false);
                        caa caaVar2 = f9aVar.n;
                        if (caaVar2 != null) {
                            caaVar2.P1(null);
                            f9aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        f9aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, l3f.e(36, 36, 51));
        am3 am3Var = new am3(this, context, z);
        this.d = am3Var;
        frameLayout.addView(am3Var, l3f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, cybVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new sm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(ki6.M0(2131745476, null));
        izb.D(a00Var, i2, cybVar);
        izb.X(a00Var, gyb.A6, cybVar);
        a00Var.setImeOptions(268435459);
        izb.l(a00Var, 30, gyb.vi, cybVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        am3Var.addView(a00Var, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, 2131231233);
            izb.x(this, e, i, cybVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            am3Var.addView(view, l3f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = f9aVar.h;
                        if (f9aVar.f.k == 1) {
                            a00Var2.setText("");
                            f9aVar.G.v(null, true, false);
                            caa caaVar = f9aVar.n;
                            if (caaVar != null) {
                                caaVar.P1(null);
                                f9aVar.n.Q1(true, true);
                                f9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            f9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        paa paaVar2 = f9aVar.G;
                        if (!paaVar2.t()) {
                            paaVar2.p();
                            f9aVar.h.requestFocus();
                            paaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = f9aVar.h;
                        a00Var22.setText("");
                        f9aVar.G.v(null, true, false);
                        caa caaVar2 = f9aVar.n;
                        if (caaVar2 != null) {
                            caaVar2.P1(null);
                            f9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        f9aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i3, cybVar), 1, bm.M(15.0f));
        ezb M3 = izb.M(i3);
        imageView2.setBackground(c0);
        izb.j(imageView2, c0, null, M3, cybVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = f9aVar.h;
                        if (f9aVar.f.k == 1) {
                            a00Var2.setText("");
                            f9aVar.G.v(null, true, false);
                            caa caaVar = f9aVar.n;
                            if (caaVar != null) {
                                caaVar.P1(null);
                                f9aVar.n.Q1(true, true);
                                f9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            f9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        paa paaVar2 = f9aVar.G;
                        if (!paaVar2.t()) {
                            paaVar2.p();
                            f9aVar.h.requestFocus();
                            paaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = f9aVar.h;
                        a00Var22.setText("");
                        f9aVar.G.v(null, true, false);
                        caa caaVar2 = f9aVar.n;
                        if (caaVar2 != null) {
                            caaVar2.P1(null);
                            f9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        f9aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, l3f.e(36, 36, 53));
        if (!dp5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.y8));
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
        ofFloat.addUpdateListener(new h29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        du9 du9Var = this.w;
        if (z) {
            if (du9Var == null) {
                du9 du9Var2 = new du9(this, (byte) 23);
                this.w = du9Var2;
                bm.g3(du9Var2, 340L);
                return;
            }
            return;
        }
        if (du9Var != null) {
            bm.r(du9Var);
            this.w = null;
        }
        bm.S3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        caa caaVar;
        caa caaVar2;
        d5a d5aVar = this.f;
        byte b = d5aVar.k;
        a00 a00Var = this.h;
        int i = 2;
        if (b == 2 && ((a00Var.length() != 0 || ((caaVar2 = this.n) != null && caaVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (a00Var.length() <= 0 && ((caaVar = this.n) == null || caaVar.x3 <= 0.5f || (!caaVar.s3 && caaVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        d5aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = ki6.M0(2131754874, null);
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
        paa paaVar = this.H;
        m09 m09Var = paaVar.h0;
        f9a f9aVar = paaVar.g0;
        o9a o9aVar = paaVar.V;
        if (o9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = m09Var.getX() + f9aVar.getX();
            float y2 = m09Var.getY() + f9aVar.getY();
            l92 l92Var = (l92) o9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            ld9 delegate = ((md9) l92Var.c).getDelegate();
            float x2 = y73Var.getX() + x;
            if (z73Var.z == 1) {
                y = y73Var.getY() - bm.m;
            } else {
                y = y73Var.getY() + z73Var.c.getY();
            }
            delegate.t(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (dp5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.H.V != null) {
                invalidate();
            }
        }
    }

    @Override
    public final void updateColors() {
        FrameLayout frameLayout;
        cyb cybVar = this.G.a1;
        try {
            d5a d5aVar = this.f;
            if (d5aVar != null) {
                d5aVar.a(gyb.u0(gyb.vf, cybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = gyb.p1(0.06f, gyb.u0(gyb.y8, cybVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        gyb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable Y = gyb.Y(bm.M(18.0f), p1);
            this.E = Y;
            frameLayout.setBackground(Y);
            this.F = p1;
        }
    }
}
