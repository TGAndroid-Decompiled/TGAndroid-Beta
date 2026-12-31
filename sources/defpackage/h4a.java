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
public final class h4a extends FrameLayout implements tue {
    public ShapeDrawable H;
    public int I;
    public final q5a J;
    public final q5a K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final wk3 d;
    public final View e;
    public final e0a f;
    public final l00 h;
    public f5a n;
    public float r;
    public ValueAnimator s;
    public d5a w;
    public boolean x;
    public boolean y;

    public h4a(q5a q5aVar, Context context, boolean z) {
        super(context);
        wue wueVar = q5aVar.d1;
        this.K = q5aVar;
        this.J = q5aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            bwe.h(ave.A8, wueVar, this);
        }
        int M = pm.M(18.0f);
        int i = ave.tf;
        Drawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar);
        frameLayout.setClipToOutline(true);
        jk jkVar = yqf.a;
        frameLayout.setOutlineProvider(new wqf(0, pm.M(18.0f)));
        addView(frameLayout, g2i.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        e0a e0aVar = new e0a();
        this.f = e0aVar;
        e0aVar.c(0, false, false);
        int i2 = ave.vf;
        e0aVar.a(ave.u0(i2, wueVar));
        imageView.setImageDrawable(e0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final h4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h4a h4aVar = this.b;
                switch (b) {
                    case 0:
                        l00 l00Var = h4aVar.h;
                        if (h4aVar.f.k == 1) {
                            l00Var.setText("");
                            h4aVar.J.u(null, true, false);
                            f5a f5aVar = h4aVar.n;
                            if (f5aVar != null) {
                                f5aVar.R1(null);
                                h4aVar.n.S1(true, true);
                                h4aVar.n.P1();
                            }
                            l00Var.clearAnimation();
                            l00Var.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            h4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        q5a q5aVar2 = h4aVar.J;
                        if (!q5aVar2.s()) {
                            q5aVar2.o();
                            h4aVar.h.requestFocus();
                            q5aVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        l00 l00Var2 = h4aVar.h;
                        l00Var2.setText("");
                        h4aVar.J.u(null, true, false);
                        f5a f5aVar2 = h4aVar.n;
                        if (f5aVar2 != null) {
                            f5aVar2.R1(null);
                            h4aVar.n.S1(true, true);
                        }
                        l00Var2.clearAnimation();
                        l00Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        h4aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, g2i.e(36, 36, 51));
        wk3 wk3Var = new wk3(this, context, z);
        this.d = wk3Var;
        frameLayout.addView(wk3Var, g2i.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        l00 l00Var = new l00(this, context, wueVar, (byte) 3);
        this.h = l00Var;
        l00Var.addTextChangedListener(new ez4(this, (byte) 24));
        l00Var.setBackground(null);
        l00Var.setPadding(0, 0, pm.M(4.0f), 0);
        l00Var.setTextSize(1, 16.0f);
        l00Var.setHint(rf6.M0(2131745365, null));
        bwe.D(l00Var, i2, wueVar);
        bwe.X(l00Var, ave.A6, wueVar);
        l00Var.setImeOptions(268435459);
        bwe.l(l00Var, 30, ave.vi, wueVar);
        l00Var.setCursorSize(pm.M(20.0f));
        l00Var.setGravity(19);
        l00Var.setCursorWidth(1.5f);
        l00Var.setMaxLines(1);
        l00Var.setSingleLine(true);
        l00Var.setLines(1);
        l00Var.setTranslationY(pm.M(-1.0f));
        wk3Var.addView(l00Var, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = c50.e(context, 2131231236);
            bwe.x(this, e, i, wueVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            wk3Var.addView(view, g2i.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final h4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                h4a h4aVar = this.b;
                switch (b) {
                    case 0:
                        l00 l00Var2 = h4aVar.h;
                        if (h4aVar.f.k == 1) {
                            l00Var2.setText("");
                            h4aVar.J.u(null, true, false);
                            f5a f5aVar = h4aVar.n;
                            if (f5aVar != null) {
                                f5aVar.R1(null);
                                h4aVar.n.S1(true, true);
                                h4aVar.n.P1();
                            }
                            l00Var2.clearAnimation();
                            l00Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            h4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        q5a q5aVar2 = h4aVar.J;
                        if (!q5aVar2.s()) {
                            q5aVar2.o();
                            h4aVar.h.requestFocus();
                            q5aVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        l00 l00Var22 = h4aVar.h;
                        l00Var22.setText("");
                        h4aVar.J.u(null, true, false);
                        f5a f5aVar2 = h4aVar.n;
                        if (f5aVar2 != null) {
                            f5aVar2.R1(null);
                            h4aVar.n.S1(true, true);
                        }
                        l00Var22.clearAnimation();
                        l00Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        h4aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, pm.M(15.0f));
        xve M3 = bwe.M(i3);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M3, wueVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final h4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                h4a h4aVar = this.b;
                switch (b) {
                    case 0:
                        l00 l00Var2 = h4aVar.h;
                        if (h4aVar.f.k == 1) {
                            l00Var2.setText("");
                            h4aVar.J.u(null, true, false);
                            f5a f5aVar = h4aVar.n;
                            if (f5aVar != null) {
                                f5aVar.R1(null);
                                h4aVar.n.S1(true, true);
                                h4aVar.n.P1();
                            }
                            l00Var2.clearAnimation();
                            l00Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            h4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        q5a q5aVar2 = h4aVar.J;
                        if (!q5aVar2.s()) {
                            q5aVar2.o();
                            h4aVar.h.requestFocus();
                            q5aVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        l00 l00Var22 = h4aVar.h;
                        l00Var22.setText("");
                        h4aVar.J.u(null, true, false);
                        f5a f5aVar2 = h4aVar.n;
                        if (f5aVar2 != null) {
                            f5aVar2.R1(null);
                            h4aVar.n.S1(true, true);
                        }
                        l00Var22.clearAnimation();
                        l00Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        h4aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, g2i.e(36, 36, 53));
        if (!cm5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.y8));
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
        ofFloat.addUpdateListener(new f2a(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(t43.h);
        this.s.start();
    }

    public final void c(boolean z) {
        d5a d5aVar = this.w;
        if (z) {
            if (d5aVar == null) {
                d5a d5aVar2 = new d5a(this, (byte) 0);
                this.w = d5aVar2;
                pm.i3(d5aVar2, 340L);
                return;
            }
            return;
        }
        if (d5aVar != null) {
            pm.r(d5aVar);
            this.w = null;
        }
        pm.U3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        f5a f5aVar;
        f5a f5aVar2;
        e0a e0aVar = this.f;
        byte b = e0aVar.k;
        l00 l00Var = this.h;
        int i = 2;
        if (b == 2 && ((l00Var.length() != 0 || ((f5aVar2 = this.n) != null && f5aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l00Var.length() <= 0 && ((f5aVar = this.n) == null || f5aVar.z3 <= 0.5f || (!f5aVar.u3 && f5aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        e0aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = rf6.M0(2131754874, null);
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
        q5a q5aVar = this.K;
        yi8 yi8Var = q5aVar.k0;
        h4a h4aVar = q5aVar.j0;
        q4a q4aVar = q5aVar.b0;
        if (q4aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = yi8Var.getX() + h4aVar.getX();
            float y2 = yi8Var.getY() + h4aVar.getY();
            y72 y72Var = (y72) q4aVar;
            n53 n53Var = (n53) y72Var.b;
            m53 m53Var = n53Var.a;
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            b99 delegate = ((c99) y72Var.c).getDelegate();
            float x2 = m53Var.getX() + x;
            if (n53Var.z == 1) {
                y = m53Var.getY() - pm.m;
            } else {
                y = m53Var.getY() + n53Var.c.getY();
            }
            delegate.o1(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), 1073741824));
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
        wue wueVar = this.J.d1;
        try {
            e0a e0aVar = this.f;
            if (e0aVar != null) {
                e0aVar.a(ave.u0(ave.vf, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int q1 = ave.q1(0.06f, ave.u0(ave.y8, wueVar));
            if (this.H != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.H;
                if (background == shapeDrawable) {
                    if (q1 != this.I) {
                        ave.B1(q1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.I = q1;
                }
            }
            ShapeDrawable Z = ave.Z(pm.M(18.0f), q1);
            this.H = Z;
            frameLayout.setBackground(Z);
            this.I = q1;
        }
    }
}
