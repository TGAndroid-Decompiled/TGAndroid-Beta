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
public final class o99 extends FrameLayout {
    public int E;
    public boolean F;
    public p5b G;
    public final l99 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final l99 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final q99 Q;
    public final n99 a;
    public final n99 b;
    public final n99 c;
    public final ImageReceiver d;
    public ea9 e;
    public hq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public o99(q99 q99Var, Context context) {
        super(context);
        this.Q = q99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new l99(this, (byte) 0);
        this.J = 1.0f;
        this.L = new l99(this, (byte) 1);
        this.P = true;
        n99 n99Var = new n99(this, context, (byte) 0);
        this.a = n99Var;
        n99 n99Var2 = new n99(this, context, (byte) 1);
        this.b = n99Var2;
        n99Var.getImageReceiver().M(0);
        n99Var.getImageReceiver().v0 = false;
        n99 n99Var3 = new n99(this, context, (byte) 2);
        this.c = n99Var3;
        addView(n99Var, sye.e(34, 34, 17));
        addView(n99Var3, sye.e(34, 34, 17));
        addView(n99Var2, sye.e(34, 34, 17));
        if (q99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        n99Var.setLayerNum(Integer.MAX_VALUE);
        n99Var2.setLayerNum(Integer.MAX_VALUE);
        n99Var2.a.M(0);
        ImageReceiver imageReceiver = n99Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        n99Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        n99 n99Var = this.b;
        dm dmVar = n99Var.e;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        } else {
            imageReceiver = n99Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            q99 q99Var = this.Q;
            if (q99Var.y0 == null && !this.O && q99Var.H0) {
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
                n99 n99Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                n99Var.setScaleY(f4 * f2);
                n99 n99Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                n99Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        ol.r(this.H);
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
                ol.e3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            n99 n99Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            n99Var3.setScaleY(f6 * f);
            n99 n99Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            n99Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new o89(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(j63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        q99 q99Var = this.Q;
        float f3 = 1.0f;
        n99 n99Var = this.b;
        if (z) {
            ol.r(this.H);
            n99 n99Var2 = this.a;
            if (n99Var2.getImageReceiver().y() != null && !n99Var2.getImageReceiver().y().u()) {
                n99Var2.getImageReceiver().y().stop();
                if (q99Var.k0) {
                    n99Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    n99Var2.getImageReceiver().y().J(n99Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            n99Var.setVisibility(4);
            n99Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            n99Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            n99Var.setScaleX(f5 * f3);
        } else {
            n99Var.animate().cancel();
            if (q99Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                n99Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                n99Var.setScaleX(f7 * f3);
            } else {
                n99Var.setScaleY(0.0f);
                n99Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ea9 ea9Var) {
        boolean z;
        boolean z2;
        int i2;
        q99 q99Var = this.Q;
        rtb rtbVar = q99Var.l0;
        byte b = q99Var.N0;
        f(ea9Var, false);
        ea9 ea9Var2 = this.e;
        if (ea9Var2 != null && ea9Var2.equals(ea9Var)) {
            this.E = i;
            e(ea9Var);
            return;
        }
        boolean p = xgc.h(q99Var.K).p();
        if ((b == 3 && !p) || (b == 5 && ea9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        n99 n99Var = this.b;
        if (z && this.f == null) {
            hq8 hq8Var = new hq8(1, null, getContext());
            this.f = hq8Var;
            hq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(n99Var.getImageReceiver());
            addView(this.f, sye.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        hq8 hq8Var2 = this.f;
        if (hq8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            hq8Var2.setVisibility(i2);
        }
        c();
        this.e = ea9Var;
        if (!ea9Var.a && (ea9Var.f == null || ((!q99Var.n() && !q99Var.H0) || !fc6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ea9 ea9Var3 = this.e;
        boolean z3 = ea9Var3.a;
        n99 n99Var2 = this.c;
        n99 n99Var3 = this.a;
        if (!z3 && ea9Var3.f == null) {
            n99Var2.getImageReceiver().f();
            n99Var.getImageReceiver().f();
            dm dmVar = new dm(4, q99Var.K, this.e.g);
            dm dmVar2 = new dm(3, q99Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = wtb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                uub.x(this, dmVar, i3, rtbVar, mode);
                uub.x(this, dmVar2, i3, rtbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                dmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                dmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            n99Var2.setAnimatedEmojiDrawable(dmVar);
            n99Var.setAnimatedEmojiDrawable(dmVar2);
            hq8 hq8Var3 = this.f;
            if (hq8Var3 != null) {
                hq8Var3.setAnimatedEmojiDrawable(dmVar2);
            }
        } else {
            e(ea9Var);
            n99Var2.setAnimatedEmojiDrawable(null);
            if (n99Var3.getImageReceiver().y() != null) {
                n99Var3.getImageReceiver().y().J(0, false, false);
            }
            hq8 hq8Var4 = this.f;
            if (hq8Var4 != null) {
                hq8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            n99Var3.setVisibility(8);
            n99Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            n99Var3.setVisibility(0);
            n99Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = n99Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = n99Var.getLayoutParams();
        int M = ol.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = n99Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = n99Var3.getLayoutParams();
        int M2 = ol.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        ul ulVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - ol.M(1.0f);
            ea9 ea9Var = this.e;
            q99 q99Var = this.Q;
            if (ea9Var != null && ea9Var.a) {
                paint = q99Var.J0;
            } else {
                paint = q99Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        dm dmVar = this.b.e;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                ulVar.r0(ol.M(6.0f), 0, 0, ol.M(6.0f));
            } else {
                if (this.x) {
                    i2 = ol.M(6.0f);
                }
                ulVar.q0(i2);
            }
        }
        ea9 ea9Var2 = this.e;
        if (ea9Var2 != null && ea9Var2.a && this.G != null && fc6.e(8200) && fc6.e(131072)) {
            RectF rectF = ol.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            k79 y = this.a.getImageReceiver().y();
            p5b p5bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            p5bVar.j = (int) (p5bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(ea9 ea9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        n99 n99Var;
        bmb bmbVar;
        bmb bmbVar2;
        bmb bmbVar3;
        ?? r14;
        bmb bmbVar4;
        TLRPC.Document document;
        bmb bmbVar5;
        int i;
        q99 q99Var = this.Q;
        byte b = q99Var.N0;
        n99 n99Var2 = this.a;
        n99 n99Var3 = this.b;
        if (ea9Var != null && ea9Var.a) {
            n99Var2.getImageReceiver().g0(new k79(2131624214, ol.M(30.0f), ol.M(30.0f)));
            n99Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232778));
            if (this.G == null) {
                if (lka.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new p5b(1, i);
            }
        } else if (b == 4 && ea9Var != null && ea9Var.f != null) {
            n99Var2.getImageReceiver().g0(sx3.g(ea9Var.f));
            n99Var3.getImageReceiver().g0(sx3.g(ea9Var.f));
        } else {
            ea9 ea9Var2 = this.e;
            if (ea9Var2.b) {
                yg7 s1 = yg7.s1(q99Var.K);
                long j = this.e.g;
                if (s1.X4 != null) {
                    for (int i2 = 0; i2 < s1.X4.documents.size(); i2++) {
                        if (s1.X4.documents.get(i2).id == j) {
                            document = s1.X4.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                bmb f = mr3.f(document, wtb.m6, 0.2f, null);
                ImageReceiver imageReceiver = n99Var3.getImageReceiver();
                cr5 b2 = cr5.b(document);
                if (this.r) {
                    bmbVar5 = null;
                } else {
                    bmbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, bmbVar5, 0L, "tgs", this.e, 0);
            } else if (ea9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) gw6.d0(q99Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    bmb f2 = mr3.f(tL_availableReaction2.activate_animation, wtb.m6, 0.2f, null);
                    if (fc6.e(8200) && b != 4) {
                        bmbVar = f2;
                        n99Var = n99Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        n99Var2.getImageReceiver().Z(cr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, bmbVar, 0L, "tgs", ea9Var, 0);
                        ImageReceiver imageReceiver2 = n99Var3.getImageReceiver();
                        cr5 b3 = cr5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            bmbVar4 = null;
                        } else {
                            bmbVar4 = bmbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, bmbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        n99Var = n99Var2;
                        boolean z = false;
                        bmbVar = f2;
                        if (lka.o() > 0 && b != 4) {
                            n99Var.getImageReceiver().Z(cr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, bmbVar, 0L, "tgs", ea9Var, 0);
                            ImageReceiver imageReceiver3 = n99Var3.getImageReceiver();
                            cr5 b4 = cr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                bmbVar3 = null;
                            } else {
                                bmbVar3 = bmbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, bmbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = n99Var3.getImageReceiver();
                            cr5 b5 = cr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                bmbVar2 = null;
                            } else {
                                bmbVar2 = bmbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, bmbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (n99Var.getImageReceiver().y() != null) {
                        n99Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(cr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, bmbVar, 0L, "tgs", ea9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    gw6.d0(q99Var.K);
                    gw6.o1(imageReceiver5, cr5.b(tL_availableReaction.around_animation), aa9.a());
                }
                hq8 hq8Var = this.f;
                if (hq8Var != null) {
                    hq8Var.setImageReceiver(n99Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(ea9 ea9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ea9Var);
        this.x = contains;
        if (contains != z2) {
            n99 n99Var = this.b;
            n99 n99Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                n99Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                n99Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                n99Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                n99Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = n99Var.animate();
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
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                ViewPropertyAnimator animate2 = n99Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(j63Var).start();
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
        ea9 ea9Var = this.e;
        if (ea9Var != null) {
            String str = ea9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(of6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        p99 p99Var;
        if (this.P) {
            q99 q99Var = this.Q;
            if (q99Var.R == null) {
                int action = motionEvent.getAction();
                l99 l99Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = q99Var.N0) != 3 && b != 4 && b != 5 && ((p99Var = q99Var.h0) == null || p99Var.l())) {
                        ol.e3(l99Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((q99Var.m0 == null || q99Var.o0 > 0.8f) && q99Var.h0 != null)) {
                    q99Var.s0 = true;
                    if (System.currentTimeMillis() - q99Var.t0 > 300) {
                        q99Var.t0 = System.currentTimeMillis();
                        p99 p99Var2 = q99Var.h0;
                        ea9 ea9Var = this.e;
                        if (q99Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        p99Var2.k(this, ea9Var, z, false);
                    }
                }
                if (!q99Var.s0 && q99Var.m0 != null) {
                    q99Var.p0 = 0.0f;
                    float f = q99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    q99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new f99(q99Var, f));
                    q99Var.R.addListener(new n18(q99Var, (byte) 2));
                    q99Var.R.setDuration(150L);
                    q99Var.R.setInterpolator(j63.f);
                    q99Var.R.start();
                }
                ol.r(l99Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
