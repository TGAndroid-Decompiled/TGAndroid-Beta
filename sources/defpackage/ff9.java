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
public final class ff9 extends FrameLayout {
    public int E;
    public boolean F;
    public qbb G;
    public final cf9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final cf9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final hf9 Q;
    public final ef9 a;
    public final ef9 b;
    public final ef9 c;
    public final ImageReceiver d;
    public vf9 e;
    public qv8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ff9(hf9 hf9Var, Context context) {
        super(context);
        this.Q = hf9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new cf9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new cf9(this, (byte) 1);
        this.P = true;
        ef9 ef9Var = new ef9(this, context, (byte) 0);
        this.a = ef9Var;
        ef9 ef9Var2 = new ef9(this, context, (byte) 1);
        this.b = ef9Var2;
        ef9Var.getImageReceiver().L(0);
        ef9Var.getImageReceiver().v0 = false;
        ef9 ef9Var3 = new ef9(this, context, (byte) 2);
        this.c = ef9Var3;
        addView(ef9Var, o6f.e(34, 34, 17));
        addView(ef9Var3, o6f.e(34, 34, 17));
        addView(ef9Var2, o6f.e(34, 34, 17));
        if (hf9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        ef9Var.setLayerNum(Integer.MAX_VALUE);
        ef9Var2.setLayerNum(Integer.MAX_VALUE);
        ef9Var2.a.L(0);
        ImageReceiver imageReceiver = ef9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        ef9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        ef9 ef9Var = this.b;
        qm qmVar = ef9Var.e;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = ef9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            hf9 hf9Var = this.Q;
            if (hf9Var.y0 == null && !this.O && hf9Var.H0) {
                if (imageReceiver.x().b0 <= 2) {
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
        if (!this.Q.k0) {
            c();
            this.n = true;
            if (!this.r) {
                this.b.setVisibility(0);
                ef9 ef9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ef9Var.setScaleY(f4 * f2);
                ef9 ef9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                ef9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        bm.r(this.H);
        if (this.r) {
            if (this.a.getImageReceiver().x() != null && !this.a.getImageReceiver().x().u() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.F = false;
                    this.a.getImageReceiver().x().stop();
                    this.a.getImageReceiver().x().J(0, false, false);
                    this.H.run();
                    return;
                }
                this.F = true;
                this.a.getImageReceiver().x().stop();
                this.a.getImageReceiver().x().J(0, false, false);
                bm.h3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().j0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            ef9 ef9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            ef9Var3.setScaleY(f6 * f);
            ef9 ef9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            ef9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new s39(this, (byte) 11));
            this.K.setDuration(150L);
            this.K.setInterpolator(a73.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        hf9 hf9Var = this.Q;
        float f3 = 1.0f;
        ef9 ef9Var = this.b;
        if (z) {
            bm.r(this.H);
            ef9 ef9Var2 = this.a;
            if (ef9Var2.getImageReceiver().x() != null && !ef9Var2.getImageReceiver().x().u()) {
                ef9Var2.getImageReceiver().x().stop();
                if (hf9Var.k0) {
                    ef9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    ef9Var2.getImageReceiver().x().J(ef9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            ef9Var.setVisibility(4);
            ef9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            ef9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            ef9Var.setScaleX(f5 * f3);
        } else {
            ef9Var.animate().cancel();
            if (hf9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ef9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                ef9Var.setScaleX(f7 * f3);
            } else {
                ef9Var.setScaleY(0.0f);
                ef9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, vf9 vf9Var) {
        boolean z;
        boolean z2;
        int i2;
        hf9 hf9Var = this.Q;
        k0c k0cVar = hf9Var.l0;
        byte b = hf9Var.N0;
        f(vf9Var, false);
        vf9 vf9Var2 = this.e;
        if (vf9Var2 != null && vf9Var2.equals(vf9Var)) {
            this.E = i;
            e(vf9Var);
            return;
        }
        boolean p = znc.h(hf9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && vf9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        ef9 ef9Var = this.b;
        if (z && this.f == null) {
            qv8 qv8Var = new qv8(1, null, getContext());
            this.f = qv8Var;
            qv8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(ef9Var.getImageReceiver());
            addView(this.f, o6f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        qv8 qv8Var2 = this.f;
        if (qv8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            qv8Var2.setVisibility(i2);
        }
        c();
        this.e = vf9Var;
        if (!vf9Var.a && (vf9Var.f == null || ((!hf9Var.n() && !hf9Var.H0) || !nf6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        vf9 vf9Var3 = this.e;
        boolean z3 = vf9Var3.a;
        ef9 ef9Var2 = this.c;
        ef9 ef9Var3 = this.a;
        if (!z3 && vf9Var3.f == null) {
            ef9Var2.getImageReceiver().f();
            ef9Var.getImageReceiver().f();
            qm qmVar = new qm(4, hf9Var.K, this.e.g);
            qm qmVar2 = new qm(3, hf9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = p0c.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                r1c.x(this, qmVar, i3, k0cVar, mode);
                r1c.x(this, qmVar2, i3, k0cVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            ef9Var2.setAnimatedEmojiDrawable(qmVar);
            ef9Var.setAnimatedEmojiDrawable(qmVar2);
            qv8 qv8Var3 = this.f;
            if (qv8Var3 != null) {
                qv8Var3.setAnimatedEmojiDrawable(qmVar2);
            }
        } else {
            e(vf9Var);
            ef9Var2.setAnimatedEmojiDrawable(null);
            if (ef9Var3.getImageReceiver().x() != null) {
                ef9Var3.getImageReceiver().x().J(0, false, false);
            }
            qv8 qv8Var4 = this.f;
            if (qv8Var4 != null) {
                qv8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            ef9Var3.setVisibility(8);
            ef9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            ef9Var3.setVisibility(0);
            ef9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = ef9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ef9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = ef9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = ef9Var3.getLayoutParams();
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
            vf9 vf9Var = this.e;
            hf9 hf9Var = this.Q;
            if (vf9Var != null && vf9Var.a) {
                paint = hf9Var.J0;
            } else {
                paint = hf9Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                hmVar.p0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                if (this.x) {
                    i2 = bm.M(6.0f);
                }
                hmVar.o0(i2);
            }
        }
        vf9 vf9Var2 = this.e;
        if (vf9Var2 != null && vf9Var2.a && this.G != null && nf6.e(8200) && nf6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            cd9 x = this.a.getImageReceiver().x();
            qbb qbbVar = this.G;
            if (x != null && (i = x.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            qbbVar.j = (int) (qbbVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(vf9 vf9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        ef9 ef9Var;
        tsb tsbVar;
        tsb tsbVar2;
        tsb tsbVar3;
        ?? r14;
        tsb tsbVar4;
        TLRPC.Document document;
        tsb tsbVar5;
        int i;
        hf9 hf9Var = this.Q;
        byte b = hf9Var.N0;
        ef9 ef9Var2 = this.a;
        ef9 ef9Var3 = this.b;
        if (vf9Var != null && vf9Var.a) {
            ef9Var2.getImageReceiver().e0(new cd9(2131624216, bm.M(30.0f), bm.M(30.0f)));
            ef9Var3.getImageReceiver().e0(getContext().getResources().getDrawable(2131232789));
            if (this.G == null) {
                if (hqa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new qbb(1, i);
            }
        } else if (b == 4 && vf9Var != null && vf9Var.f != null) {
            ef9Var2.getImageReceiver().e0(sy3.g(vf9Var.f));
            ef9Var3.getImageReceiver().e0(sy3.g(vf9Var.f));
        } else {
            vf9 vf9Var2 = this.e;
            if (vf9Var2.b) {
                pk7 u1 = pk7.u1(hf9Var.K);
                long j = this.e.g;
                if (u1.b5 != null) {
                    for (int i2 = 0; i2 < u1.b5.documents.size(); i2++) {
                        if (u1.b5.documents.get(i2).id == j) {
                            document = u1.b5.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                tsb f = os3.f(document, p0c.g6, 0.2f, null);
                ImageReceiver imageReceiver = ef9Var3.getImageReceiver();
                gu5 b2 = gu5.b(document);
                if (this.r) {
                    tsbVar5 = null;
                } else {
                    tsbVar5 = f;
                }
                imageReceiver.X(b2, "60_60_firstframe", null, null, tsbVar5, 0L, "tgs", this.e, 0);
            } else if (vf9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) uz6.e0(hf9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    tsb f2 = os3.f(tL_availableReaction2.activate_animation, p0c.g6, 0.2f, null);
                    if (nf6.e(8200) && b != 4) {
                        tsbVar = f2;
                        ef9Var = ef9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        ef9Var2.getImageReceiver().X(gu5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, tsbVar, 0L, "tgs", vf9Var, 0);
                        ImageReceiver imageReceiver2 = ef9Var3.getImageReceiver();
                        gu5 b3 = gu5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            tsbVar4 = null;
                        } else {
                            tsbVar4 = tsbVar;
                        }
                        imageReceiver2.X(b3, "60_60_pcache", null, null, tsbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        ef9Var = ef9Var2;
                        boolean z = false;
                        tsbVar = f2;
                        if (hqa.o() > 0 && b != 4) {
                            ef9Var.getImageReceiver().X(gu5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, tsbVar, 0L, "tgs", vf9Var, 0);
                            ImageReceiver imageReceiver3 = ef9Var3.getImageReceiver();
                            gu5 b4 = gu5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                tsbVar3 = null;
                            } else {
                                tsbVar3 = tsbVar;
                            }
                            imageReceiver3.X(b4, "60_60_firstframe", null, null, tsbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = ef9Var3.getImageReceiver();
                            gu5 b5 = gu5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                tsbVar2 = null;
                            } else {
                                tsbVar2 = tsbVar;
                            }
                            imageReceiver4.X(b5, "60_60_firstframe", null, null, tsbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (ef9Var.getImageReceiver().x() != null) {
                        ef9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().X(gu5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, tsbVar, 0L, "tgs", vf9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    uz6.e0(hf9Var.K);
                    uz6.p1(imageReceiver5, gu5.b(tL_availableReaction.around_animation), rf9.a());
                }
                qv8 qv8Var = this.f;
                if (qv8Var != null) {
                    qv8Var.setImageReceiver(ef9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(vf9 vf9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(vf9Var);
        this.x = contains;
        if (contains != z2) {
            ef9 ef9Var = this.b;
            ef9 ef9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                ef9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                ef9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                ef9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                ef9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = ef9Var.animate();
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
                a73 a73Var = a73.h;
                duration.setInterpolator(a73Var).start();
                ViewPropertyAnimator animate2 = ef9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(a73Var).start();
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
        vf9 vf9Var = this.e;
        if (vf9Var != null) {
            String str = vf9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(wi6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        gf9 gf9Var;
        if (this.P) {
            hf9 hf9Var = this.Q;
            if (hf9Var.R == null) {
                int action = motionEvent.getAction();
                cf9 cf9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = hf9Var.N0) != 3 && b != 4 && b != 5 && ((gf9Var = hf9Var.h0) == null || gf9Var.c())) {
                        bm.h3(cf9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((hf9Var.m0 == null || hf9Var.o0 > 0.8f) && hf9Var.h0 != null)) {
                    hf9Var.s0 = true;
                    if (System.currentTimeMillis() - hf9Var.t0 > 300) {
                        hf9Var.t0 = System.currentTimeMillis();
                        gf9 gf9Var2 = hf9Var.h0;
                        vf9 vf9Var = this.e;
                        if (hf9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gf9Var2.b(this, vf9Var, z, false);
                    }
                }
                if (!hf9Var.s0 && hf9Var.m0 != null) {
                    hf9Var.p0 = 0.0f;
                    float f = hf9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hf9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new we9(hf9Var, f));
                    hf9Var.R.addListener(new x68(hf9Var, (byte) 2));
                    hf9Var.R.setDuration(150L);
                    hf9Var.R.setInterpolator(a73.f);
                    hf9Var.R.start();
                }
                bm.r(cf9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
