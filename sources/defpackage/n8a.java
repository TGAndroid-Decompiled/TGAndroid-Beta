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
public final class n8a extends FrameLayout implements tie {
    public ShapeDrawable H;
    public int I;
    public final v9a J;
    public final v9a K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final lm3 d;
    public final View e;
    public final h4a f;
    public final p00 h;
    public k9a n;
    public float r;
    public ValueAnimator s;
    public i7a w;
    public boolean x;
    public boolean y;

    public n8a(v9a v9aVar, Context context, boolean z) {
        super(context);
        wie wieVar = v9aVar.d1;
        this.K = v9aVar;
        this.J = v9aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            cke.h(aje.A8, wieVar, this);
        }
        int M = nm.M(18.0f);
        int i = aje.tf;
        Drawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        frameLayout.setBackground(Z);
        cke.j(frameLayout, Z, M2, null, wieVar);
        frameLayout.setClipToOutline(true);
        hk hkVar = xef.a;
        frameLayout.setOutlineProvider(new vef(0, nm.M(18.0f)));
        addView(frameLayout, nqh.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        h4a h4aVar = new h4a();
        this.f = h4aVar;
        h4aVar.c(0, false, false);
        int i2 = aje.vf;
        h4aVar.a(aje.u0(i2, wieVar));
        imageView.setImageDrawable(h4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final n8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n8a n8aVar = this.b;
                switch (b) {
                    case 0:
                        p00 p00Var = n8aVar.h;
                        if (n8aVar.f.k == 1) {
                            p00Var.setText("");
                            n8aVar.J.u(null, true, false);
                            k9a k9aVar = n8aVar.n;
                            if (k9aVar != null) {
                                k9aVar.R1(null);
                                n8aVar.n.S1(true, true);
                                n8aVar.n.P1();
                            }
                            p00Var.clearAnimation();
                            p00Var.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            n8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        v9a v9aVar2 = n8aVar.J;
                        if (!v9aVar2.s()) {
                            v9aVar2.o();
                            n8aVar.h.requestFocus();
                            v9aVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        p00 p00Var2 = n8aVar.h;
                        p00Var2.setText("");
                        n8aVar.J.u(null, true, false);
                        k9a k9aVar2 = n8aVar.n;
                        if (k9aVar2 != null) {
                            k9aVar2.R1(null);
                            n8aVar.n.S1(true, true);
                        }
                        p00Var2.clearAnimation();
                        p00Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        n8aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, nqh.e(36, 36, 51));
        lm3 lm3Var = new lm3(this, context, z);
        this.d = lm3Var;
        frameLayout.addView(lm3Var, nqh.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        p00 p00Var = new p00(this, context, wieVar, (byte) 3);
        this.h = p00Var;
        p00Var.addTextChangedListener(new h25(this, (byte) 19));
        p00Var.setBackground(null);
        p00Var.setPadding(0, 0, nm.M(4.0f), 0);
        p00Var.setTextSize(1, 16.0f);
        p00Var.setHint(ki6.M0(2131745398, null));
        cke.D(p00Var, i2, wieVar);
        cke.X(p00Var, aje.A6, wieVar);
        p00Var.setImeOptions(268435459);
        cke.l(p00Var, 30, aje.vi, wieVar);
        p00Var.setCursorSize(nm.M(20.0f));
        p00Var.setGravity(19);
        p00Var.setCursorWidth(1.5f);
        p00Var.setMaxLines(1);
        p00Var.setSingleLine(true);
        p00Var.setLines(1);
        p00Var.setTranslationY(nm.M(-1.0f));
        lm3Var.addView(p00Var, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = h50.e(context, 2131231236);
            cke.x(this, e, i, wieVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            lm3Var.addView(view, nqh.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final n8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                n8a n8aVar = this.b;
                switch (b) {
                    case 0:
                        p00 p00Var2 = n8aVar.h;
                        if (n8aVar.f.k == 1) {
                            p00Var2.setText("");
                            n8aVar.J.u(null, true, false);
                            k9a k9aVar = n8aVar.n;
                            if (k9aVar != null) {
                                k9aVar.R1(null);
                                n8aVar.n.S1(true, true);
                                n8aVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            n8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        v9a v9aVar2 = n8aVar.J;
                        if (!v9aVar2.s()) {
                            v9aVar2.o();
                            n8aVar.h.requestFocus();
                            v9aVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        p00 p00Var22 = n8aVar.h;
                        p00Var22.setText("");
                        n8aVar.J.u(null, true, false);
                        k9a k9aVar2 = n8aVar.n;
                        if (k9aVar2 != null) {
                            k9aVar2.R1(null);
                            n8aVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        n8aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, nm.M(15.0f));
        yje M3 = cke.M(i3);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M3, wieVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final n8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                n8a n8aVar = this.b;
                switch (b) {
                    case 0:
                        p00 p00Var2 = n8aVar.h;
                        if (n8aVar.f.k == 1) {
                            p00Var2.setText("");
                            n8aVar.J.u(null, true, false);
                            k9a k9aVar = n8aVar.n;
                            if (k9aVar != null) {
                                k9aVar.R1(null);
                                n8aVar.n.S1(true, true);
                                n8aVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            n8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        v9a v9aVar2 = n8aVar.J;
                        if (!v9aVar2.s()) {
                            v9aVar2.o();
                            n8aVar.h.requestFocus();
                            v9aVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        p00 p00Var22 = n8aVar.h;
                        p00Var22.setText("");
                        n8aVar.J.u(null, true, false);
                        k9a k9aVar2 = n8aVar.n;
                        if (k9aVar2 != null) {
                            k9aVar2.R1(null);
                            n8aVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        n8aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, nqh.e(36, 36, 53));
        if (!ep5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n8a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.y8));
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
        ofFloat.addUpdateListener(new k6a(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(h63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        i7a i7aVar = this.w;
        if (z) {
            if (i7aVar == null) {
                i7a i7aVar2 = new i7a(this, (byte) 1);
                this.w = i7aVar2;
                nm.i3(i7aVar2, 340L);
                return;
            }
            return;
        }
        if (i7aVar != null) {
            nm.r(i7aVar);
            this.w = null;
        }
        nm.U3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        k9a k9aVar;
        k9a k9aVar2;
        h4a h4aVar = this.f;
        byte b = h4aVar.k;
        p00 p00Var = this.h;
        int i = 2;
        if (b == 2 && ((p00Var.length() != 0 || ((k9aVar2 = this.n) != null && k9aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (p00Var.length() <= 0 && ((k9aVar = this.n) == null || k9aVar.z3 <= 0.5f || (!k9aVar.u3 && k9aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        h4aVar.b(r6);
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
        v9a v9aVar = this.K;
        am8 am8Var = v9aVar.k0;
        n8a n8aVar = v9aVar.j0;
        w8a w8aVar = v9aVar.b0;
        if (w8aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = am8Var.getX() + n8aVar.getX();
            float y2 = am8Var.getY() + n8aVar.getY();
            e92 e92Var = (e92) w8aVar;
            b73 b73Var = (b73) e92Var.b;
            a73 a73Var = b73Var.a;
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            uc9 delegate = ((vc9) e92Var.c).getDelegate();
            float x2 = a73Var.getX() + x;
            if (b73Var.z == 1) {
                y = a73Var.getY() - nm.m;
            } else {
                y = a73Var.getY() + b73Var.c.getY();
            }
            delegate.Z(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), 1073741824));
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
        wie wieVar = this.J.d1;
        try {
            h4a h4aVar = this.f;
            if (h4aVar != null) {
                h4aVar.a(aje.u0(aje.vf, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int q1 = aje.q1(0.06f, aje.u0(aje.y8, wieVar));
            if (this.H != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.H;
                if (background == shapeDrawable) {
                    if (q1 != this.I) {
                        aje.B1(q1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.I = q1;
                }
            }
            ShapeDrawable Z = aje.Z(nm.M(18.0f), q1);
            this.H = Z;
            frameLayout.setBackground(Z);
            this.I = q1;
        }
    }
}
