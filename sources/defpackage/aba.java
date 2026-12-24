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
public final class aba extends FrameLayout implements h0c {
    public ShapeDrawable E;
    public int F;
    public final jca G;
    public final jca H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final zl3 d;
    public final View e;
    public final z6a f;
    public final b00 h;
    public xba n;
    public float r;
    public ValueAnimator s;
    public gx9 w;
    public boolean x;
    public boolean y;

    public aba(jca jcaVar, Context context, boolean z) {
        super(context);
        k0c k0cVar = jcaVar.a1;
        this.H = jcaVar;
        this.G = jcaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            r1c.h(p0c.A8, k0cVar, this);
        }
        int M = bm.M(18.0f);
        int i = p0c.tf;
        Drawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        frameLayout.setBackground(Z);
        r1c.j(frameLayout, Z, M2, null, k0cVar);
        frameLayout.setClipToOutline(true);
        sj sjVar = svc.a;
        frameLayout.setOutlineProvider(new qvc(0, bm.M(18.0f)));
        addView(frameLayout, o6f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        z6a z6aVar = new z6a();
        this.f = z6aVar;
        z6aVar.c(0, false, false);
        int i2 = p0c.vf;
        z6aVar.a(p0c.u0(i2, k0cVar));
        imageView.setImageDrawable(z6aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final aba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aba abaVar = this.b;
                switch (b) {
                    case 0:
                        b00 b00Var = abaVar.h;
                        if (abaVar.f.k == 1) {
                            b00Var.setText("");
                            abaVar.G.u(null, true, false);
                            xba xbaVar = abaVar.n;
                            if (xbaVar != null) {
                                xbaVar.Q1(null);
                                abaVar.n.R1(true, true);
                                abaVar.n.O1();
                            }
                            b00Var.clearAnimation();
                            b00Var.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            abaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        jca jcaVar2 = abaVar.G;
                        if (!jcaVar2.s()) {
                            jcaVar2.o();
                            abaVar.h.requestFocus();
                            jcaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        b00 b00Var2 = abaVar.h;
                        b00Var2.setText("");
                        abaVar.G.u(null, true, false);
                        xba xbaVar2 = abaVar.n;
                        if (xbaVar2 != null) {
                            xbaVar2.Q1(null);
                            abaVar.n.R1(true, true);
                        }
                        b00Var2.clearAnimation();
                        b00Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        abaVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, o6f.e(36, 36, 51));
        zl3 zl3Var = new zl3(this, context, z);
        this.d = zl3Var;
        frameLayout.addView(zl3Var, o6f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        b00 b00Var = new b00(this, context, k0cVar, (byte) 3);
        this.h = b00Var;
        b00Var.addTextChangedListener(new fn6(this, (byte) 12));
        b00Var.setBackground(null);
        b00Var.setPadding(0, 0, bm.M(4.0f), 0);
        b00Var.setTextSize(1, 16.0f);
        b00Var.setHint(wi6.M0(2131745426, null));
        r1c.D(b00Var, i2, k0cVar);
        r1c.X(b00Var, p0c.A6, k0cVar);
        b00Var.setImeOptions(268435459);
        r1c.l(b00Var, 30, p0c.vi, k0cVar);
        b00Var.setCursorSize(bm.M(20.0f));
        b00Var.setGravity(19);
        b00Var.setCursorWidth(1.5f);
        b00Var.setMaxLines(1);
        b00Var.setSingleLine(true);
        b00Var.setLines(1);
        b00Var.setTranslationY(bm.M(-1.0f));
        zl3Var.addView(b00Var, o6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, 2131231235);
            r1c.x(this, e, i, k0cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            zl3Var.addView(view, o6f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final aba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                aba abaVar = this.b;
                switch (b) {
                    case 0:
                        b00 b00Var2 = abaVar.h;
                        if (abaVar.f.k == 1) {
                            b00Var2.setText("");
                            abaVar.G.u(null, true, false);
                            xba xbaVar = abaVar.n;
                            if (xbaVar != null) {
                                xbaVar.Q1(null);
                                abaVar.n.R1(true, true);
                                abaVar.n.O1();
                            }
                            b00Var2.clearAnimation();
                            b00Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            abaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        jca jcaVar2 = abaVar.G;
                        if (!jcaVar2.s()) {
                            jcaVar2.o();
                            abaVar.h.requestFocus();
                            jcaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        b00 b00Var22 = abaVar.h;
                        b00Var22.setText("");
                        abaVar.G.u(null, true, false);
                        xba xbaVar2 = abaVar.n;
                        if (xbaVar2 != null) {
                            xbaVar2.Q1(null);
                            abaVar.n.R1(true, true);
                        }
                        b00Var22.clearAnimation();
                        b00Var22.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        abaVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 1, bm.M(15.0f));
        n1c M3 = r1c.M(i3);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M3, k0cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final aba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                aba abaVar = this.b;
                switch (b) {
                    case 0:
                        b00 b00Var2 = abaVar.h;
                        if (abaVar.f.k == 1) {
                            b00Var2.setText("");
                            abaVar.G.u(null, true, false);
                            xba xbaVar = abaVar.n;
                            if (xbaVar != null) {
                                xbaVar.Q1(null);
                                abaVar.n.R1(true, true);
                                abaVar.n.O1();
                            }
                            b00Var2.clearAnimation();
                            b00Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            abaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        jca jcaVar2 = abaVar.G;
                        if (!jcaVar2.s()) {
                            jcaVar2.o();
                            abaVar.h.requestFocus();
                            jcaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        b00 b00Var22 = abaVar.h;
                        b00Var22.setText("");
                        abaVar.G.u(null, true, false);
                        xba xbaVar2 = abaVar.n;
                        if (xbaVar2 != null) {
                            xbaVar2.Q1(null);
                            abaVar.n.R1(true, true);
                        }
                        b00Var22.clearAnimation();
                        b00Var22.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        abaVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, o6f.e(36, 36, 53));
        if (!op5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aba.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.y8));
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
        ofFloat.addUpdateListener(new s39(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(a73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        gx9 gx9Var = this.w;
        if (z) {
            if (gx9Var == null) {
                gx9 gx9Var2 = new gx9(this, (byte) 21);
                this.w = gx9Var2;
                bm.h3(gx9Var2, 340L);
                return;
            }
            return;
        }
        if (gx9Var != null) {
            bm.r(gx9Var);
            this.w = null;
        }
        bm.T3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        xba xbaVar;
        xba xbaVar2;
        z6a z6aVar = this.f;
        byte b = z6aVar.k;
        b00 b00Var = this.h;
        int i = 2;
        if (b == 2 && ((b00Var.length() != 0 || ((xbaVar2 = this.n) != null && xbaVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (b00Var.length() <= 0 && ((xbaVar = this.n) == null || xbaVar.w3 <= 0.5f || (!xbaVar.r3 && xbaVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        z6aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = wi6.M0(2131754874, null);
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
        jca jcaVar = this.H;
        y19 y19Var = jcaVar.h0;
        aba abaVar = jcaVar.g0;
        jba jbaVar = jcaVar.V;
        if (jbaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = y19Var.getX() + abaVar.getX();
            float y2 = y19Var.getY() + abaVar.getY();
            g92 g92Var = (g92) jbaVar;
            u73 u73Var = (u73) g92Var.b;
            t73 t73Var = u73Var.a;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            gf9 delegate = ((hf9) g92Var.c).getDelegate();
            float x2 = t73Var.getX() + x;
            if (u73Var.z == 1) {
                y = t73Var.getY() - bm.m;
            } else {
                y = t73Var.getY() + u73Var.c.getY();
            }
            delegate.w(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (op5.b(this)) {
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
        k0c k0cVar = this.G.a1;
        try {
            z6a z6aVar = this.f;
            if (z6aVar != null) {
                z6aVar.a(p0c.u0(p0c.vf, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        p0c.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable Z = p0c.Z(bm.M(18.0f), p1);
            this.E = Z;
            frameLayout.setBackground(Z);
            this.F = p1;
        }
    }
}
