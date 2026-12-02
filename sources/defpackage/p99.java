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
public final class p99 extends FrameLayout {
    public int E;
    public boolean F;
    public q5b G;
    public final m99 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final m99 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final r99 Q;
    public final o99 a;
    public final o99 b;
    public final o99 c;
    public final ImageReceiver d;
    public fa9 e;
    public iq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public p99(r99 r99Var, Context context) {
        super(context);
        this.Q = r99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new m99(this, (byte) 0);
        this.J = 1.0f;
        this.L = new m99(this, (byte) 1);
        this.P = true;
        o99 o99Var = new o99(this, context, (byte) 0);
        this.a = o99Var;
        o99 o99Var2 = new o99(this, context, (byte) 1);
        this.b = o99Var2;
        o99Var.getImageReceiver().M(0);
        o99Var.getImageReceiver().v0 = false;
        o99 o99Var3 = new o99(this, context, (byte) 2);
        this.c = o99Var3;
        addView(o99Var, tye.e(34, 34, 17));
        addView(o99Var3, tye.e(34, 34, 17));
        addView(o99Var2, tye.e(34, 34, 17));
        if (r99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        o99Var.setLayerNum(Integer.MAX_VALUE);
        o99Var2.setLayerNum(Integer.MAX_VALUE);
        o99Var2.a.M(0);
        ImageReceiver imageReceiver = o99Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        o99Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        o99 o99Var = this.b;
        dm dmVar = o99Var.e;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        } else {
            imageReceiver = o99Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            r99 r99Var = this.Q;
            if (r99Var.y0 == null && !this.O && r99Var.H0) {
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
                o99 o99Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                o99Var.setScaleY(f4 * f2);
                o99 o99Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                o99Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        ol.r(this.H);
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
                ol.e3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            o99 o99Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            o99Var3.setScaleY(f6 * f);
            o99 o99Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            o99Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new p89(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(j63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        r99 r99Var = this.Q;
        float f3 = 1.0f;
        o99 o99Var = this.b;
        if (z) {
            ol.r(this.H);
            o99 o99Var2 = this.a;
            if (o99Var2.getImageReceiver().y() != null && !o99Var2.getImageReceiver().y().t()) {
                o99Var2.getImageReceiver().y().stop();
                if (r99Var.k0) {
                    o99Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    o99Var2.getImageReceiver().y().I(o99Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            o99Var.setVisibility(4);
            o99Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            o99Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            o99Var.setScaleX(f5 * f3);
        } else {
            o99Var.animate().cancel();
            if (r99Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                o99Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                o99Var.setScaleX(f7 * f3);
            } else {
                o99Var.setScaleY(0.0f);
                o99Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, fa9 fa9Var) {
        boolean z;
        boolean z2;
        int i2;
        r99 r99Var = this.Q;
        stb stbVar = r99Var.l0;
        byte b = r99Var.N0;
        f(fa9Var, false);
        fa9 fa9Var2 = this.e;
        if (fa9Var2 != null && fa9Var2.equals(fa9Var)) {
            this.E = i;
            e(fa9Var);
            return;
        }
        boolean p = ygc.h(r99Var.K).p();
        if ((b == 3 && !p) || (b == 5 && fa9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        o99 o99Var = this.b;
        if (z && this.f == null) {
            iq8 iq8Var = new iq8(1, null, getContext());
            this.f = iq8Var;
            iq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(o99Var.getImageReceiver());
            addView(this.f, tye.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        iq8 iq8Var2 = this.f;
        if (iq8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            iq8Var2.setVisibility(i2);
        }
        c();
        this.e = fa9Var;
        if (!fa9Var.a && (fa9Var.f == null || ((!r99Var.n() && !r99Var.H0) || !gc6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        fa9 fa9Var3 = this.e;
        boolean z3 = fa9Var3.a;
        o99 o99Var2 = this.c;
        o99 o99Var3 = this.a;
        if (!z3 && fa9Var3.f == null) {
            o99Var2.getImageReceiver().f();
            o99Var.getImageReceiver().f();
            dm dmVar = new dm(4, r99Var.K, this.e.g);
            dm dmVar2 = new dm(3, r99Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = xtb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                vub.x(this, dmVar, i3, stbVar, mode);
                vub.x(this, dmVar2, i3, stbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                dmVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                dmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            o99Var2.setAnimatedEmojiDrawable(dmVar);
            o99Var.setAnimatedEmojiDrawable(dmVar2);
            iq8 iq8Var3 = this.f;
            if (iq8Var3 != null) {
                iq8Var3.setAnimatedEmojiDrawable(dmVar2);
            }
        } else {
            e(fa9Var);
            o99Var2.setAnimatedEmojiDrawable(null);
            if (o99Var3.getImageReceiver().y() != null) {
                o99Var3.getImageReceiver().y().I(0, false, false);
            }
            iq8 iq8Var4 = this.f;
            if (iq8Var4 != null) {
                iq8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            o99Var3.setVisibility(8);
            o99Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            o99Var3.setVisibility(0);
            o99Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = o99Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = o99Var.getLayoutParams();
        int M = ol.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = o99Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = o99Var3.getLayoutParams();
        int M2 = ol.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        ul ulVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - ol.M(1.0f);
            fa9 fa9Var = this.e;
            r99 r99Var = this.Q;
            if (fa9Var != null && fa9Var.a) {
                paint = r99Var.J0;
            } else {
                paint = r99Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        dm dmVar = this.b.e;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                ulVar.r0(ol.M(6.0f), 0, 0, ol.M(6.0f));
            } else {
                if (this.x) {
                    i2 = ol.M(6.0f);
                }
                ulVar.q0(i2);
            }
        }
        fa9 fa9Var2 = this.e;
        if (fa9Var2 != null && fa9Var2.a && this.G != null && gc6.e(8200) && gc6.e(131072)) {
            RectF rectF = ol.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            l79 y = this.a.getImageReceiver().y();
            q5b q5bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            q5bVar.j = (int) (q5bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(fa9 fa9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        o99 o99Var;
        cmb cmbVar;
        cmb cmbVar2;
        cmb cmbVar3;
        ?? r14;
        cmb cmbVar4;
        TLRPC.Document document;
        cmb cmbVar5;
        int i;
        r99 r99Var = this.Q;
        byte b = r99Var.N0;
        o99 o99Var2 = this.a;
        o99 o99Var3 = this.b;
        if (fa9Var != null && fa9Var.a) {
            o99Var2.getImageReceiver().g0(new l79(2131624214, ol.M(30.0f), ol.M(30.0f)));
            o99Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232778));
            if (this.G == null) {
                if (mka.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new q5b(1, i);
            }
        } else if (b == 4 && fa9Var != null && fa9Var.f != null) {
            o99Var2.getImageReceiver().g0(sx3.g(fa9Var.f));
            o99Var3.getImageReceiver().g0(sx3.g(fa9Var.f));
        } else {
            fa9 fa9Var2 = this.e;
            if (fa9Var2.b) {
                zg7 s1 = zg7.s1(r99Var.K);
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
                cmb f = mr3.f(document, xtb.m6, 0.2f, null);
                ImageReceiver imageReceiver = o99Var3.getImageReceiver();
                dr5 b2 = dr5.b(document);
                if (this.r) {
                    cmbVar5 = null;
                } else {
                    cmbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, cmbVar5, 0L, "tgs", this.e, 0);
            } else if (fa9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) hw6.d0(r99Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    cmb f2 = mr3.f(tL_availableReaction2.activate_animation, xtb.m6, 0.2f, null);
                    if (gc6.e(8200) && b != 4) {
                        cmbVar = f2;
                        o99Var = o99Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        o99Var2.getImageReceiver().Z(dr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", fa9Var, 0);
                        ImageReceiver imageReceiver2 = o99Var3.getImageReceiver();
                        dr5 b3 = dr5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            cmbVar4 = null;
                        } else {
                            cmbVar4 = cmbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, cmbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        o99Var = o99Var2;
                        boolean z = false;
                        cmbVar = f2;
                        if (mka.o() > 0 && b != 4) {
                            o99Var.getImageReceiver().Z(dr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", fa9Var, 0);
                            ImageReceiver imageReceiver3 = o99Var3.getImageReceiver();
                            dr5 b4 = dr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                cmbVar3 = null;
                            } else {
                                cmbVar3 = cmbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, cmbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = o99Var3.getImageReceiver();
                            dr5 b5 = dr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                cmbVar2 = null;
                            } else {
                                cmbVar2 = cmbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, cmbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (o99Var.getImageReceiver().y() != null) {
                        o99Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(dr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, cmbVar, 0L, "tgs", fa9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    hw6.d0(r99Var.K);
                    hw6.o1(imageReceiver5, dr5.b(tL_availableReaction.around_animation), ba9.a());
                }
                iq8 iq8Var = this.f;
                if (iq8Var != null) {
                    iq8Var.setImageReceiver(o99Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(fa9 fa9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(fa9Var);
        this.x = contains;
        if (contains != z2) {
            o99 o99Var = this.b;
            o99 o99Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                o99Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                o99Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                o99Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                o99Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = o99Var.animate();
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
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                ViewPropertyAnimator animate2 = o99Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(j63Var).start();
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
        fa9 fa9Var = this.e;
        if (fa9Var != null) {
            String str = fa9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(pf6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        q99 q99Var;
        if (this.P) {
            r99 r99Var = this.Q;
            if (r99Var.R == null) {
                int action = motionEvent.getAction();
                m99 m99Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = r99Var.N0) != 3 && b != 4 && b != 5 && ((q99Var = r99Var.h0) == null || q99Var.l())) {
                        ol.e3(m99Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((r99Var.m0 == null || r99Var.o0 > 0.8f) && r99Var.h0 != null)) {
                    r99Var.s0 = true;
                    if (System.currentTimeMillis() - r99Var.t0 > 300) {
                        r99Var.t0 = System.currentTimeMillis();
                        q99 q99Var2 = r99Var.h0;
                        fa9 fa9Var = this.e;
                        if (r99Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        q99Var2.k(this, fa9Var, z, false);
                    }
                }
                if (!r99Var.s0 && r99Var.m0 != null) {
                    r99Var.p0 = 0.0f;
                    float f = r99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    r99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new g99(r99Var, f));
                    r99Var.R.addListener(new o18(r99Var, (byte) 2));
                    r99Var.R.setDuration(150L);
                    r99Var.R.setInterpolator(j63.f);
                    r99Var.R.start();
                }
                ol.r(m99Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
