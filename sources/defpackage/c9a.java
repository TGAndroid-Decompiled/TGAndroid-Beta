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
public final class c9a extends FrameLayout implements vxb {
    public ShapeDrawable E;
    public int F;
    public final maa G;
    public final maa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final am3 d;
    public final View e;
    public final a5a f;
    public final a00 h;
    public z9a n;
    public float r;
    public ValueAnimator s;
    public iv9 w;
    public boolean x;
    public boolean y;

    public c9a(maa maaVar, Context context, boolean z) {
        super(context);
        yxb yxbVar = maaVar.a1;
        this.H = maaVar;
        this.G = maaVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            ezb.h(cyb.A8, yxbVar, this);
        }
        int M = bm.M(18.0f);
        int i = cyb.tf;
        Drawable Y = cyb.Y(M, cyb.u0(i, yxbVar));
        azb M2 = ezb.M(i);
        frameLayout.setBackground(Y);
        ezb.j(frameLayout, Y, M2, null, yxbVar);
        frameLayout.setClipToOutline(true);
        sj sjVar = hsc.a;
        frameLayout.setOutlineProvider(new fsc(0, bm.M(18.0f)));
        addView(frameLayout, h3f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        a5a a5aVar = new a5a();
        this.f = a5aVar;
        a5aVar.c(0, false, false);
        int i2 = cyb.vf;
        a5aVar.a(cyb.u0(i2, yxbVar));
        imageView.setImageDrawable(a5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final c9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c9a c9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var = c9aVar.h;
                        if (c9aVar.f.k == 1) {
                            a00Var.setText("");
                            c9aVar.G.v(null, true, false);
                            z9a z9aVar = c9aVar.n;
                            if (z9aVar != null) {
                                z9aVar.P1(null);
                                c9aVar.n.Q1(true, true);
                                c9aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            c9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        maa maaVar2 = c9aVar.G;
                        if (!maaVar2.t()) {
                            maaVar2.p();
                            c9aVar.h.requestFocus();
                            maaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var2 = c9aVar.h;
                        a00Var2.setText("");
                        c9aVar.G.v(null, true, false);
                        z9a z9aVar2 = c9aVar.n;
                        if (z9aVar2 != null) {
                            z9aVar2.P1(null);
                            c9aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        c9aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, h3f.e(36, 36, 51));
        am3 am3Var = new am3(this, context, z);
        this.d = am3Var;
        frameLayout.addView(am3Var, h3f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, yxbVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new pm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(hi6.M0(2131745476, null));
        ezb.D(a00Var, i2, yxbVar);
        ezb.X(a00Var, cyb.A6, yxbVar);
        a00Var.setImeOptions(268435459);
        ezb.l(a00Var, 30, cyb.vi, yxbVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        am3Var.addView(a00Var, h3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, 2131231233);
            ezb.x(this, e, i, yxbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            am3Var.addView(view, h3f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final c9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                c9a c9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = c9aVar.h;
                        if (c9aVar.f.k == 1) {
                            a00Var2.setText("");
                            c9aVar.G.v(null, true, false);
                            z9a z9aVar = c9aVar.n;
                            if (z9aVar != null) {
                                z9aVar.P1(null);
                                c9aVar.n.Q1(true, true);
                                c9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            c9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        maa maaVar2 = c9aVar.G;
                        if (!maaVar2.t()) {
                            maaVar2.p();
                            c9aVar.h.requestFocus();
                            maaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = c9aVar.h;
                        a00Var22.setText("");
                        c9aVar.G.v(null, true, false);
                        z9a z9aVar2 = c9aVar.n;
                        if (z9aVar2 != null) {
                            z9aVar2.P1(null);
                            c9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        c9aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i3, yxbVar), 1, bm.M(15.0f));
        azb M3 = ezb.M(i3);
        imageView2.setBackground(c0);
        ezb.j(imageView2, c0, null, M3, yxbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final c9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                c9a c9aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = c9aVar.h;
                        if (c9aVar.f.k == 1) {
                            a00Var2.setText("");
                            c9aVar.G.v(null, true, false);
                            z9a z9aVar = c9aVar.n;
                            if (z9aVar != null) {
                                z9aVar.P1(null);
                                c9aVar.n.Q1(true, true);
                                c9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            c9aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        maa maaVar2 = c9aVar.G;
                        if (!maaVar2.t()) {
                            maaVar2.p();
                            c9aVar.h.requestFocus();
                            maaVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = c9aVar.h;
                        a00Var22.setText("");
                        c9aVar.G.v(null, true, false);
                        z9a z9aVar2 = c9aVar.n;
                        if (z9aVar2 != null) {
                            z9aVar2.P1(null);
                            c9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        c9aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, h3f.e(36, 36, 53));
        if (!ap5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.y8));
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
        ofFloat.addUpdateListener(new e29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        iv9 iv9Var = this.w;
        if (z) {
            if (iv9Var == null) {
                iv9 iv9Var2 = new iv9(this, (byte) 22);
                this.w = iv9Var2;
                bm.g3(iv9Var2, 340L);
                return;
            }
            return;
        }
        if (iv9Var != null) {
            bm.r(iv9Var);
            this.w = null;
        }
        bm.S3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        z9a z9aVar;
        z9a z9aVar2;
        a5a a5aVar = this.f;
        byte b = a5aVar.k;
        a00 a00Var = this.h;
        int i = 2;
        if (b == 2 && ((a00Var.length() != 0 || ((z9aVar2 = this.n) != null && z9aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (a00Var.length() <= 0 && ((z9aVar = this.n) == null || z9aVar.x3 <= 0.5f || (!z9aVar.s3 && z9aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        a5aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = hi6.M0(2131754874, null);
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
        maa maaVar = this.H;
        j09 j09Var = maaVar.h0;
        c9a c9aVar = maaVar.g0;
        l9a l9aVar = maaVar.V;
        if (l9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = j09Var.getX() + c9aVar.getX();
            float y2 = j09Var.getY() + c9aVar.getY();
            l92 l92Var = (l92) l9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            id9 delegate = ((jd9) l92Var.c).getDelegate();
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
        if (ap5.b(this)) {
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
        yxb yxbVar = this.G.a1;
        try {
            a5a a5aVar = this.f;
            if (a5aVar != null) {
                a5aVar.a(cyb.u0(cyb.vf, yxbVar));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = cyb.p1(0.06f, cyb.u0(cyb.y8, yxbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        cyb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable Y = cyb.Y(bm.M(18.0f), p1);
            this.E = Y;
            frameLayout.setBackground(Y);
            this.F = p1;
        }
    }
}
