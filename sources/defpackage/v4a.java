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
public final class v4a extends FrameLayout implements ssb {
    public ShapeDrawable E;
    public int F;
    public final e6a G;
    public final e6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final kk3 d;
    public final View e;
    public final u0a f;
    public final bz h;
    public s5a n;
    public float r;
    public ValueAnimator s;
    public j0a w;
    public boolean x;
    public boolean y;

    public v4a(e6a e6aVar, Context context, boolean z) {
        super(context);
        vsb vsbVar = e6aVar.a1;
        this.H = e6aVar;
        this.G = e6aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            xtb.h(zsb.G8, vsbVar, this);
        }
        int M = gl.M(18.0f);
        int i = zsb.zf;
        Drawable b0 = zsb.b0(M, zsb.v0(i, vsbVar));
        ttb M2 = xtb.M(i);
        frameLayout.setBackground(b0);
        xtb.j(frameLayout, b0, M2, null, vsbVar);
        frameLayout.setClipToOutline(true);
        xi xiVar = ymc.a;
        frameLayout.setOutlineProvider(new wmc(0, gl.M(18.0f)));
        addView(frameLayout, rxe.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        u0a u0aVar = new u0a();
        this.f = u0aVar;
        u0aVar.c(0, false, false);
        int i2 = zsb.Bf;
        u0aVar.a(zsb.v0(i2, vsbVar));
        imageView.setImageDrawable(u0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final v4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v4a v4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar = v4aVar.h;
                        if (v4aVar.f.k == 1) {
                            bzVar.setText("");
                            v4aVar.G.v(null, true, false);
                            s5a s5aVar = v4aVar.n;
                            if (s5aVar != null) {
                                s5aVar.O1(null);
                                v4aVar.n.P1(true, true);
                                v4aVar.n.M1();
                            }
                            bzVar.clearAnimation();
                            bzVar.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            v4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        e6a e6aVar2 = v4aVar.G;
                        if (!e6aVar2.t()) {
                            e6aVar2.p();
                            v4aVar.h.requestFocus();
                            e6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar2 = v4aVar.h;
                        bzVar2.setText("");
                        v4aVar.G.v(null, true, false);
                        s5a s5aVar2 = v4aVar.n;
                        if (s5aVar2 != null) {
                            s5aVar2.O1(null);
                            v4aVar.n.P1(true, true);
                        }
                        bzVar2.clearAnimation();
                        bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        v4aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, rxe.e(36, 36, 51));
        kk3 kk3Var = new kk3(this, context, z);
        this.d = kk3Var;
        frameLayout.addView(kk3Var, rxe.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        bz bzVar = new bz(this, context, vsbVar, (byte) 3);
        this.h = bzVar;
        bzVar.addTextChangedListener(new uk6(this, (byte) 10));
        bzVar.setBackground(null);
        bzVar.setPadding(0, 0, gl.M(4.0f), 0);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setHint(ue6.M0(2131745556, null));
        xtb.D(bzVar, i2, vsbVar);
        xtb.X(bzVar, zsb.G6, vsbVar);
        bzVar.setImeOptions(268435459);
        xtb.l(bzVar, 30, zsb.Di, vsbVar);
        bzVar.setCursorSize(gl.M(20.0f));
        bzVar.setGravity(19);
        bzVar.setCursorWidth(1.5f);
        bzVar.setMaxLines(1);
        bzVar.setSingleLine(true);
        bzVar.setLines(1);
        bzVar.setTranslationY(gl.M(-1.0f));
        kk3Var.addView(bzVar, rxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = m00.e(context, 2131231233);
            xtb.x(this, e, i, vsbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            kk3Var.addView(view, rxe.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final v4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v4a v4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar2 = v4aVar.h;
                        if (v4aVar.f.k == 1) {
                            bzVar2.setText("");
                            v4aVar.G.v(null, true, false);
                            s5a s5aVar = v4aVar.n;
                            if (s5aVar != null) {
                                s5aVar.O1(null);
                                v4aVar.n.P1(true, true);
                                v4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            v4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        e6a e6aVar2 = v4aVar.G;
                        if (!e6aVar2.t()) {
                            e6aVar2.p();
                            v4aVar.h.requestFocus();
                            e6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar22 = v4aVar.h;
                        bzVar22.setText("");
                        v4aVar.G.v(null, true, false);
                        s5a s5aVar2 = v4aVar.n;
                        if (s5aVar2 != null) {
                            s5aVar2.O1(null);
                            v4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        v4aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i3, vsbVar), 1, gl.M(15.0f));
        ttb M3 = xtb.M(i3);
        imageView2.setBackground(f0);
        xtb.j(imageView2, f0, null, M3, vsbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final v4a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v4a v4aVar = this.b;
                switch (b) {
                    case 0:
                        bz bzVar2 = v4aVar.h;
                        if (v4aVar.f.k == 1) {
                            bzVar2.setText("");
                            v4aVar.G.v(null, true, false);
                            s5a s5aVar = v4aVar.n;
                            if (s5aVar != null) {
                                s5aVar.O1(null);
                                v4aVar.n.P1(true, true);
                                v4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            v4aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        e6a e6aVar2 = v4aVar.G;
                        if (!e6aVar2.t()) {
                            e6aVar2.p();
                            v4aVar.h.requestFocus();
                            e6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        bz bzVar22 = v4aVar.h;
                        bzVar22.setText("");
                        v4aVar.G.v(null, true, false);
                        s5a s5aVar2 = v4aVar.n;
                        if (s5aVar2 != null) {
                            s5aVar2.O1(null);
                            v4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        v4aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, rxe.e(36, 36, 53));
        if (!rl5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.E8));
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
        ofFloat.addUpdateListener(new t79(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(q53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        j0a j0aVar = this.w;
        if (z) {
            if (j0aVar == null) {
                j0a j0aVar2 = new j0a(this, (byte) 11);
                this.w = j0aVar2;
                gl.e3(j0aVar2, 340L);
                return;
            }
            return;
        }
        if (j0aVar != null) {
            gl.r(j0aVar);
            this.w = null;
        }
        gl.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        s5a s5aVar;
        s5a s5aVar2;
        u0a u0aVar = this.f;
        byte b = u0aVar.k;
        bz bzVar = this.h;
        int i = 2;
        if (b == 2 && ((bzVar.length() != 0 || ((s5aVar2 = this.n) != null && s5aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (bzVar.length() <= 0 && ((s5aVar = this.n) == null || s5aVar.w3 <= 0.5f || (!s5aVar.r3 && s5aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        u0aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = ue6.M0(2131754874, null);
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
        e6a e6aVar = this.H;
        xv8 xv8Var = e6aVar.h0;
        v4a v4aVar = e6aVar.g0;
        e5a e5aVar = e6aVar.V;
        if (e5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = xv8Var.getX() + v4aVar.getX();
            float y2 = xv8Var.getY() + v4aVar.getY();
            r82 r82Var = (r82) e5aVar;
            k63 k63Var = (k63) r82Var.b;
            j63 j63Var = k63Var.a;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            v89 delegate = ((w89) r82Var.c).getDelegate();
            float x2 = j63Var.getX() + x;
            if (k63Var.z == 1) {
                y = j63Var.getY() - gl.m;
            } else {
                y = j63Var.getY() + k63Var.c.getY();
            }
            delegate.q(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (rl5.b(this)) {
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
        vsb vsbVar = this.G.a1;
        try {
            u0a u0aVar = this.f;
            if (u0aVar != null) {
                u0aVar.a(zsb.v0(zsb.Bf, vsbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = zsb.p1(0.06f, zsb.v0(zsb.E8, vsbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (p1 != this.F) {
                        zsb.A1(p1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = p1;
                }
            }
            ShapeDrawable b0 = zsb.b0(gl.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
