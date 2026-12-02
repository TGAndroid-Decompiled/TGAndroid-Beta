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
    public final dl3 d;
    public final View e;
    public final o1a f;
    public final oz h;
    public m6a n;
    public float r;
    public ValueAnimator s;
    public f1a w;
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
            vub.h(xtb.G8, stbVar, this);
        }
        int M = ol.M(18.0f);
        int i = xtb.zf;
        Drawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        frameLayout.setBackground(b0);
        vub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setClipToOutline(true);
        fj fjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, ol.M(18.0f)));
        addView(frameLayout, tye.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        o1a o1aVar = new o1a();
        this.f = o1aVar;
        o1aVar.c(0, false, false);
        int i2 = xtb.Bf;
        o1aVar.a(xtb.v0(i2, stbVar));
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
                        oz ozVar = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            ozVar.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            ozVar.clearAnimation();
                            ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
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
                        oz ozVar2 = p5aVar.h;
                        ozVar2.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        ozVar2.clearAnimation();
                        ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        p5aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, tye.e(36, 36, 51));
        dl3 dl3Var = new dl3(this, context, z);
        this.d = dl3Var;
        frameLayout.addView(dl3Var, tye.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        oz ozVar = new oz(this, context, stbVar, (byte) 3);
        this.h = ozVar;
        ozVar.addTextChangedListener(new pl6(this, (byte) 10));
        ozVar.setBackground(null);
        ozVar.setPadding(0, 0, ol.M(4.0f), 0);
        ozVar.setTextSize(1, 16.0f);
        ozVar.setHint(pf6.M0(2131745551, null));
        vub.D(ozVar, i2, stbVar);
        vub.X(ozVar, xtb.G6, stbVar);
        ozVar.setImeOptions(268435459);
        vub.l(ozVar, 30, xtb.Di, stbVar);
        ozVar.setCursorSize(ol.M(20.0f));
        ozVar.setGravity(19);
        ozVar.setCursorWidth(1.5f);
        ozVar.setMaxLines(1);
        ozVar.setSingleLine(true);
        ozVar.setLines(1);
        ozVar.setTranslationY(ol.M(-1.0f));
        dl3Var.addView(ozVar, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = z00.e(context, 2131231233);
            vub.x(this, e, i, stbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            dl3Var.addView(view, tye.e(18, -1, 3));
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
                        oz ozVar2 = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            ozVar2.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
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
                        oz ozVar22 = p5aVar.h;
                        ozVar22.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        p5aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 1, ol.M(15.0f));
        rub M3 = vub.M(i3);
        imageView2.setBackground(f0);
        vub.j(imageView2, f0, null, M3, stbVar);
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
                        oz ozVar2 = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            ozVar2.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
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
                        oz ozVar22 = p5aVar.h;
                        ozVar22.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        p5aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, tye.e(36, 36, 53));
        if (!mm5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.E8));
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
        this.s.setInterpolator(j63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        f1a f1aVar = this.w;
        if (z) {
            if (f1aVar == null) {
                f1a f1aVar2 = new f1a(this, (byte) 10);
                this.w = f1aVar2;
                ol.e3(f1aVar2, 340L);
                return;
            }
            return;
        }
        if (f1aVar != null) {
            ol.r(f1aVar);
            this.w = null;
        }
        ol.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        m6a m6aVar;
        m6a m6aVar2;
        o1a o1aVar = this.f;
        byte b = o1aVar.k;
        oz ozVar = this.h;
        int i = 2;
        if (b == 2 && ((ozVar.length() != 0 || ((m6aVar2 = this.n) != null && m6aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (ozVar.length() <= 0 && ((m6aVar = this.n) == null || m6aVar.w3 <= 0.5f || (!m6aVar.r3 && m6aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        o1aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = pf6.M0(2131754874, null);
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
            e92 e92Var = (e92) y5aVar;
            d73 d73Var = (d73) e92Var.b;
            c73 c73Var = d73Var.a;
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            q99 delegate = ((r99) e92Var.c).getDelegate();
            float x2 = c73Var.getX() + x;
            if (d73Var.z == 1) {
                y = c73Var.getY() - ol.m;
            } else {
                y = c73Var.getY() + d73Var.c.getY();
            }
            delegate.p(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(52.0f), 1073741824));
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
                o1aVar.a(xtb.v0(xtb.Bf, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        xtb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = xtb.b0(ol.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
