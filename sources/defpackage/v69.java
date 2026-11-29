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
public final class v69 extends FrameLayout {
    public int E;
    public boolean F;
    public s2b G;
    public final s69 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final s69 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final x69 Q;
    public final u69 a;
    public final u69 b;
    public final u69 c;
    public final ImageReceiver d;
    public l79 e;
    public on8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public v69(x69 x69Var, Context context) {
        super(context);
        this.Q = x69Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new s69(this, (byte) 0);
        this.J = 1.0f;
        this.L = new s69(this, (byte) 1);
        this.P = true;
        u69 u69Var = new u69(this, context, (byte) 0);
        this.a = u69Var;
        u69 u69Var2 = new u69(this, context, (byte) 1);
        this.b = u69Var2;
        u69Var.getImageReceiver().M(0);
        u69Var.getImageReceiver().v0 = false;
        u69 u69Var3 = new u69(this, context, (byte) 2);
        this.c = u69Var3;
        addView(u69Var, dve.e(34, 34, 17));
        addView(u69Var3, dve.e(34, 34, 17));
        addView(u69Var2, dve.e(34, 34, 17));
        if (x69Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        u69Var.setLayerNum(Integer.MAX_VALUE);
        u69Var2.setLayerNum(Integer.MAX_VALUE);
        u69Var2.a.M(0);
        ImageReceiver imageReceiver = u69Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        u69Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        u69 u69Var = this.b;
        wm wmVar = u69Var.e;
        if (wmVar != null) {
            imageReceiver = wmVar.k;
        } else {
            imageReceiver = u69Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            x69 x69Var = this.Q;
            if (x69Var.y0 == null && !this.O && x69Var.H0) {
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
                u69 u69Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                u69Var.setScaleY(f4 * f2);
                u69 u69Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                u69Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        hm.r(this.H);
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
                hm.d3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            u69 u69Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            u69Var3.setScaleY(f6 * f);
            u69 u69Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            u69Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new o69(this, (byte) 2));
            this.K.setDuration(150L);
            this.K.setInterpolator(r53.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        x69 x69Var = this.Q;
        float f3 = 1.0f;
        u69 u69Var = this.b;
        if (z) {
            hm.r(this.H);
            u69 u69Var2 = this.a;
            if (u69Var2.getImageReceiver().y() != null && !u69Var2.getImageReceiver().y().t()) {
                u69Var2.getImageReceiver().y().stop();
                if (x69Var.k0) {
                    u69Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    u69Var2.getImageReceiver().y().I(u69Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            u69Var.setVisibility(4);
            u69Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            u69Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            u69Var.setScaleX(f5 * f3);
        } else {
            u69Var.animate().cancel();
            if (x69Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                u69Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                u69Var.setScaleX(f7 * f3);
            } else {
                u69Var.setScaleY(0.0f);
                u69Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, l79 l79Var) {
        boolean z;
        boolean z2;
        int i2;
        x69 x69Var = this.Q;
        wqb wqbVar = x69Var.l0;
        byte b = x69Var.N0;
        f(l79Var, false);
        l79 l79Var2 = this.e;
        if (l79Var2 != null && l79Var2.equals(l79Var)) {
            this.E = i;
            e(l79Var);
            return;
        }
        boolean p = aec.h(x69Var.K).p();
        if ((b == 3 && !p) || (b == 5 && l79Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        u69 u69Var = this.b;
        if (z && this.f == null) {
            on8 on8Var = new on8(1, null, getContext());
            this.f = on8Var;
            on8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(u69Var.getImageReceiver());
            addView(this.f, dve.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        on8 on8Var2 = this.f;
        if (on8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            on8Var2.setVisibility(i2);
        }
        c();
        this.e = l79Var;
        if (!l79Var.a && (l79Var.f == null || ((!x69Var.n() && !x69Var.H0) || !ga6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        l79 l79Var3 = this.e;
        boolean z3 = l79Var3.a;
        u69 u69Var2 = this.c;
        u69 u69Var3 = this.a;
        if (!z3 && l79Var3.f == null) {
            u69Var2.getImageReceiver().f();
            u69Var.getImageReceiver().f();
            wm wmVar = new wm(4, x69Var.K, this.e.g);
            wm wmVar2 = new wm(3, x69Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = brb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                asb.x(this, wmVar, i3, wqbVar, mode);
                asb.x(this, wmVar2, i3, wqbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                wmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                wmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            u69Var2.setAnimatedEmojiDrawable(wmVar);
            u69Var.setAnimatedEmojiDrawable(wmVar2);
            on8 on8Var3 = this.f;
            if (on8Var3 != null) {
                on8Var3.setAnimatedEmojiDrawable(wmVar2);
            }
        } else {
            e(l79Var);
            u69Var2.setAnimatedEmojiDrawable(null);
            if (u69Var3.getImageReceiver().y() != null) {
                u69Var3.getImageReceiver().y().I(0, false, false);
            }
            on8 on8Var4 = this.f;
            if (on8Var4 != null) {
                on8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            u69Var3.setVisibility(8);
            u69Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            u69Var3.setVisibility(0);
            u69Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = u69Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = u69Var.getLayoutParams();
        int L = hm.L(34.0f);
        layoutParams2.height = L;
        layoutParams.width = L;
        ViewGroup.LayoutParams layoutParams3 = u69Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = u69Var3.getLayoutParams();
        int L2 = hm.L(34.0f);
        layoutParams4.height = L2;
        layoutParams3.width = L2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        nm nmVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - hm.L(1.0f);
            l79 l79Var = this.e;
            x69 x69Var = this.Q;
            if (l79Var != null && l79Var.a) {
                paint = x69Var.J0;
            } else {
                paint = x69Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        wm wmVar = this.b.e;
        if (wmVar != null && (nmVar = wmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                nmVar.r0(hm.L(6.0f), 0, 0, hm.L(6.0f));
            } else {
                if (this.x) {
                    i2 = hm.L(6.0f);
                }
                nmVar.q0(i2);
            }
        }
        l79 l79Var2 = this.e;
        if (l79Var2 != null && l79Var2.a && this.G != null && ga6.e(8200) && ga6.e(131072)) {
            RectF rectF = hm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            q49 y = this.a.getImageReceiver().y();
            s2b s2bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            s2bVar.j = (int) (s2bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(l79 l79Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        u69 u69Var;
        gjb gjbVar;
        gjb gjbVar2;
        gjb gjbVar3;
        ?? r14;
        gjb gjbVar4;
        TLRPC.Document document;
        gjb gjbVar5;
        int i;
        x69 x69Var = this.Q;
        byte b = x69Var.N0;
        u69 u69Var2 = this.a;
        u69 u69Var3 = this.b;
        if (l79Var != null && l79Var.a) {
            u69Var2.getImageReceiver().g0(new q49(2131624212, hm.L(30.0f), hm.L(30.0f)));
            u69Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232775));
            if (this.G == null) {
                if (rha.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new s2b(1, i);
            }
        } else if (b == 4 && l79Var != null && l79Var.f != null) {
            u69Var2.getImageReceiver().g0(uw3.g(l79Var.f));
            u69Var3.getImageReceiver().g0(uw3.g(l79Var.f));
        } else {
            l79 l79Var2 = this.e;
            if (l79Var2.b) {
                ye7 t1 = ye7.t1(x69Var.K);
                long j = this.e.g;
                if (t1.Y4 != null) {
                    for (int i2 = 0; i2 < t1.Y4.documents.size(); i2++) {
                        if (t1.Y4.documents.get(i2).id == j) {
                            document = t1.Y4.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                gjb f = sq3.f(document, brb.m6, 0.2f, null);
                ImageReceiver imageReceiver = u69Var3.getImageReceiver();
                ep5 b2 = ep5.b(document);
                if (this.r) {
                    gjbVar5 = null;
                } else {
                    gjbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, gjbVar5, 0L, "tgs", this.e, 0);
            } else if (l79Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) iu6.d0(x69Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    gjb f2 = sq3.f(tL_availableReaction2.activate_animation, brb.m6, 0.2f, null);
                    if (ga6.e(8200) && b != 4) {
                        gjbVar = f2;
                        u69Var = u69Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        u69Var2.getImageReceiver().Z(ep5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, gjbVar, 0L, "tgs", l79Var, 0);
                        ImageReceiver imageReceiver2 = u69Var3.getImageReceiver();
                        ep5 b3 = ep5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            gjbVar4 = null;
                        } else {
                            gjbVar4 = gjbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, gjbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        u69Var = u69Var2;
                        boolean z = false;
                        gjbVar = f2;
                        if (rha.o() > 0 && b != 4) {
                            u69Var.getImageReceiver().Z(ep5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, gjbVar, 0L, "tgs", l79Var, 0);
                            ImageReceiver imageReceiver3 = u69Var3.getImageReceiver();
                            ep5 b4 = ep5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                gjbVar3 = null;
                            } else {
                                gjbVar3 = gjbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, gjbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = u69Var3.getImageReceiver();
                            ep5 b5 = ep5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                gjbVar2 = null;
                            } else {
                                gjbVar2 = gjbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, gjbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (u69Var.getImageReceiver().y() != null) {
                        u69Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(ep5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, gjbVar, 0L, "tgs", l79Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    iu6.d0(x69Var.K);
                    iu6.o1(imageReceiver5, ep5.b(tL_availableReaction.around_animation), h79.a());
                }
                on8 on8Var = this.f;
                if (on8Var != null) {
                    on8Var.setImageReceiver(u69Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(l79 l79Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(l79Var);
        this.x = contains;
        if (contains != z2) {
            u69 u69Var = this.b;
            u69 u69Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                u69Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                u69Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                u69Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                u69Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = u69Var.animate();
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
                r53 r53Var = r53.h;
                duration.setInterpolator(r53Var).start();
                ViewPropertyAnimator animate2 = u69Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(r53Var).start();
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
        l79 l79Var = this.e;
        if (l79Var != null) {
            String str = l79Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(nd6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        w69 w69Var;
        if (this.P) {
            x69 x69Var = this.Q;
            if (x69Var.R == null) {
                int action = motionEvent.getAction();
                s69 s69Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = x69Var.N0) != 3 && b != 4 && b != 5 && ((w69Var = x69Var.h0) == null || w69Var.b())) {
                        hm.d3(s69Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((x69Var.m0 == null || x69Var.o0 > 0.8f) && x69Var.h0 != null)) {
                    x69Var.s0 = true;
                    if (System.currentTimeMillis() - x69Var.t0 > 300) {
                        x69Var.t0 = System.currentTimeMillis();
                        w69 w69Var2 = x69Var.h0;
                        l79 l79Var = this.e;
                        if (x69Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w69Var2.a(this, l79Var, z, false);
                    }
                }
                if (!x69Var.s0 && x69Var.m0 != null) {
                    x69Var.p0 = 0.0f;
                    float f = x69Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    x69Var.R = ofFloat;
                    ofFloat.addUpdateListener(new l69(x69Var, f));
                    x69Var.R.addListener(new xy7(x69Var, (byte) 2));
                    x69Var.R.setDuration(150L);
                    x69Var.R.setInterpolator(r53.f);
                    x69Var.R.start();
                }
                hm.r(s69Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
