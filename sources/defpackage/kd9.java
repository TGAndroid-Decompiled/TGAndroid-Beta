package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class kd9 extends FrameLayout {
    public int E;
    public boolean F;
    public x9b G;
    public final hd9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final hd9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final md9 Q;
    public final jd9 a;
    public final jd9 b;
    public final jd9 c;
    public final ImageReceiver d;
    public ae9 e;
    public zt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public kd9(md9 md9Var, Context context) {
        super(context);
        this.Q = md9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new hd9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new hd9(this, (byte) 1);
        this.P = true;
        jd9 jd9Var = new jd9(this, context, (byte) 0);
        this.a = jd9Var;
        jd9 jd9Var2 = new jd9(this, context, (byte) 1);
        this.b = jd9Var2;
        jd9Var.getImageReceiver().M(0);
        jd9Var.getImageReceiver().v0 = false;
        jd9 jd9Var3 = new jd9(this, context, (byte) 2);
        this.c = jd9Var3;
        addView(jd9Var, l3f.e(34, 34, 17));
        addView(jd9Var3, l3f.e(34, 34, 17));
        addView(jd9Var2, l3f.e(34, 34, 17));
        if (md9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        jd9Var.setLayerNum(Integer.MAX_VALUE);
        jd9Var2.setLayerNum(Integer.MAX_VALUE);
        jd9Var2.a.M(0);
        ImageReceiver imageReceiver = jd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        jd9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        jd9 jd9Var = this.b;
        qm qmVar = jd9Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = jd9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            md9 md9Var = this.Q;
            if (md9Var.y0 == null && !this.O && md9Var.H0) {
                if (imageReceiver.y().b0 <= 2) {
                    imageReceiver.y().stop();
                    return;
                }
                return;
            }
            imageReceiver.y().start();
        }
    }

    public final void b(int i) {
        float f;
        float f2;
        float f3 = 0.76f;
        if (!this.Q.k0) {
            c();
            this.n = true;
            if (!this.r) {
                this.b.setVisibility(0);
                jd9 jd9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                jd9Var.setScaleY(f4 * f2);
                jd9 jd9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                jd9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        bm.r(this.H);
        if (this.r) {
            if (this.a.getImageReceiver().y() != null && !this.a.getImageReceiver().y().u() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.F = false;
                    this.a.getImageReceiver().y().stop();
                    this.a.getImageReceiver().y().J(0, false, false);
                    this.H.run();
                    return;
                }
                this.F = true;
                this.a.getImageReceiver().y().stop();
                this.a.getImageReceiver().y().J(0, false, false);
                bm.g3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            jd9 jd9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            jd9Var3.setScaleY(f6 * f);
            jd9 jd9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            jd9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new h29(this, (byte) 11));
            this.K.setDuration(150L);
            this.K.setInterpolator(f73.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        md9 md9Var = this.Q;
        float f3 = 1.0f;
        jd9 jd9Var = this.b;
        if (z) {
            bm.r(this.H);
            jd9 jd9Var2 = this.a;
            if (jd9Var2.getImageReceiver().y() != null && !jd9Var2.getImageReceiver().y().u()) {
                jd9Var2.getImageReceiver().y().stop();
                if (md9Var.k0) {
                    jd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    jd9Var2.getImageReceiver().y().J(jd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            jd9Var.setVisibility(4);
            jd9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            jd9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            jd9Var.setScaleX(f5 * f3);
        } else {
            jd9Var.animate().cancel();
            if (md9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                jd9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                jd9Var.setScaleX(f7 * f3);
            } else {
                jd9Var.setScaleY(0.0f);
                jd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ae9 ae9Var) {
        boolean z;
        boolean z2;
        int i2;
        md9 md9Var = this.Q;
        cyb cybVar = md9Var.l0;
        byte b = md9Var.N0;
        f(ae9Var, false);
        ae9 ae9Var2 = this.e;
        if (ae9Var2 != null && ae9Var2.equals(ae9Var)) {
            this.E = i;
            e(ae9Var);
            return;
        }
        boolean p = ilc.h(md9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && ae9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        jd9 jd9Var = this.b;
        if (z && this.f == null) {
            zt8 zt8Var = new zt8(1, null, getContext());
            this.f = zt8Var;
            zt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(jd9Var.getImageReceiver());
            addView(this.f, l3f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        zt8 zt8Var2 = this.f;
        if (zt8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            zt8Var2.setVisibility(i2);
        }
        c();
        this.e = ae9Var;
        if (!ae9Var.a && (ae9Var.f == null || ((!md9Var.n() && !md9Var.H0) || !bf6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ae9 ae9Var3 = this.e;
        boolean z3 = ae9Var3.a;
        jd9 jd9Var2 = this.c;
        jd9 jd9Var3 = this.a;
        if (!z3 && ae9Var3.f == null) {
            jd9Var2.getImageReceiver().f();
            jd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, md9Var.K, this.e.g);
            qm qmVar2 = new qm(3, md9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = gyb.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                izb.x(this, qmVar, i3, cybVar, mode);
                izb.x(this, qmVar2, i3, cybVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            jd9Var2.setAnimatedEmojiDrawable(qmVar);
            jd9Var.setAnimatedEmojiDrawable(qmVar2);
            zt8 zt8Var3 = this.f;
            if (zt8Var3 != null) {
                zt8Var3.setAnimatedEmojiDrawable(qmVar2);
            }
        } else {
            e(ae9Var);
            jd9Var2.setAnimatedEmojiDrawable(null);
            if (jd9Var3.getImageReceiver().y() != null) {
                jd9Var3.getImageReceiver().y().J(0, false, false);
            }
            zt8 zt8Var4 = this.f;
            if (zt8Var4 != null) {
                zt8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            jd9Var3.setVisibility(8);
            jd9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            jd9Var3.setVisibility(0);
            jd9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = jd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = jd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = jd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = jd9Var3.getLayoutParams();
        int M2 = bm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        hm hmVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - bm.M(1.0f);
            ae9 ae9Var = this.e;
            md9 md9Var = this.Q;
            if (ae9Var != null && ae9Var.a) {
                paint = md9Var.J0;
            } else {
                paint = md9Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                hmVar.r0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                if (this.x) {
                    i2 = bm.M(6.0f);
                }
                hmVar.q0(i2);
            }
        }
        ae9 ae9Var2 = this.e;
        if (ae9Var2 != null && ae9Var2.a && this.G != null && bf6.e(8200) && bf6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            gb9 y = this.a.getImageReceiver().y();
            x9b x9bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            x9bVar.j = (int) (x9bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(ae9 ae9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        jd9 jd9Var;
        nqb nqbVar;
        nqb nqbVar2;
        nqb nqbVar3;
        ?? r14;
        nqb nqbVar4;
        TLRPC.Document document;
        nqb nqbVar5;
        int i;
        md9 md9Var = this.Q;
        byte b = md9Var.N0;
        jd9 jd9Var2 = this.a;
        jd9 jd9Var3 = this.b;
        if (ae9Var != null && ae9Var.a) {
            jd9Var2.getImageReceiver().g0(new gb9(2131624215, bm.M(30.0f), bm.M(30.0f)));
            jd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232785));
            if (this.G == null) {
                if (joa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new x9b(1, i);
            }
        } else if (b == 4 && ae9Var != null && ae9Var.f != null) {
            jd9Var2.getImageReceiver().g0(ry3.g(ae9Var.f));
            jd9Var3.getImageReceiver().g0(ry3.g(ae9Var.f));
        } else {
            ae9 ae9Var2 = this.e;
            if (ae9Var2.b) {
                oj7 s1 = oj7.s1(md9Var.K);
                long j = this.e.g;
                if (s1.b5 != null) {
                    for (int i2 = 0; i2 < s1.b5.documents.size(); i2++) {
                        if (s1.b5.documents.get(i2).id == j) {
                            document = s1.b5.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                nqb f = ls3.f(document, gyb.g6, 0.2f, null);
                ImageReceiver imageReceiver = jd9Var3.getImageReceiver();
                vt5 b2 = vt5.b(document);
                if (this.r) {
                    nqbVar5 = null;
                } else {
                    nqbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, nqbVar5, 0L, "tgs", this.e, 0);
            } else if (ae9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) sy6.d0(md9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    nqb f2 = ls3.f(tL_availableReaction2.activate_animation, gyb.g6, 0.2f, null);
                    if (bf6.e(8200) && b != 4) {
                        nqbVar = f2;
                        jd9Var = jd9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        jd9Var2.getImageReceiver().Z(vt5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, nqbVar, 0L, "tgs", ae9Var, 0);
                        ImageReceiver imageReceiver2 = jd9Var3.getImageReceiver();
                        vt5 b3 = vt5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            nqbVar4 = null;
                        } else {
                            nqbVar4 = nqbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, nqbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        jd9Var = jd9Var2;
                        boolean z = false;
                        nqbVar = f2;
                        if (joa.o() > 0 && b != 4) {
                            jd9Var.getImageReceiver().Z(vt5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, nqbVar, 0L, "tgs", ae9Var, 0);
                            ImageReceiver imageReceiver3 = jd9Var3.getImageReceiver();
                            vt5 b4 = vt5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                nqbVar3 = null;
                            } else {
                                nqbVar3 = nqbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, nqbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = jd9Var3.getImageReceiver();
                            vt5 b5 = vt5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                nqbVar2 = null;
                            } else {
                                nqbVar2 = nqbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, nqbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (jd9Var.getImageReceiver().y() != null) {
                        jd9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(vt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, nqbVar, 0L, "tgs", ae9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    sy6.d0(md9Var.K);
                    sy6.o1(imageReceiver5, vt5.b(tL_availableReaction.around_animation), wd9.a());
                }
                zt8 zt8Var = this.f;
                if (zt8Var != null) {
                    zt8Var.setImageReceiver(jd9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(ae9 ae9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ae9Var);
        this.x = contains;
        if (contains != z2) {
            jd9 jd9Var = this.b;
            jd9 jd9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                jd9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                jd9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                jd9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                jd9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = jd9Var.animate();
                float f12 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f12 * f);
                float f13 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f13 * f2).setDuration(240L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
                ViewPropertyAnimator animate2 = jd9Var2.animate();
                float f14 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                } else {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator scaleX2 = animate2.scaleX(f14 * f3);
                float f15 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(f73Var).start();
            }
            requestLayout();
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ae9 ae9Var = this.e;
        if (ae9Var != null) {
            String str = ae9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ki6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        ld9 ld9Var;
        if (this.P) {
            md9 md9Var = this.Q;
            if (md9Var.R == null) {
                int action = motionEvent.getAction();
                hd9 hd9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = md9Var.N0) != 3 && b != 4 && b != 5 && ((ld9Var = md9Var.h0) == null || ld9Var.n())) {
                        bm.g3(hd9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((md9Var.m0 == null || md9Var.o0 > 0.8f) && md9Var.h0 != null)) {
                    md9Var.s0 = true;
                    if (System.currentTimeMillis() - md9Var.t0 > 300) {
                        md9Var.t0 = System.currentTimeMillis();
                        ld9 ld9Var2 = md9Var.h0;
                        ae9 ae9Var = this.e;
                        if (md9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ld9Var2.m(this, ae9Var, z, false);
                    }
                }
                if (!md9Var.s0 && md9Var.m0 != null) {
                    md9Var.p0 = 0.0f;
                    float f = md9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    md9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new bd9(md9Var, f));
                    md9Var.R.addListener(new g58(md9Var, (byte) 2));
                    md9Var.R.setDuration(150L);
                    md9Var.R.setInterpolator(f73.f);
                    md9Var.R.start();
                }
                bm.r(hd9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
