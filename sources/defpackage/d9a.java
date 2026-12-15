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
public final class d9a extends FrameLayout implements xxb {
    public ShapeDrawable E;
    public int F;
    public final naa G;
    public final naa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final am3 d;
    public final View e;
    public final b5a f;
    public final a00 h;
    public aaa n;
    public float r;
    public ValueAnimator s;
    public jv9 w;
    public boolean x;
    public boolean y;

    public d9a(naa naaVar, Context context, boolean z) {
        super(context);
        ayb aybVar = naaVar.a1;
        this.H = naaVar;
        this.G = naaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            gzb.h(eyb.A8, aybVar, this);
        }
        int M = bm.M(18.0f);
        int i = eyb.tf;
        Drawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        frameLayout.setBackground(Y);
        gzb.j(frameLayout, Y, M2, null, aybVar);
        frameLayout.setClipToOutline(true);
        sj sjVar = jsc.a;
        frameLayout.setOutlineProvider(new hsc(0, bm.M(18.0f)));
        addView(frameLayout, j3f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        b5a b5aVar = new b5a();
        this.f = b5aVar;
        b5aVar.c(0, false, false);
        int i2 = eyb.vf;
        b5aVar.a(eyb.u0(i2, aybVar));
        imageView.setImageDrawable(b5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final d9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d9a d9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var = d9aVar.h;
                        if (d9aVar.f.k == 1) {
                            a00Var.setText("");
                            d9aVar.G.v(null, true, false);
                            aaa aaaVar = d9aVar.n;
                            if (aaaVar != null) {
                                aaaVar.P1(null);
                                d9aVar.n.Q1(true, true);
                                d9aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        naa naaVar2 = d9aVar.G;
                        if (!naaVar2.t()) {
                            naaVar2.p();
                            d9aVar.h.requestFocus();
                            naaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var2 = d9aVar.h;
                        a00Var2.setText("");
                        d9aVar.G.v(null, true, false);
                        aaa aaaVar2 = d9aVar.n;
                        if (aaaVar2 != null) {
                            aaaVar2.P1(null);
                            d9aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d9aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, j3f.e(36, 36, 51));
        am3 am3Var = new am3(this, context, z);
        this.d = am3Var;
        frameLayout.addView(am3Var, j3f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, aybVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new qm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(ii6.M0(2131745476, null));
        gzb.D(a00Var, i2, aybVar);
        gzb.X(a00Var, eyb.A6, aybVar);
        a00Var.setImeOptions(268435459);
        gzb.l(a00Var, 30, eyb.vi, aybVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        am3Var.addView(a00Var, j3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, 2131231233);
            gzb.x(this, e, i, aybVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            am3Var.addView(view, j3f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final d9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                d9a d9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = d9aVar.h;
                        if (d9aVar.f.k == 1) {
                            a00Var2.setText("");
                            d9aVar.G.v(null, true, false);
                            aaa aaaVar = d9aVar.n;
                            if (aaaVar != null) {
                                aaaVar.P1(null);
                                d9aVar.n.Q1(true, true);
                                d9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        naa naaVar2 = d9aVar.G;
                        if (!naaVar2.t()) {
                            naaVar2.p();
                            d9aVar.h.requestFocus();
                            naaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = d9aVar.h;
                        a00Var22.setText("");
                        d9aVar.G.v(null, true, false);
                        aaa aaaVar2 = d9aVar.n;
                        if (aaaVar2 != null) {
                            aaaVar2.P1(null);
                            d9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d9aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i3, aybVar), 1, bm.M(15.0f));
        czb M3 = gzb.M(i3);
        imageView2.setBackground(c0);
        gzb.j(imageView2, c0, null, M3, aybVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final d9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                d9a d9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = d9aVar.h;
                        if (d9aVar.f.k == 1) {
                            a00Var2.setText("");
                            d9aVar.G.v(null, true, false);
                            aaa aaaVar = d9aVar.n;
                            if (aaaVar != null) {
                                aaaVar.P1(null);
                                d9aVar.n.Q1(true, true);
                                d9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        naa naaVar2 = d9aVar.G;
                        if (!naaVar2.t()) {
                            naaVar2.p();
                            d9aVar.h.requestFocus();
                            naaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = d9aVar.h;
                        a00Var22.setText("");
                        d9aVar.G.v(null, true, false);
                        aaa aaaVar2 = d9aVar.n;
                        if (aaaVar2 != null) {
                            aaaVar2.P1(null);
                            d9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d9aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, j3f.e(36, 36, 53));
        if (!bp5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.y8));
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
        ofFloat.addUpdateListener(new f29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        jv9 jv9Var = this.w;
        if (z) {
            if (jv9Var == null) {
                jv9 jv9Var2 = new jv9(this, (byte) 22);
                this.w = jv9Var2;
                bm.g3(jv9Var2, 340L);
                return;
            }
            return;
        }
        if (jv9Var != null) {
            bm.r(jv9Var);
            this.w = null;
        }
        bm.S3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        aaa aaaVar;
        aaa aaaVar2;
        b5a b5aVar = this.f;
        byte b = b5aVar.k;
        a00 a00Var = this.h;
        int i = 2;
        if (b == 2 && ((a00Var.length() != 0 || ((aaaVar2 = this.n) != null && aaaVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (a00Var.length() <= 0 && ((aaaVar = this.n) == null || aaaVar.x3 <= 0.5f || (!aaaVar.s3 && aaaVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        b5aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = ii6.M0(2131754874, null);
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
        naa naaVar = this.H;
        k09 k09Var = naaVar.h0;
        d9a d9aVar = naaVar.g0;
        m9a m9aVar = naaVar.V;
        if (m9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = k09Var.getX() + d9aVar.getX();
            float y2 = k09Var.getY() + d9aVar.getY();
            l92 l92Var = (l92) m9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            jd9 delegate = ((kd9) l92Var.c).getDelegate();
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
        if (bp5.b(this)) {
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
        ayb aybVar = this.G.a1;
        try {
            b5a b5aVar = this.f;
            if (b5aVar != null) {
                b5aVar.a(eyb.u0(eyb.vf, aybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = eyb.p1(0.06f, eyb.u0(eyb.y8, aybVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        eyb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable Y = eyb.Y(bm.M(18.0f), p1);
            this.E = Y;
            frameLayout.setBackground(Y);
            this.F = p1;
        }
    }
}
