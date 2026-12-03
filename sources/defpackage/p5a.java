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
public final class p5a extends FrameLayout implements ptb {
    public ShapeDrawable E;
    public int F;
    public final y6a G;
    public final y6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final el3 d;
    public final View e;
    public final o1a f;
    public final pz h;
    public m6a n;
    public float r;
    public ValueAnimator s;
    public d1a w;
    public boolean x;
    public boolean y;

    public p5a(y6a y6aVar, Context context, boolean z) {
        super(context);
        stb stbVar = y6aVar.a1;
        this.H = y6aVar;
        this.G = y6aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            uub.h(wtb.G8, stbVar, this);
        }
        int M = pl.M(18.0f);
        int i = wtb.zf;
        Drawable b0 = wtb.b0(M, wtb.v0(i, stbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setClipToOutline(true);
        gj gjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, pl.M(18.0f)));
        addView(frameLayout, sye.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        o1a o1aVar = new o1a();
        this.f = o1aVar;
        o1aVar.c(0, false, false);
        int i2 = wtb.Bf;
        o1aVar.a(wtb.v0(i2, stbVar));
        imageView.setImageDrawable(o1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p5a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p5a p5aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            pzVar.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            pzVar.clearAnimation();
                            pzVar.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            p5aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        y6a y6aVar2 = p5aVar.G;
                        if (!y6aVar2.t()) {
                            y6aVar2.p();
                            p5aVar.h.requestFocus();
                            y6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar2 = p5aVar.h;
                        pzVar2.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        pzVar2.clearAnimation();
                        pzVar2.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        p5aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        el3 el3Var = new el3(this, context, z);
        this.d = el3Var;
        frameLayout.addView(el3Var, sye.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        pz pzVar = new pz(this, context, stbVar, (byte) 3);
        this.h = pzVar;
        pzVar.addTextChangedListener(new ql6(this, (byte) 10));
        pzVar.setBackground(null);
        pzVar.setPadding(0, 0, pl.M(4.0f), 0);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setHint(qf6.M0(2131745549, null));
        uub.D(pzVar, i2, stbVar);
        uub.X(pzVar, wtb.G6, stbVar);
        pzVar.setImeOptions(268435459);
        uub.l(pzVar, 30, wtb.Di, stbVar);
        pzVar.setCursorSize(pl.M(20.0f));
        pzVar.setGravity(19);
        pzVar.setCursorWidth(1.5f);
        pzVar.setMaxLines(1);
        pzVar.setSingleLine(true);
        pzVar.setLines(1);
        pzVar.setTranslationY(pl.M(-1.0f));
        el3Var.addView(pzVar, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = a10.e(context, 2131231233);
            uub.x(this, e, i, stbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            el3Var.addView(view, sye.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final p5a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p5a p5aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar2 = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            pzVar2.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            p5aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        y6a y6aVar2 = p5aVar.G;
                        if (!y6aVar2.t()) {
                            y6aVar2.p();
                            p5aVar.h.requestFocus();
                            y6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar22 = p5aVar.h;
                        pzVar22.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        p5aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i3, stbVar), 1, pl.M(15.0f));
        qub M3 = uub.M(i3);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M3, stbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final p5a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p5a p5aVar = this.b;
                switch (b) {
                    case 0:
                        pz pzVar2 = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            pzVar2.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            p5aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        y6a y6aVar2 = p5aVar.G;
                        if (!y6aVar2.t()) {
                            y6aVar2.p();
                            p5aVar.h.requestFocus();
                            y6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        pz pzVar22 = p5aVar.h;
                        pzVar22.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        p5aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        if (!nm5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.E8));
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
        ofFloat.addUpdateListener(new p89(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(k63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        d1a d1aVar = this.w;
        if (z) {
            if (d1aVar == null) {
                d1a d1aVar2 = new d1a(this, (byte) 11);
                this.w = d1aVar2;
                pl.f3(d1aVar2, 340L);
                return;
            }
            return;
        }
        if (d1aVar != null) {
            pl.r(d1aVar);
            this.w = null;
        }
        pl.R3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        m6a m6aVar;
        m6a m6aVar2;
        o1a o1aVar = this.f;
        byte b = o1aVar.k;
        pz pzVar = this.h;
        int i = 2;
        if (b == 2 && ((pzVar.length() != 0 || ((m6aVar2 = this.n) != null && m6aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (pzVar.length() <= 0 && ((m6aVar = this.n) == null || m6aVar.w3 <= 0.5f || (!m6aVar.r3 && m6aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        o1aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = qf6.M0(2131754874, null);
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
        y6a y6aVar = this.H;
        sw8 sw8Var = y6aVar.h0;
        p5a p5aVar = y6aVar.g0;
        y5a y5aVar = y6aVar.V;
        if (y5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = sw8Var.getX() + p5aVar.getX();
            float y2 = sw8Var.getY() + p5aVar.getY();
            f92 f92Var = (f92) y5aVar;
            e73 e73Var = (e73) f92Var.b;
            d73 d73Var = e73Var.a;
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            r99 delegate = ((s99) f92Var.c).getDelegate();
            float x2 = d73Var.getX() + x;
            if (e73Var.z == 1) {
                y = d73Var.getY() - pl.m;
            } else {
                y = d73Var.getY() + e73Var.c.getY();
            }
            delegate.p(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (nm5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(52.0f), 1073741824));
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
        stb stbVar = this.G.a1;
        try {
            o1a o1aVar = this.f;
            if (o1aVar != null) {
                o1aVar.a(wtb.v0(wtb.Bf, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = wtb.p1(0.06f, wtb.v0(wtb.E8, stbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        wtb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = wtb.b0(pl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
