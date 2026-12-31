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
public final class a99 extends FrameLayout {
    public int H;
    public boolean I;
    public y2b J;
    public final x89 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final x89 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final c99 T;
    public final z89 a;
    public final z89 b;
    public final z89 c;
    public final ImageReceiver d;
    public p99 e;
    public lq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public a99(c99 c99Var, Context context) {
        super(context);
        this.T = c99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new x89(this, (byte) 0);
        this.M = 1.0f;
        this.O = new x89(this, (byte) 1);
        this.S = true;
        z89 z89Var = new z89(this, context, (byte) 0);
        this.a = z89Var;
        z89 z89Var2 = new z89(this, context, (byte) 1);
        this.b = z89Var2;
        z89Var.getImageReceiver().L(0);
        z89Var.getImageReceiver().y0 = false;
        z89 z89Var3 = new z89(this, context, (byte) 2);
        this.c = z89Var3;
        addView(z89Var, g2i.e(34, 34, 17));
        addView(z89Var3, g2i.e(34, 34, 17));
        addView(z89Var2, g2i.e(34, 34, 17));
        if (c99Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        z89Var.setLayerNum(Integer.MAX_VALUE);
        z89Var2.setLayerNum(Integer.MAX_VALUE);
        z89Var2.a.L(0);
        ImageReceiver imageReceiver = z89Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        z89Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        z89 z89Var = this.b;
        en enVar = z89Var.e;
        if (enVar != null) {
            imageReceiver = enVar.k;
        } else {
            imageReceiver = z89Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            c99 c99Var = this.T;
            if (c99Var.B0 == null && !this.R && c99Var.K0) {
                if (imageReceiver.x().e0 <= 2) {
                    imageReceiver.x().stop();
                    return;
                }
                return;
            }
            imageReceiver.x().start();
        }
    }

    public final void b(int i) {
        float f;
        float f2;
        float f3 = 0.76f;
        if (!this.T.n0) {
            c();
            this.n = true;
            if (!this.r) {
                this.b.setVisibility(0);
                z89 z89Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                z89Var.setScaleY(f4 * f2);
                z89 z89Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                z89Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        pm.r(this.K);
        if (this.r) {
            if (this.a.getImageReceiver().x() != null && !this.a.getImageReceiver().x().u() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.I = false;
                    this.a.getImageReceiver().x().stop();
                    this.a.getImageReceiver().x().J(0, false, false);
                    this.K.run();
                    return;
                }
                this.I = true;
                this.a.getImageReceiver().x().stop();
                this.a.getImageReceiver().x().J(0, false, false);
                pm.i3(this.K, i);
                return;
            }
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            z89 z89Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            z89Var3.setScaleY(f6 * f);
            z89 z89Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            z89Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new gv8(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(t43.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        c99 c99Var = this.T;
        float f3 = 1.0f;
        z89 z89Var = this.b;
        if (z) {
            pm.r(this.K);
            z89 z89Var2 = this.a;
            if (z89Var2.getImageReceiver().x() != null && !z89Var2.getImageReceiver().x().u()) {
                z89Var2.getImageReceiver().x().stop();
                if (c99Var.n0) {
                    z89Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    z89Var2.getImageReceiver().x().J(z89Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            z89Var.setVisibility(4);
            z89Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            z89Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            z89Var.setScaleX(f5 * f3);
        } else {
            z89Var.animate().cancel();
            if (c99Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                z89Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                z89Var.setScaleX(f7 * f3);
            } else {
                z89Var.setScaleY(0.0f);
                z89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, p99 p99Var) {
        boolean z;
        boolean z2;
        int i2;
        c99 c99Var = this.T;
        wue wueVar = c99Var.o0;
        byte b = c99Var.Q0;
        f(p99Var, false);
        p99 p99Var2 = this.e;
        if (p99Var2 != null && p99Var2.equals(p99Var)) {
            this.H = i;
            e(p99Var);
            return;
        }
        boolean p = zhf.h(c99Var.N).p();
        if ((b == 3 && !p) || (b == 5 && p99Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        z89 z89Var = this.b;
        if (z && this.f == null) {
            lq8 lq8Var = new lq8(1, null, getContext());
            this.f = lq8Var;
            lq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(z89Var.getImageReceiver());
            addView(this.f, g2i.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        lq8 lq8Var2 = this.f;
        if (lq8Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            lq8Var2.setVisibility(i2);
        }
        c();
        this.e = p99Var;
        if (!p99Var.a && (p99Var.f == null || ((!c99Var.n() && !c99Var.K0) || !a3i.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        p99 p99Var3 = this.e;
        boolean z3 = p99Var3.a;
        z89 z89Var2 = this.c;
        z89 z89Var3 = this.a;
        if (!z3 && p99Var3.f == null) {
            z89Var2.getImageReceiver().f();
            z89Var.getImageReceiver().f();
            en enVar = new en(4, c99Var.N, this.e.g);
            en enVar2 = new en(3, c99Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = ave.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                bwe.x(this, enVar, i3, wueVar, mode);
                bwe.x(this, enVar2, i3, wueVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                enVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                enVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            z89Var2.setAnimatedEmojiDrawable(enVar);
            z89Var.setAnimatedEmojiDrawable(enVar2);
            lq8 lq8Var3 = this.f;
            if (lq8Var3 != null) {
                lq8Var3.setAnimatedEmojiDrawable(enVar2);
            }
        } else {
            e(p99Var);
            z89Var2.setAnimatedEmojiDrawable(null);
            if (z89Var3.getImageReceiver().x() != null) {
                z89Var3.getImageReceiver().x().J(0, false, false);
            }
            lq8 lq8Var4 = this.f;
            if (lq8Var4 != null) {
                lq8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            z89Var3.setVisibility(8);
            z89Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            z89Var3.setVisibility(0);
            z89Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = z89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = z89Var.getLayoutParams();
        int M = pm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = z89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = z89Var3.getLayoutParams();
        int M2 = pm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        vm vmVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - pm.M(1.0f);
            p99 p99Var = this.e;
            c99 c99Var = this.T;
            if (p99Var != null && p99Var.a) {
                paint = c99Var.M0;
            } else {
                paint = c99Var.L0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        en enVar = this.b.e;
        if (enVar != null && (vmVar = enVar.k) != null) {
            int i2 = 0;
            if (this.H == 0) {
                vmVar.p0(pm.M(6.0f), 0, 0, pm.M(6.0f));
            } else {
                if (this.x) {
                    i2 = pm.M(6.0f);
                }
                vmVar.o0(i2);
            }
        }
        p99 p99Var2 = this.e;
        if (p99Var2 != null && p99Var2.a && this.J != null && a3i.e(8200) && a3i.e(131072)) {
            RectF rectF = pm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            a79 x = this.a.getImageReceiver().x();
            y2b y2bVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            y2bVar.j = (int) (y2bVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(p99 p99Var) {
        blb blbVar;
        z89 z89Var;
        ijb ijbVar;
        ijb ijbVar2;
        ijb ijbVar3;
        ?? r14;
        ijb ijbVar4;
        TLRPC.Document document;
        ijb ijbVar5;
        int i;
        c99 c99Var = this.T;
        byte b = c99Var.Q0;
        z89 z89Var2 = this.a;
        z89 z89Var3 = this.b;
        if (p99Var != null && p99Var.a) {
            z89Var2.getImageReceiver().e0(new a79(2131624229, pm.M(30.0f), pm.M(30.0f)));
            z89Var3.getImageReceiver().e0(getContext().getResources().getDrawable(2131232790));
            if (this.J == null) {
                if (oia.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new y2b(1, i);
            }
        } else if (b == 4 && p99Var != null && p99Var.f != null) {
            z89Var2.getImageReceiver().e0(wx3.g(p99Var.f));
            z89Var3.getImageReceiver().e0(wx3.g(p99Var.f));
        } else {
            p99 p99Var2 = this.e;
            if (p99Var2.b) {
                gg7 w1 = gg7.w1(c99Var.N);
                long j = this.e.g;
                if (w1.f5 != null) {
                    for (int i2 = 0; i2 < w1.f5.documents.size(); i2++) {
                        if (w1.f5.documents.get(i2).id == j) {
                            document = w1.f5.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                ijb f = lr3.f(document, ave.g6, 0.2f, null);
                ImageReceiver imageReceiver = z89Var3.getImageReceiver();
                tq5 c = tq5.c(document);
                if (this.r) {
                    ijbVar5 = null;
                } else {
                    ijbVar5 = f;
                }
                imageReceiver.X(c, "60_60_firstframe", null, null, ijbVar5, 0L, "tgs", this.e, 0);
            } else if (p99Var2.f != null) {
                blb blbVar2 = (blb) cw6.e0(c99Var.N).r.get(this.e.f);
                if (blbVar2 != null) {
                    ijb f2 = lr3.f(blbVar2.activate_animation, ave.g6, 0.2f, null);
                    if (a3i.e(8200) && b != 4) {
                        ijbVar = f2;
                        z89Var = z89Var2;
                        r14 = 0;
                        blbVar = blbVar2;
                        z89Var2.getImageReceiver().X(tq5.c(blbVar2.appear_animation), "30_30_nolimit", null, null, ijbVar, 0L, "tgs", p99Var, 0);
                        ImageReceiver imageReceiver2 = z89Var3.getImageReceiver();
                        tq5 c2 = tq5.c(blbVar.select_animation);
                        if (this.r) {
                            ijbVar4 = null;
                        } else {
                            ijbVar4 = ijbVar;
                        }
                        imageReceiver2.X(c2, "60_60_pcache", null, null, ijbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        blbVar = blbVar2;
                        z89Var = z89Var2;
                        boolean z = false;
                        ijbVar = f2;
                        if (oia.o() > 0 && b != 4) {
                            z89Var.getImageReceiver().X(tq5.c(blbVar.appear_animation), "30_30_nolimit", null, null, ijbVar, 0L, "tgs", p99Var, 0);
                            ImageReceiver imageReceiver3 = z89Var3.getImageReceiver();
                            tq5 c3 = tq5.c(blbVar.select_animation);
                            if (this.r) {
                                ijbVar3 = null;
                            } else {
                                ijbVar3 = ijbVar;
                            }
                            imageReceiver3.X(c3, "60_60_firstframe", null, null, ijbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = z89Var3.getImageReceiver();
                            tq5 c4 = tq5.c(blbVar.select_animation);
                            if (this.r) {
                                ijbVar2 = null;
                            } else {
                                ijbVar2 = ijbVar;
                            }
                            imageReceiver4.X(c4, "60_60_firstframe", null, null, ijbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (z89Var.getImageReceiver().x() != null) {
                        z89Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().X(tq5.c(blbVar.select_animation), "60_60_pcache", null, null, ijbVar, 0L, "tgs", p99Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    cw6.e0(c99Var.N);
                    cw6.p1(imageReceiver5, tq5.c(blbVar.around_animation), l99.a());
                }
                lq8 lq8Var = this.f;
                if (lq8Var != null) {
                    lq8Var.setImageReceiver(z89Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(p99 p99Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(p99Var);
        this.x = contains;
        if (contains != z2) {
            z89 z89Var = this.b;
            z89 z89Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                z89Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                z89Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                z89Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                z89Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = z89Var.animate();
                float f12 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f12 * f);
                float f13 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f13 * f2).setDuration(240L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ViewPropertyAnimator animate2 = z89Var2.animate();
                float f14 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                } else {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator scaleX2 = animate2.scaleX(f14 * f3);
                float f15 = this.M;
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
        this.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        p99 p99Var = this.e;
        if (p99Var != null) {
            String str = p99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(rf6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        b99 b99Var;
        if (this.S) {
            c99 c99Var = this.T;
            if (c99Var.U == null) {
                int action = motionEvent.getAction();
                x89 x89Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = c99Var.Q0) != 3 && b != 4 && b != 5 && ((b99Var = c99Var.k0) == null || b99Var.p0())) {
                        pm.i3(x89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((c99Var.p0 == null || c99Var.r0 > 0.8f) && c99Var.k0 != null)) {
                    c99Var.v0 = true;
                    if (System.currentTimeMillis() - c99Var.w0 > 300) {
                        c99Var.w0 = System.currentTimeMillis();
                        b99 b99Var2 = c99Var.k0;
                        p99 p99Var = this.e;
                        if (c99Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        b99Var2.o0(this, p99Var, z, false);
                    }
                }
                if (!c99Var.v0 && c99Var.p0 != null) {
                    c99Var.s0 = 0.0f;
                    float f = c99Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    c99Var.U = ofFloat;
                    ofFloat.addUpdateListener(new r89(c99Var, f));
                    c99Var.U.addListener(new t28(c99Var, (byte) 2));
                    c99Var.U.setDuration(150L);
                    c99Var.U.setInterpolator(t43.f);
                    c99Var.U.start();
                }
                pm.r(x89Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
