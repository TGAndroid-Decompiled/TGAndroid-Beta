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
public final class cc9 extends FrameLayout {
    public int E;
    public boolean F;
    public e8b G;
    public final zb9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final zb9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final ec9 Q;
    public final bc9 a;
    public final bc9 b;
    public final bc9 c;
    public final ImageReceiver d;
    public sc9 e;
    public ts8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public cc9(ec9 ec9Var, Context context) {
        super(context);
        this.Q = ec9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new zb9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new zb9(this, (byte) 1);
        this.P = true;
        bc9 bc9Var = new bc9(this, context, (byte) 0);
        this.a = bc9Var;
        bc9 bc9Var2 = new bc9(this, context, (byte) 1);
        this.b = bc9Var2;
        bc9Var.getImageReceiver().M(0);
        bc9Var.getImageReceiver().v0 = false;
        bc9 bc9Var3 = new bc9(this, context, (byte) 2);
        this.c = bc9Var3;
        addView(bc9Var, b1f.e(34, 34, 17));
        addView(bc9Var3, b1f.e(34, 34, 17));
        addView(bc9Var2, b1f.e(34, 34, 17));
        if (ec9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        bc9Var.setLayerNum(Integer.MAX_VALUE);
        bc9Var2.setLayerNum(Integer.MAX_VALUE);
        bc9Var2.a.M(0);
        ImageReceiver imageReceiver = bc9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        bc9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        bc9 bc9Var = this.b;
        pm pmVar = bc9Var.e;
        if (pmVar != null) {
            imageReceiver = pmVar.k;
        } else {
            imageReceiver = bc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            ec9 ec9Var = this.Q;
            if (ec9Var.y0 == null && !this.O && ec9Var.H0) {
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
                bc9 bc9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                bc9Var.setScaleY(f4 * f2);
                bc9 bc9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                bc9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        am.r(this.H);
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
                am.g3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            bc9 bc9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            bc9Var3.setScaleY(f6 * f);
            bc9 bc9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            bc9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new e39(this, (byte) 10));
            this.K.setDuration(150L);
            this.K.setInterpolator(r63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        ec9 ec9Var = this.Q;
        float f3 = 1.0f;
        bc9 bc9Var = this.b;
        if (z) {
            am.r(this.H);
            bc9 bc9Var2 = this.a;
            if (bc9Var2.getImageReceiver().y() != null && !bc9Var2.getImageReceiver().y().u()) {
                bc9Var2.getImageReceiver().y().stop();
                if (ec9Var.k0) {
                    bc9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    bc9Var2.getImageReceiver().y().J(bc9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            bc9Var.setVisibility(4);
            bc9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            bc9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            bc9Var.setScaleX(f5 * f3);
        } else {
            bc9Var.animate().cancel();
            if (ec9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                bc9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                bc9Var.setScaleX(f7 * f3);
            } else {
                bc9Var.setScaleY(0.0f);
                bc9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, sc9 sc9Var) {
        boolean z;
        boolean z2;
        int i2;
        ec9 ec9Var = this.Q;
        ewb ewbVar = ec9Var.l0;
        byte b = ec9Var.N0;
        f(sc9Var, false);
        sc9 sc9Var2 = this.e;
        if (sc9Var2 != null && sc9Var2.equals(sc9Var)) {
            this.E = i;
            e(sc9Var);
            return;
        }
        boolean p = djc.h(ec9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && sc9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        bc9 bc9Var = this.b;
        if (z && this.f == null) {
            ts8 ts8Var = new ts8(1, null, getContext());
            this.f = ts8Var;
            ts8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(bc9Var.getImageReceiver());
            addView(this.f, b1f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        ts8 ts8Var2 = this.f;
        if (ts8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ts8Var2.setVisibility(i2);
        }
        c();
        this.e = sc9Var;
        if (!sc9Var.a && (sc9Var.f == null || ((!ec9Var.n() && !ec9Var.H0) || !ae6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        sc9 sc9Var3 = this.e;
        boolean z3 = sc9Var3.a;
        bc9 bc9Var2 = this.c;
        bc9 bc9Var3 = this.a;
        if (!z3 && sc9Var3.f == null) {
            bc9Var2.getImageReceiver().f();
            bc9Var.getImageReceiver().f();
            pm pmVar = new pm(4, ec9Var.K, this.e.g);
            pm pmVar2 = new pm(3, ec9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = jwb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                hxb.x(this, pmVar, i3, ewbVar, mode);
                hxb.x(this, pmVar2, i3, ewbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                pmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                pmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            bc9Var2.setAnimatedEmojiDrawable(pmVar);
            bc9Var.setAnimatedEmojiDrawable(pmVar2);
            ts8 ts8Var3 = this.f;
            if (ts8Var3 != null) {
                ts8Var3.setAnimatedEmojiDrawable(pmVar2);
            }
        } else {
            e(sc9Var);
            bc9Var2.setAnimatedEmojiDrawable(null);
            if (bc9Var3.getImageReceiver().y() != null) {
                bc9Var3.getImageReceiver().y().J(0, false, false);
            }
            ts8 ts8Var4 = this.f;
            if (ts8Var4 != null) {
                ts8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            bc9Var3.setVisibility(8);
            bc9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            bc9Var3.setVisibility(0);
            bc9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = bc9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = bc9Var.getLayoutParams();
        int M = am.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = bc9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = bc9Var3.getLayoutParams();
        int M2 = am.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        gm gmVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - am.M(1.0f);
            sc9 sc9Var = this.e;
            ec9 ec9Var = this.Q;
            if (sc9Var != null && sc9Var.a) {
                paint = ec9Var.J0;
            } else {
                paint = ec9Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        pm pmVar = this.b.e;
        if (pmVar != null && (gmVar = pmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                gmVar.r0(am.M(6.0f), 0, 0, am.M(6.0f));
            } else {
                if (this.x) {
                    i2 = am.M(6.0f);
                }
                gmVar.q0(i2);
            }
        }
        sc9 sc9Var2 = this.e;
        if (sc9Var2 != null && sc9Var2.a && this.G != null && ae6.e(8200) && ae6.e(131072)) {
            RectF rectF = am.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            z99 y = this.a.getImageReceiver().y();
            e8b e8bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            e8bVar.j = (int) (e8bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(sc9 sc9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        bc9 bc9Var;
        pob pobVar;
        pob pobVar2;
        pob pobVar3;
        ?? r14;
        pob pobVar4;
        TLRPC.Document document;
        pob pobVar5;
        int i;
        ec9 ec9Var = this.Q;
        byte b = ec9Var.N0;
        bc9 bc9Var2 = this.a;
        bc9 bc9Var3 = this.b;
        if (sc9Var != null && sc9Var.a) {
            bc9Var2.getImageReceiver().g0(new z99(2131624215, am.M(30.0f), am.M(30.0f)));
            bc9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232785));
            if (this.G == null) {
                if (uma.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new e8b(1, i);
            }
        } else if (b == 4 && sc9Var != null && sc9Var.f != null) {
            bc9Var2.getImageReceiver().g0(ay3.g(sc9Var.f));
            bc9Var3.getImageReceiver().g0(ay3.g(sc9Var.f));
        } else {
            sc9 sc9Var2 = this.e;
            if (sc9Var2.b) {
                li7 s1 = li7.s1(ec9Var.K);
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
                pob f = ur3.f(document, jwb.m6, 0.2f, null);
                ImageReceiver imageReceiver = bc9Var3.getImageReceiver();
                vs5 b2 = vs5.b(document);
                if (this.r) {
                    pobVar5 = null;
                } else {
                    pobVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, pobVar5, 0L, "tgs", this.e, 0);
            } else if (sc9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) rx6.d0(ec9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    pob f2 = ur3.f(tL_availableReaction2.activate_animation, jwb.m6, 0.2f, null);
                    if (ae6.e(8200) && b != 4) {
                        pobVar = f2;
                        bc9Var = bc9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        bc9Var2.getImageReceiver().Z(vs5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, pobVar, 0L, "tgs", sc9Var, 0);
                        ImageReceiver imageReceiver2 = bc9Var3.getImageReceiver();
                        vs5 b3 = vs5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            pobVar4 = null;
                        } else {
                            pobVar4 = pobVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, pobVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        bc9Var = bc9Var2;
                        boolean z = false;
                        pobVar = f2;
                        if (uma.o() > 0 && b != 4) {
                            bc9Var.getImageReceiver().Z(vs5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, pobVar, 0L, "tgs", sc9Var, 0);
                            ImageReceiver imageReceiver3 = bc9Var3.getImageReceiver();
                            vs5 b4 = vs5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                pobVar3 = null;
                            } else {
                                pobVar3 = pobVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, pobVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = bc9Var3.getImageReceiver();
                            vs5 b5 = vs5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                pobVar2 = null;
                            } else {
                                pobVar2 = pobVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, pobVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (bc9Var.getImageReceiver().y() != null) {
                        bc9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(vs5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, pobVar, 0L, "tgs", sc9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    rx6.d0(ec9Var.K);
                    rx6.o1(imageReceiver5, vs5.b(tL_availableReaction.around_animation), oc9.a());
                }
                ts8 ts8Var = this.f;
                if (ts8Var != null) {
                    ts8Var.setImageReceiver(bc9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(sc9 sc9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(sc9Var);
        this.x = contains;
        if (contains != z2) {
            bc9 bc9Var = this.b;
            bc9 bc9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                bc9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                bc9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                bc9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                bc9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = bc9Var.animate();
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
                r63 r63Var = r63.h;
                duration.setInterpolator(r63Var).start();
                ViewPropertyAnimator animate2 = bc9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(r63Var).start();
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
        sc9 sc9Var = this.e;
        if (sc9Var != null) {
            String str = sc9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(jh6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        dc9 dc9Var;
        if (this.P) {
            ec9 ec9Var = this.Q;
            if (ec9Var.R == null) {
                int action = motionEvent.getAction();
                zb9 zb9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = ec9Var.N0) != 3 && b != 4 && b != 5 && ((dc9Var = ec9Var.h0) == null || dc9Var.n())) {
                        am.g3(zb9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((ec9Var.m0 == null || ec9Var.o0 > 0.8f) && ec9Var.h0 != null)) {
                    ec9Var.s0 = true;
                    if (System.currentTimeMillis() - ec9Var.t0 > 300) {
                        ec9Var.t0 = System.currentTimeMillis();
                        dc9 dc9Var2 = ec9Var.h0;
                        sc9 sc9Var = this.e;
                        if (ec9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dc9Var2.l(this, sc9Var, z, false);
                    }
                }
                if (!ec9Var.s0 && ec9Var.m0 != null) {
                    ec9Var.p0 = 0.0f;
                    float f = ec9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ec9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new tb9(ec9Var, f));
                    ec9Var.R.addListener(new x38(ec9Var, (byte) 2));
                    ec9Var.R.setDuration(150L);
                    ec9Var.R.setInterpolator(r63.f);
                    ec9Var.R.start();
                }
                am.r(zb9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
