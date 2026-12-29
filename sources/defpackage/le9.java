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
public final class le9 extends FrameLayout {
    public int H;
    public boolean I;
    public w9b J;
    public final ie9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final ie9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final ne9 T;
    public final ke9 a;
    public final ke9 b;
    public final ke9 c;
    public final ImageReceiver d;
    public af9 e;
    public iv8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public le9(ne9 ne9Var, Context context) {
        super(context);
        this.T = ne9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new ie9(this, (byte) 0);
        this.M = 1.0f;
        this.O = new ie9(this, (byte) 1);
        this.S = true;
        ke9 ke9Var = new ke9(this, context, (byte) 0);
        this.a = ke9Var;
        ke9 ke9Var2 = new ke9(this, context, (byte) 1);
        this.b = ke9Var2;
        ke9Var.getImageReceiver().L(0);
        ke9Var.getImageReceiver().y0 = false;
        ke9 ke9Var3 = new ke9(this, context, (byte) 2);
        this.c = ke9Var3;
        addView(ke9Var, euh.e(34, 34, 17));
        addView(ke9Var3, euh.e(34, 34, 17));
        addView(ke9Var2, euh.e(34, 34, 17));
        if (ne9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        ke9Var.setLayerNum(Integer.MAX_VALUE);
        ke9Var2.setLayerNum(Integer.MAX_VALUE);
        ke9Var2.a.L(0);
        ImageReceiver imageReceiver = ke9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        ke9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        ke9 ke9Var = this.b;
        cn cnVar = ke9Var.e;
        if (cnVar != null) {
            imageReceiver = cnVar.k;
        } else {
            imageReceiver = ke9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            ne9 ne9Var = this.T;
            if (ne9Var.B0 == null && !this.R && ne9Var.K0) {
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
                ke9 ke9Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ke9Var.setScaleY(f4 * f2);
                ke9 ke9Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                ke9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        nm.r(this.K);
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
                nm.i3(this.K, i);
                return;
            }
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            ke9 ke9Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            ke9Var3.setScaleY(f6 * f);
            ke9 ke9Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            ke9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new h09(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(i63.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        ne9 ne9Var = this.T;
        float f3 = 1.0f;
        ke9 ke9Var = this.b;
        if (z) {
            nm.r(this.K);
            ke9 ke9Var2 = this.a;
            if (ke9Var2.getImageReceiver().x() != null && !ke9Var2.getImageReceiver().x().u()) {
                ke9Var2.getImageReceiver().x().stop();
                if (ne9Var.n0) {
                    ke9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    ke9Var2.getImageReceiver().x().J(ke9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            ke9Var.setVisibility(4);
            ke9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            ke9Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            ke9Var.setScaleX(f5 * f3);
        } else {
            ke9Var.animate().cancel();
            if (ne9Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ke9Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                ke9Var.setScaleX(f7 * f3);
            } else {
                ke9Var.setScaleY(0.0f);
                ke9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, af9 af9Var) {
        boolean z;
        boolean z2;
        int i2;
        ne9 ne9Var = this.T;
        ule uleVar = ne9Var.o0;
        byte b = ne9Var.Q0;
        f(af9Var, false);
        af9 af9Var2 = this.e;
        if (af9Var2 != null && af9Var2.equals(af9Var)) {
            this.H = i;
            e(af9Var);
            return;
        }
        boolean p = t9f.h(ne9Var.N).p();
        if ((b == 3 && !p) || (b == 5 && af9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        ke9 ke9Var = this.b;
        if (z && this.f == null) {
            iv8 iv8Var = new iv8(1, null, getContext());
            this.f = iv8Var;
            iv8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(ke9Var.getImageReceiver());
            addView(this.f, euh.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        iv8 iv8Var2 = this.f;
        if (iv8Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            iv8Var2.setVisibility(i2);
        }
        c();
        this.e = af9Var;
        if (!af9Var.a && (af9Var.f == null || ((!ne9Var.n() && !ne9Var.K0) || !tuh.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        af9 af9Var3 = this.e;
        boolean z3 = af9Var3.a;
        ke9 ke9Var2 = this.c;
        ke9 ke9Var3 = this.a;
        if (!z3 && af9Var3.f == null) {
            ke9Var2.getImageReceiver().f();
            ke9Var.getImageReceiver().f();
            cn cnVar = new cn(4, ne9Var.N, this.e.g);
            cn cnVar2 = new cn(3, ne9Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = yle.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ane.x(this, cnVar, i3, uleVar, mode);
                ane.x(this, cnVar2, i3, uleVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                cnVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                cnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            ke9Var2.setAnimatedEmojiDrawable(cnVar);
            ke9Var.setAnimatedEmojiDrawable(cnVar2);
            iv8 iv8Var3 = this.f;
            if (iv8Var3 != null) {
                iv8Var3.setAnimatedEmojiDrawable(cnVar2);
            }
        } else {
            e(af9Var);
            ke9Var2.setAnimatedEmojiDrawable(null);
            if (ke9Var3.getImageReceiver().x() != null) {
                ke9Var3.getImageReceiver().x().J(0, false, false);
            }
            iv8 iv8Var4 = this.f;
            if (iv8Var4 != null) {
                iv8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            ke9Var3.setVisibility(8);
            ke9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            ke9Var3.setVisibility(0);
            ke9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = ke9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ke9Var.getLayoutParams();
        int M = nm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = ke9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = ke9Var3.getLayoutParams();
        int M2 = nm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        tm tmVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - nm.M(1.0f);
            af9 af9Var = this.e;
            ne9 ne9Var = this.T;
            if (af9Var != null && af9Var.a) {
                paint = ne9Var.M0;
            } else {
                paint = ne9Var.L0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        cn cnVar = this.b.e;
        if (cnVar != null && (tmVar = cnVar.k) != null) {
            int i2 = 0;
            if (this.H == 0) {
                tmVar.p0(nm.M(6.0f), 0, 0, nm.M(6.0f));
            } else {
                if (this.x) {
                    i2 = nm.M(6.0f);
                }
                tmVar.o0(i2);
            }
        }
        af9 af9Var2 = this.e;
        if (af9Var2 != null && af9Var2.a && this.J != null && tuh.e(8200) && tuh.e(131072)) {
            RectF rectF = nm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            ic9 x = this.a.getImageReceiver().x();
            w9b w9bVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            w9bVar.j = (int) (w9bVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(af9 af9Var) {
        lsb lsbVar;
        ke9 ke9Var;
        tqb tqbVar;
        tqb tqbVar2;
        tqb tqbVar3;
        ?? r14;
        tqb tqbVar4;
        TLRPC.Document document;
        tqb tqbVar5;
        int i;
        ne9 ne9Var = this.T;
        byte b = ne9Var.Q0;
        ke9 ke9Var2 = this.a;
        ke9 ke9Var3 = this.b;
        if (af9Var != null && af9Var.a) {
            ke9Var2.getImageReceiver().e0(new ic9(2131624229, nm.M(30.0f), nm.M(30.0f)));
            ke9Var3.getImageReceiver().e0(getContext().getResources().getDrawable(2131232790));
            if (this.J == null) {
                if (apa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new w9b(1, i);
            }
        } else if (b == 4 && af9Var != null && af9Var.f != null) {
            ke9Var2.getImageReceiver().e0(oz3.g(af9Var.f));
            ke9Var3.getImageReceiver().e0(oz3.g(af9Var.f));
        } else {
            af9 af9Var2 = this.e;
            if (af9Var2.b) {
                mk7 w1 = mk7.w1(ne9Var.N);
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
                tqb f = bt3.f(document, yle.g6, 0.2f, null);
                ImageReceiver imageReceiver = ke9Var3.getImageReceiver();
                au5 b2 = au5.b(document);
                if (this.r) {
                    tqbVar5 = null;
                } else {
                    tqbVar5 = f;
                }
                imageReceiver.X(b2, "60_60_firstframe", null, null, tqbVar5, 0L, "tgs", this.e, 0);
            } else if (af9Var2.f != null) {
                lsb lsbVar2 = (lsb) zz6.e0(ne9Var.N).r.get(this.e.f);
                if (lsbVar2 != null) {
                    tqb f2 = bt3.f(lsbVar2.activate_animation, yle.g6, 0.2f, null);
                    if (tuh.e(8200) && b != 4) {
                        tqbVar = f2;
                        ke9Var = ke9Var2;
                        r14 = 0;
                        lsbVar = lsbVar2;
                        ke9Var2.getImageReceiver().X(au5.b(lsbVar2.appear_animation), "30_30_nolimit", null, null, tqbVar, 0L, "tgs", af9Var, 0);
                        ImageReceiver imageReceiver2 = ke9Var3.getImageReceiver();
                        au5 b3 = au5.b(lsbVar.select_animation);
                        if (this.r) {
                            tqbVar4 = null;
                        } else {
                            tqbVar4 = tqbVar;
                        }
                        imageReceiver2.X(b3, "60_60_pcache", null, null, tqbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        lsbVar = lsbVar2;
                        ke9Var = ke9Var2;
                        boolean z = false;
                        tqbVar = f2;
                        if (apa.o() > 0 && b != 4) {
                            ke9Var.getImageReceiver().X(au5.b(lsbVar.appear_animation), "30_30_nolimit", null, null, tqbVar, 0L, "tgs", af9Var, 0);
                            ImageReceiver imageReceiver3 = ke9Var3.getImageReceiver();
                            au5 b4 = au5.b(lsbVar.select_animation);
                            if (this.r) {
                                tqbVar3 = null;
                            } else {
                                tqbVar3 = tqbVar;
                            }
                            imageReceiver3.X(b4, "60_60_firstframe", null, null, tqbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = ke9Var3.getImageReceiver();
                            au5 b5 = au5.b(lsbVar.select_animation);
                            if (this.r) {
                                tqbVar2 = null;
                            } else {
                                tqbVar2 = tqbVar;
                            }
                            imageReceiver4.X(b5, "60_60_firstframe", null, null, tqbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (ke9Var.getImageReceiver().x() != null) {
                        ke9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().X(au5.b(lsbVar.select_animation), "60_60_pcache", null, null, tqbVar, 0L, "tgs", af9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    zz6.e0(ne9Var.N);
                    zz6.p1(imageReceiver5, au5.b(lsbVar.around_animation), we9.a());
                }
                iv8 iv8Var = this.f;
                if (iv8Var != null) {
                    iv8Var.setImageReceiver(ke9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(af9 af9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(af9Var);
        this.x = contains;
        if (contains != z2) {
            ke9 ke9Var = this.b;
            ke9 ke9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                ke9Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                ke9Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                ke9Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                ke9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = ke9Var.animate();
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
                i63 i63Var = i63.h;
                duration.setInterpolator(i63Var).start();
                ViewPropertyAnimator animate2 = ke9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(i63Var).start();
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
        af9 af9Var = this.e;
        if (af9Var != null) {
            String str = af9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(fj6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        me9 me9Var;
        if (this.S) {
            ne9 ne9Var = this.T;
            if (ne9Var.U == null) {
                int action = motionEvent.getAction();
                ie9 ie9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = ne9Var.Q0) != 3 && b != 4 && b != 5 && ((me9Var = ne9Var.k0) == null || me9Var.J())) {
                        nm.i3(ie9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((ne9Var.p0 == null || ne9Var.r0 > 0.8f) && ne9Var.k0 != null)) {
                    ne9Var.v0 = true;
                    if (System.currentTimeMillis() - ne9Var.w0 > 300) {
                        ne9Var.w0 = System.currentTimeMillis();
                        me9 me9Var2 = ne9Var.k0;
                        af9 af9Var = this.e;
                        if (ne9Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        me9Var2.B(this, af9Var, z, false);
                    }
                }
                if (!ne9Var.v0 && ne9Var.p0 != null) {
                    ne9Var.s0 = 0.0f;
                    float f = ne9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ne9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new ce9(ne9Var, f));
                    ne9Var.U.addListener(new d78(ne9Var, (byte) 2));
                    ne9Var.U.setDuration(150L);
                    ne9Var.U.setInterpolator(i63.f);
                    ne9Var.U.start();
                }
                nm.r(ie9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
