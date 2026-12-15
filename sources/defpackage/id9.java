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
public final class id9 extends FrameLayout {
    public int E;
    public boolean F;
    public v9b G;
    public final fd9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final fd9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final kd9 Q;
    public final hd9 a;
    public final hd9 b;
    public final hd9 c;
    public final ImageReceiver d;
    public yd9 e;
    public xt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public id9(kd9 kd9Var, Context context) {
        super(context);
        this.Q = kd9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new fd9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new fd9(this, (byte) 1);
        this.P = true;
        hd9 hd9Var = new hd9(this, context, (byte) 0);
        this.a = hd9Var;
        hd9 hd9Var2 = new hd9(this, context, (byte) 1);
        this.b = hd9Var2;
        hd9Var.getImageReceiver().M(0);
        hd9Var.getImageReceiver().v0 = false;
        hd9 hd9Var3 = new hd9(this, context, (byte) 2);
        this.c = hd9Var3;
        addView(hd9Var, j3f.e(34, 34, 17));
        addView(hd9Var3, j3f.e(34, 34, 17));
        addView(hd9Var2, j3f.e(34, 34, 17));
        if (kd9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        hd9Var.setLayerNum(Integer.MAX_VALUE);
        hd9Var2.setLayerNum(Integer.MAX_VALUE);
        hd9Var2.a.M(0);
        ImageReceiver imageReceiver = hd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        hd9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        hd9 hd9Var = this.b;
        qm qmVar = hd9Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = hd9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            kd9 kd9Var = this.Q;
            if (kd9Var.y0 == null && !this.O && kd9Var.H0) {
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
                hd9 hd9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                hd9Var.setScaleY(f4 * f2);
                hd9 hd9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                hd9Var2.setScaleX(f5 * f3);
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
            hd9 hd9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            hd9Var3.setScaleY(f6 * f);
            hd9 hd9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            hd9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new f29(this, (byte) 11));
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
        kd9 kd9Var = this.Q;
        float f3 = 1.0f;
        hd9 hd9Var = this.b;
        if (z) {
            bm.r(this.H);
            hd9 hd9Var2 = this.a;
            if (hd9Var2.getImageReceiver().y() != null && !hd9Var2.getImageReceiver().y().u()) {
                hd9Var2.getImageReceiver().y().stop();
                if (kd9Var.k0) {
                    hd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    hd9Var2.getImageReceiver().y().J(hd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            hd9Var.setVisibility(4);
            hd9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            hd9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            hd9Var.setScaleX(f5 * f3);
        } else {
            hd9Var.animate().cancel();
            if (kd9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                hd9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                hd9Var.setScaleX(f7 * f3);
            } else {
                hd9Var.setScaleY(0.0f);
                hd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, yd9 yd9Var) {
        boolean z;
        boolean z2;
        int i2;
        kd9 kd9Var = this.Q;
        ayb aybVar = kd9Var.l0;
        byte b = kd9Var.N0;
        f(yd9Var, false);
        yd9 yd9Var2 = this.e;
        if (yd9Var2 != null && yd9Var2.equals(yd9Var)) {
            this.E = i;
            e(yd9Var);
            return;
        }
        boolean p = glc.h(kd9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && yd9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        hd9 hd9Var = this.b;
        if (z && this.f == null) {
            xt8 xt8Var = new xt8(1, null, getContext());
            this.f = xt8Var;
            xt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(hd9Var.getImageReceiver());
            addView(this.f, j3f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        xt8 xt8Var2 = this.f;
        if (xt8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xt8Var2.setVisibility(i2);
        }
        c();
        this.e = yd9Var;
        if (!yd9Var.a && (yd9Var.f == null || ((!kd9Var.n() && !kd9Var.H0) || !ze6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        yd9 yd9Var3 = this.e;
        boolean z3 = yd9Var3.a;
        hd9 hd9Var2 = this.c;
        hd9 hd9Var3 = this.a;
        if (!z3 && yd9Var3.f == null) {
            hd9Var2.getImageReceiver().f();
            hd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, kd9Var.K, this.e.g);
            qm qmVar2 = new qm(3, kd9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = eyb.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                gzb.x(this, qmVar, i3, aybVar, mode);
                gzb.x(this, qmVar2, i3, aybVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            hd9Var2.setAnimatedEmojiDrawable(qmVar);
            hd9Var.setAnimatedEmojiDrawable(qmVar2);
            xt8 xt8Var3 = this.f;
            if (xt8Var3 != null) {
                xt8Var3.setAnimatedEmojiDrawable(qmVar2);
            }
        } else {
            e(yd9Var);
            hd9Var2.setAnimatedEmojiDrawable(null);
            if (hd9Var3.getImageReceiver().y() != null) {
                hd9Var3.getImageReceiver().y().J(0, false, false);
            }
            xt8 xt8Var4 = this.f;
            if (xt8Var4 != null) {
                xt8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            hd9Var3.setVisibility(8);
            hd9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            hd9Var3.setVisibility(0);
            hd9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = hd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = hd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = hd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = hd9Var3.getLayoutParams();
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
            yd9 yd9Var = this.e;
            kd9 kd9Var = this.Q;
            if (yd9Var != null && yd9Var.a) {
                paint = kd9Var.J0;
            } else {
                paint = kd9Var.I0;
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
        yd9 yd9Var2 = this.e;
        if (yd9Var2 != null && yd9Var2.a && this.G != null && ze6.e(8200) && ze6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            eb9 y = this.a.getImageReceiver().y();
            v9b v9bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            v9bVar.j = (int) (v9bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(yd9 yd9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        hd9 hd9Var;
        lqb lqbVar;
        lqb lqbVar2;
        lqb lqbVar3;
        ?? r14;
        lqb lqbVar4;
        TLRPC.Document document;
        lqb lqbVar5;
        int i;
        kd9 kd9Var = this.Q;
        byte b = kd9Var.N0;
        hd9 hd9Var2 = this.a;
        hd9 hd9Var3 = this.b;
        if (yd9Var != null && yd9Var.a) {
            hd9Var2.getImageReceiver().g0(new eb9(2131624215, bm.M(30.0f), bm.M(30.0f)));
            hd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232785));
            if (this.G == null) {
                if (hoa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new v9b(1, i);
            }
        } else if (b == 4 && yd9Var != null && yd9Var.f != null) {
            hd9Var2.getImageReceiver().g0(ry3.g(yd9Var.f));
            hd9Var3.getImageReceiver().g0(ry3.g(yd9Var.f));
        } else {
            yd9 yd9Var2 = this.e;
            if (yd9Var2.b) {
                mj7 s1 = mj7.s1(kd9Var.K);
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
                lqb f = ls3.f(document, eyb.g6, 0.2f, null);
                ImageReceiver imageReceiver = hd9Var3.getImageReceiver();
                tt5 b2 = tt5.b(document);
                if (this.r) {
                    lqbVar5 = null;
                } else {
                    lqbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, lqbVar5, 0L, "tgs", this.e, 0);
            } else if (yd9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) qy6.d0(kd9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    lqb f2 = ls3.f(tL_availableReaction2.activate_animation, eyb.g6, 0.2f, null);
                    if (ze6.e(8200) && b != 4) {
                        lqbVar = f2;
                        hd9Var = hd9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        hd9Var2.getImageReceiver().Z(tt5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, lqbVar, 0L, "tgs", yd9Var, 0);
                        ImageReceiver imageReceiver2 = hd9Var3.getImageReceiver();
                        tt5 b3 = tt5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            lqbVar4 = null;
                        } else {
                            lqbVar4 = lqbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, lqbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        hd9Var = hd9Var2;
                        boolean z = false;
                        lqbVar = f2;
                        if (hoa.o() > 0 && b != 4) {
                            hd9Var.getImageReceiver().Z(tt5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, lqbVar, 0L, "tgs", yd9Var, 0);
                            ImageReceiver imageReceiver3 = hd9Var3.getImageReceiver();
                            tt5 b4 = tt5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                lqbVar3 = null;
                            } else {
                                lqbVar3 = lqbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, lqbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = hd9Var3.getImageReceiver();
                            tt5 b5 = tt5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                lqbVar2 = null;
                            } else {
                                lqbVar2 = lqbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, lqbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (hd9Var.getImageReceiver().y() != null) {
                        hd9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(tt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, lqbVar, 0L, "tgs", yd9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    qy6.d0(kd9Var.K);
                    qy6.o1(imageReceiver5, tt5.b(tL_availableReaction.around_animation), ud9.a());
                }
                xt8 xt8Var = this.f;
                if (xt8Var != null) {
                    xt8Var.setImageReceiver(hd9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(yd9 yd9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(yd9Var);
        this.x = contains;
        if (contains != z2) {
            hd9 hd9Var = this.b;
            hd9 hd9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                hd9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                hd9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                hd9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                hd9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = hd9Var.animate();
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
                ViewPropertyAnimator animate2 = hd9Var2.animate();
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
        yd9 yd9Var = this.e;
        if (yd9Var != null) {
            String str = yd9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ii6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        jd9 jd9Var;
        if (this.P) {
            kd9 kd9Var = this.Q;
            if (kd9Var.R == null) {
                int action = motionEvent.getAction();
                fd9 fd9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = kd9Var.N0) != 3 && b != 4 && b != 5 && ((jd9Var = kd9Var.h0) == null || jd9Var.n())) {
                        bm.g3(fd9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((kd9Var.m0 == null || kd9Var.o0 > 0.8f) && kd9Var.h0 != null)) {
                    kd9Var.s0 = true;
                    if (System.currentTimeMillis() - kd9Var.t0 > 300) {
                        kd9Var.t0 = System.currentTimeMillis();
                        jd9 jd9Var2 = kd9Var.h0;
                        yd9 yd9Var = this.e;
                        if (kd9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jd9Var2.m(this, yd9Var, z, false);
                    }
                }
                if (!kd9Var.s0 && kd9Var.m0 != null) {
                    kd9Var.p0 = 0.0f;
                    float f = kd9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    kd9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new zc9(kd9Var, f));
                    kd9Var.R.addListener(new e58(kd9Var, (byte) 2));
                    kd9Var.R.setDuration(150L);
                    kd9Var.R.setInterpolator(f73.f);
                    kd9Var.R.start();
                }
                bm.r(fd9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
