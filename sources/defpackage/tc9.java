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
public final class tc9 extends FrameLayout {
    public int H;
    public boolean I;
    public d8b J;
    public final qc9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final qc9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final vc9 T;
    public final sc9 a;
    public final sc9 b;
    public final sc9 c;
    public final ImageReceiver d;
    public id9 e;
    public qt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public tc9(vc9 vc9Var, Context context) {
        super(context);
        this.T = vc9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new qc9(this, (byte) 0);
        this.M = 1.0f;
        this.O = new qc9(this, (byte) 1);
        this.S = true;
        sc9 sc9Var = new sc9(this, context, (byte) 0);
        this.a = sc9Var;
        sc9 sc9Var2 = new sc9(this, context, (byte) 1);
        this.b = sc9Var2;
        sc9Var.getImageReceiver().L(0);
        sc9Var.getImageReceiver().y0 = false;
        sc9 sc9Var3 = new sc9(this, context, (byte) 2);
        this.c = sc9Var3;
        addView(sc9Var, nqh.e(34, 34, 17));
        addView(sc9Var3, nqh.e(34, 34, 17));
        addView(sc9Var2, nqh.e(34, 34, 17));
        if (vc9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        sc9Var.setLayerNum(Integer.MAX_VALUE);
        sc9Var2.setLayerNum(Integer.MAX_VALUE);
        sc9Var2.a.L(0);
        ImageReceiver imageReceiver = sc9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        sc9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        sc9 sc9Var = this.b;
        cn cnVar = sc9Var.e;
        if (cnVar != null) {
            imageReceiver = cnVar.k;
        } else {
            imageReceiver = sc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            vc9 vc9Var = this.T;
            if (vc9Var.B0 == null && !this.R && vc9Var.K0) {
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
                sc9 sc9Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                sc9Var.setScaleY(f4 * f2);
                sc9 sc9Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                sc9Var2.setScaleX(f5 * f3);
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
            sc9 sc9Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            sc9Var3.setScaleY(f6 * f);
            sc9 sc9Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            sc9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new py8(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(h63.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        vc9 vc9Var = this.T;
        float f3 = 1.0f;
        sc9 sc9Var = this.b;
        if (z) {
            nm.r(this.K);
            sc9 sc9Var2 = this.a;
            if (sc9Var2.getImageReceiver().x() != null && !sc9Var2.getImageReceiver().x().u()) {
                sc9Var2.getImageReceiver().x().stop();
                if (vc9Var.n0) {
                    sc9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    sc9Var2.getImageReceiver().x().J(sc9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            sc9Var.setVisibility(4);
            sc9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            sc9Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            sc9Var.setScaleX(f5 * f3);
        } else {
            sc9Var.animate().cancel();
            if (vc9Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                sc9Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                sc9Var.setScaleX(f7 * f3);
            } else {
                sc9Var.setScaleY(0.0f);
                sc9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, id9 id9Var) {
        boolean z;
        boolean z2;
        int i2;
        vc9 vc9Var = this.T;
        wie wieVar = vc9Var.o0;
        byte b = vc9Var.Q0;
        f(id9Var, false);
        id9 id9Var2 = this.e;
        if (id9Var2 != null && id9Var2.equals(id9Var)) {
            this.H = i;
            e(id9Var);
            return;
        }
        boolean p = b6f.h(vc9Var.N).p();
        if ((b == 3 && !p) || (b == 5 && id9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        sc9 sc9Var = this.b;
        if (z && this.f == null) {
            qt8 qt8Var = new qt8(1, null, getContext());
            this.f = qt8Var;
            qt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(sc9Var.getImageReceiver());
            addView(this.f, nqh.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        qt8 qt8Var2 = this.f;
        if (qt8Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            qt8Var2.setVisibility(i2);
        }
        c();
        this.e = id9Var;
        if (!id9Var.a && (id9Var.f == null || ((!vc9Var.n() && !vc9Var.K0) || !crh.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        id9 id9Var3 = this.e;
        boolean z3 = id9Var3.a;
        sc9 sc9Var2 = this.c;
        sc9 sc9Var3 = this.a;
        if (!z3 && id9Var3.f == null) {
            sc9Var2.getImageReceiver().f();
            sc9Var.getImageReceiver().f();
            cn cnVar = new cn(4, vc9Var.N, this.e.g);
            cn cnVar2 = new cn(3, vc9Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = aje.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                cke.x(this, cnVar, i3, wieVar, mode);
                cke.x(this, cnVar2, i3, wieVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                cnVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                cnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            sc9Var2.setAnimatedEmojiDrawable(cnVar);
            sc9Var.setAnimatedEmojiDrawable(cnVar2);
            qt8 qt8Var3 = this.f;
            if (qt8Var3 != null) {
                qt8Var3.setAnimatedEmojiDrawable(cnVar2);
            }
        } else {
            e(id9Var);
            sc9Var2.setAnimatedEmojiDrawable(null);
            if (sc9Var3.getImageReceiver().x() != null) {
                sc9Var3.getImageReceiver().x().J(0, false, false);
            }
            qt8 qt8Var4 = this.f;
            if (qt8Var4 != null) {
                qt8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            sc9Var3.setVisibility(8);
            sc9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            sc9Var3.setVisibility(0);
            sc9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = sc9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = sc9Var.getLayoutParams();
        int M = nm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = sc9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = sc9Var3.getLayoutParams();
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
            id9 id9Var = this.e;
            vc9 vc9Var = this.T;
            if (id9Var != null && id9Var.a) {
                paint = vc9Var.M0;
            } else {
                paint = vc9Var.L0;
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
        id9 id9Var2 = this.e;
        if (id9Var2 != null && id9Var2.a && this.J != null && crh.e(8200) && crh.e(131072)) {
            RectF rectF = nm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            pa9 x = this.a.getImageReceiver().x();
            d8b d8bVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            d8bVar.j = (int) (d8bVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(id9 id9Var) {
        dqb dqbVar;
        sc9 sc9Var;
        lob lobVar;
        lob lobVar2;
        lob lobVar3;
        ?? r14;
        lob lobVar4;
        TLRPC.Document document;
        lob lobVar5;
        int i;
        vc9 vc9Var = this.T;
        byte b = vc9Var.Q0;
        sc9 sc9Var2 = this.a;
        sc9 sc9Var3 = this.b;
        if (id9Var != null && id9Var.a) {
            sc9Var2.getImageReceiver().e0(new pa9(2131624229, nm.M(30.0f), nm.M(30.0f)));
            sc9Var3.getImageReceiver().e0(getContext().getResources().getDrawable(2131232790));
            if (this.J == null) {
                if (fna.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new d8b(1, i);
            }
        } else if (b == 4 && id9Var != null && id9Var.f != null) {
            sc9Var2.getImageReceiver().e0(nz3.g(id9Var.f));
            sc9Var3.getImageReceiver().e0(nz3.g(id9Var.f));
        } else {
            id9 id9Var2 = this.e;
            if (id9Var2.b) {
                gj7 w1 = gj7.w1(vc9Var.N);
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
                lob f = at3.f(document, aje.g6, 0.2f, null);
                ImageReceiver imageReceiver = sc9Var3.getImageReceiver();
                yt5 b2 = yt5.b(document);
                if (this.r) {
                    lobVar5 = null;
                } else {
                    lobVar5 = f;
                }
                imageReceiver.X(b2, "60_60_firstframe", null, null, lobVar5, 0L, "tgs", this.e, 0);
            } else if (id9Var2.f != null) {
                dqb dqbVar2 = (dqb) sy6.e0(vc9Var.N).r.get(this.e.f);
                if (dqbVar2 != null) {
                    lob f2 = at3.f(dqbVar2.activate_animation, aje.g6, 0.2f, null);
                    if (crh.e(8200) && b != 4) {
                        lobVar = f2;
                        sc9Var = sc9Var2;
                        r14 = 0;
                        dqbVar = dqbVar2;
                        sc9Var2.getImageReceiver().X(yt5.b(dqbVar2.appear_animation), "30_30_nolimit", null, null, lobVar, 0L, "tgs", id9Var, 0);
                        ImageReceiver imageReceiver2 = sc9Var3.getImageReceiver();
                        yt5 b3 = yt5.b(dqbVar.select_animation);
                        if (this.r) {
                            lobVar4 = null;
                        } else {
                            lobVar4 = lobVar;
                        }
                        imageReceiver2.X(b3, "60_60_pcache", null, null, lobVar4, 0L, "tgs", this.e, 0);
                    } else {
                        dqbVar = dqbVar2;
                        sc9Var = sc9Var2;
                        boolean z = false;
                        lobVar = f2;
                        if (fna.o() > 0 && b != 4) {
                            sc9Var.getImageReceiver().X(yt5.b(dqbVar.appear_animation), "30_30_nolimit", null, null, lobVar, 0L, "tgs", id9Var, 0);
                            ImageReceiver imageReceiver3 = sc9Var3.getImageReceiver();
                            yt5 b4 = yt5.b(dqbVar.select_animation);
                            if (this.r) {
                                lobVar3 = null;
                            } else {
                                lobVar3 = lobVar;
                            }
                            imageReceiver3.X(b4, "60_60_firstframe", null, null, lobVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = sc9Var3.getImageReceiver();
                            yt5 b5 = yt5.b(dqbVar.select_animation);
                            if (this.r) {
                                lobVar2 = null;
                            } else {
                                lobVar2 = lobVar;
                            }
                            imageReceiver4.X(b5, "60_60_firstframe", null, null, lobVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (sc9Var.getImageReceiver().x() != null) {
                        sc9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().X(yt5.b(dqbVar.select_animation), "60_60_pcache", null, null, lobVar, 0L, "tgs", id9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    sy6.e0(vc9Var.N);
                    sy6.p1(imageReceiver5, yt5.b(dqbVar.around_animation), ed9.a());
                }
                qt8 qt8Var = this.f;
                if (qt8Var != null) {
                    qt8Var.setImageReceiver(sc9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(id9 id9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(id9Var);
        this.x = contains;
        if (contains != z2) {
            sc9 sc9Var = this.b;
            sc9 sc9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                sc9Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                sc9Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                sc9Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                sc9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = sc9Var.animate();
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
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                ViewPropertyAnimator animate2 = sc9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(h63Var).start();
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
        id9 id9Var = this.e;
        if (id9Var != null) {
            String str = id9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ki6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        uc9 uc9Var;
        if (this.S) {
            vc9 vc9Var = this.T;
            if (vc9Var.U == null) {
                int action = motionEvent.getAction();
                qc9 qc9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = vc9Var.Q0) != 3 && b != 4 && b != 5 && ((uc9Var = vc9Var.k0) == null || uc9Var.J())) {
                        nm.i3(qc9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((vc9Var.p0 == null || vc9Var.r0 > 0.8f) && vc9Var.k0 != null)) {
                    vc9Var.v0 = true;
                    if (System.currentTimeMillis() - vc9Var.w0 > 300) {
                        vc9Var.w0 = System.currentTimeMillis();
                        uc9 uc9Var2 = vc9Var.k0;
                        id9 id9Var = this.e;
                        if (vc9Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        uc9Var2.B(this, id9Var, z, false);
                    }
                }
                if (!vc9Var.v0 && vc9Var.p0 != null) {
                    vc9Var.s0 = 0.0f;
                    float f = vc9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    vc9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new kc9(vc9Var, f));
                    vc9Var.U.addListener(new l58(vc9Var, (byte) 2));
                    vc9Var.U.setDuration(150L);
                    vc9Var.U.setInterpolator(h63.f);
                    vc9Var.U.start();
                }
                nm.r(qc9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
