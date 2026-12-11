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
public final class v7a extends FrameLayout implements bwb {
    public ShapeDrawable E;
    public int F;
    public final e9a G;
    public final e9a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ml3 d;
    public final View e;
    public final s3a f;
    public final zz h;
    public s8a n;
    public float r;
    public ValueAnimator s;
    public mw9 w;
    public boolean x;
    public boolean y;

    public v7a(e9a e9aVar, Context context, boolean z) {
        super(context);
        ewb ewbVar = e9aVar.a1;
        this.H = e9aVar;
        this.G = e9aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            hxb.h(jwb.G8, ewbVar, this);
        }
        int M = am.M(18.0f);
        int i = jwb.zf;
        Drawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        frameLayout.setBackground(b0);
        hxb.j(frameLayout, b0, M2, null, ewbVar);
        frameLayout.setClipToOutline(true);
        rj rjVar = gqc.a;
        frameLayout.setOutlineProvider(new eqc(0, am.M(18.0f)));
        addView(frameLayout, b1f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        s3a s3aVar = new s3a();
        this.f = s3aVar;
        s3aVar.c(0, false, false);
        int i2 = jwb.Bf;
        s3aVar.a(jwb.w0(i2, ewbVar));
        imageView.setImageDrawable(s3aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final v7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v7a v7aVar = this.b;
                switch (b) {
                    case 0:
                        zz zzVar = v7aVar.h;
                        if (v7aVar.f.k == 1) {
                            zzVar.setText("");
                            v7aVar.G.v(null, true, false);
                            s8a s8aVar = v7aVar.n;
                            if (s8aVar != null) {
                                s8aVar.P1(null);
                                v7aVar.n.Q1(true, true);
                                v7aVar.n.N1();
                            }
                            zzVar.clearAnimation();
                            zzVar.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            v7aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        e9a e9aVar2 = v7aVar.G;
                        if (!e9aVar2.t()) {
                            e9aVar2.p();
                            v7aVar.h.requestFocus();
                            e9aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        zz zzVar2 = v7aVar.h;
                        zzVar2.setText("");
                        v7aVar.G.v(null, true, false);
                        s8a s8aVar2 = v7aVar.n;
                        if (s8aVar2 != null) {
                            s8aVar2.P1(null);
                            v7aVar.n.Q1(true, true);
                        }
                        zzVar2.clearAnimation();
                        zzVar2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        v7aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, b1f.e(36, 36, 51));
        ml3 ml3Var = new ml3(this, context, z);
        this.d = ml3Var;
        frameLayout.addView(ml3Var, b1f.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        zz zzVar = new zz(this, context, ewbVar, (byte) 3);
        this.h = zzVar;
        zzVar.addTextChangedListener(new rl6(this, (byte) 12));
        zzVar.setBackground(null);
        zzVar.setPadding(0, 0, am.M(4.0f), 0);
        zzVar.setTextSize(1, 16.0f);
        zzVar.setHint(jh6.M0(2131745492, null));
        hxb.D(zzVar, i2, ewbVar);
        hxb.X(zzVar, jwb.G6, ewbVar);
        zzVar.setImeOptions(268435459);
        hxb.l(zzVar, 30, jwb.Bi, ewbVar);
        zzVar.setCursorSize(am.M(20.0f));
        zzVar.setGravity(19);
        zzVar.setCursorWidth(1.5f);
        zzVar.setMaxLines(1);
        zzVar.setSingleLine(true);
        zzVar.setLines(1);
        zzVar.setTranslationY(am.M(-1.0f));
        ml3Var.addView(zzVar, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = j10.e(context, 2131231233);
            hxb.x(this, e, i, ewbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            ml3Var.addView(view, b1f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final v7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v7a v7aVar = this.b;
                switch (b) {
                    case 0:
                        zz zzVar2 = v7aVar.h;
                        if (v7aVar.f.k == 1) {
                            zzVar2.setText("");
                            v7aVar.G.v(null, true, false);
                            s8a s8aVar = v7aVar.n;
                            if (s8aVar != null) {
                                s8aVar.P1(null);
                                v7aVar.n.Q1(true, true);
                                v7aVar.n.N1();
                            }
                            zzVar2.clearAnimation();
                            zzVar2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            v7aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        e9a e9aVar2 = v7aVar.G;
                        if (!e9aVar2.t()) {
                            e9aVar2.p();
                            v7aVar.h.requestFocus();
                            e9aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        zz zzVar22 = v7aVar.h;
                        zzVar22.setText("");
                        v7aVar.G.v(null, true, false);
                        s8a s8aVar2 = v7aVar.n;
                        if (s8aVar2 != null) {
                            s8aVar2.P1(null);
                            v7aVar.n.Q1(true, true);
                        }
                        zzVar22.clearAnimation();
                        zzVar22.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        v7aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, am.M(15.0f));
        dxb M3 = hxb.M(i3);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M3, ewbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final v7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v7a v7aVar = this.b;
                switch (b) {
                    case 0:
                        zz zzVar2 = v7aVar.h;
                        if (v7aVar.f.k == 1) {
                            zzVar2.setText("");
                            v7aVar.G.v(null, true, false);
                            s8a s8aVar = v7aVar.n;
                            if (s8aVar != null) {
                                s8aVar.P1(null);
                                v7aVar.n.Q1(true, true);
                                v7aVar.n.N1();
                            }
                            zzVar2.clearAnimation();
                            zzVar2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            v7aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        e9a e9aVar2 = v7aVar.G;
                        if (!e9aVar2.t()) {
                            e9aVar2.p();
                            v7aVar.h.requestFocus();
                            e9aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        zz zzVar22 = v7aVar.h;
                        zzVar22.setText("");
                        v7aVar.G.v(null, true, false);
                        s8a s8aVar2 = v7aVar.n;
                        if (s8aVar2 != null) {
                            s8aVar2.P1(null);
                            v7aVar.n.Q1(true, true);
                        }
                        zzVar22.clearAnimation();
                        zzVar22.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        v7aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, b1f.e(36, 36, 53));
        if (!do5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v7a.a():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.E8));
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
        ofFloat.addUpdateListener(new e39(this, (byte) 28));
        this.s.setDuration(120L);
        this.s.setInterpolator(r63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        mw9 mw9Var = this.w;
        if (z) {
            if (mw9Var == null) {
                mw9 mw9Var2 = new mw9(this, (byte) 19);
                this.w = mw9Var2;
                am.g3(mw9Var2, 340L);
                return;
            }
            return;
        }
        if (mw9Var != null) {
            am.r(mw9Var);
            this.w = null;
        }
        am.S3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        s8a s8aVar;
        s8a s8aVar2;
        s3a s3aVar = this.f;
        byte b = s3aVar.k;
        zz zzVar = this.h;
        int i = 2;
        if (b == 2 && ((zzVar.length() != 0 || ((s8aVar2 = this.n) != null && s8aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (zzVar.length() <= 0 && ((s8aVar = this.n) == null || s8aVar.x3 <= 0.5f || (!s8aVar.s3 && s8aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        s3aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = jh6.M0(2131754874, null);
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
        e9a e9aVar = this.H;
        dz8 dz8Var = e9aVar.h0;
        v7a v7aVar = e9aVar.g0;
        e8a e8aVar = e9aVar.V;
        if (e8aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = dz8Var.getX() + v7aVar.getX();
            float y2 = dz8Var.getY() + v7aVar.getY();
            l92 l92Var = (l92) e8aVar;
            l73 l73Var = (l73) l92Var.b;
            k73 k73Var = l73Var.a;
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            dc9 delegate = ((ec9) l92Var.c).getDelegate();
            float x2 = k73Var.getX() + x;
            if (l73Var.z == 1) {
                y = k73Var.getY() - am.m;
            } else {
                y = k73Var.getY() + l73Var.c.getY();
            }
            delegate.r(canvas, rectF, 0.0f, x2, y + y2, 255, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (do5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(52.0f), 1073741824));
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
        ewb ewbVar = this.G.a1;
        try {
            s3a s3aVar = this.f;
            if (s3aVar != null) {
                s3aVar.a(jwb.w0(jwb.Bf, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int r1 = jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar));
            if (this.E != null) {
                Drawable background = frameLayout.getBackground();
                ShapeDrawable shapeDrawable = this.E;
                if (background == shapeDrawable) {
                    if (r1 != this.F) {
                        jwb.C1(r1, shapeDrawable);
                        frameLayout.invalidate();
                    }
                    this.F = r1;
                }
            }
            ShapeDrawable b0 = jwb.b0(am.M(18.0f), r1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = r1;
        }
    }
}
