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
public final class c8a extends FrameLayout implements fwb {
    public ShapeDrawable E;
    public int F;
    public final m9a G;
    public final m9a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final nl3 d;
    public final View e;
    public final b4a f;
    public final a00 h;
    public a9a n;
    public float r;
    public ValueAnimator s;
    public ku9 w;
    public boolean x;
    public boolean y;

    public c8a(m9a m9aVar, Context context, boolean z) {
        super(context);
        iwb iwbVar = m9aVar.a1;
        this.H = m9aVar;
        this.G = m9aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            lxb.h(nwb.G8, iwbVar, this);
        }
        int M = bm.M(18.0f);
        int i = nwb.zf;
        Drawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        frameLayout.setBackground(b0);
        lxb.j(frameLayout, b0, M2, null, iwbVar);
        frameLayout.setClipToOutline(true);
        sj sjVar = qqc.a;
        frameLayout.setOutlineProvider(new oqc(0, bm.M(18.0f)));
        addView(frameLayout, k1f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        b4a b4aVar = new b4a();
        this.f = b4aVar;
        b4aVar.c(0, false, false);
        int i2 = nwb.Bf;
        b4aVar.a(nwb.w0(i2, iwbVar));
        imageView.setImageDrawable(b4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final c8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c8a c8aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var = c8aVar.h;
                        if (c8aVar.f.k == 1) {
                            a00Var.setText("");
                            c8aVar.G.v(null, true, false);
                            a9a a9aVar = c8aVar.n;
                            if (a9aVar != null) {
                                a9aVar.P1(null);
                                c8aVar.n.Q1(true, true);
                                c8aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            c8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        m9a m9aVar2 = c8aVar.G;
                        if (!m9aVar2.t()) {
                            m9aVar2.p();
                            c8aVar.h.requestFocus();
                            m9aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var2 = c8aVar.h;
                        a00Var2.setText("");
                        c8aVar.G.v(null, true, false);
                        a9a a9aVar2 = c8aVar.n;
                        if (a9aVar2 != null) {
                            a9aVar2.P1(null);
                            c8aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        c8aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, k1f.e(36, 36, 51));
        nl3 nl3Var = new nl3(this, context, z);
        this.d = nl3Var;
        frameLayout.addView(nl3Var, k1f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, iwbVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new sl6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(kh6.M0(2131745500, null));
        lxb.D(a00Var, i2, iwbVar);
        lxb.X(a00Var, nwb.G6, iwbVar);
        a00Var.setImeOptions(268435459);
        lxb.l(a00Var, 30, nwb.Bi, iwbVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        nl3Var.addView(a00Var, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = k10.e(context, 2131231233);
            lxb.x(this, e, i, iwbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            nl3Var.addView(view, k1f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final c8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                c8a c8aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = c8aVar.h;
                        if (c8aVar.f.k == 1) {
                            a00Var2.setText("");
                            c8aVar.G.v(null, true, false);
                            a9a a9aVar = c8aVar.n;
                            if (a9aVar != null) {
                                a9aVar.P1(null);
                                c8aVar.n.Q1(true, true);
                                c8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            c8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        m9a m9aVar2 = c8aVar.G;
                        if (!m9aVar2.t()) {
                            m9aVar2.p();
                            c8aVar.h.requestFocus();
                            m9aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = c8aVar.h;
                        a00Var22.setText("");
                        c8aVar.G.v(null, true, false);
                        a9a a9aVar2 = c8aVar.n;
                        if (a9aVar2 != null) {
                            a9aVar2.P1(null);
                            c8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        c8aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i3, iwbVar), 1, bm.M(15.0f));
        hxb M3 = lxb.M(i3);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M3, iwbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final c8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                c8a c8aVar = this.b;
                switch (b) {
                    case 0:
                        a00 a00Var2 = c8aVar.h;
                        if (c8aVar.f.k == 1) {
                            a00Var2.setText("");
                            c8aVar.G.v(null, true, false);
                            a9a a9aVar = c8aVar.n;
                            if (a9aVar != null) {
                                a9aVar.P1(null);
                                c8aVar.n.Q1(true, true);
                                c8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            c8aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        m9a m9aVar2 = c8aVar.G;
                        if (!m9aVar2.t()) {
                            m9aVar2.p();
                            c8aVar.h.requestFocus();
                            m9aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        a00 a00Var22 = c8aVar.h;
                        a00Var22.setText("");
                        c8aVar.G.v(null, true, false);
                        a9a a9aVar2 = c8aVar.n;
                        if (a9aVar2 != null) {
                            a9aVar2.P1(null);
                            c8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        c8aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, k1f.e(36, 36, 53));
        if (!eo5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.E8));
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
        ofFloat.addUpdateListener(new y8a(this, (byte) 0));
        this.s.setDuration(120L);
        this.s.setInterpolator(t63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        ku9 ku9Var = this.w;
        if (z) {
            if (ku9Var == null) {
                ku9 ku9Var2 = new ku9(this, (byte) 21);
                this.w = ku9Var2;
                bm.g3(ku9Var2, 340L);
                return;
            }
            return;
        }
        if (ku9Var != null) {
            bm.r(ku9Var);
            this.w = null;
        }
        bm.S3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        a9a a9aVar;
        a9a a9aVar2;
        b4a b4aVar = this.f;
        byte b = b4aVar.k;
        a00 a00Var = this.h;
        int i = 2;
        if (b == 2 && ((a00Var.length() != 0 || ((a9aVar2 = this.n) != null && a9aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (a00Var.length() <= 0 && ((a9aVar = this.n) == null || a9aVar.x3 <= 0.5f || (!a9aVar.s3 && a9aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        b4aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = kh6.M0(2131754874, null);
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
        m9a m9aVar = this.H;
        mz8 mz8Var = m9aVar.h0;
        c8a c8aVar = m9aVar.g0;
        l8a l8aVar = m9aVar.V;
        if (l8aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = mz8Var.getX() + c8aVar.getX();
            float y2 = mz8Var.getY() + c8aVar.getY();
            n92 n92Var = (n92) l8aVar;
            n73 n73Var = (n73) n92Var.b;
            m73 m73Var = n73Var.a;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            mc9 delegate = ((nc9) n92Var.c).getDelegate();
            float x2 = m73Var.getX() + x;
            if (n73Var.z == 1) {
                y = m73Var.getY() - bm.m;
            } else {
                y = m73Var.getY() + n73Var.c.getY();
            }
            delegate.r(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (eo5.b(this)) {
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
        iwb iwbVar = this.G.a1;
        try {
            b4a b4aVar = this.f;
            if (b4aVar != null) {
                b4aVar.a(nwb.w0(nwb.Bf, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int r1 = nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (r1 != this.F) {
                        nwb.C1(r1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = r1;
                }
            }
            ShapeDrawable b0 = nwb.b0(bm.M(18.0f), r1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = r1;
        }
    }
}
