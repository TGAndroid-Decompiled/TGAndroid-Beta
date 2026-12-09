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
public final class lc9 extends FrameLayout {
    public int E;
    public boolean F;
    public j8b G;
    public final ic9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final ic9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final nc9 Q;
    public final kc9 a;
    public final kc9 b;
    public final kc9 c;
    public final ImageReceiver d;
    public bd9 e;
    public dt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public lc9(nc9 nc9Var, Context context) {
        super(context);
        this.Q = nc9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new ic9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new ic9(this, (byte) 1);
        this.P = true;
        kc9 kc9Var = new kc9(this, context, (byte) 0);
        this.a = kc9Var;
        kc9 kc9Var2 = new kc9(this, context, (byte) 1);
        this.b = kc9Var2;
        kc9Var.getImageReceiver().M(0);
        kc9Var.getImageReceiver().v0 = false;
        kc9 kc9Var3 = new kc9(this, context, (byte) 2);
        this.c = kc9Var3;
        addView(kc9Var, k1f.e(34, 34, 17));
        addView(kc9Var3, k1f.e(34, 34, 17));
        addView(kc9Var2, k1f.e(34, 34, 17));
        if (nc9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        kc9Var.setLayerNum(Integer.MAX_VALUE);
        kc9Var2.setLayerNum(Integer.MAX_VALUE);
        kc9Var2.a.M(0);
        ImageReceiver imageReceiver = kc9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        kc9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        kc9 kc9Var = this.b;
        qm qmVar = kc9Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = kc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            nc9 nc9Var = this.Q;
            if (nc9Var.y0 == null && !this.O && nc9Var.H0) {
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
                kc9 kc9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                kc9Var.setScaleY(f4 * f2);
                kc9 kc9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                kc9Var2.setScaleX(f5 * f3);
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
            kc9 kc9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            kc9Var3.setScaleY(f6 * f);
            kc9 kc9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            kc9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new f09(this, (byte) 12));
            this.K.setDuration(150L);
            this.K.setInterpolator(t63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        nc9 nc9Var = this.Q;
        float f3 = 1.0f;
        kc9 kc9Var = this.b;
        if (z) {
            bm.r(this.H);
            kc9 kc9Var2 = this.a;
            if (kc9Var2.getImageReceiver().y() != null && !kc9Var2.getImageReceiver().y().u()) {
                kc9Var2.getImageReceiver().y().stop();
                if (nc9Var.k0) {
                    kc9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    kc9Var2.getImageReceiver().y().J(kc9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            kc9Var.setVisibility(4);
            kc9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            kc9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            kc9Var.setScaleX(f5 * f3);
        } else {
            kc9Var.animate().cancel();
            if (nc9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                kc9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                kc9Var.setScaleX(f7 * f3);
            } else {
                kc9Var.setScaleY(0.0f);
                kc9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, bd9 bd9Var) {
        boolean z;
        boolean z2;
        int i2;
        nc9 nc9Var = this.Q;
        iwb iwbVar = nc9Var.l0;
        byte b = nc9Var.N0;
        f(bd9Var, false);
        bd9 bd9Var2 = this.e;
        if (bd9Var2 != null && bd9Var2.equals(bd9Var)) {
            this.E = i;
            e(bd9Var);
            return;
        }
        boolean p = njc.h(nc9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && bd9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        kc9 kc9Var = this.b;
        if (z && this.f == null) {
            dt8 dt8Var = new dt8(1, null, getContext());
            this.f = dt8Var;
            dt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(kc9Var.getImageReceiver());
            addView(this.f, k1f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        dt8 dt8Var2 = this.f;
        if (dt8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dt8Var2.setVisibility(i2);
        }
        c();
        this.e = bd9Var;
        if (!bd9Var.a && (bd9Var.f == null || ((!nc9Var.n() && !nc9Var.H0) || !be6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        bd9 bd9Var3 = this.e;
        boolean z3 = bd9Var3.a;
        kc9 kc9Var2 = this.c;
        kc9 kc9Var3 = this.a;
        if (!z3 && bd9Var3.f == null) {
            kc9Var2.getImageReceiver().f();
            kc9Var.getImageReceiver().f();
            qm qmVar = new qm(4, nc9Var.K, this.e.g);
            qm qmVar2 = new qm(3, nc9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = nwb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                lxb.x(this, qmVar, i3, iwbVar, mode);
                lxb.x(this, qmVar2, i3, iwbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            kc9Var2.setAnimatedEmojiDrawable(qmVar);
            kc9Var.setAnimatedEmojiDrawable(qmVar2);
            dt8 dt8Var3 = this.f;
            if (dt8Var3 != null) {
                dt8Var3.setAnimatedEmojiDrawable(qmVar2);
            }
        } else {
            e(bd9Var);
            kc9Var2.setAnimatedEmojiDrawable(null);
            if (kc9Var3.getImageReceiver().y() != null) {
                kc9Var3.getImageReceiver().y().J(0, false, false);
            }
            dt8 dt8Var4 = this.f;
            if (dt8Var4 != null) {
                dt8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            kc9Var3.setVisibility(8);
            kc9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            kc9Var3.setVisibility(0);
            kc9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = kc9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = kc9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = kc9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = kc9Var3.getLayoutParams();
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
            bd9 bd9Var = this.e;
            nc9 nc9Var = this.Q;
            if (bd9Var != null && bd9Var.a) {
                paint = nc9Var.J0;
            } else {
                paint = nc9Var.I0;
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
        bd9 bd9Var2 = this.e;
        if (bd9Var2 != null && bd9Var2.a && this.G != null && be6.e(8200) && be6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            ia9 y = this.a.getImageReceiver().y();
            j8b j8bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            j8bVar.j = (int) (j8bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(bd9 bd9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        kc9 kc9Var;
        tob tobVar;
        tob tobVar2;
        tob tobVar3;
        ?? r14;
        tob tobVar4;
        TLRPC.Document document;
        tob tobVar5;
        int i;
        nc9 nc9Var = this.Q;
        byte b = nc9Var.N0;
        kc9 kc9Var2 = this.a;
        kc9 kc9Var3 = this.b;
        if (bd9Var != null && bd9Var.a) {
            kc9Var2.getImageReceiver().g0(new ia9(2131624215, bm.M(30.0f), bm.M(30.0f)));
            kc9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232785));
            if (this.G == null) {
                if (bna.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new j8b(1, i);
            }
        } else if (b == 4 && bd9Var != null && bd9Var.f != null) {
            kc9Var2.getImageReceiver().g0(dy3.g(bd9Var.f));
            kc9Var3.getImageReceiver().g0(dy3.g(bd9Var.f));
        } else {
            bd9 bd9Var2 = this.e;
            if (bd9Var2.b) {
                xi7 s1 = xi7.s1(nc9Var.K);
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
                tob f = vr3.f(document, nwb.m6, 0.2f, null);
                ImageReceiver imageReceiver = kc9Var3.getImageReceiver();
                ws5 b2 = ws5.b(document);
                if (this.r) {
                    tobVar5 = null;
                } else {
                    tobVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, tobVar5, 0L, "tgs", this.e, 0);
            } else if (bd9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) dy6.d0(nc9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    tob f2 = vr3.f(tL_availableReaction2.activate_animation, nwb.m6, 0.2f, null);
                    if (be6.e(8200) && b != 4) {
                        tobVar = f2;
                        kc9Var = kc9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        kc9Var2.getImageReceiver().Z(ws5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, tobVar, 0L, "tgs", bd9Var, 0);
                        ImageReceiver imageReceiver2 = kc9Var3.getImageReceiver();
                        ws5 b3 = ws5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            tobVar4 = null;
                        } else {
                            tobVar4 = tobVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, tobVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        kc9Var = kc9Var2;
                        boolean z = false;
                        tobVar = f2;
                        if (bna.o() > 0 && b != 4) {
                            kc9Var.getImageReceiver().Z(ws5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, tobVar, 0L, "tgs", bd9Var, 0);
                            ImageReceiver imageReceiver3 = kc9Var3.getImageReceiver();
                            ws5 b4 = ws5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                tobVar3 = null;
                            } else {
                                tobVar3 = tobVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, tobVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = kc9Var3.getImageReceiver();
                            ws5 b5 = ws5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                tobVar2 = null;
                            } else {
                                tobVar2 = tobVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, tobVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (kc9Var.getImageReceiver().y() != null) {
                        kc9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(ws5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, tobVar, 0L, "tgs", bd9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    dy6.d0(nc9Var.K);
                    dy6.o1(imageReceiver5, ws5.b(tL_availableReaction.around_animation), xc9.a());
                }
                dt8 dt8Var = this.f;
                if (dt8Var != null) {
                    dt8Var.setImageReceiver(kc9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(bd9 bd9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(bd9Var);
        this.x = contains;
        if (contains != z2) {
            kc9 kc9Var = this.b;
            kc9 kc9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                kc9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                kc9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                kc9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                kc9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = kc9Var.animate();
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
                t63 t63Var = t63.h;
                duration.setInterpolator(t63Var).start();
                ViewPropertyAnimator animate2 = kc9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(t63Var).start();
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
        bd9 bd9Var = this.e;
        if (bd9Var != null) {
            String str = bd9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(kh6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        mc9 mc9Var;
        if (this.P) {
            nc9 nc9Var = this.Q;
            if (nc9Var.R == null) {
                int action = motionEvent.getAction();
                ic9 ic9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = nc9Var.N0) != 3 && b != 4 && b != 5 && ((mc9Var = nc9Var.h0) == null || mc9Var.n())) {
                        bm.g3(ic9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((nc9Var.m0 == null || nc9Var.o0 > 0.8f) && nc9Var.h0 != null)) {
                    nc9Var.s0 = true;
                    if (System.currentTimeMillis() - nc9Var.t0 > 300) {
                        nc9Var.t0 = System.currentTimeMillis();
                        mc9 mc9Var2 = nc9Var.h0;
                        bd9 bd9Var = this.e;
                        if (nc9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mc9Var2.m(this, bd9Var, z, false);
                    }
                }
                if (!nc9Var.s0 && nc9Var.m0 != null) {
                    nc9Var.p0 = 0.0f;
                    float f = nc9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nc9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new cc9(nc9Var, f));
                    nc9Var.R.addListener(new j48(nc9Var, (byte) 2));
                    nc9Var.R.setDuration(150L);
                    nc9Var.R.setInterpolator(t63.f);
                    nc9Var.R.start();
                }
                bm.r(ic9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
