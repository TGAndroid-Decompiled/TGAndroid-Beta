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
public final class p2a extends FrameLayout implements hqb {
    public ShapeDrawable E;
    public int F;
    public final y3a G;
    public final y3a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final pj3 d;
    public final View e;
    public final ny9 f;
    public final py h;
    public m3a n;
    public float r;
    public ValueAnimator s;
    public jz9 w;
    public boolean x;
    public boolean y;

    public p2a(y3a y3aVar, Context context, boolean z) {
        super(context);
        kqb kqbVar = y3aVar.a1;
        this.H = y3aVar;
        this.G = y3aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            nrb.h(pqb.G8, kqbVar, this);
        }
        int M = gl.M(18.0f);
        int i = pqb.zf;
        Drawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        frameLayout.setBackground(b0);
        nrb.j(frameLayout, b0, M2, null, kqbVar);
        frameLayout.setClipToOutline(true);
        xi xiVar = pkc.a;
        frameLayout.setOutlineProvider(new nkc(0, gl.M(18.0f)));
        addView(frameLayout, que.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ny9 ny9Var = new ny9();
        this.f = ny9Var;
        ny9Var.c(0, false, false);
        int i2 = pqb.Bf;
        ny9Var.a(pqb.v0(i2, kqbVar));
        imageView.setImageDrawable(ny9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p2a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p2a p2aVar = this.b;
                switch (b) {
                    case 0:
                        py pyVar = p2aVar.h;
                        if (p2aVar.f.k == 1) {
                            pyVar.setText("");
                            p2aVar.G.v(null, true, false);
                            m3a m3aVar = p2aVar.n;
                            if (m3aVar != null) {
                                m3aVar.L1(null);
                                p2aVar.n.M1(true, true);
                                p2aVar.n.J1();
                            }
                            pyVar.clearAnimation();
                            pyVar.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            p2aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        y3a y3aVar2 = p2aVar.G;
                        if (!y3aVar2.t()) {
                            y3aVar2.p();
                            p2aVar.h.requestFocus();
                            y3aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        py pyVar2 = p2aVar.h;
                        pyVar2.setText("");
                        p2aVar.G.v(null, true, false);
                        m3a m3aVar2 = p2aVar.n;
                        if (m3aVar2 != null) {
                            m3aVar2.L1(null);
                            p2aVar.n.M1(true, true);
                        }
                        pyVar2.clearAnimation();
                        pyVar2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        p2aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, que.e(36, 36, 51));
        pj3 pj3Var = new pj3(this, context, z);
        this.d = pj3Var;
        frameLayout.addView(pj3Var, que.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        py pyVar = new py(this, context, kqbVar, (byte) 3);
        this.h = pyVar;
        pyVar.addTextChangedListener(new si6(this, (byte) 10));
        pyVar.setBackground(null);
        pyVar.setPadding(0, 0, gl.M(4.0f), 0);
        pyVar.setTextSize(1, 16.0f);
        pyVar.setHint(sc6.M0(2131745556, null));
        nrb.D(pyVar, i2, kqbVar);
        nrb.X(pyVar, pqb.G6, kqbVar);
        pyVar.setImeOptions(268435459);
        nrb.l(pyVar, 30, pqb.Di, kqbVar);
        pyVar.setCursorSize(gl.M(20.0f));
        pyVar.setGravity(19);
        pyVar.setCursorWidth(1.5f);
        pyVar.setMaxLines(1);
        pyVar.setSingleLine(true);
        pyVar.setLines(1);
        pyVar.setTranslationY(gl.M(-1.0f));
        pj3Var.addView(pyVar, que.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = b00.e(context, 2131231233);
            nrb.x(this, e, i, kqbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            pj3Var.addView(view, que.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final p2a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p2a p2aVar = this.b;
                switch (b) {
                    case 0:
                        py pyVar2 = p2aVar.h;
                        if (p2aVar.f.k == 1) {
                            pyVar2.setText("");
                            p2aVar.G.v(null, true, false);
                            m3a m3aVar = p2aVar.n;
                            if (m3aVar != null) {
                                m3aVar.L1(null);
                                p2aVar.n.M1(true, true);
                                p2aVar.n.J1();
                            }
                            pyVar2.clearAnimation();
                            pyVar2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            p2aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        y3a y3aVar2 = p2aVar.G;
                        if (!y3aVar2.t()) {
                            y3aVar2.p();
                            p2aVar.h.requestFocus();
                            y3aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        py pyVar22 = p2aVar.h;
                        pyVar22.setText("");
                        p2aVar.G.v(null, true, false);
                        m3a m3aVar2 = p2aVar.n;
                        if (m3aVar2 != null) {
                            m3aVar2.L1(null);
                            p2aVar.n.M1(true, true);
                        }
                        pyVar22.clearAnimation();
                        pyVar22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        p2aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, gl.M(15.0f));
        jrb M3 = nrb.M(i3);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M3, kqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final p2a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p2a p2aVar = this.b;
                switch (b) {
                    case 0:
                        py pyVar2 = p2aVar.h;
                        if (p2aVar.f.k == 1) {
                            pyVar2.setText("");
                            p2aVar.G.v(null, true, false);
                            m3a m3aVar = p2aVar.n;
                            if (m3aVar != null) {
                                m3aVar.L1(null);
                                p2aVar.n.M1(true, true);
                                p2aVar.n.J1();
                            }
                            pyVar2.clearAnimation();
                            pyVar2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            p2aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        y3a y3aVar2 = p2aVar.G;
                        if (!y3aVar2.t()) {
                            y3aVar2.p();
                            p2aVar.h.requestFocus();
                            y3aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        py pyVar22 = p2aVar.h;
                        pyVar22.setText("");
                        p2aVar.G.v(null, true, false);
                        m3a m3aVar2 = p2aVar.n;
                        if (m3aVar2 != null) {
                            m3aVar2.L1(null);
                            p2aVar.n.M1(true, true);
                        }
                        pyVar22.clearAnimation();
                        pyVar22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        p2aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, que.e(36, 36, 53));
        if (!qj5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.E8));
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
        ofFloat.addUpdateListener(new k69(this, (byte) 18));
        this.s.setDuration(120L);
        this.s.setInterpolator(t43.h);
        this.s.start();
    }

    public final void c(boolean z) {
        jz9 jz9Var = this.w;
        if (z) {
            if (jz9Var == null) {
                jz9 jz9Var2 = new jz9(this, (byte) 7);
                this.w = jz9Var2;
                gl.e3(jz9Var2, 340L);
                return;
            }
            return;
        }
        if (jz9Var != null) {
            gl.r(jz9Var);
            this.w = null;
        }
        gl.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        m3a m3aVar;
        m3a m3aVar2;
        ny9 ny9Var = this.f;
        byte b = ny9Var.k;
        py pyVar = this.h;
        int i = 2;
        if (b == 2 && ((pyVar.length() != 0 || ((m3aVar2 = this.n) != null && m3aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (pyVar.length() <= 0 && ((m3aVar = this.n) == null || m3aVar.w3 <= 0.5f || (!m3aVar.r3 && m3aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        ny9Var.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = sc6.M0(2131754874, null);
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
        y3a y3aVar = this.H;
        ot8 ot8Var = y3aVar.h0;
        p2a p2aVar = y3aVar.g0;
        y2a y2aVar = y3aVar.V;
        if (y2aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = ot8Var.getX() + p2aVar.getX();
            float y2 = ot8Var.getY() + p2aVar.getY();
            w72 w72Var = (w72) y2aVar;
            n53 n53Var = (n53) w72Var.b;
            m53 m53Var = n53Var.a;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            p69 delegate = ((q69) w72Var.c).getDelegate();
            float x2 = m53Var.getX() + x;
            if (n53Var.z == 1) {
                y = m53Var.getY() - gl.m;
            } else {
                y = m53Var.getY() + n53Var.c.getY();
            }
            delegate.j(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(52.0f), 1073741824));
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
        kqb kqbVar = this.G.a1;
        try {
            ny9 ny9Var = this.f;
            if (ny9Var != null) {
                ny9Var.a(pqb.v0(pqb.Bf, kqbVar));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = pqb.p1(0.06f, pqb.v0(pqb.E8, kqbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        pqb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = pqb.b0(gl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
