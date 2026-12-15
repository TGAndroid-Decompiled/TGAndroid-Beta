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
public final class hd9 extends FrameLayout {
    public int E;
    public boolean F;
    public u9b G;
    public final ed9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final ed9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final jd9 Q;
    public final gd9 a;
    public final gd9 b;
    public final gd9 c;
    public final ImageReceiver d;
    public xd9 e;
    public wt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public hd9(jd9 jd9Var, Context context) {
        super(context);
        this.Q = jd9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new ed9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new ed9(this, (byte) 1);
        this.P = true;
        gd9 gd9Var = new gd9(this, context, (byte) 0);
        this.a = gd9Var;
        gd9 gd9Var2 = new gd9(this, context, (byte) 1);
        this.b = gd9Var2;
        gd9Var.getImageReceiver().M(0);
        gd9Var.getImageReceiver().v0 = false;
        gd9 gd9Var3 = new gd9(this, context, (byte) 2);
        this.c = gd9Var3;
        addView(gd9Var, h3f.e(34, 34, 17));
        addView(gd9Var3, h3f.e(34, 34, 17));
        addView(gd9Var2, h3f.e(34, 34, 17));
        if (jd9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        gd9Var.setLayerNum(Integer.MAX_VALUE);
        gd9Var2.setLayerNum(Integer.MAX_VALUE);
        gd9Var2.a.M(0);
        ImageReceiver imageReceiver = gd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        gd9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        gd9 gd9Var = this.b;
        qm qmVar = gd9Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = gd9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            jd9 jd9Var = this.Q;
            if (jd9Var.y0 == null && !this.O && jd9Var.H0) {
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
                gd9 gd9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                gd9Var.setScaleY(f4 * f2);
                gd9 gd9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                gd9Var2.setScaleX(f5 * f3);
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
            gd9 gd9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            gd9Var3.setScaleY(f6 * f);
            gd9 gd9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            gd9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new e29(this, (byte) 11));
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
        jd9 jd9Var = this.Q;
        float f3 = 1.0f;
        gd9 gd9Var = this.b;
        if (z) {
            bm.r(this.H);
            gd9 gd9Var2 = this.a;
            if (gd9Var2.getImageReceiver().y() != null && !gd9Var2.getImageReceiver().y().u()) {
                gd9Var2.getImageReceiver().y().stop();
                if (jd9Var.k0) {
                    gd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    gd9Var2.getImageReceiver().y().J(gd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            gd9Var.setVisibility(4);
            gd9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            gd9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            gd9Var.setScaleX(f5 * f3);
        } else {
            gd9Var.animate().cancel();
            if (jd9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                gd9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                gd9Var.setScaleX(f7 * f3);
            } else {
                gd9Var.setScaleY(0.0f);
                gd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, xd9 xd9Var) {
        boolean z;
        boolean z2;
        int i2;
        jd9 jd9Var = this.Q;
        yxb yxbVar = jd9Var.l0;
        byte b = jd9Var.N0;
        f(xd9Var, false);
        xd9 xd9Var2 = this.e;
        if (xd9Var2 != null && xd9Var2.equals(xd9Var)) {
            this.E = i;
            e(xd9Var);
            return;
        }
        boolean p = dlc.h(jd9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && xd9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        gd9 gd9Var = this.b;
        if (z && this.f == null) {
            wt8 wt8Var = new wt8(1, null, getContext());
            this.f = wt8Var;
            wt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(gd9Var.getImageReceiver());
            addView(this.f, h3f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        wt8 wt8Var2 = this.f;
        if (wt8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wt8Var2.setVisibility(i2);
        }
        c();
        this.e = xd9Var;
        if (!xd9Var.a && (xd9Var.f == null || ((!jd9Var.n() && !jd9Var.H0) || !ye6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        xd9 xd9Var3 = this.e;
        boolean z3 = xd9Var3.a;
        gd9 gd9Var2 = this.c;
        gd9 gd9Var3 = this.a;
        if (!z3 && xd9Var3.f == null) {
            gd9Var2.getImageReceiver().f();
            gd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, jd9Var.K, this.e.g);
            qm qmVar2 = new qm(3, jd9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = cyb.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ezb.x(this, qmVar, i3, yxbVar, mode);
                ezb.x(this, qmVar2, i3, yxbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            gd9Var2.setAnimatedEmojiDrawable(qmVar);
            gd9Var.setAnimatedEmojiDrawable(qmVar2);
            wt8 wt8Var3 = this.f;
            if (wt8Var3 != null) {
                wt8Var3.setAnimatedEmojiDrawable(qmVar2);
            }
        } else {
            e(xd9Var);
            gd9Var2.setAnimatedEmojiDrawable(null);
            if (gd9Var3.getImageReceiver().y() != null) {
                gd9Var3.getImageReceiver().y().J(0, false, false);
            }
            wt8 wt8Var4 = this.f;
            if (wt8Var4 != null) {
                wt8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            gd9Var3.setVisibility(8);
            gd9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            gd9Var3.setVisibility(0);
            gd9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = gd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = gd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = gd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = gd9Var3.getLayoutParams();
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
            xd9 xd9Var = this.e;
            jd9 jd9Var = this.Q;
            if (xd9Var != null && xd9Var.a) {
                paint = jd9Var.J0;
            } else {
                paint = jd9Var.I0;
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
        xd9 xd9Var2 = this.e;
        if (xd9Var2 != null && xd9Var2.a && this.G != null && ye6.e(8200) && ye6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            db9 y = this.a.getImageReceiver().y();
            u9b u9bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            u9bVar.j = (int) (u9bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(xd9 xd9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        gd9 gd9Var;
        hqb hqbVar;
        hqb hqbVar2;
        hqb hqbVar3;
        ?? r14;
        hqb hqbVar4;
        TLRPC.Document document;
        hqb hqbVar5;
        int i;
        jd9 jd9Var = this.Q;
        byte b = jd9Var.N0;
        gd9 gd9Var2 = this.a;
        gd9 gd9Var3 = this.b;
        if (xd9Var != null && xd9Var.a) {
            gd9Var2.getImageReceiver().g0(new db9(2131624215, bm.M(30.0f), bm.M(30.0f)));
            gd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232785));
            if (this.G == null) {
                if (goa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new u9b(1, i);
            }
        } else if (b == 4 && xd9Var != null && xd9Var.f != null) {
            gd9Var2.getImageReceiver().g0(qy3.g(xd9Var.f));
            gd9Var3.getImageReceiver().g0(qy3.g(xd9Var.f));
        } else {
            xd9 xd9Var2 = this.e;
            if (xd9Var2.b) {
                lj7 s1 = lj7.s1(jd9Var.K);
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
                hqb f = ks3.f(document, cyb.g6, 0.2f, null);
                ImageReceiver imageReceiver = gd9Var3.getImageReceiver();
                st5 b2 = st5.b(document);
                if (this.r) {
                    hqbVar5 = null;
                } else {
                    hqbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, hqbVar5, 0L, "tgs", this.e, 0);
            } else if (xd9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) py6.d0(jd9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    hqb f2 = ks3.f(tL_availableReaction2.activate_animation, cyb.g6, 0.2f, null);
                    if (ye6.e(8200) && b != 4) {
                        hqbVar = f2;
                        gd9Var = gd9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        gd9Var2.getImageReceiver().Z(st5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, hqbVar, 0L, "tgs", xd9Var, 0);
                        ImageReceiver imageReceiver2 = gd9Var3.getImageReceiver();
                        st5 b3 = st5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            hqbVar4 = null;
                        } else {
                            hqbVar4 = hqbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, hqbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        gd9Var = gd9Var2;
                        boolean z = false;
                        hqbVar = f2;
                        if (goa.o() > 0 && b != 4) {
                            gd9Var.getImageReceiver().Z(st5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, hqbVar, 0L, "tgs", xd9Var, 0);
                            ImageReceiver imageReceiver3 = gd9Var3.getImageReceiver();
                            st5 b4 = st5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                hqbVar3 = null;
                            } else {
                                hqbVar3 = hqbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, hqbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = gd9Var3.getImageReceiver();
                            st5 b5 = st5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                hqbVar2 = null;
                            } else {
                                hqbVar2 = hqbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, hqbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (gd9Var.getImageReceiver().y() != null) {
                        gd9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(st5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, hqbVar, 0L, "tgs", xd9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    py6.d0(jd9Var.K);
                    py6.o1(imageReceiver5, st5.b(tL_availableReaction.around_animation), td9.a());
                }
                wt8 wt8Var = this.f;
                if (wt8Var != null) {
                    wt8Var.setImageReceiver(gd9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(xd9 xd9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(xd9Var);
        this.x = contains;
        if (contains != z2) {
            gd9 gd9Var = this.b;
            gd9 gd9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                gd9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                gd9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                gd9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                gd9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = gd9Var.animate();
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
                ViewPropertyAnimator animate2 = gd9Var2.animate();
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
        xd9 xd9Var = this.e;
        if (xd9Var != null) {
            String str = xd9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(hi6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        id9 id9Var;
        if (this.P) {
            jd9 jd9Var = this.Q;
            if (jd9Var.R == null) {
                int action = motionEvent.getAction();
                ed9 ed9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = jd9Var.N0) != 3 && b != 4 && b != 5 && ((id9Var = jd9Var.h0) == null || id9Var.n())) {
                        bm.g3(ed9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((jd9Var.m0 == null || jd9Var.o0 > 0.8f) && jd9Var.h0 != null)) {
                    jd9Var.s0 = true;
                    if (System.currentTimeMillis() - jd9Var.t0 > 300) {
                        jd9Var.t0 = System.currentTimeMillis();
                        id9 id9Var2 = jd9Var.h0;
                        xd9 xd9Var = this.e;
                        if (jd9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        id9Var2.m(this, xd9Var, z, false);
                    }
                }
                if (!jd9Var.s0 && jd9Var.m0 != null) {
                    jd9Var.p0 = 0.0f;
                    float f = jd9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jd9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new yc9(jd9Var, f));
                    jd9Var.R.addListener(new d58(jd9Var, (byte) 2));
                    jd9Var.R.setDuration(150L);
                    jd9Var.R.setInterpolator(f73.f);
                    jd9Var.R.start();
                }
                bm.r(ed9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
