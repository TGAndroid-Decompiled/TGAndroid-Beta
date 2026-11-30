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
public final class o69 extends FrameLayout {
    public int E;
    public boolean F;
    public m2b G;
    public final l69 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final l69 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final q69 Q;
    public final n69 a;
    public final n69 b;
    public final n69 c;
    public final ImageReceiver d;
    public e79 e;
    public fn8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public o69(q69 q69Var, Context context) {
        super(context);
        this.Q = q69Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new l69(this, (byte) 0);
        this.J = 1.0f;
        this.L = new l69(this, (byte) 1);
        this.P = true;
        n69 n69Var = new n69(this, context, (byte) 0);
        this.a = n69Var;
        n69 n69Var2 = new n69(this, context, (byte) 1);
        this.b = n69Var2;
        n69Var.getImageReceiver().M(0);
        n69Var.getImageReceiver().v0 = false;
        n69 n69Var3 = new n69(this, context, (byte) 2);
        this.c = n69Var3;
        addView(n69Var, que.e(34, 34, 17));
        addView(n69Var3, que.e(34, 34, 17));
        addView(n69Var2, que.e(34, 34, 17));
        if (q69Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        n69Var.setLayerNum(Integer.MAX_VALUE);
        n69Var2.setLayerNum(Integer.MAX_VALUE);
        n69Var2.a.M(0);
        ImageReceiver imageReceiver = n69Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        n69Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        n69 n69Var = this.b;
        vl vlVar = n69Var.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = n69Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            q69 q69Var = this.Q;
            if (q69Var.y0 == null && !this.O && q69Var.H0) {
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
                n69 n69Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                n69Var.setScaleY(f4 * f2);
                n69 n69Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                n69Var2.setScaleX(f5 * f3);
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
            n69 n69Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            n69Var3.setScaleY(f6 * f);
            n69 n69Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            n69Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new k69(this, (byte) 0));
            this.K.setDuration(150L);
            this.K.setInterpolator(t43.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        q69 q69Var = this.Q;
        float f3 = 1.0f;
        n69 n69Var = this.b;
        if (z) {
            gl.r(this.H);
            n69 n69Var2 = this.a;
            if (n69Var2.getImageReceiver().y() != null && !n69Var2.getImageReceiver().y().t()) {
                n69Var2.getImageReceiver().y().stop();
                if (q69Var.k0) {
                    n69Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    n69Var2.getImageReceiver().y().I(n69Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            n69Var.setVisibility(4);
            n69Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            n69Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            n69Var.setScaleX(f5 * f3);
        } else {
            n69Var.animate().cancel();
            if (q69Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                n69Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                n69Var.setScaleX(f7 * f3);
            } else {
                n69Var.setScaleY(0.0f);
                n69Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, e79 e79Var) {
        boolean z;
        boolean z2;
        int i2;
        q69 q69Var = this.Q;
        kqb kqbVar = q69Var.l0;
        byte b = q69Var.N0;
        f(e79Var, false);
        e79 e79Var2 = this.e;
        if (e79Var2 != null && e79Var2.equals(e79Var)) {
            this.E = i;
            e(e79Var);
            return;
        }
        boolean p = pdc.h(q69Var.K).p();
        if ((b == 3 && !p) || (b == 5 && e79Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        n69 n69Var = this.b;
        if (z && this.f == null) {
            fn8 fn8Var = new fn8(1, null, getContext());
            this.f = fn8Var;
            fn8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(n69Var.getImageReceiver());
            addView(this.f, que.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        fn8 fn8Var2 = this.f;
        if (fn8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fn8Var2.setVisibility(i2);
        }
        c();
        this.e = e79Var;
        if (!e79Var.a && (e79Var.f == null || ((!q69Var.n() && !q69Var.H0) || !l96.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        e79 e79Var3 = this.e;
        boolean z3 = e79Var3.a;
        n69 n69Var2 = this.c;
        n69 n69Var3 = this.a;
        if (!z3 && e79Var3.f == null) {
            n69Var2.getImageReceiver().f();
            n69Var.getImageReceiver().f();
            vl vlVar = new vl(4, q69Var.K, this.e.g);
            vl vlVar2 = new vl(3, q69Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = pqb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                nrb.x(this, vlVar, i3, kqbVar, mode);
                nrb.x(this, vlVar2, i3, kqbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            n69Var2.setAnimatedEmojiDrawable(vlVar);
            n69Var.setAnimatedEmojiDrawable(vlVar2);
            fn8 fn8Var3 = this.f;
            if (fn8Var3 != null) {
                fn8Var3.setAnimatedEmojiDrawable(vlVar2);
            }
        } else {
            e(e79Var);
            n69Var2.setAnimatedEmojiDrawable(null);
            if (n69Var3.getImageReceiver().y() != null) {
                n69Var3.getImageReceiver().y().I(0, false, false);
            }
            fn8 fn8Var4 = this.f;
            if (fn8Var4 != null) {
                fn8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            n69Var3.setVisibility(8);
            n69Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            n69Var3.setVisibility(0);
            n69Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = n69Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = n69Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = n69Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = n69Var3.getLayoutParams();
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
            e79 e79Var = this.e;
            q69 q69Var = this.Q;
            if (e79Var != null && e79Var.a) {
                paint = q69Var.J0;
            } else {
                paint = q69Var.I0;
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
        e79 e79Var2 = this.e;
        if (e79Var2 != null && e79Var2.a && this.G != null && l96.e(8200) && l96.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            j49 y = this.a.getImageReceiver().y();
            m2b m2bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            m2bVar.j = (int) (m2bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(e79 e79Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        n69 n69Var;
        wib wibVar;
        wib wibVar2;
        wib wibVar3;
        ?? r14;
        wib wibVar4;
        TLRPC.Document document;
        wib wibVar5;
        int i;
        q69 q69Var = this.Q;
        byte b = q69Var.N0;
        n69 n69Var2 = this.a;
        n69 n69Var3 = this.b;
        if (e79Var != null && e79Var.a) {
            n69Var2.getImageReceiver().g0(new j49(2131624214, gl.M(30.0f), gl.M(30.0f)));
            n69Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232777));
            if (this.G == null) {
                if (kha.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new m2b(1, i);
            }
        } else if (b == 4 && e79Var != null && e79Var.f != null) {
            n69Var2.getImageReceiver().g0(yv3.g(e79Var.f));
            n69Var3.getImageReceiver().g0(yv3.g(e79Var.f));
        } else {
            e79 e79Var2 = this.e;
            if (e79Var2.b) {
                ce7 s1 = ce7.s1(q69Var.K);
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
                wib f = vp3.f(document, pqb.m6, 0.2f, null);
                ImageReceiver imageReceiver = n69Var3.getImageReceiver();
                io5 b2 = io5.b(document);
                if (this.r) {
                    wibVar5 = null;
                } else {
                    wibVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, wibVar5, 0L, "tgs", this.e, 0);
            } else if (e79Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) ot6.d0(q69Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    wib f2 = vp3.f(tL_availableReaction2.activate_animation, pqb.m6, 0.2f, null);
                    if (l96.e(8200) && b != 4) {
                        wibVar = f2;
                        n69Var = n69Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        n69Var2.getImageReceiver().Z(io5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, wibVar, 0L, "tgs", e79Var, 0);
                        ImageReceiver imageReceiver2 = n69Var3.getImageReceiver();
                        io5 b3 = io5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            wibVar4 = null;
                        } else {
                            wibVar4 = wibVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, wibVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        n69Var = n69Var2;
                        boolean z = false;
                        wibVar = f2;
                        if (kha.o() > 0 && b != 4) {
                            n69Var.getImageReceiver().Z(io5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, wibVar, 0L, "tgs", e79Var, 0);
                            ImageReceiver imageReceiver3 = n69Var3.getImageReceiver();
                            io5 b4 = io5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                wibVar3 = null;
                            } else {
                                wibVar3 = wibVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, wibVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = n69Var3.getImageReceiver();
                            io5 b5 = io5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                wibVar2 = null;
                            } else {
                                wibVar2 = wibVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, wibVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (n69Var.getImageReceiver().y() != null) {
                        n69Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(io5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, wibVar, 0L, "tgs", e79Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    ot6.d0(q69Var.K);
                    ot6.o1(imageReceiver5, io5.b(tL_availableReaction.around_animation), a79.a());
                }
                fn8 fn8Var = this.f;
                if (fn8Var != null) {
                    fn8Var.setImageReceiver(n69Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(e79 e79Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(e79Var);
        this.x = contains;
        if (contains != z2) {
            n69 n69Var = this.b;
            n69 n69Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                n69Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                n69Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                n69Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                n69Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = n69Var.animate();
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
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ViewPropertyAnimator animate2 = n69Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(t43Var).start();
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
        e79 e79Var = this.e;
        if (e79Var != null) {
            String str = e79Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(sc6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        p69 p69Var;
        if (this.P) {
            q69 q69Var = this.Q;
            if (q69Var.R == null) {
                int action = motionEvent.getAction();
                l69 l69Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = q69Var.N0) != 3 && b != 4 && b != 5 && ((p69Var = q69Var.h0) == null || p69Var.b())) {
                        gl.e3(l69Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((q69Var.m0 == null || q69Var.o0 > 0.8f) && q69Var.h0 != null)) {
                    q69Var.s0 = true;
                    if (System.currentTimeMillis() - q69Var.t0 > 300) {
                        q69Var.t0 = System.currentTimeMillis();
                        p69 p69Var2 = q69Var.h0;
                        e79 e79Var = this.e;
                        if (q69Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        p69Var2.a(this, e79Var, z, false);
                    }
                }
                if (!q69Var.s0 && q69Var.m0 != null) {
                    q69Var.p0 = 0.0f;
                    float f = q69Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    q69Var.R = ofFloat;
                    ofFloat.addUpdateListener(new e69(q69Var, f));
                    q69Var.R.addListener(new my7(q69Var, (byte) 2));
                    q69Var.R.setDuration(150L);
                    q69Var.R.setInterpolator(t43.f);
                    q69Var.R.start();
                }
                gl.r(l69Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
