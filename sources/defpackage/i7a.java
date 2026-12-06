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
public final class i7a extends FrameLayout implements kvb {
    public ShapeDrawable E;
    public int F;
    public final r8a G;
    public final r8a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final jl3 d;
    public final View e;
    public final f3a f;
    public final uz h;
    public f8a n;
    public float r;
    public ValueAnimator s;
    public lx9 w;
    public boolean x;
    public boolean y;

    public i7a(r8a r8aVar, Context context, boolean z) {
        super(context);
        nvb nvbVar = r8aVar.a1;
        this.H = r8aVar;
        this.G = r8aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            qwb.h(svb.G8, nvbVar, this);
        }
        int M = ul.M(18.0f);
        int i = svb.zf;
        Drawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar);
        frameLayout.setClipToOutline(true);
        mj mjVar = wpc.a;
        frameLayout.setOutlineProvider(new upc(0, ul.M(18.0f)));
        addView(frameLayout, n0f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        f3a f3aVar = new f3a();
        this.f = f3aVar;
        f3aVar.c(0, false, false);
        int i2 = svb.Bf;
        f3aVar.a(svb.w0(i2, nvbVar));
        imageView.setImageDrawable(f3aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final i7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i7a i7aVar = this.b;
                switch (b) {
                    case 0:
                        uz uzVar = i7aVar.h;
                        if (i7aVar.f.k == 1) {
                            uzVar.setText("");
                            i7aVar.G.v(null, true, false);
                            f8a f8aVar = i7aVar.n;
                            if (f8aVar != null) {
                                f8aVar.P1(null);
                                i7aVar.n.Q1(true, true);
                                i7aVar.n.N1();
                            }
                            uzVar.clearAnimation();
                            uzVar.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            i7aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        r8a r8aVar2 = i7aVar.G;
                        if (!r8aVar2.t()) {
                            r8aVar2.p();
                            i7aVar.h.requestFocus();
                            r8aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        uz uzVar2 = i7aVar.h;
                        uzVar2.setText("");
                        i7aVar.G.v(null, true, false);
                        f8a f8aVar2 = i7aVar.n;
                        if (f8aVar2 != null) {
                            f8aVar2.P1(null);
                            i7aVar.n.Q1(true, true);
                        }
                        uzVar2.clearAnimation();
                        uzVar2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        i7aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, n0f.e(36, 36, 51));
        jl3 jl3Var = new jl3(this, context, z);
        this.d = jl3Var;
        frameLayout.addView(jl3Var, n0f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        uz uzVar = new uz(this, context, nvbVar, (byte) 3);
        this.h = uzVar;
        uzVar.addTextChangedListener(new fm6(this, (byte) 10));
        uzVar.setBackground(null);
        uzVar.setPadding(0, 0, ul.M(4.0f), 0);
        uzVar.setTextSize(1, 16.0f);
        uzVar.setHint(fg6.M0(2131745509, null));
        qwb.D(uzVar, i2, nvbVar);
        qwb.X(uzVar, svb.G6, nvbVar);
        uzVar.setImeOptions(268435459);
        qwb.l(uzVar, 30, svb.Bi, nvbVar);
        uzVar.setCursorSize(ul.M(20.0f));
        uzVar.setGravity(19);
        uzVar.setCursorWidth(1.5f);
        uzVar.setMaxLines(1);
        uzVar.setSingleLine(true);
        uzVar.setLines(1);
        uzVar.setTranslationY(ul.M(-1.0f));
        jl3Var.addView(uzVar, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = f10.e(context, 2131231233);
            qwb.x(this, e, i, nvbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            jl3Var.addView(view, n0f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final i7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                i7a i7aVar = this.b;
                switch (b) {
                    case 0:
                        uz uzVar2 = i7aVar.h;
                        if (i7aVar.f.k == 1) {
                            uzVar2.setText("");
                            i7aVar.G.v(null, true, false);
                            f8a f8aVar = i7aVar.n;
                            if (f8aVar != null) {
                                f8aVar.P1(null);
                                i7aVar.n.Q1(true, true);
                                i7aVar.n.N1();
                            }
                            uzVar2.clearAnimation();
                            uzVar2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            i7aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        r8a r8aVar2 = i7aVar.G;
                        if (!r8aVar2.t()) {
                            r8aVar2.p();
                            i7aVar.h.requestFocus();
                            r8aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        uz uzVar22 = i7aVar.h;
                        uzVar22.setText("");
                        i7aVar.G.v(null, true, false);
                        f8a f8aVar2 = i7aVar.n;
                        if (f8aVar2 != null) {
                            f8aVar2.P1(null);
                            i7aVar.n.Q1(true, true);
                        }
                        uzVar22.clearAnimation();
                        uzVar22.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        i7aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, ul.M(15.0f));
        mwb M3 = qwb.M(i3);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M3, nvbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final i7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                i7a i7aVar = this.b;
                switch (b) {
                    case 0:
                        uz uzVar2 = i7aVar.h;
                        if (i7aVar.f.k == 1) {
                            uzVar2.setText("");
                            i7aVar.G.v(null, true, false);
                            f8a f8aVar = i7aVar.n;
                            if (f8aVar != null) {
                                f8aVar.P1(null);
                                i7aVar.n.Q1(true, true);
                                i7aVar.n.N1();
                            }
                            uzVar2.clearAnimation();
                            uzVar2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            i7aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        r8a r8aVar2 = i7aVar.G;
                        if (!r8aVar2.t()) {
                            r8aVar2.p();
                            i7aVar.h.requestFocus();
                            r8aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        uz uzVar22 = i7aVar.h;
                        uzVar22.setText("");
                        i7aVar.G.v(null, true, false);
                        f8a f8aVar2 = i7aVar.n;
                        if (f8aVar2 != null) {
                            f8aVar2.P1(null);
                            i7aVar.n.Q1(true, true);
                        }
                        uzVar22.clearAnimation();
                        uzVar22.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        i7aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, n0f.e(36, 36, 53));
        if (!an5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.E8));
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
        ofFloat.addUpdateListener(new n49(this, (byte) 26));
        this.s.setDuration(120L);
        this.s.setInterpolator(n63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        lx9 lx9Var = this.w;
        if (z) {
            if (lx9Var == null) {
                lx9 lx9Var2 = new lx9(this, (byte) 15);
                this.w = lx9Var2;
                ul.f3(lx9Var2, 340L);
                return;
            }
            return;
        }
        if (lx9Var != null) {
            ul.r(lx9Var);
            this.w = null;
        }
        ul.R3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        f8a f8aVar;
        f8a f8aVar2;
        f3a f3aVar = this.f;
        byte b = f3aVar.k;
        uz uzVar = this.h;
        int i = 2;
        if (b == 2 && ((uzVar.length() != 0 || ((f8aVar2 = this.n) != null && f8aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (uzVar.length() <= 0 && ((f8aVar = this.n) == null || f8aVar.x3 <= 0.5f || (!f8aVar.s3 && f8aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        f3aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = fg6.M0(2131754874, null);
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
        r8a r8aVar = this.H;
        gy8 gy8Var = r8aVar.h0;
        i7a i7aVar = r8aVar.g0;
        r7a r7aVar = r8aVar.V;
        if (r7aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = gy8Var.getX() + i7aVar.getX();
            float y2 = gy8Var.getY() + i7aVar.getY();
            j92 j92Var = (j92) r7aVar;
            h73 h73Var = (h73) j92Var.b;
            g73 g73Var = h73Var.a;
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            hb9 delegate = ((ib9) j92Var.c).getDelegate();
            float x2 = g73Var.getX() + x;
            if (h73Var.z == 1) {
                y = g73Var.getY() - ul.m;
            } else {
                y = g73Var.getY() + h73Var.c.getY();
            }
            delegate.v(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (an5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(52.0f), 1073741824));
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
        nvb nvbVar = this.G.a1;
        try {
            f3a f3aVar = this.f;
            if (f3aVar != null) {
                f3aVar.a(svb.w0(svb.Bf, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int r1 = svb.r1(0.06f, svb.w0(svb.E8, nvbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (r1 != this.F) {
                        svb.C1(r1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = r1;
                }
            }
            ShapeDrawable b0 = svb.b0(ul.M(18.0f), r1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = r1;
        }
    }
}
