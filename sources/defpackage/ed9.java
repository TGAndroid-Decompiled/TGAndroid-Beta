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
public final class ed9 extends FrameLayout {
    public int E;
    public boolean F;
    public r9b G;
    public final bd9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final bd9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final gd9 Q;
    public final dd9 a;
    public final dd9 b;
    public final dd9 c;
    public final ImageReceiver d;
    public ud9 e;
    public tt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ed9(gd9 gd9Var, Context context) {
        super(context);
        this.Q = gd9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new bd9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new bd9(this, (byte) 1);
        this.P = true;
        dd9 dd9Var = new dd9(this, context, (byte) 0);
        this.a = dd9Var;
        dd9 dd9Var2 = new dd9(this, context, (byte) 1);
        this.b = dd9Var2;
        dd9Var.getImageReceiver().M(0);
        dd9Var.getImageReceiver().v0 = false;
        dd9 dd9Var3 = new dd9(this, context, (byte) 2);
        this.c = dd9Var3;
        addView(dd9Var, x2f.e(34, 34, 17));
        addView(dd9Var3, x2f.e(34, 34, 17));
        addView(dd9Var2, x2f.e(34, 34, 17));
        if (gd9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        dd9Var.setLayerNum(Integer.MAX_VALUE);
        dd9Var2.setLayerNum(Integer.MAX_VALUE);
        dd9Var2.a.M(0);
        ImageReceiver imageReceiver = dd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        dd9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        dd9 dd9Var = this.b;
        qm qmVar = dd9Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = dd9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            gd9 gd9Var = this.Q;
            if (gd9Var.y0 == null && !this.O && gd9Var.H0) {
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
                dd9 dd9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                dd9Var.setScaleY(f4 * f2);
                dd9 dd9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                dd9Var2.setScaleX(f5 * f3);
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
            dd9 dd9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            dd9Var3.setScaleY(f6 * f);
            dd9 dd9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            dd9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new b29(this, (byte) 11));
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
        gd9 gd9Var = this.Q;
        float f3 = 1.0f;
        dd9 dd9Var = this.b;
        if (z) {
            bm.r(this.H);
            dd9 dd9Var2 = this.a;
            if (dd9Var2.getImageReceiver().y() != null && !dd9Var2.getImageReceiver().y().u()) {
                dd9Var2.getImageReceiver().y().stop();
                if (gd9Var.k0) {
                    dd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    dd9Var2.getImageReceiver().y().J(dd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            dd9Var.setVisibility(4);
            dd9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            dd9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            dd9Var.setScaleX(f5 * f3);
        } else {
            dd9Var.animate().cancel();
            if (gd9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                dd9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                dd9Var.setScaleX(f7 * f3);
            } else {
                dd9Var.setScaleY(0.0f);
                dd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ud9 ud9Var) {
        boolean z;
        boolean z2;
        int i2;
        gd9 gd9Var = this.Q;
        rxb rxbVar = gd9Var.l0;
        byte b = gd9Var.N0;
        f(ud9Var, false);
        ud9 ud9Var2 = this.e;
        if (ud9Var2 != null && ud9Var2.equals(ud9Var)) {
            this.E = i;
            e(ud9Var);
            return;
        }
        boolean p = wkc.h(gd9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && ud9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        dd9 dd9Var = this.b;
        if (z && this.f == null) {
            tt8 tt8Var = new tt8(1, null, getContext());
            this.f = tt8Var;
            tt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(dd9Var.getImageReceiver());
            addView(this.f, x2f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        tt8 tt8Var2 = this.f;
        if (tt8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            tt8Var2.setVisibility(i2);
        }
        c();
        this.e = ud9Var;
        if (!ud9Var.a && (ud9Var.f == null || ((!gd9Var.n() && !gd9Var.H0) || !we6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ud9 ud9Var3 = this.e;
        boolean z3 = ud9Var3.a;
        dd9 dd9Var2 = this.c;
        dd9 dd9Var3 = this.a;
        if (!z3 && ud9Var3.f == null) {
            dd9Var2.getImageReceiver().f();
            dd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, gd9Var.K, this.e.g);
            qm qmVar2 = new qm(3, gd9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = vxb.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                xyb.x(this, qmVar, i3, rxbVar, mode);
                xyb.x(this, qmVar2, i3, rxbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            dd9Var2.setAnimatedEmojiDrawable(qmVar);
            dd9Var.setAnimatedEmojiDrawable(qmVar2);
            tt8 tt8Var3 = this.f;
            if (tt8Var3 != null) {
                tt8Var3.setAnimatedEmojiDrawable(qmVar2);
            }
        } else {
            e(ud9Var);
            dd9Var2.setAnimatedEmojiDrawable(null);
            if (dd9Var3.getImageReceiver().y() != null) {
                dd9Var3.getImageReceiver().y().J(0, false, false);
            }
            tt8 tt8Var4 = this.f;
            if (tt8Var4 != null) {
                tt8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            dd9Var3.setVisibility(8);
            dd9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            dd9Var3.setVisibility(0);
            dd9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = dd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = dd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = dd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = dd9Var3.getLayoutParams();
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
            ud9 ud9Var = this.e;
            gd9 gd9Var = this.Q;
            if (ud9Var != null && ud9Var.a) {
                paint = gd9Var.J0;
            } else {
                paint = gd9Var.I0;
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
        ud9 ud9Var2 = this.e;
        if (ud9Var2 != null && ud9Var2.a && this.G != null && we6.e(8200) && we6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            ab9 y = this.a.getImageReceiver().y();
            r9b r9bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            r9bVar.j = (int) (r9bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(ud9 ud9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        dd9 dd9Var;
        aqb aqbVar;
        aqb aqbVar2;
        aqb aqbVar3;
        ?? r14;
        aqb aqbVar4;
        TLRPC.Document document;
        aqb aqbVar5;
        int i;
        gd9 gd9Var = this.Q;
        byte b = gd9Var.N0;
        dd9 dd9Var2 = this.a;
        dd9 dd9Var3 = this.b;
        if (ud9Var != null && ud9Var.a) {
            dd9Var2.getImageReceiver().g0(new ab9(2131624215, bm.M(30.0f), bm.M(30.0f)));
            dd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232785));
            if (this.G == null) {
                if (doa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new r9b(1, i);
            }
        } else if (b == 4 && ud9Var != null && ud9Var.f != null) {
            dd9Var2.getImageReceiver().g0(oy3.g(ud9Var.f));
            dd9Var3.getImageReceiver().g0(oy3.g(ud9Var.f));
        } else {
            ud9 ud9Var2 = this.e;
            if (ud9Var2.b) {
                ij7 s1 = ij7.s1(gd9Var.K);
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
                aqb f = is3.f(document, vxb.g6, 0.2f, null);
                ImageReceiver imageReceiver = dd9Var3.getImageReceiver();
                qt5 b2 = qt5.b(document);
                if (this.r) {
                    aqbVar5 = null;
                } else {
                    aqbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, aqbVar5, 0L, "tgs", this.e, 0);
            } else if (ud9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) my6.d0(gd9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    aqb f2 = is3.f(tL_availableReaction2.activate_animation, vxb.g6, 0.2f, null);
                    if (we6.e(8200) && b != 4) {
                        aqbVar = f2;
                        dd9Var = dd9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        dd9Var2.getImageReceiver().Z(qt5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, aqbVar, 0L, "tgs", ud9Var, 0);
                        ImageReceiver imageReceiver2 = dd9Var3.getImageReceiver();
                        qt5 b3 = qt5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            aqbVar4 = null;
                        } else {
                            aqbVar4 = aqbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, aqbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        dd9Var = dd9Var2;
                        boolean z = false;
                        aqbVar = f2;
                        if (doa.o() > 0 && b != 4) {
                            dd9Var.getImageReceiver().Z(qt5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, aqbVar, 0L, "tgs", ud9Var, 0);
                            ImageReceiver imageReceiver3 = dd9Var3.getImageReceiver();
                            qt5 b4 = qt5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                aqbVar3 = null;
                            } else {
                                aqbVar3 = aqbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, aqbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = dd9Var3.getImageReceiver();
                            qt5 b5 = qt5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                aqbVar2 = null;
                            } else {
                                aqbVar2 = aqbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, aqbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (dd9Var.getImageReceiver().y() != null) {
                        dd9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(qt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, aqbVar, 0L, "tgs", ud9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    my6.d0(gd9Var.K);
                    my6.o1(imageReceiver5, qt5.b(tL_availableReaction.around_animation), qd9.a());
                }
                tt8 tt8Var = this.f;
                if (tt8Var != null) {
                    tt8Var.setImageReceiver(dd9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(ud9 ud9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ud9Var);
        this.x = contains;
        if (contains != z2) {
            dd9 dd9Var = this.b;
            dd9 dd9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                dd9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                dd9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                dd9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                dd9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = dd9Var.animate();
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
                ViewPropertyAnimator animate2 = dd9Var2.animate();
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
        ud9 ud9Var = this.e;
        if (ud9Var != null) {
            String str = ud9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(fi6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        fd9 fd9Var;
        if (this.P) {
            gd9 gd9Var = this.Q;
            if (gd9Var.R == null) {
                int action = motionEvent.getAction();
                bd9 bd9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = gd9Var.N0) != 3 && b != 4 && b != 5 && ((fd9Var = gd9Var.h0) == null || fd9Var.n())) {
                        bm.g3(bd9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((gd9Var.m0 == null || gd9Var.o0 > 0.8f) && gd9Var.h0 != null)) {
                    gd9Var.s0 = true;
                    if (System.currentTimeMillis() - gd9Var.t0 > 300) {
                        gd9Var.t0 = System.currentTimeMillis();
                        fd9 fd9Var2 = gd9Var.h0;
                        ud9 ud9Var = this.e;
                        if (gd9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fd9Var2.m(this, ud9Var, z, false);
                    }
                }
                if (!gd9Var.s0 && gd9Var.m0 != null) {
                    gd9Var.p0 = 0.0f;
                    float f = gd9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gd9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new vc9(gd9Var, f));
                    gd9Var.R.addListener(new a58(gd9Var, (byte) 2));
                    gd9Var.R.setDuration(150L);
                    gd9Var.R.setInterpolator(f73.f);
                    gd9Var.R.start();
                }
                bm.r(bd9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
