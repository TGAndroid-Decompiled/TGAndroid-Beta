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
public final class u79 extends FrameLayout {
    public int E;
    public boolean F;
    public s3b G;
    public final r79 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final r79 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final w79 Q;
    public final t79 a;
    public final t79 b;
    public final t79 c;
    public final ImageReceiver d;
    public k89 e;
    public no8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public u79(w79 w79Var, Context context) {
        super(context);
        this.Q = w79Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new r79(this, (byte) 0);
        this.J = 1.0f;
        this.L = new r79(this, (byte) 1);
        this.P = true;
        t79 t79Var = new t79(this, context, (byte) 0);
        this.a = t79Var;
        t79 t79Var2 = new t79(this, context, (byte) 1);
        this.b = t79Var2;
        t79Var.getImageReceiver().M(0);
        t79Var.getImageReceiver().v0 = false;
        t79 t79Var3 = new t79(this, context, (byte) 2);
        this.c = t79Var3;
        addView(t79Var, rwe.e(34, 34, 17));
        addView(t79Var3, rwe.e(34, 34, 17));
        addView(t79Var2, rwe.e(34, 34, 17));
        if (w79Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        t79Var.setLayerNum(Integer.MAX_VALUE);
        t79Var2.setLayerNum(Integer.MAX_VALUE);
        t79Var2.a.M(0);
        ImageReceiver imageReceiver = t79Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        t79Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        t79 t79Var = this.b;
        wl wlVar = t79Var.e;
        if (wlVar != null) {
            imageReceiver = wlVar.k;
        } else {
            imageReceiver = t79Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            w79 w79Var = this.Q;
            if (w79Var.y0 == null && !this.O && w79Var.H0) {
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
                t79 t79Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                t79Var.setScaleY(f4 * f2);
                t79 t79Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                t79Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        hl.r(this.H);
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
                hl.e3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            t79 t79Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            t79Var3.setScaleY(f6 * f);
            t79 t79Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            t79Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new q79(this, (byte) 0));
            this.K.setDuration(150L);
            this.K.setInterpolator(v43.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        w79 w79Var = this.Q;
        float f3 = 1.0f;
        t79 t79Var = this.b;
        if (z) {
            hl.r(this.H);
            t79 t79Var2 = this.a;
            if (t79Var2.getImageReceiver().y() != null && !t79Var2.getImageReceiver().y().t()) {
                t79Var2.getImageReceiver().y().stop();
                if (w79Var.k0) {
                    t79Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    t79Var2.getImageReceiver().y().I(t79Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            t79Var.setVisibility(4);
            t79Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            t79Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            t79Var.setScaleX(f5 * f3);
        } else {
            t79Var.animate().cancel();
            if (w79Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                t79Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                t79Var.setScaleX(f7 * f3);
            } else {
                t79Var.setScaleY(0.0f);
                t79Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, k89 k89Var) {
        boolean z;
        boolean z2;
        int i2;
        w79 w79Var = this.Q;
        trb trbVar = w79Var.l0;
        byte b = w79Var.N0;
        f(k89Var, false);
        k89 k89Var2 = this.e;
        if (k89Var2 != null && k89Var2.equals(k89Var)) {
            this.E = i;
            e(k89Var);
            return;
        }
        boolean p = wec.h(w79Var.K).p();
        if ((b == 3 && !p) || (b == 5 && k89Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        t79 t79Var = this.b;
        if (z && this.f == null) {
            no8 no8Var = new no8(1, null, getContext());
            this.f = no8Var;
            no8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(t79Var.getImageReceiver());
            addView(this.f, rwe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        no8 no8Var2 = this.f;
        if (no8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            no8Var2.setVisibility(i2);
        }
        c();
        this.e = k89Var;
        if (!k89Var.a && (k89Var.f == null || ((!w79Var.n() && !w79Var.H0) || !oa6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        k89 k89Var3 = this.e;
        boolean z3 = k89Var3.a;
        t79 t79Var2 = this.c;
        t79 t79Var3 = this.a;
        if (!z3 && k89Var3.f == null) {
            t79Var2.getImageReceiver().f();
            t79Var.getImageReceiver().f();
            wl wlVar = new wl(4, w79Var.K, this.e.g);
            wl wlVar2 = new wl(3, w79Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = xrb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                vsb.x(this, wlVar, i3, trbVar, mode);
                vsb.x(this, wlVar2, i3, trbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                wlVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                wlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            t79Var2.setAnimatedEmojiDrawable(wlVar);
            t79Var.setAnimatedEmojiDrawable(wlVar2);
            no8 no8Var3 = this.f;
            if (no8Var3 != null) {
                no8Var3.setAnimatedEmojiDrawable(wlVar2);
            }
        } else {
            e(k89Var);
            t79Var2.setAnimatedEmojiDrawable(null);
            if (t79Var3.getImageReceiver().y() != null) {
                t79Var3.getImageReceiver().y().I(0, false, false);
            }
            no8 no8Var4 = this.f;
            if (no8Var4 != null) {
                no8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            t79Var3.setVisibility(8);
            t79Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            t79Var3.setVisibility(0);
            t79Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = t79Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = t79Var.getLayoutParams();
        int M = hl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = t79Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = t79Var3.getLayoutParams();
        int M2 = hl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        nl nlVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - hl.M(1.0f);
            k89 k89Var = this.e;
            w79 w79Var = this.Q;
            if (k89Var != null && k89Var.a) {
                paint = w79Var.J0;
            } else {
                paint = w79Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        wl wlVar = this.b.e;
        if (wlVar != null && (nlVar = wlVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                nlVar.r0(hl.M(6.0f), 0, 0, hl.M(6.0f));
            } else {
                if (this.x) {
                    i2 = hl.M(6.0f);
                }
                nlVar.q0(i2);
            }
        }
        k89 k89Var2 = this.e;
        if (k89Var2 != null && k89Var2.a && this.G != null && oa6.e(8200) && oa6.e(131072)) {
            RectF rectF = hl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            p59 y = this.a.getImageReceiver().y();
            s3b s3bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            s3bVar.j = (int) (s3bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(k89 k89Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        t79 t79Var;
        dkb dkbVar;
        dkb dkbVar2;
        dkb dkbVar3;
        ?? r14;
        dkb dkbVar4;
        TLRPC.Document document;
        dkb dkbVar5;
        int i;
        w79 w79Var = this.Q;
        byte b = w79Var.N0;
        t79 t79Var2 = this.a;
        t79 t79Var3 = this.b;
        if (k89Var != null && k89Var.a) {
            t79Var2.getImageReceiver().g0(new p59(2131624214, hl.M(30.0f), hl.M(30.0f)));
            t79Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232777));
            if (this.G == null) {
                if (qia.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new s3b(1, i);
            }
        } else if (b == 4 && k89Var != null && k89Var.f != null) {
            t79Var2.getImageReceiver().g0(bw3.g(k89Var.f));
            t79Var3.getImageReceiver().g0(bw3.g(k89Var.f));
        } else {
            k89 k89Var2 = this.e;
            if (k89Var2.b) {
                ef7 s1 = ef7.s1(w79Var.K);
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
                dkb f = yp3.f(document, xrb.m6, 0.2f, null);
                ImageReceiver imageReceiver = t79Var3.getImageReceiver();
                mp5 b2 = mp5.b(document);
                if (this.r) {
                    dkbVar5 = null;
                } else {
                    dkbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, dkbVar5, 0L, "tgs", this.e, 0);
            } else if (k89Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) qu6.d0(w79Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    dkb f2 = yp3.f(tL_availableReaction2.activate_animation, xrb.m6, 0.2f, null);
                    if (oa6.e(8200) && b != 4) {
                        dkbVar = f2;
                        t79Var = t79Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        t79Var2.getImageReceiver().Z(mp5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, dkbVar, 0L, "tgs", k89Var, 0);
                        ImageReceiver imageReceiver2 = t79Var3.getImageReceiver();
                        mp5 b3 = mp5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            dkbVar4 = null;
                        } else {
                            dkbVar4 = dkbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, dkbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        t79Var = t79Var2;
                        boolean z = false;
                        dkbVar = f2;
                        if (qia.o() > 0 && b != 4) {
                            t79Var.getImageReceiver().Z(mp5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, dkbVar, 0L, "tgs", k89Var, 0);
                            ImageReceiver imageReceiver3 = t79Var3.getImageReceiver();
                            mp5 b4 = mp5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                dkbVar3 = null;
                            } else {
                                dkbVar3 = dkbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, dkbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = t79Var3.getImageReceiver();
                            mp5 b5 = mp5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                dkbVar2 = null;
                            } else {
                                dkbVar2 = dkbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, dkbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (t79Var.getImageReceiver().y() != null) {
                        t79Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(mp5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, dkbVar, 0L, "tgs", k89Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    qu6.d0(w79Var.K);
                    qu6.o1(imageReceiver5, mp5.b(tL_availableReaction.around_animation), g89.a());
                }
                no8 no8Var = this.f;
                if (no8Var != null) {
                    no8Var.setImageReceiver(t79Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(k89 k89Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(k89Var);
        this.x = contains;
        if (contains != z2) {
            t79 t79Var = this.b;
            t79 t79Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                t79Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                t79Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                t79Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                t79Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = t79Var.animate();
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
                v43 v43Var = v43.h;
                duration.setInterpolator(v43Var).start();
                ViewPropertyAnimator animate2 = t79Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(v43Var).start();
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
        k89 k89Var = this.e;
        if (k89Var != null) {
            String str = k89Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(xd6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        v79 v79Var;
        if (this.P) {
            w79 w79Var = this.Q;
            if (w79Var.R == null) {
                int action = motionEvent.getAction();
                r79 r79Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = w79Var.N0) != 3 && b != 4 && b != 5 && ((v79Var = w79Var.h0) == null || v79Var.b())) {
                        hl.e3(r79Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((w79Var.m0 == null || w79Var.o0 > 0.8f) && w79Var.h0 != null)) {
                    w79Var.s0 = true;
                    if (System.currentTimeMillis() - w79Var.t0 > 300) {
                        w79Var.t0 = System.currentTimeMillis();
                        v79 v79Var2 = w79Var.h0;
                        k89 k89Var = this.e;
                        if (w79Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        v79Var2.a(this, k89Var, z, false);
                    }
                }
                if (!w79Var.s0 && w79Var.m0 != null) {
                    w79Var.p0 = 0.0f;
                    float f = w79Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    w79Var.R = ofFloat;
                    ofFloat.addUpdateListener(new k79(w79Var, f));
                    w79Var.R.addListener(new tz7(w79Var, (byte) 2));
                    w79Var.R.setDuration(150L);
                    w79Var.R.setInterpolator(v43.f);
                    w79Var.R.start();
                }
                hl.r(r79Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
