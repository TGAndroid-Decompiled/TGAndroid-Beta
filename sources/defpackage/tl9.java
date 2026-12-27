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
public final class tl9 extends FrameLayout {
    public int H;
    public boolean I;
    public hjb J;
    public final ql9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final ql9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final vl9 T;
    public final sl9 a;
    public final sl9 b;
    public final sl9 c;
    public final ImageReceiver d;
    public jm9 e;
    public b29 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public tl9(vl9 vl9Var, Context context) {
        super(context);
        this.T = vl9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new ql9(this, (byte) 0);
        this.M = 1.0f;
        this.O = new ql9(this, (byte) 1);
        this.S = true;
        sl9 sl9Var = new sl9(this, context, (byte) 0);
        this.a = sl9Var;
        sl9 sl9Var2 = new sl9(this, context, (byte) 1);
        this.b = sl9Var2;
        sl9Var.getImageReceiver().L(0);
        sl9Var.getImageReceiver().y0 = false;
        sl9 sl9Var3 = new sl9(this, context, (byte) 2);
        this.c = sl9Var3;
        addView(sl9Var, tzg.e(34, 34, 17));
        addView(sl9Var3, tzg.e(34, 34, 17));
        addView(sl9Var2, tzg.e(34, 34, 17));
        if (vl9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        sl9Var.setLayerNum(Integer.MAX_VALUE);
        sl9Var2.setLayerNum(Integer.MAX_VALUE);
        sl9Var2.a.L(0);
        ImageReceiver imageReceiver = sl9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        sl9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        sl9 sl9Var = this.b;
        pn pnVar = sl9Var.e;
        if (pnVar != null) {
            imageReceiver = pnVar.k;
        } else {
            imageReceiver = sl9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            vl9 vl9Var = this.T;
            if (vl9Var.B0 == null && !this.R && vl9Var.K0) {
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
                sl9 sl9Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                sl9Var.setScaleY(f4 * f2);
                sl9 sl9Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                sl9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        an.r(this.K);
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
                an.i3(this.K, i);
                return;
            }
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            sl9 sl9Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            sl9Var3.setScaleY(f6 * f);
            sl9 sl9Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            sl9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new d79(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(d93.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        vl9 vl9Var = this.T;
        float f3 = 1.0f;
        sl9 sl9Var = this.b;
        if (z) {
            an.r(this.K);
            sl9 sl9Var2 = this.a;
            if (sl9Var2.getImageReceiver().x() != null && !sl9Var2.getImageReceiver().x().u()) {
                sl9Var2.getImageReceiver().x().stop();
                if (vl9Var.n0) {
                    sl9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    sl9Var2.getImageReceiver().x().J(sl9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            sl9Var.setVisibility(4);
            sl9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            sl9Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            sl9Var.setScaleX(f5 * f3);
        } else {
            sl9Var.animate().cancel();
            if (vl9Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                sl9Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                sl9Var.setScaleX(f7 * f3);
            } else {
                sl9Var.setScaleY(0.0f);
                sl9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, jm9 jm9Var) {
        boolean z;
        boolean z2;
        int i2;
        vl9 vl9Var = this.T;
        krd krdVar = vl9Var.o0;
        byte b = vl9Var.Q0;
        f(jm9Var, false);
        jm9 jm9Var2 = this.e;
        if (jm9Var2 != null && jm9Var2.equals(jm9Var)) {
            this.H = i;
            e(jm9Var);
            return;
        }
        boolean p = mfe.h(vl9Var.N).p();
        if ((b == 3 && !p) || (b == 5 && jm9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        sl9 sl9Var = this.b;
        if (z && this.f == null) {
            b29 b29Var = new b29(1, null, getContext());
            this.f = b29Var;
            b29Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(sl9Var.getImageReceiver());
            addView(this.f, tzg.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        b29 b29Var2 = this.f;
        if (b29Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            b29Var2.setVisibility(i2);
        }
        c();
        this.e = jm9Var;
        if (!jm9Var.a && (jm9Var.f == null || ((!vl9Var.n() && !vl9Var.K0) || !il6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        jm9 jm9Var3 = this.e;
        boolean z3 = jm9Var3.a;
        sl9 sl9Var2 = this.c;
        sl9 sl9Var3 = this.a;
        if (!z3 && jm9Var3.f == null) {
            sl9Var2.getImageReceiver().f();
            sl9Var.getImageReceiver().f();
            pn pnVar = new pn(4, vl9Var.N, this.e.g);
            pn pnVar2 = new pn(3, vl9Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = ord.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qsd.x(this, pnVar, i3, krdVar, mode);
                qsd.x(this, pnVar2, i3, krdVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                pnVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                pnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            sl9Var2.setAnimatedEmojiDrawable(pnVar);
            sl9Var.setAnimatedEmojiDrawable(pnVar2);
            b29 b29Var3 = this.f;
            if (b29Var3 != null) {
                b29Var3.setAnimatedEmojiDrawable(pnVar2);
            }
        } else {
            e(jm9Var);
            sl9Var2.setAnimatedEmojiDrawable(null);
            if (sl9Var3.getImageReceiver().x() != null) {
                sl9Var3.getImageReceiver().x().J(0, false, false);
            }
            b29 b29Var4 = this.f;
            if (b29Var4 != null) {
                b29Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            sl9Var3.setVisibility(8);
            sl9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            sl9Var3.setVisibility(0);
            sl9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = sl9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = sl9Var.getLayoutParams();
        int M = an.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = sl9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = sl9Var3.getLayoutParams();
        int M2 = an.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        gn gnVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - an.M(1.0f);
            jm9 jm9Var = this.e;
            vl9 vl9Var = this.T;
            if (jm9Var != null && jm9Var.a) {
                paint = vl9Var.M0;
            } else {
                paint = vl9Var.L0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        pn pnVar = this.b.e;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            int i2 = 0;
            if (this.H == 0) {
                gnVar.q0(an.M(6.0f), 0, 0, an.M(6.0f));
            } else {
                if (this.x) {
                    i2 = an.M(6.0f);
                }
                gnVar.p0(i2);
            }
        }
        jm9 jm9Var2 = this.e;
        if (jm9Var2 != null && jm9Var2.a && this.J != null && il6.e(8200) && il6.e(131072)) {
            RectF rectF = an.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            qj9 x = this.a.getImageReceiver().x();
            hjb hjbVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            hjbVar.j = (int) (hjbVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(jm9 jm9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        sl9 sl9Var;
        j0c j0cVar;
        j0c j0cVar2;
        j0c j0cVar3;
        ?? r14;
        j0c j0cVar4;
        TLRPC.Document document;
        j0c j0cVar5;
        int i;
        vl9 vl9Var = this.T;
        byte b = vl9Var.Q0;
        sl9 sl9Var2 = this.a;
        sl9 sl9Var3 = this.b;
        if (jm9Var != null && jm9Var.a) {
            sl9Var2.getImageReceiver().f0(new qj9(2131624229, an.M(30.0f), an.M(30.0f)));
            sl9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(2131232790));
            if (this.J == null) {
                if (pxa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new hjb(1, i);
            }
        } else if (b == 4 && jm9Var != null && jm9Var.f != null) {
            sl9Var2.getImageReceiver().f0(p24.g(jm9Var.f));
            sl9Var3.getImageReceiver().f0(p24.g(jm9Var.f));
        } else {
            jm9 jm9Var2 = this.e;
            if (jm9Var2.b) {
                kq7 w1 = kq7.w1(vl9Var.N);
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
                j0c f = bw3.f(document, ord.g6, 0.2f, null);
                ImageReceiver imageReceiver = sl9Var3.getImageReceiver();
                oz5 b2 = oz5.b(document);
                if (this.r) {
                    j0cVar5 = null;
                } else {
                    j0cVar5 = f;
                }
                imageReceiver.Y(b2, "60_60_firstframe", null, null, j0cVar5, 0L, "tgs", this.e, 0);
            } else if (jm9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) q57.e0(vl9Var.N).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    j0c f2 = bw3.f(tL_availableReaction2.activate_animation, ord.g6, 0.2f, null);
                    if (il6.e(8200) && b != 4) {
                        j0cVar = f2;
                        sl9Var = sl9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        sl9Var2.getImageReceiver().Y(oz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, j0cVar, 0L, "tgs", jm9Var, 0);
                        ImageReceiver imageReceiver2 = sl9Var3.getImageReceiver();
                        oz5 b3 = oz5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            j0cVar4 = null;
                        } else {
                            j0cVar4 = j0cVar;
                        }
                        imageReceiver2.Y(b3, "60_60_pcache", null, null, j0cVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        sl9Var = sl9Var2;
                        boolean z = false;
                        j0cVar = f2;
                        if (pxa.o() > 0 && b != 4) {
                            sl9Var.getImageReceiver().Y(oz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, j0cVar, 0L, "tgs", jm9Var, 0);
                            ImageReceiver imageReceiver3 = sl9Var3.getImageReceiver();
                            oz5 b4 = oz5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                j0cVar3 = null;
                            } else {
                                j0cVar3 = j0cVar;
                            }
                            imageReceiver3.Y(b4, "60_60_firstframe", null, null, j0cVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = sl9Var3.getImageReceiver();
                            oz5 b5 = oz5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                j0cVar2 = null;
                            } else {
                                j0cVar2 = j0cVar;
                            }
                            imageReceiver4.Y(b5, "60_60_firstframe", null, null, j0cVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (sl9Var.getImageReceiver().x() != null) {
                        sl9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Y(oz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, j0cVar, 0L, "tgs", jm9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    q57.e0(vl9Var.N);
                    q57.p1(imageReceiver5, oz5.b(tL_availableReaction.around_animation), fm9.a());
                }
                b29 b29Var = this.f;
                if (b29Var != null) {
                    b29Var.setImageReceiver(sl9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(jm9 jm9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(jm9Var);
        this.x = contains;
        if (contains != z2) {
            sl9 sl9Var = this.b;
            sl9 sl9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                sl9Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                sl9Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                sl9Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                sl9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = sl9Var.animate();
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
                d93 d93Var = d93.h;
                duration.setInterpolator(d93Var).start();
                ViewPropertyAnimator animate2 = sl9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(d93Var).start();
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
        jm9 jm9Var = this.e;
        if (jm9Var != null) {
            String str = jm9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(qo6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        ul9 ul9Var;
        if (this.S) {
            vl9 vl9Var = this.T;
            if (vl9Var.U == null) {
                int action = motionEvent.getAction();
                ql9 ql9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = vl9Var.Q0) != 3 && b != 4 && b != 5 && ((ul9Var = vl9Var.k0) == null || ul9Var.v())) {
                        an.i3(ql9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((vl9Var.p0 == null || vl9Var.r0 > 0.8f) && vl9Var.k0 != null)) {
                    vl9Var.v0 = true;
                    if (System.currentTimeMillis() - vl9Var.w0 > 300) {
                        vl9Var.w0 = System.currentTimeMillis();
                        ul9 ul9Var2 = vl9Var.k0;
                        jm9 jm9Var = this.e;
                        if (vl9Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ul9Var2.o(this, jm9Var, z, false);
                    }
                }
                if (!vl9Var.v0 && vl9Var.p0 != null) {
                    vl9Var.s0 = 0.0f;
                    float f = vl9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    vl9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new kl9(vl9Var, f));
                    vl9Var.U.addListener(new fd8(vl9Var, (byte) 2));
                    vl9Var.U.setDuration(150L);
                    vl9Var.U.setInterpolator(d93.f);
                    vl9Var.U.start();
                }
                an.r(ql9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
