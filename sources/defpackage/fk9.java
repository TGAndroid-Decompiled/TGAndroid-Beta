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
public final class fk9 extends FrameLayout {
    public int H;
    public boolean I;
    public qhb J;
    public final ck9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final ck9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final hk9 T;
    public final ek9 a;
    public final ek9 b;
    public final ek9 c;
    public final ImageReceiver d;
    public vk9 e;
    public r09 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fk9(hk9 hk9Var, Context context) {
        super(context);
        this.T = hk9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new ck9(this, (byte) 0);
        this.M = 1.0f;
        this.O = new ck9(this, (byte) 1);
        this.S = true;
        ek9 ek9Var = new ek9(this, context, (byte) 0);
        this.a = ek9Var;
        ek9 ek9Var2 = new ek9(this, context, (byte) 1);
        this.b = ek9Var2;
        ek9Var.getImageReceiver().L(0);
        ek9Var.getImageReceiver().y0 = false;
        ek9 ek9Var3 = new ek9(this, context, (byte) 2);
        this.c = ek9Var3;
        addView(ek9Var, zdf.e(34, 34, 17));
        addView(ek9Var3, zdf.e(34, 34, 17));
        addView(ek9Var2, zdf.e(34, 34, 17));
        if (hk9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        ek9Var.setLayerNum(Integer.MAX_VALUE);
        ek9Var2.setLayerNum(Integer.MAX_VALUE);
        ek9Var2.a.L(0);
        ImageReceiver imageReceiver = ek9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        ek9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        ek9 ek9Var = this.b;
        rm rmVar = ek9Var.e;
        if (rmVar != null) {
            imageReceiver = rmVar.k;
        } else {
            imageReceiver = ek9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            hk9 hk9Var = this.T;
            if (hk9Var.B0 == null && !this.R && hk9Var.K0) {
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
                ek9 ek9Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ek9Var.setScaleY(f4 * f2);
                ek9 ek9Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                ek9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        cm.r(this.K);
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
                cm.g3(this.K, i);
                return;
            }
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            ek9 ek9Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            ek9Var3.setScaleY(f6 * f);
            ek9 ek9Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            ek9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new v79(this, (byte) 12));
            this.N.setDuration(150L);
            this.N.setInterpolator(i83.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        hk9 hk9Var = this.T;
        float f3 = 1.0f;
        ek9 ek9Var = this.b;
        if (z) {
            cm.r(this.K);
            ek9 ek9Var2 = this.a;
            if (ek9Var2.getImageReceiver().x() != null && !ek9Var2.getImageReceiver().x().u()) {
                ek9Var2.getImageReceiver().x().stop();
                if (hk9Var.n0) {
                    ek9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    ek9Var2.getImageReceiver().x().J(ek9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            ek9Var.setVisibility(4);
            ek9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            ek9Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            ek9Var.setScaleX(f5 * f3);
        } else {
            ek9Var.animate().cancel();
            if (hk9Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ek9Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                ek9Var.setScaleX(f7 * f3);
            } else {
                ek9Var.setScaleY(0.0f);
                ek9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, vk9 vk9Var) {
        boolean z;
        boolean z2;
        int i2;
        hk9 hk9Var = this.T;
        f6c f6cVar = hk9Var.o0;
        byte b = hk9Var.Q0;
        f(vk9Var, false);
        vk9 vk9Var2 = this.e;
        if (vk9Var2 != null && vk9Var2.equals(vk9Var)) {
            this.H = i;
            e(vk9Var);
            return;
        }
        boolean p = ztc.h(hk9Var.N).p();
        if ((b == 3 && !p) || (b == 5 && vk9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        ek9 ek9Var = this.b;
        if (z && this.f == null) {
            r09 r09Var = new r09(1, null, getContext());
            this.f = r09Var;
            r09Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(ek9Var.getImageReceiver());
            addView(this.f, zdf.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        r09 r09Var2 = this.f;
        if (r09Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r09Var2.setVisibility(i2);
        }
        c();
        this.e = vk9Var;
        if (!vk9Var.a && (vk9Var.f == null || ((!hk9Var.n() && !hk9Var.K0) || !fk6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        vk9 vk9Var3 = this.e;
        boolean z3 = vk9Var3.a;
        ek9 ek9Var2 = this.c;
        ek9 ek9Var3 = this.a;
        if (!z3 && vk9Var3.f == null) {
            ek9Var2.getImageReceiver().f();
            ek9Var.getImageReceiver().f();
            rm rmVar = new rm(4, hk9Var.N, this.e.g);
            rm rmVar2 = new rm(3, hk9Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = j6c.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                m7c.x(this, rmVar, i3, f6cVar, mode);
                m7c.x(this, rmVar2, i3, f6cVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                rmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                rmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            ek9Var2.setAnimatedEmojiDrawable(rmVar);
            ek9Var.setAnimatedEmojiDrawable(rmVar2);
            r09 r09Var3 = this.f;
            if (r09Var3 != null) {
                r09Var3.setAnimatedEmojiDrawable(rmVar2);
            }
        } else {
            e(vk9Var);
            ek9Var2.setAnimatedEmojiDrawable(null);
            if (ek9Var3.getImageReceiver().x() != null) {
                ek9Var3.getImageReceiver().x().J(0, false, false);
            }
            r09 r09Var4 = this.f;
            if (r09Var4 != null) {
                r09Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            ek9Var3.setVisibility(8);
            ek9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            ek9Var3.setVisibility(0);
            ek9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = ek9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ek9Var.getLayoutParams();
        int M = cm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = ek9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = ek9Var3.getLayoutParams();
        int M2 = cm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        im imVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - cm.M(1.0f);
            vk9 vk9Var = this.e;
            hk9 hk9Var = this.T;
            if (vk9Var != null && vk9Var.a) {
                paint = hk9Var.M0;
            } else {
                paint = hk9Var.L0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        rm rmVar = this.b.e;
        if (rmVar != null && (imVar = rmVar.k) != null) {
            int i2 = 0;
            if (this.H == 0) {
                imVar.q0(cm.M(6.0f), 0, 0, cm.M(6.0f));
            } else {
                if (this.x) {
                    i2 = cm.M(6.0f);
                }
                imVar.p0(i2);
            }
        }
        vk9 vk9Var2 = this.e;
        if (vk9Var2 != null && vk9Var2.a && this.J != null && fk6.e(8200) && fk6.e(131072)) {
            RectF rectF = cm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            bi9 x = this.a.getImageReceiver().x();
            qhb qhbVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            qhbVar.j = (int) (qhbVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(vk9 vk9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        ek9 ek9Var;
        oyb oybVar;
        oyb oybVar2;
        oyb oybVar3;
        ?? r14;
        oyb oybVar4;
        TLRPC.Document document;
        oyb oybVar5;
        int i;
        hk9 hk9Var = this.T;
        byte b = hk9Var.Q0;
        ek9 ek9Var2 = this.a;
        ek9 ek9Var3 = this.b;
        if (vk9Var != null && vk9Var.a) {
            ek9Var2.getImageReceiver().f0(new bi9(2131624228, cm.M(30.0f), cm.M(30.0f)));
            ek9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(2131232789));
            if (this.J == null) {
                if (hwa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new qhb(1, i);
            }
        } else if (b == 4 && vk9Var != null && vk9Var.f != null) {
            ek9Var2.getImageReceiver().f0(m14.g(vk9Var.f));
            ek9Var3.getImageReceiver().f0(m14.g(vk9Var.f));
        } else {
            vk9 vk9Var2 = this.e;
            if (vk9Var2.b) {
                ep7 s1 = ep7.s1(hk9Var.N);
                long j = this.e.g;
                if (s1.e5 != null) {
                    for (int i2 = 0; i2 < s1.e5.documents.size(); i2++) {
                        if (s1.e5.documents.get(i2).id == j) {
                            document = s1.e5.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                oyb f = av3.f(document, j6c.g6, 0.2f, null);
                ImageReceiver imageReceiver = ek9Var3.getImageReceiver();
                qy5 b2 = qy5.b(document);
                if (this.r) {
                    oybVar5 = null;
                } else {
                    oybVar5 = f;
                }
                imageReceiver.Y(b2, "60_60_firstframe", null, null, oybVar5, 0L, "tgs", this.e, 0);
            } else if (vk9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) l47.d0(hk9Var.N).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    oyb f2 = av3.f(tL_availableReaction2.activate_animation, j6c.g6, 0.2f, null);
                    if (fk6.e(8200) && b != 4) {
                        oybVar = f2;
                        ek9Var = ek9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        ek9Var2.getImageReceiver().Y(qy5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, oybVar, 0L, "tgs", vk9Var, 0);
                        ImageReceiver imageReceiver2 = ek9Var3.getImageReceiver();
                        qy5 b3 = qy5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            oybVar4 = null;
                        } else {
                            oybVar4 = oybVar;
                        }
                        imageReceiver2.Y(b3, "60_60_pcache", null, null, oybVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        ek9Var = ek9Var2;
                        boolean z = false;
                        oybVar = f2;
                        if (hwa.o() > 0 && b != 4) {
                            ek9Var.getImageReceiver().Y(qy5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, oybVar, 0L, "tgs", vk9Var, 0);
                            ImageReceiver imageReceiver3 = ek9Var3.getImageReceiver();
                            qy5 b4 = qy5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                oybVar3 = null;
                            } else {
                                oybVar3 = oybVar;
                            }
                            imageReceiver3.Y(b4, "60_60_firstframe", null, null, oybVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = ek9Var3.getImageReceiver();
                            qy5 b5 = qy5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                oybVar2 = null;
                            } else {
                                oybVar2 = oybVar;
                            }
                            imageReceiver4.Y(b5, "60_60_firstframe", null, null, oybVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (ek9Var.getImageReceiver().x() != null) {
                        ek9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Y(qy5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, oybVar, 0L, "tgs", vk9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    l47.d0(hk9Var.N);
                    l47.o1(imageReceiver5, qy5.b(tL_availableReaction.around_animation), rk9.a());
                }
                r09 r09Var = this.f;
                if (r09Var != null) {
                    r09Var.setImageReceiver(ek9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(vk9 vk9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(vk9Var);
        this.x = contains;
        if (contains != z2) {
            ek9 ek9Var = this.b;
            ek9 ek9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                ek9Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                ek9Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                ek9Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                ek9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = ek9Var.animate();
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
                i83 i83Var = i83.h;
                duration.setInterpolator(i83Var).start();
                ViewPropertyAnimator animate2 = ek9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(i83Var).start();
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
        vk9 vk9Var = this.e;
        if (vk9Var != null) {
            String str = vk9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(on6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        gk9 gk9Var;
        if (this.S) {
            hk9 hk9Var = this.T;
            if (hk9Var.U == null) {
                int action = motionEvent.getAction();
                ck9 ck9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = hk9Var.Q0) != 3 && b != 4 && b != 5 && ((gk9Var = hk9Var.k0) == null || gk9Var.A())) {
                        cm.g3(ck9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((hk9Var.p0 == null || hk9Var.r0 > 0.8f) && hk9Var.k0 != null)) {
                    hk9Var.v0 = true;
                    if (System.currentTimeMillis() - hk9Var.w0 > 300) {
                        hk9Var.w0 = System.currentTimeMillis();
                        gk9 gk9Var2 = hk9Var.k0;
                        vk9 vk9Var = this.e;
                        if (hk9Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gk9Var2.z(this, vk9Var, z, false);
                    }
                }
                if (!hk9Var.v0 && hk9Var.p0 != null) {
                    hk9Var.s0 = 0.0f;
                    float f = hk9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hk9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new wj9(hk9Var, f));
                    hk9Var.U.addListener(new ub8(hk9Var, (byte) 2));
                    hk9Var.U.setDuration(150L);
                    hk9Var.U.setInterpolator(i83.f);
                    hk9Var.U.start();
                }
                cm.r(ck9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
