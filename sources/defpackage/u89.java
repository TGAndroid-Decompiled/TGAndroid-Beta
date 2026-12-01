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
public final class u89 extends FrameLayout {
    public int E;
    public boolean F;
    public t4b G;
    public final q89 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final q89 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final w89 Q;
    public final t89 a;
    public final t89 b;
    public final t89 c;
    public final ImageReceiver d;
    public k99 e;
    public pp8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public u89(w89 w89Var, Context context) {
        super(context);
        this.Q = w89Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new q89(this, (byte) 0);
        this.J = 1.0f;
        this.L = new q89(this, (byte) 1);
        this.P = true;
        t89 t89Var = new t89(this, context, (byte) 0);
        this.a = t89Var;
        t89 t89Var2 = new t89(this, context, (byte) 1);
        this.b = t89Var2;
        t89Var.getImageReceiver().M(0);
        t89Var.getImageReceiver().v0 = false;
        t89 t89Var3 = new t89(this, context, (byte) 2);
        this.c = t89Var3;
        addView(t89Var, rxe.e(34, 34, 17));
        addView(t89Var3, rxe.e(34, 34, 17));
        addView(t89Var2, rxe.e(34, 34, 17));
        if (w89Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        t89Var.setLayerNum(Integer.MAX_VALUE);
        t89Var2.setLayerNum(Integer.MAX_VALUE);
        t89Var2.a.M(0);
        ImageReceiver imageReceiver = t89Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        t89Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        t89 t89Var = this.b;
        vl vlVar = t89Var.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = t89Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            w89 w89Var = this.Q;
            if (w89Var.y0 == null && !this.O && w89Var.H0) {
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
                t89 t89Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                t89Var.setScaleY(f4 * f2);
                t89 t89Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                t89Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        gl.r(this.H);
        if (this.r) {
            if (this.a.getImageReceiver().y() != null && !this.a.getImageReceiver().y().t() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.F = false;
                    this.a.getImageReceiver().y().stop();
                    this.a.getImageReceiver().y().I(0, false, false);
                    this.H.run();
                    return;
                }
                this.F = true;
                this.a.getImageReceiver().y().stop();
                this.a.getImageReceiver().y().I(0, false, false);
                gl.e3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            t89 t89Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            t89Var3.setScaleY(f6 * f);
            t89 t89Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            t89Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new t79(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(q53.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        w89 w89Var = this.Q;
        float f3 = 1.0f;
        t89 t89Var = this.b;
        if (z) {
            gl.r(this.H);
            t89 t89Var2 = this.a;
            if (t89Var2.getImageReceiver().y() != null && !t89Var2.getImageReceiver().y().t()) {
                t89Var2.getImageReceiver().y().stop();
                if (w89Var.k0) {
                    t89Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    t89Var2.getImageReceiver().y().I(t89Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            t89Var.setVisibility(4);
            t89Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            t89Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            t89Var.setScaleX(f5 * f3);
        } else {
            t89Var.animate().cancel();
            if (w89Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                t89Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                t89Var.setScaleX(f7 * f3);
            } else {
                t89Var.setScaleY(0.0f);
                t89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, k99 k99Var) {
        boolean z;
        boolean z2;
        int i2;
        w89 w89Var = this.Q;
        vsb vsbVar = w89Var.l0;
        byte b = w89Var.N0;
        f(k99Var, false);
        k99 k99Var2 = this.e;
        if (k99Var2 != null && k99Var2.equals(k99Var)) {
            this.E = i;
            e(k99Var);
            return;
        }
        boolean p = yfc.h(w89Var.K).p();
        if ((b == 3 && !p) || (b == 5 && k99Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        t89 t89Var = this.b;
        if (z && this.f == null) {
            pp8 pp8Var = new pp8(1, null, getContext());
            this.f = pp8Var;
            pp8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(t89Var.getImageReceiver());
            addView(this.f, rxe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        pp8 pp8Var2 = this.f;
        if (pp8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            pp8Var2.setVisibility(i2);
        }
        c();
        this.e = k99Var;
        if (!k99Var.a && (k99Var.f == null || ((!w89Var.n() && !w89Var.H0) || !mb6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        k99 k99Var3 = this.e;
        boolean z3 = k99Var3.a;
        t89 t89Var2 = this.c;
        t89 t89Var3 = this.a;
        if (!z3 && k99Var3.f == null) {
            t89Var2.getImageReceiver().f();
            t89Var.getImageReceiver().f();
            vl vlVar = new vl(4, w89Var.K, this.e.g);
            vl vlVar2 = new vl(3, w89Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = zsb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                xtb.x(this, vlVar, i3, vsbVar, mode);
                xtb.x(this, vlVar2, i3, vsbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            t89Var2.setAnimatedEmojiDrawable(vlVar);
            t89Var.setAnimatedEmojiDrawable(vlVar2);
            pp8 pp8Var3 = this.f;
            if (pp8Var3 != null) {
                pp8Var3.setAnimatedEmojiDrawable(vlVar2);
            }
        } else {
            e(k99Var);
            t89Var2.setAnimatedEmojiDrawable(null);
            if (t89Var3.getImageReceiver().y() != null) {
                t89Var3.getImageReceiver().y().I(0, false, false);
            }
            pp8 pp8Var4 = this.f;
            if (pp8Var4 != null) {
                pp8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            t89Var3.setVisibility(8);
            t89Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            t89Var3.setVisibility(0);
            t89Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = t89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = t89Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = t89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = t89Var3.getLayoutParams();
        int M2 = gl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        ml mlVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - gl.M(1.0f);
            k99 k99Var = this.e;
            w89 w89Var = this.Q;
            if (k99Var != null && k99Var.a) {
                paint = w89Var.J0;
            } else {
                paint = w89Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        vl vlVar = this.b.e;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                mlVar.r0(gl.M(6.0f), 0, 0, gl.M(6.0f));
            } else {
                if (this.x) {
                    i2 = gl.M(6.0f);
                }
                mlVar.q0(i2);
            }
        }
        k99 k99Var2 = this.e;
        if (k99Var2 != null && k99Var2.a && this.G != null && mb6.e(8200) && mb6.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            o69 y = this.a.getImageReceiver().y();
            t4b t4bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            t4bVar.j = (int) (t4bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(k99 k99Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        t89 t89Var;
        flb flbVar;
        flb flbVar2;
        flb flbVar3;
        ?? r14;
        flb flbVar4;
        TLRPC.Document document;
        flb flbVar5;
        int i;
        w89 w89Var = this.Q;
        byte b = w89Var.N0;
        t89 t89Var2 = this.a;
        t89 t89Var3 = this.b;
        if (k99Var != null && k99Var.a) {
            t89Var2.getImageReceiver().g0(new o69(2131624214, gl.M(30.0f), gl.M(30.0f)));
            t89Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232777));
            if (this.G == null) {
                if (sja.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new t4b(1, i);
            }
        } else if (b == 4 && k99Var != null && k99Var.f != null) {
            t89Var2.getImageReceiver().g0(yw3.g(k99Var.f));
            t89Var3.getImageReceiver().g0(yw3.g(k99Var.f));
        } else {
            k99 k99Var2 = this.e;
            if (k99Var2.b) {
                fg7 s1 = fg7.s1(w89Var.K);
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
                flb f = rq3.f(document, zsb.m6, 0.2f, null);
                ImageReceiver imageReceiver = t89Var3.getImageReceiver();
                iq5 b2 = iq5.b(document);
                if (this.r) {
                    flbVar5 = null;
                } else {
                    flbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, flbVar5, 0L, "tgs", this.e, 0);
            } else if (k99Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) nv6.d0(w89Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    flb f2 = rq3.f(tL_availableReaction2.activate_animation, zsb.m6, 0.2f, null);
                    if (mb6.e(8200) && b != 4) {
                        flbVar = f2;
                        t89Var = t89Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        t89Var2.getImageReceiver().Z(iq5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, flbVar, 0L, "tgs", k99Var, 0);
                        ImageReceiver imageReceiver2 = t89Var3.getImageReceiver();
                        iq5 b3 = iq5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            flbVar4 = null;
                        } else {
                            flbVar4 = flbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, flbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        t89Var = t89Var2;
                        boolean z = false;
                        flbVar = f2;
                        if (sja.o() > 0 && b != 4) {
                            t89Var.getImageReceiver().Z(iq5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, flbVar, 0L, "tgs", k99Var, 0);
                            ImageReceiver imageReceiver3 = t89Var3.getImageReceiver();
                            iq5 b4 = iq5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                flbVar3 = null;
                            } else {
                                flbVar3 = flbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, flbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = t89Var3.getImageReceiver();
                            iq5 b5 = iq5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                flbVar2 = null;
                            } else {
                                flbVar2 = flbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, flbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (t89Var.getImageReceiver().y() != null) {
                        t89Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(iq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, flbVar, 0L, "tgs", k99Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    nv6.d0(w89Var.K);
                    nv6.o1(imageReceiver5, iq5.b(tL_availableReaction.around_animation), g99.a());
                }
                pp8 pp8Var = this.f;
                if (pp8Var != null) {
                    pp8Var.setImageReceiver(t89Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(k99 k99Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(k99Var);
        this.x = contains;
        if (contains != z2) {
            t89 t89Var = this.b;
            t89 t89Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                t89Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                t89Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                t89Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                t89Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = t89Var.animate();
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
                q53 q53Var = q53.h;
                duration.setInterpolator(q53Var).start();
                ViewPropertyAnimator animate2 = t89Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(q53Var).start();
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
        k99 k99Var = this.e;
        if (k99Var != null) {
            String str = k99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ue6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        v89 v89Var;
        if (this.P) {
            w89 w89Var = this.Q;
            if (w89Var.R == null) {
                int action = motionEvent.getAction();
                q89 q89Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = w89Var.N0) != 3 && b != 4 && b != 5 && ((v89Var = w89Var.h0) == null || v89Var.k())) {
                        gl.e3(q89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((w89Var.m0 == null || w89Var.o0 > 0.8f) && w89Var.h0 != null)) {
                    w89Var.s0 = true;
                    if (System.currentTimeMillis() - w89Var.t0 > 300) {
                        w89Var.t0 = System.currentTimeMillis();
                        v89 v89Var2 = w89Var.h0;
                        k99 k99Var = this.e;
                        if (w89Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        v89Var2.j(this, k99Var, z, false);
                    }
                }
                if (!w89Var.s0 && w89Var.m0 != null) {
                    w89Var.p0 = 0.0f;
                    float f = w89Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    w89Var.R = ofFloat;
                    ofFloat.addUpdateListener(new k89(w89Var, f));
                    w89Var.R.addListener(new u08(w89Var, (byte) 2));
                    w89Var.R.setDuration(150L);
                    w89Var.R.setInterpolator(q53.f);
                    w89Var.R.start();
                }
                gl.r(q89Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
