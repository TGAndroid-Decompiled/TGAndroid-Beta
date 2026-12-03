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
public final class o5a extends FrameLayout implements otb {
    public ShapeDrawable E;
    public int F;
    public final x6a G;
    public final x6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final dl3 d;
    public final View e;
    public final n1a f;
    public final oz h;
    public l6a n;
    public float r;
    public ValueAnimator s;
    public e1a w;
    public boolean x;
    public boolean y;

    public o5a(x6a x6aVar, Context context, boolean z) {
        super(context);
        rtb rtbVar = x6aVar.a1;
        this.H = x6aVar;
        this.G = x6aVar;
        this.x = false;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            uub.h(wtb.G8, rtbVar, this);
        }
        int M = ol.M(18.0f);
        int i = wtb.zf;
        Drawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, rtbVar);
        frameLayout.setClipToOutline(true);
        fj fjVar = znc.a;
        frameLayout.setOutlineProvider(new xnc(0, ol.M(18.0f)));
        addView(frameLayout, sye.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        n1a n1aVar = new n1a();
        this.f = n1aVar;
        n1aVar.c(0, false, false);
        int i2 = wtb.Bf;
        n1aVar.a(wtb.v0(i2, rtbVar));
        imageView.setImageDrawable(n1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o5a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o5a o5aVar = this.b;
                switch (b) {
                    case 0:
                        oz ozVar = o5aVar.h;
                        if (o5aVar.f.k == 1) {
                            ozVar.setText("");
                            o5aVar.G.v(null, true, false);
                            l6a l6aVar = o5aVar.n;
                            if (l6aVar != null) {
                                l6aVar.P1(null);
                                o5aVar.n.Q1(true, true);
                                o5aVar.n.N1();
                            }
                            ozVar.clearAnimation();
                            ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            o5aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        x6a x6aVar2 = o5aVar.G;
                        if (!x6aVar2.t()) {
                            x6aVar2.p();
                            o5aVar.h.requestFocus();
                            x6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        oz ozVar2 = o5aVar.h;
                        ozVar2.setText("");
                        o5aVar.G.v(null, true, false);
                        l6a l6aVar2 = o5aVar.n;
                        if (l6aVar2 != null) {
                            l6aVar2.P1(null);
                            o5aVar.n.Q1(true, true);
                        }
                        ozVar2.clearAnimation();
                        ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        o5aVar.b(false);
                        return;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        dl3 dl3Var = new dl3(this, context, z);
        this.d = dl3Var;
        frameLayout.addView(dl3Var, sye.d(-1, -1.0f, 119, 36.0f, 0.0f, 0.0f, 0.0f));
        oz ozVar = new oz(this, context, rtbVar, (byte) 3);
        this.h = ozVar;
        ozVar.addTextChangedListener(new ol6(this, (byte) 10));
        ozVar.setBackground(null);
        ozVar.setPadding(0, 0, ol.M(4.0f), 0);
        ozVar.setTextSize(1, 16.0f);
        ozVar.setHint(of6.M0(2131745551, null));
        uub.D(ozVar, i2, rtbVar);
        uub.X(ozVar, wtb.G6, rtbVar);
        ozVar.setImeOptions(268435459);
        uub.l(ozVar, 30, wtb.Di, rtbVar);
        ozVar.setCursorSize(ol.M(20.0f));
        ozVar.setGravity(19);
        ozVar.setCursorWidth(1.5f);
        ozVar.setMaxLines(1);
        ozVar.setSingleLine(true);
        ozVar.setLines(1);
        ozVar.setTranslationY(ol.M(-1.0f));
        dl3Var.addView(ozVar, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = z00.e(context, 2131231233);
            uub.x(this, e, i, rtbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            dl3Var.addView(view, sye.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) {
            public final o5a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                o5a o5aVar = this.b;
                switch (b) {
                    case 0:
                        oz ozVar2 = o5aVar.h;
                        if (o5aVar.f.k == 1) {
                            ozVar2.setText("");
                            o5aVar.G.v(null, true, false);
                            l6a l6aVar = o5aVar.n;
                            if (l6aVar != null) {
                                l6aVar.P1(null);
                                o5aVar.n.Q1(true, true);
                                o5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            o5aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        x6a x6aVar2 = o5aVar.G;
                        if (!x6aVar2.t()) {
                            x6aVar2.p();
                            o5aVar.h.requestFocus();
                            x6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        oz ozVar22 = o5aVar.h;
                        ozVar22.setText("");
                        o5aVar.G.v(null, true, false);
                        l6a l6aVar2 = o5aVar.n;
                        if (l6aVar2 != null) {
                            l6aVar2.P1(null);
                            o5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        o5aVar.b(false);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i3, rtbVar), 1, ol.M(15.0f));
        qub M3 = uub.M(i3);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M3, rtbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o5a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                o5a o5aVar = this.b;
                switch (b) {
                    case 0:
                        oz ozVar2 = o5aVar.h;
                        if (o5aVar.f.k == 1) {
                            ozVar2.setText("");
                            o5aVar.G.v(null, true, false);
                            l6a l6aVar = o5aVar.n;
                            if (l6aVar != null) {
                                l6aVar.P1(null);
                                o5aVar.n.Q1(true, true);
                                o5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            o5aVar.b(false);
                            return;
                        }
                        return;
                    case 1:
                        x6a x6aVar2 = o5aVar.G;
                        if (!x6aVar2.t()) {
                            x6aVar2.p();
                            o5aVar.h.requestFocus();
                            x6aVar2.u(0, 0);
                            return;
                        }
                        return;
                    default:
                        oz ozVar22 = o5aVar.h;
                        ozVar22.setText("");
                        o5aVar.G.v(null, true, false);
                        l6a l6aVar2 = o5aVar.n;
                        if (l6aVar2 != null) {
                            l6aVar2.P1(null);
                            o5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        o5aVar.b(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        if (!lm5.d) {
            a();
        }
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5a.a():void");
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
        ofFloat.addUpdateListener(new o89(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(j63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        e1a e1aVar = this.w;
        if (z) {
            if (e1aVar == null) {
                e1a e1aVar2 = new e1a(this, (byte) 10);
                this.w = e1aVar2;
                ol.e3(e1aVar2, 340L);
                return;
            }
            return;
        }
        if (e1aVar != null) {
            ol.r(e1aVar);
            this.w = null;
        }
        ol.Q3(this.c, false, true);
    }

    public final void d(boolean z) {
        ?? r6;
        l6a l6aVar;
        l6a l6aVar2;
        n1a n1aVar = this.f;
        byte b = n1aVar.k;
        oz ozVar = this.h;
        int i = 2;
        if (b == 2 && ((ozVar.length() != 0 || ((l6aVar2 = this.n) != null && l6aVar2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (ozVar.length() <= 0 && ((l6aVar = this.n) == null || l6aVar.w3 <= 0.5f || (!l6aVar.r3 && l6aVar.getSelectedCategory() == null))) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        n1aVar.b(r6);
        ImageView imageView = this.b;
        imageView.setClickable(r6);
        String str = null;
        if (r6 != 0) {
            str = of6.M0(2131754874, null);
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
        x6a x6aVar = this.H;
        rw8 rw8Var = x6aVar.h0;
        o5a o5aVar = x6aVar.g0;
        x5a x5aVar = x6aVar.V;
        if (x5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = rw8Var.getX() + o5aVar.getX();
            float y2 = rw8Var.getY() + o5aVar.getY();
            e92 e92Var = (e92) x5aVar;
            d73 d73Var = (d73) e92Var.b;
            c73 c73Var = d73Var.a;
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            p99 delegate = ((q99) e92Var.c).getDelegate();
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
        if (lm5.b(this)) {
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
        rtb rtbVar = this.G.a1;
        try {
            n1a n1aVar = this.f;
            if (n1aVar != null) {
                n1aVar.a(wtb.v0(wtb.Bf, rtbVar));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (this.y && (frameLayout = this.a) != null) {
            int p1 = wtb.p1(0.06f, wtb.v0(wtb.E8, rtbVar));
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
            ShapeDrawable b0 = wtb.b0(ol.M(18.0f), p1);
            this.E = b0;
            frameLayout.setBackground(b0);
            this.F = p1;
        }
    }
}
