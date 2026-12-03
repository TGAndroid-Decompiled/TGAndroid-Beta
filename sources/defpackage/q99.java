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
public final class q99 extends FrameLayout {
    public int E;
    public boolean F;
    public q5b G;
    public final m99 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final m99 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final s99 Q;
    public final p99 a;
    public final p99 b;
    public final p99 c;
    public final ImageReceiver d;
    public ga9 e;
    public iq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public q99(s99 s99Var, Context context) {
        super(context);
        this.Q = s99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new m99(this, (byte) 0);
        this.J = 1.0f;
        this.L = new m99(this, (byte) 1);
        this.P = true;
        p99 p99Var = new p99(this, context, (byte) 0);
        this.a = p99Var;
        p99 p99Var2 = new p99(this, context, (byte) 1);
        this.b = p99Var2;
        p99Var.getImageReceiver().M(0);
        p99Var.getImageReceiver().v0 = false;
        p99 p99Var3 = new p99(this, context, (byte) 2);
        this.c = p99Var3;
        addView(p99Var, sye.e(34, 34, 17));
        addView(p99Var3, sye.e(34, 34, 17));
        addView(p99Var2, sye.e(34, 34, 17));
        if (s99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        p99Var.setLayerNum(Integer.MAX_VALUE);
        p99Var2.setLayerNum(Integer.MAX_VALUE);
        p99Var2.a.M(0);
        ImageReceiver imageReceiver = p99Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        p99Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        p99 p99Var = this.b;
        em emVar = p99Var.e;
        if (emVar != null) {
            imageReceiver = emVar.k;
        } else {
            imageReceiver = p99Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            s99 s99Var = this.Q;
            if (s99Var.y0 == null && !this.O && s99Var.H0) {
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
                p99 p99Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                p99Var.setScaleY(f4 * f2);
                p99 p99Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                p99Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        pl.r(this.H);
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
                pl.f3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            p99 p99Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            p99Var3.setScaleY(f6 * f);
            p99 p99Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            p99Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new p89(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(k63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        s99 s99Var = this.Q;
        float f3 = 1.0f;
        p99 p99Var = this.b;
        if (z) {
            pl.r(this.H);
            p99 p99Var2 = this.a;
            if (p99Var2.getImageReceiver().y() != null && !p99Var2.getImageReceiver().y().u()) {
                p99Var2.getImageReceiver().y().stop();
                if (s99Var.k0) {
                    p99Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    p99Var2.getImageReceiver().y().J(p99Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            p99Var.setVisibility(4);
            p99Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            p99Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            p99Var.setScaleX(f5 * f3);
        } else {
            p99Var.animate().cancel();
            if (s99Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                p99Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                p99Var.setScaleX(f7 * f3);
            } else {
                p99Var.setScaleY(0.0f);
                p99Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ga9 ga9Var) {
        boolean z;
        boolean z2;
        int i2;
        s99 s99Var = this.Q;
        stb stbVar = s99Var.l0;
        byte b = s99Var.N0;
        f(ga9Var, false);
        ga9 ga9Var2 = this.e;
        if (ga9Var2 != null && ga9Var2.equals(ga9Var)) {
            this.E = i;
            e(ga9Var);
            return;
        }
        boolean p = ygc.h(s99Var.K).p();
        if ((b == 3 && !p) || (b == 5 && ga9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        p99 p99Var = this.b;
        if (z && this.f == null) {
            iq8 iq8Var = new iq8(1, null, getContext());
            this.f = iq8Var;
            iq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(p99Var.getImageReceiver());
            addView(this.f, sye.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        iq8 iq8Var2 = this.f;
        if (iq8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            iq8Var2.setVisibility(i2);
        }
        c();
        this.e = ga9Var;
        if (!ga9Var.a && (ga9Var.f == null || ((!s99Var.n() && !s99Var.H0) || !hc6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ga9 ga9Var3 = this.e;
        boolean z3 = ga9Var3.a;
        p99 p99Var2 = this.c;
        p99 p99Var3 = this.a;
        if (!z3 && ga9Var3.f == null) {
            p99Var2.getImageReceiver().f();
            p99Var.getImageReceiver().f();
            em emVar = new em(4, s99Var.K, this.e.g);
            em emVar2 = new em(3, s99Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = wtb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                uub.x(this, emVar, i3, stbVar, mode);
                uub.x(this, emVar2, i3, stbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                emVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                emVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            p99Var2.setAnimatedEmojiDrawable(emVar);
            p99Var.setAnimatedEmojiDrawable(emVar2);
            iq8 iq8Var3 = this.f;
            if (iq8Var3 != null) {
                iq8Var3.setAnimatedEmojiDrawable(emVar2);
            }
        } else {
            e(ga9Var);
            p99Var2.setAnimatedEmojiDrawable(null);
            if (p99Var3.getImageReceiver().y() != null) {
                p99Var3.getImageReceiver().y().J(0, false, false);
            }
            iq8 iq8Var4 = this.f;
            if (iq8Var4 != null) {
                iq8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            p99Var3.setVisibility(8);
            p99Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            p99Var3.setVisibility(0);
            p99Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = p99Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = p99Var.getLayoutParams();
        int M = pl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = p99Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = p99Var3.getLayoutParams();
        int M2 = pl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        vl vlVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - pl.M(1.0f);
            ga9 ga9Var = this.e;
            s99 s99Var = this.Q;
            if (ga9Var != null && ga9Var.a) {
                paint = s99Var.J0;
            } else {
                paint = s99Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        em emVar = this.b.e;
        if (emVar != null && (vlVar = emVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                vlVar.r0(pl.M(6.0f), 0, 0, pl.M(6.0f));
            } else {
                if (this.x) {
                    i2 = pl.M(6.0f);
                }
                vlVar.q0(i2);
            }
        }
        ga9 ga9Var2 = this.e;
        if (ga9Var2 != null && ga9Var2.a && this.G != null && hc6.e(8200) && hc6.e(131072)) {
            RectF rectF = pl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            l79 y = this.a.getImageReceiver().y();
            q5b q5bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            q5bVar.j = (int) (q5bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(ga9 ga9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        p99 p99Var;
        cmb cmbVar;
        cmb cmbVar2;
        cmb cmbVar3;
        ?? r14;
        cmb cmbVar4;
        TLRPC.Document document;
        cmb cmbVar5;
        int i;
        s99 s99Var = this.Q;
        byte b = s99Var.N0;
        p99 p99Var2 = this.a;
        p99 p99Var3 = this.b;
        if (ga9Var != null && ga9Var.a) {
            p99Var2.getImageReceiver().g0(new l79(2131624214, pl.M(30.0f), pl.M(30.0f)));
            p99Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232778));
            if (this.G == null) {
                if (mka.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new q5b(1, i);
            }
        } else if (b == 4 && ga9Var != null && ga9Var.f != null) {
            p99Var2.getImageReceiver().g0(tx3.g(ga9Var.f));
            p99Var3.getImageReceiver().g0(tx3.g(ga9Var.f));
        } else {
            ga9 ga9Var2 = this.e;
            if (ga9Var2.b) {
                ah7 s1 = ah7.s1(s99Var.K);
                long j = this.e.g;
                if (s1.Z4 != null) {
                    for (int i2 = 0; i2 < s1.Z4.documents.size(); i2++) {
                        if (s1.Z4.documents.get(i2).id == j) {
                            document = s1.Z4.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                cmb f = nr3.f(document, wtb.m6, 0.2f, null);
                ImageReceiver imageReceiver = p99Var3.getImageReceiver();
                er5 b2 = er5.b(document);
                if (this.r) {
                    cmbVar5 = null;
                } else {
                    cmbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, cmbVar5, 0L, "tgs", this.e, 0);
            } else if (ga9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) iw6.d0(s99Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    cmb f2 = nr3.f(tL_availableReaction2.activate_animation, wtb.m6, 0.2f, null);
                    if (hc6.e(8200) && b != 4) {
                        cmbVar = f2;
                        p99Var = p99Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        p99Var2.getImageReceiver().Z(er5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", ga9Var, 0);
                        ImageReceiver imageReceiver2 = p99Var3.getImageReceiver();
                        er5 b3 = er5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            cmbVar4 = null;
                        } else {
                            cmbVar4 = cmbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, cmbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        p99Var = p99Var2;
                        boolean z = false;
                        cmbVar = f2;
                        if (mka.o() > 0 && b != 4) {
                            p99Var.getImageReceiver().Z(er5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", ga9Var, 0);
                            ImageReceiver imageReceiver3 = p99Var3.getImageReceiver();
                            er5 b4 = er5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                cmbVar3 = null;
                            } else {
                                cmbVar3 = cmbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, cmbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = p99Var3.getImageReceiver();
                            er5 b5 = er5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                cmbVar2 = null;
                            } else {
                                cmbVar2 = cmbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, cmbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (p99Var.getImageReceiver().y() != null) {
                        p99Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(er5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, cmbVar, 0L, "tgs", ga9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    iw6.d0(s99Var.K);
                    iw6.o1(imageReceiver5, er5.b(tL_availableReaction.around_animation), ca9.a());
                }
                iq8 iq8Var = this.f;
                if (iq8Var != null) {
                    iq8Var.setImageReceiver(p99Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(ga9 ga9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ga9Var);
        this.x = contains;
        if (contains != z2) {
            p99 p99Var = this.b;
            p99 p99Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                p99Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                p99Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                p99Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                p99Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = p99Var.animate();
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
                k63 k63Var = k63.h;
                duration.setInterpolator(k63Var).start();
                ViewPropertyAnimator animate2 = p99Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(k63Var).start();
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
        ga9 ga9Var = this.e;
        if (ga9Var != null) {
            String str = ga9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(qf6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        r99 r99Var;
        if (this.P) {
            s99 s99Var = this.Q;
            if (s99Var.R == null) {
                int action = motionEvent.getAction();
                m99 m99Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = s99Var.N0) != 3 && b != 4 && b != 5 && ((r99Var = s99Var.h0) == null || r99Var.l())) {
                        pl.f3(m99Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((s99Var.m0 == null || s99Var.o0 > 0.8f) && s99Var.h0 != null)) {
                    s99Var.s0 = true;
                    if (System.currentTimeMillis() - s99Var.t0 > 300) {
                        s99Var.t0 = System.currentTimeMillis();
                        r99 r99Var2 = s99Var.h0;
                        ga9 ga9Var = this.e;
                        if (s99Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r99Var2.k(this, ga9Var, z, false);
                    }
                }
                if (!s99Var.s0 && s99Var.m0 != null) {
                    s99Var.p0 = 0.0f;
                    float f = s99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    s99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new g99(s99Var, f));
                    s99Var.R.addListener(new o18(s99Var, (byte) 2));
                    s99Var.R.setDuration(150L);
                    s99Var.R.setInterpolator(k63.f);
                    s99Var.R.start();
                }
                pl.r(m99Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
