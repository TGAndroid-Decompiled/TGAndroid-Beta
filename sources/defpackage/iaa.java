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
public final class iaa extends FrameLayout implements rle {
    public ShapeDrawable H;
    public int I;
    public final qba J;
    public final qba K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final mm3 d;
    public final View e;
    public final c6a f;
    public final p00 h;
    public fba n;
    public float r;
    public ValueAnimator s;
    public l8a w;
    public boolean x;
    public boolean y;

    public iaa(qba qbaVar, Context context, boolean z) {
        super(context);
        ule uleVar = qbaVar.d1;
        this.K = qbaVar;
        this.J = qbaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            ane.h(yle.A8, uleVar, this);
        }
        int M = nm.M(18.0f);
        int i = yle.tf;
        Drawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        frameLayout.setBackground(Z);
        ane.j(frameLayout, Z, M2, null, uleVar);
        frameLayout.setClipToOutline(true);
        hk hkVar = uif.a;
        frameLayout.setOutlineProvider(new sif(0, nm.M(18.0f)));
        addView(frameLayout, euh.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        c6a c6aVar = new c6a();
        this.f = c6aVar;
        c6aVar.c(0, false, false);
        int i2 = yle.vf;
        c6aVar.a(yle.u0(i2, uleVar));
        imageView.setImageDrawable(c6aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final iaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iaa iaaVar = this.b;
                switch (b) {
                    case 0:
                        p00 p00Var = iaaVar.h;
                        if (iaaVar.f.k == 1) {
                            p00Var.setText("");
                            iaaVar.J.u(null, true, false);
                            fba fbaVar = iaaVar.n;
                            if (fbaVar != null) {
                                fbaVar.R1(null);
                                iaaVar.n.S1(true, true);
                                iaaVar.n.P1();
                            }
                            p00Var.clearAnimation();
                            p00Var.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            iaaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        qba qbaVar2 = iaaVar.J;
                        if (!qbaVar2.s()) {
                            qbaVar2.o();
                            iaaVar.h.requestFocus();
                            qbaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        p00 p00Var2 = iaaVar.h;
                        p00Var2.setText("");
                        iaaVar.J.u(null, true, false);
                        fba fbaVar2 = iaaVar.n;
                        if (fbaVar2 != null) {
                            fbaVar2.R1(null);
                            iaaVar.n.S1(true, true);
                        }
                        p00Var2.clearAnimation();
                        p00Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        iaaVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, euh.e(36, 36, 51));
        mm3 mm3Var = new mm3(this, context, z);
        this.d = mm3Var;
        frameLayout.addView(mm3Var, euh.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        p00 p00Var = new p00(this, context, uleVar, (byte) 3);
        this.h = p00Var;
        p00Var.addTextChangedListener(new i25(this, (byte) 19));
        p00Var.setBackground(null);
        p00Var.setPadding(0, 0, nm.M(4.0f), 0);
        p00Var.setTextSize(1, 16.0f);
        p00Var.setHint(fj6.M0(2131745365, null));
        ane.D(p00Var, i2, uleVar);
        ane.X(p00Var, yle.A6, uleVar);
        p00Var.setImeOptions(268435459);
        ane.l(p00Var, 30, yle.vi, uleVar);
        p00Var.setCursorSize(nm.M(20.0f));
        p00Var.setGravity(19);
        p00Var.setCursorWidth(1.5f);
        p00Var.setMaxLines(1);
        p00Var.setSingleLine(true);
        p00Var.setLines(1);
        p00Var.setTranslationY(nm.M(-1.0f));
        mm3Var.addView(p00Var, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = h50.e(context, 2131231236);
            ane.x(this, e, i, uleVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            mm3Var.addView(view, euh.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final iaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                iaa iaaVar = this.b;
                switch (b) {
                    case 0:
                        p00 p00Var2 = iaaVar.h;
                        if (iaaVar.f.k == 1) {
                            p00Var2.setText("");
                            iaaVar.J.u(null, true, false);
                            fba fbaVar = iaaVar.n;
                            if (fbaVar != null) {
                                fbaVar.R1(null);
                                iaaVar.n.S1(true, true);
                                iaaVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            iaaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        qba qbaVar2 = iaaVar.J;
                        if (!qbaVar2.s()) {
                            qbaVar2.o();
                            iaaVar.h.requestFocus();
                            qbaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        p00 p00Var22 = iaaVar.h;
                        p00Var22.setText("");
                        iaaVar.J.u(null, true, false);
                        fba fbaVar2 = iaaVar.n;
                        if (fbaVar2 != null) {
                            fbaVar2.R1(null);
                            iaaVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        iaaVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, nm.M(15.0f));
        wme M3 = ane.M(i3);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M3, uleVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final iaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                iaa iaaVar = this.b;
                switch (b) {
                    case 0:
                        p00 p00Var2 = iaaVar.h;
                        if (iaaVar.f.k == 1) {
                            p00Var2.setText("");
                            iaaVar.J.u(null, true, false);
                            fba fbaVar = iaaVar.n;
                            if (fbaVar != null) {
                                fbaVar.R1(null);
                                iaaVar.n.S1(true, true);
                                iaaVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            iaaVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        qba qbaVar2 = iaaVar.J;
                        if (!qbaVar2.s()) {
                            qbaVar2.o();
                            iaaVar.h.requestFocus();
                            qbaVar2.t(0, 0);
                            return;
                        }
                        return;
                    default:
                        p00 p00Var22 = iaaVar.h;
                        p00Var22.setText("");
                        iaaVar.J.u(null, true, false);
                        fba fbaVar2 = iaaVar.n;
                        if (fbaVar2 != null) {
                            fbaVar2.R1(null);
                            iaaVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        iaaVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, euh.e(36, 36, 53));
        if (!gp5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iaa.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.y8));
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
        ofFloat.addUpdateListener(new f8a(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(i63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        l8a l8aVar = this.w;
        if (z) {
            if (l8aVar == null) {
                l8a l8aVar2 = new l8a(this, (byte) 3);
                this.w = l8aVar2;
                nm.i3(l8aVar2, 340L);
                return;
            }
            return;
        }
        if (l8aVar != null) {
            nm.r(l8aVar);
            this.w = null;
        }
        nm.U3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        fba fbaVar;
        fba fbaVar2;
        c6a c6aVar = this.f;
        byte b = c6aVar.k;
        p00 p00Var = this.h;
        int i = 2;
        if (b == 2 && ((p00Var.length() != 0 || ((fbaVar2 = this.n) != null && fbaVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (p00Var.length() <= 0 && ((fbaVar = this.n) == null || fbaVar.z3 <= 0.5f || (!fbaVar.u3 && fbaVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        c6aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = fj6.M0(2131754874, null);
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
        qba qbaVar = this.K;
        sn8 sn8Var = qbaVar.k0;
        iaa iaaVar = qbaVar.j0;
        raa raaVar = qbaVar.b0;
        if (raaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = sn8Var.getX() + iaaVar.getX();
            float y2 = sn8Var.getY() + iaaVar.getY();
            f92 f92Var = (f92) raaVar;
            c73 c73Var = (c73) f92Var.b;
            b73 b73Var = c73Var.a;
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            me9 delegate = ((ne9) f92Var.c).getDelegate();
            float x2 = b73Var.getX() + x;
            if (c73Var.z == 1) {
                y = b73Var.getY() - nm.m;
            } else {
                y = b73Var.getY() + c73Var.c.getY();
            }
            delegate.a0(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (gp5.b(this)) {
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
        ule uleVar = this.J.d1;
        try {
            c6a c6aVar = this.f;
            if (c6aVar != null) {
                c6aVar.a(yle.u0(yle.vf, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int q1 = yle.q1(0.06f, yle.u0(yle.y8, uleVar));
            if (this.H != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.H;
                if (background == shapeDrawable) {
                    if (q1 != this.I) {
                        yle.B1(q1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.I = q1;
                }
            }
            ShapeDrawable Z = yle.Z(nm.M(18.0f), q1);
            this.H = Z;
            frameLayout.setBackground(Z);
            this.I = q1;
        }
    }
}
