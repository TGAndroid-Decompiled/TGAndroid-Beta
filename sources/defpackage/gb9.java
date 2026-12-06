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
public final class gb9 extends FrameLayout {
    public int E;
    public boolean F;
    public n7b G;
    public final db9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final db9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final ib9 Q;
    public final fb9 a;
    public final fb9 b;
    public final fb9 c;
    public final ImageReceiver d;
    public wb9 e;
    public yr8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public gb9(ib9 ib9Var, Context context) {
        super(context);
        this.Q = ib9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new db9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new db9(this, (byte) 1);
        this.P = true;
        fb9 fb9Var = new fb9(this, context, (byte) 0);
        this.a = fb9Var;
        fb9 fb9Var2 = new fb9(this, context, (byte) 1);
        this.b = fb9Var2;
        fb9Var.getImageReceiver().M(0);
        fb9Var.getImageReceiver().v0 = false;
        fb9 fb9Var3 = new fb9(this, context, (byte) 2);
        this.c = fb9Var3;
        addView(fb9Var, n0f.e(34, 34, 17));
        addView(fb9Var3, n0f.e(34, 34, 17));
        addView(fb9Var2, n0f.e(34, 34, 17));
        if (ib9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        fb9Var.setLayerNum(Integer.MAX_VALUE);
        fb9Var2.setLayerNum(Integer.MAX_VALUE);
        fb9Var2.a.M(0);
        ImageReceiver imageReceiver = fb9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        fb9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        fb9 fb9Var = this.b;
        jm jmVar = fb9Var.e;
        if (jmVar != null) {
            imageReceiver = jmVar.k;
        } else {
            imageReceiver = fb9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            ib9 ib9Var = this.Q;
            if (ib9Var.y0 == null && !this.O && ib9Var.H0) {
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
                fb9 fb9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                fb9Var.setScaleY(f4 * f2);
                fb9 fb9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                fb9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        ul.r(this.H);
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
                ul.f3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            fb9 fb9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            fb9Var3.setScaleY(f6 * f);
            fb9 fb9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            fb9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new n49(this, (byte) 8));
            this.K.setDuration(150L);
            this.K.setInterpolator(n63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        ib9 ib9Var = this.Q;
        float f3 = 1.0f;
        fb9 fb9Var = this.b;
        if (z) {
            ul.r(this.H);
            fb9 fb9Var2 = this.a;
            if (fb9Var2.getImageReceiver().y() != null && !fb9Var2.getImageReceiver().y().u()) {
                fb9Var2.getImageReceiver().y().stop();
                if (ib9Var.k0) {
                    fb9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    fb9Var2.getImageReceiver().y().J(fb9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            fb9Var.setVisibility(4);
            fb9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            fb9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            fb9Var.setScaleX(f5 * f3);
        } else {
            fb9Var.animate().cancel();
            if (ib9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                fb9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                fb9Var.setScaleX(f7 * f3);
            } else {
                fb9Var.setScaleY(0.0f);
                fb9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, wb9 wb9Var) {
        boolean z;
        boolean z2;
        int i2;
        ib9 ib9Var = this.Q;
        nvb nvbVar = ib9Var.l0;
        byte b = ib9Var.N0;
        f(wb9Var, false);
        wb9 wb9Var2 = this.e;
        if (wb9Var2 != null && wb9Var2.equals(wb9Var)) {
            this.E = i;
            e(wb9Var);
            return;
        }
        boolean p = uic.h(ib9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && wb9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        fb9 fb9Var = this.b;
        if (z && this.f == null) {
            yr8 yr8Var = new yr8(1, null, getContext());
            this.f = yr8Var;
            yr8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(fb9Var.getImageReceiver());
            addView(this.f, n0f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        yr8 yr8Var2 = this.f;
        if (yr8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            yr8Var2.setVisibility(i2);
        }
        c();
        this.e = wb9Var;
        if (!wb9Var.a && (wb9Var.f == null || ((!ib9Var.n() && !ib9Var.H0) || !wc6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        wb9 wb9Var3 = this.e;
        boolean z3 = wb9Var3.a;
        fb9 fb9Var2 = this.c;
        fb9 fb9Var3 = this.a;
        if (!z3 && wb9Var3.f == null) {
            fb9Var2.getImageReceiver().f();
            fb9Var.getImageReceiver().f();
            jm jmVar = new jm(4, ib9Var.K, this.e.g);
            jm jmVar2 = new jm(3, ib9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = svb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qwb.x(this, jmVar, i3, nvbVar, mode);
                qwb.x(this, jmVar2, i3, nvbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                jmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                jmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            fb9Var2.setAnimatedEmojiDrawable(jmVar);
            fb9Var.setAnimatedEmojiDrawable(jmVar2);
            yr8 yr8Var3 = this.f;
            if (yr8Var3 != null) {
                yr8Var3.setAnimatedEmojiDrawable(jmVar2);
            }
        } else {
            e(wb9Var);
            fb9Var2.setAnimatedEmojiDrawable(null);
            if (fb9Var3.getImageReceiver().y() != null) {
                fb9Var3.getImageReceiver().y().J(0, false, false);
            }
            yr8 yr8Var4 = this.f;
            if (yr8Var4 != null) {
                yr8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            fb9Var3.setVisibility(8);
            fb9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            fb9Var3.setVisibility(0);
            fb9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = fb9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = fb9Var.getLayoutParams();
        int M = ul.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = fb9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = fb9Var3.getLayoutParams();
        int M2 = ul.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        am amVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - ul.M(1.0f);
            wb9 wb9Var = this.e;
            ib9 ib9Var = this.Q;
            if (wb9Var != null && wb9Var.a) {
                paint = ib9Var.J0;
            } else {
                paint = ib9Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        jm jmVar = this.b.e;
        if (jmVar != null && (amVar = jmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                amVar.r0(ul.M(6.0f), 0, 0, ul.M(6.0f));
            } else {
                if (this.x) {
                    i2 = ul.M(6.0f);
                }
                amVar.q0(i2);
            }
        }
        wb9 wb9Var2 = this.e;
        if (wb9Var2 != null && wb9Var2.a && this.G != null && wc6.e(8200) && wc6.e(131072)) {
            RectF rectF = ul.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            d99 y = this.a.getImageReceiver().y();
            n7b n7bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            n7bVar.j = (int) (n7bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(wb9 wb9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        fb9 fb9Var;
        xnb xnbVar;
        xnb xnbVar2;
        xnb xnbVar3;
        ?? r14;
        xnb xnbVar4;
        TLRPC.Document document;
        xnb xnbVar5;
        int i;
        ib9 ib9Var = this.Q;
        byte b = ib9Var.N0;
        fb9 fb9Var2 = this.a;
        fb9 fb9Var3 = this.b;
        if (wb9Var != null && wb9Var.a) {
            fb9Var2.getImageReceiver().g0(new d99(2131624215, ul.M(30.0f), ul.M(30.0f)));
            fb9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232782));
            if (this.G == null) {
                if (fma.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new n7b(1, i);
            }
        } else if (b == 4 && wb9Var != null && wb9Var.f != null) {
            fb9Var2.getImageReceiver().g0(yx3.g(wb9Var.f));
            fb9Var3.getImageReceiver().g0(yx3.g(wb9Var.f));
        } else {
            wb9 wb9Var2 = this.e;
            if (wb9Var2.b) {
                qh7 s1 = qh7.s1(ib9Var.K);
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
                xnb f = sr3.f(document, svb.m6, 0.2f, null);
                ImageReceiver imageReceiver = fb9Var3.getImageReceiver();
                sr5 b2 = sr5.b(document);
                if (this.r) {
                    xnbVar5 = null;
                } else {
                    xnbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, xnbVar5, 0L, "tgs", this.e, 0);
            } else if (wb9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) yw6.d0(ib9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    xnb f2 = sr3.f(tL_availableReaction2.activate_animation, svb.m6, 0.2f, null);
                    if (wc6.e(8200) && b != 4) {
                        xnbVar = f2;
                        fb9Var = fb9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        fb9Var2.getImageReceiver().Z(sr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, xnbVar, 0L, "tgs", wb9Var, 0);
                        ImageReceiver imageReceiver2 = fb9Var3.getImageReceiver();
                        sr5 b3 = sr5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            xnbVar4 = null;
                        } else {
                            xnbVar4 = xnbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, xnbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        fb9Var = fb9Var2;
                        boolean z = false;
                        xnbVar = f2;
                        if (fma.o() > 0 && b != 4) {
                            fb9Var.getImageReceiver().Z(sr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, xnbVar, 0L, "tgs", wb9Var, 0);
                            ImageReceiver imageReceiver3 = fb9Var3.getImageReceiver();
                            sr5 b4 = sr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                xnbVar3 = null;
                            } else {
                                xnbVar3 = xnbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, xnbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = fb9Var3.getImageReceiver();
                            sr5 b5 = sr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                xnbVar2 = null;
                            } else {
                                xnbVar2 = xnbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, xnbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (fb9Var.getImageReceiver().y() != null) {
                        fb9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(sr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, xnbVar, 0L, "tgs", wb9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    yw6.d0(ib9Var.K);
                    yw6.o1(imageReceiver5, sr5.b(tL_availableReaction.around_animation), sb9.a());
                }
                yr8 yr8Var = this.f;
                if (yr8Var != null) {
                    yr8Var.setImageReceiver(fb9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(wb9 wb9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(wb9Var);
        this.x = contains;
        if (contains != z2) {
            fb9 fb9Var = this.b;
            fb9 fb9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                fb9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                fb9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                fb9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                fb9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = fb9Var.animate();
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
                n63 n63Var = n63.h;
                duration.setInterpolator(n63Var).start();
                ViewPropertyAnimator animate2 = fb9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(n63Var).start();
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
        wb9 wb9Var = this.e;
        if (wb9Var != null) {
            String str = wb9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(fg6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        hb9 hb9Var;
        if (this.P) {
            ib9 ib9Var = this.Q;
            if (ib9Var.R == null) {
                int action = motionEvent.getAction();
                db9 db9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = ib9Var.N0) != 3 && b != 4 && b != 5 && ((hb9Var = ib9Var.h0) == null || hb9Var.r())) {
                        ul.f3(db9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((ib9Var.m0 == null || ib9Var.o0 > 0.8f) && ib9Var.h0 != null)) {
                    ib9Var.s0 = true;
                    if (System.currentTimeMillis() - ib9Var.t0 > 300) {
                        ib9Var.t0 = System.currentTimeMillis();
                        hb9 hb9Var2 = ib9Var.h0;
                        wb9 wb9Var = this.e;
                        if (ib9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hb9Var2.p(this, wb9Var, z, false);
                    }
                }
                if (!ib9Var.s0 && ib9Var.m0 != null) {
                    ib9Var.p0 = 0.0f;
                    float f = ib9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ib9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new xa9(ib9Var, f));
                    ib9Var.R.addListener(new c38(ib9Var, (byte) 2));
                    ib9Var.R.setDuration(150L);
                    ib9Var.R.setInterpolator(n63.f);
                    ib9Var.R.start();
                }
                ul.r(db9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
