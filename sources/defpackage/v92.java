package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public class v92 extends FrameLayout implements lc4, ax7, rle {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final yqe J;
    public final yv1 K;
    public final xbb[] L;
    public final sd0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public xbb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final fo0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final s92 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final gsa g0;
    public final rt1 h;
    public final ule h0;
    public boolean i0;
    public final an j0;
    public final an k0;
    public final m61 l0;
    public final o92 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final rt1 r;
    public boolean r0;
    public final vo s;
    public boolean s0;
    public String t0;
    public String u0;
    public Drawable v0;
    public final AtomicReference w;
    public Drawable w0;
    public final ImageView x;
    public Drawable x0;
    public final ImageView y;
    public boolean y0;
    public PorterDuffColorFilter z0;

    public v92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.ule r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, ule):void");
    }

    private void setTypingAnimation(boolean z) {
        yv1 yv1Var = this.K;
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            int i = 0;
            xbb[] xbbVarArr = this.L;
            if (z) {
                try {
                    int intValue = mk7.w1(this.N).H1(yv1Var.a(), yv1Var.w4).intValue();
                    xbb xbbVar = xbbVarArr[intValue];
                    if (xbbVar != null) {
                        ule uleVar = this.h0;
                        if (intValue == 5) {
                            rt1Var.g(xbbVar, "**oo**");
                            xbbVarArr[intValue].b(yle.u0(yle.ja, uleVar));
                            rt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            rt1Var.g(null, null);
                            xbbVarArr[intValue].b(yle.u0(yle.ja, uleVar));
                            rt1Var.setLeftDrawable(xbbVarArr[intValue]);
                        }
                        this.R = xbbVarArr[intValue];
                        while (i < xbbVarArr.length) {
                            xbb xbbVar2 = xbbVarArr[i];
                            if (xbbVar2 != null) {
                                if (i == intValue) {
                                    xbbVar2.d();
                                } else {
                                    xbbVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
            this.R = null;
            rt1Var.setLeftDrawable((Drawable) null);
            rt1Var.g(null, null);
            while (i < xbbVarArr.length) {
                xbb xbbVar3 = xbbVarArr[i];
                if (xbbVar3 != null) {
                    xbbVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        ImageView imageView;
        int i2;
        if (i == 0 && (imageView = this.x) != null) {
            imageView.setAlpha(f);
            float f3 = 0.85f * f;
            imageView.setScaleX(f3);
            imageView.setScaleY(f3);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        k2d k2dVar;
        int M;
        float f;
        int i;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            k2d i2 = yv1Var.i();
            bxb bxbVar = yv1Var.e;
            if (yv1Var.k4 == 3) {
                long o7 = yv1Var.o7();
                if (o7 >= 0) {
                    k2dVar = yv1Var.getMessagesController().b2(Long.valueOf(o7));
                    bxbVar = null;
                } else {
                    bxbVar = yv1Var.getMessagesController().O0(Long.valueOf(-o7));
                    k2dVar = null;
                }
            } else {
                k2dVar = i2;
            }
            sd0 sd0Var = this.M;
            s92 s92Var = this.e;
            if (k2dVar != null) {
                sd0Var.p(k2dVar);
                if (faf.B(k2dVar)) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(12);
                    if (s92Var != null) {
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.m(null, null, sd0Var, k2dVar);
                    }
                } else if (faf.u(k2dVar)) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(21);
                    if (s92Var != null) {
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.m(null, null, sd0Var, k2dVar);
                    }
                } else if (faf.D(k2dVar) && yv1Var.k4 == 3) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(22);
                    if (s92Var != null) {
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.m(null, null, sd0Var, k2dVar);
                    }
                } else if (faf.D(k2dVar)) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(1);
                    if (s92Var != null) {
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.m(null, null, sd0Var, k2dVar);
                    }
                } else {
                    sd0Var.p = 1.0f;
                    if (s92Var != null) {
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.a.T(k2dVar, sd0Var, null, true, 3, false);
                    }
                }
            } else if (qe2.p0(bxbVar)) {
                long b = yv1Var.b();
                int i3 = this.N;
                if (qe2.A(i3, bxbVar, 24) && b != 0) {
                    if (i > 0) {
                        k2d b2 = yv1Var.getMessagesController().b2(Long.valueOf(b));
                        sd0Var.p(b2);
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.g(b2, sd0Var);
                    } else {
                        bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-b));
                        sd0Var.o(O0);
                        s92Var.setAnimatedEmojiDrawable(null);
                        s92Var.g(O0, sd0Var);
                    }
                } else {
                    s92Var.setAnimatedEmojiDrawable(null);
                    lt4.n(i3, bxbVar, sd0Var, s92Var);
                }
                s92Var.setRoundRadius(nm.M(21.0f));
            } else if (bxbVar != null) {
                sd0Var.p = 1.0f;
                sd0Var.o(bxbVar);
                if (s92Var != null) {
                    s92Var.setAnimatedEmojiDrawable(null);
                    s92Var.g(bxbVar, sd0Var);
                    if (bxbVar.forum) {
                        if (mk7.w1(t9f.w0).S1().J(-bxbVar.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = nm.M(f);
                    } else {
                        M = nm.M(21.0f);
                    }
                    s92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final an c(long j) {
        if (j == 0) {
            return null;
        }
        an anVar = this.k0;
        anVar.j(j, false);
        anVar.k(Integer.valueOf(yle.u0(yle.ii, this.h0)));
        int M = nm.M(1.0f);
        anVar.M = 0;
        anVar.N = M;
        return anVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
            }
        } else if (i == ex7.r4) {
            rt1 rt1Var = this.h;
            if (rt1Var != null) {
                rt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == ex7.m3) {
            n(true);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.l0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.o0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.e) {
            boolean z2 = false;
            ImageView imageView = this.x;
            if (imageView != null && imageView.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView2 = this.y;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                z2 = true;
            }
            if (z || z2) {
                RectF rectF = nm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-nm.M(3.0f), -nm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - nm.O(0.33f), imageView.getScaleX() * nm.O(12.0f), yle.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * nm.O(7.66f), yle.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        yqe yqeVar = this.J;
        if (yqeVar != null) {
            boolean z2 = this.q0;
            if (i == 0 && !this.a0) {
                return;
            }
            fo0 fo0Var = this.a;
            if (!z2) {
                fo0Var.a(true, z);
                yqeVar.b(i);
                return;
            }
            fo0Var.a(false, z);
        }
    }

    public cg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public gsa getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            return rt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            return rt1Var;
        }
        vo voVar = this.s;
        if (voVar != null) {
            return voVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public bwa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        rt1 rt1Var = this.h;
        if (rt1Var != null) {
            f = Math.max(0.0f, rt1Var.getExactWidthIncludeDrawables());
        }
        rt1 rt1Var2 = this.r;
        if (rt1Var2 != null) {
            f = Math.max(f, rt1Var2.getExactWidthIncludeDrawables());
        }
        s92 s92Var = this.e;
        if (s92Var != null && s92Var.getVisibility() == 0) {
            M = nm.M(70.0f);
        } else {
            M = nm.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = oz3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232831).mutate();
                this.w0 = mutate;
                int i4 = yle.ii;
                ule uleVar = this.h0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ane.x(this, mutate, i4, uleVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232832).mutate();
                this.x0 = mutate2;
                ane.x(this, mutate2, yle.ji, this.h0, mode);
                this.h.j(new wo2(this.w0, this.x0));
                this.r0 = true;
                this.u0 = fj6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof z3a) {
                this.h.j(null);
                this.r0 = false;
                this.u0 = null;
            }
        } else {
            this.s0 = true;
            if (z) {
                i = 0;
            } else if (z2) {
                i = 1;
            } else {
                i = 2;
            }
            if (!(this.h.getRightDrawable2() instanceof z3a) || ((z3a) this.h.getRightDrawable2()).f != i) {
                z3a z3aVar = new z3a(i);
                if (i == 2) {
                    i2 = yle.j7;
                } else {
                    i2 = yle.v8;
                }
                z3aVar.b(yle.u0(i2, this.h0));
                this.h.j(z3aVar);
                if (i == 2) {
                    i3 = 2131744766;
                } else {
                    i3 = 2131745391;
                }
                this.u0 = fj6.M0(i3, null);
                this.r0 = true;
            }
        }
        if (!z5 && gj3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.t0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof bn) && (((bn) this.h.getRightDrawable()).a instanceof cn)) {
                ((cn) ((bn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (gj3.f(emojiStatus) != 0) {
                this.j0.j(gj3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232322).mutate();
                this.v0 = mutate3;
                ane.x(this, mutate3, yle.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(yle.u0(yle.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = fj6.M0(2131754797, null);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(z6);
        }
    }

    public final void i(int i, int i2) {
        rt1 rt1Var = this.h;
        ane.q(rt1Var);
        rt1 rt1Var2 = this.r;
        ane.q(rt1Var2);
        rt1Var.setTextColor(i);
        rt1Var2.setTextColor(i2);
        rt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        rt1 rt1Var = this.h;
        rt1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = fj6.M0(2131747433, null);
            } else {
                this.u0 = null;
            }
            rt1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(k2d k2dVar, boolean z) {
        sd0 sd0Var = this.M;
        sd0Var.p(k2dVar);
        boolean B = faf.B(k2dVar);
        s92 s92Var = this.e;
        if (B) {
            sd0Var.f(12);
            sd0Var.p = 0.8f;
            if (s92Var != null) {
                s92Var.m(null, null, sd0Var, k2dVar);
            }
        } else if (faf.u(k2dVar)) {
            sd0Var.f(21);
            sd0Var.p = 0.8f;
            if (s92Var != null) {
                s92Var.m(null, null, sd0Var, k2dVar);
            }
        } else if (faf.D(k2dVar) && !z) {
            sd0Var.f(1);
            sd0Var.p = 0.8f;
            if (s92Var != null) {
                s92Var.m(null, null, sd0Var, k2dVar);
            }
        } else {
            sd0Var.p = 1.0f;
            if (s92Var != null) {
                s92Var.g(k2dVar, sd0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.c0;
        if (i == 2) {
            str = fj6.M0(2131742622, null);
        } else if (i == 1) {
            str = fj6.M0(2131751732, null);
        } else if (i == 5) {
            str = fj6.M0(2131743225, null);
        } else if (i == 4) {
            str = fj6.M0(2131751730, null);
        } else {
            str = null;
        }
        ule uleVar = this.h0;
        vo voVar = this.s;
        rt1 rt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (rt1Var != null) {
                    rt1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        rt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            ane.W(rt1Var, i2, uleVar);
                            rt1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (voVar != null) {
                    voVar.c(charSequence, !fj6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        voVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            ane.U(voVar, i3, uleVar);
                            voVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (rt1Var != null) {
            if (this.d0 == null) {
                this.d0 = rt1Var.getText();
            }
            rt1Var.k(str);
            Integer num3 = this.f0;
            if (num3 != null) {
                rt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = yle.v8;
                ane.W(rt1Var, i4, uleVar);
                rt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (voVar != null) {
            if (this.d0 == null) {
                this.d0 = voVar.getText();
            }
            voVar.c(str, !fj6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                voVar.setTextColor(num4.intValue());
            } else {
                int i5 = yle.v8;
                ane.U(voVar, i5, uleVar);
                voVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        h3d h3dVar;
        boolean z;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            this.b0 = 0;
            dxb dxbVar = yv1Var.y8;
            if (dxbVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(dxbVar instanceof yxb) && (!((z = dxbVar instanceof exb)) || dxbVar.participants_count > 200 || dxbVar.participants == null)) {
                    if (z && dxbVar.participants_count > 200) {
                        this.b0 = dxbVar.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < dxbVar.participants.participants.size(); i2++) {
                    k2d b2 = mk7.w1(i).b2(Long.valueOf(dxbVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (h3dVar = b2.status) != null && ((h3dVar.expires > currentTime || b2.id == t9f.h(i).e()) && b2.status.expires > 10000)) {
                        this.b0++;
                    }
                }
            }
        }
    }

    public final void n(boolean z) {
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean[] zArr;
        String G;
        tyb tybVar;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ArrayList m;
        int i8;
        int i9;
        ule uleVar = this.h0;
        boolean[] zArr2 = this.V;
        vo voVar = this.s;
        rt1 rt1Var = this.r;
        rt1 rt1Var2 = this.h;
        int i10 = this.N;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            if (yv1Var.k4 == 6) {
                String str = yv1Var.i4.link;
                j61[] j61VarArr = j61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            k2d i11 = yv1Var.i();
            bxb bxbVar = yv1Var.e;
            if (faf.D(i11) && yv1Var.k4 == 0 && yv1Var.getMessagesController().J1().c() >= 3 && (this.y0 || mk7.g1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((faf.D(i11) && !z2) || faf.B(i11) || ((i11 != null && i11.id == 489000) || ((i = yv1Var.k4) != 0 && i != 8))) && yv1Var.k4 != 3) {
                if (getSubtitleTextView().getVisibility() != 8) {
                    getSubtitleTextView().setVisibility(8);
                    return;
                }
                return;
            }
            if (z2) {
                if (getSubtitleTextView().getVisibility() != 0) {
                    i9 = 0;
                    getSubtitleTextView().setVisibility(0);
                } else {
                    i9 = 0;
                }
                if (!this.y0) {
                    mk7.g1().edit().putInt("savedmsgschatshint", mk7.g1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = mk7.w1(i10).G1(yv1Var.a(), yv1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (G1 != null && G1.length() != 0 && (!qe2.T(bxbVar) || bxbVar.megagroup)) {
                if (yv1Var.u8() && rt1Var2.getTag() != null) {
                    rt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(rt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.U.addListener(new u92(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        rt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = mk7.w1(i10).H1(yv1Var.a(), yv1Var.w4);
                if (H1 != null && H1.intValue() == 5) {
                    charSequence = oz3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = G1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (yv1Var.u8() && !yv1Var.B4) {
                if (rt1Var2.getTag() == null) {
                    rt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.U;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.U = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(rt1Var2, property2, nm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.U.addListener(new u92(this, (byte) 0));
                        this.U.setDuration(180L);
                        this.U.start();
                        return;
                    }
                    rt1Var2.setTranslationY(nm.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = yv1Var.k4;
                if (i12 == 8) {
                    if (yv1Var.m4) {
                        charSequence = fj6.M0(2131752143, null);
                        z4 = false;
                    } else {
                        if (yv1Var.b() == 0) {
                            wwe wweVar = yv1Var.getMessagesController().m4;
                            long j = -yv1Var.a();
                            if (wweVar.f(j) && (m = wweVar.m(j)) != null) {
                                i7 = m.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = fj6.H(',', "Chats", i7);
                            } else {
                                G = fj6.M0(2131752143, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic g = mk7.w1(i10).m4.g(bxbVar.id, yv1Var.b());
                            if (g != null) {
                                i6 = g.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = fj6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = fj6.a0(null, null, 2131743427, lt4.i(i10, bxbVar, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        n3a J1 = yv1Var.getMessagesController().J1();
                        long o7 = yv1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                m3a m3aVar = (m3a) arrayList.get(i13);
                                if (m3aVar.a == o7) {
                                    i5 = m3aVar.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = fj6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (yv1Var.B4 && bxbVar != null) {
                            TLRPC.TL_forumTopic g2 = mk7.w1(i10).m4.g(bxbVar.id, yv1Var.b());
                            if (g2 != null) {
                                i3 = 1;
                                i4 = g2.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = fj6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = bxbVar.title;
                                G = fj6.a0(null, null, 2131743427, objArr2);
                            }
                        } else if (bxbVar != null) {
                            dxb dxbVar = yv1Var.y8;
                            int i14 = this.b0;
                            if (qe2.T(bxbVar)) {
                                if (dxbVar != null && (i2 = dxbVar.participants_count) != 0) {
                                    if (bxbVar.megagroup) {
                                        if (i14 > 1) {
                                            G = zt6.o(fj6.G(i2, "Members", new Object[0]), ", ", fj6.G(Math.min(i14, dxbVar.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = fj6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean E1 = nm.E1();
                                        int i15 = dxbVar.participants_count;
                                        if (E1) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = fj6.S(iArr, i15);
                                        }
                                        if (bxbVar.megagroup) {
                                            G = fj6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = fj6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (bxbVar.megagroup) {
                                    if (dxbVar == null) {
                                        G = fj6.M0(2131748415, null).toLowerCase();
                                    } else if (bxbVar.has_geo) {
                                        G = fj6.M0(2131748248, null).toLowerCase();
                                    } else if (qe2.t0(bxbVar)) {
                                        G = fj6.M0(2131748244, null).toLowerCase();
                                    } else {
                                        G = fj6.M0(2131748247, null).toLowerCase();
                                    }
                                } else if (qe2.t0(bxbVar)) {
                                    G = fj6.M0(2131752247, null).toLowerCase();
                                } else {
                                    G = fj6.M0(2131752258, null).toLowerCase();
                                }
                            } else if (qe2.k0(bxbVar)) {
                                G = fj6.M0(2131742140, null);
                            } else if (qe2.l0(bxbVar)) {
                                G = fj6.M0(2131742146, null);
                            } else {
                                int i16 = bxbVar.participants_count;
                                if (dxbVar != null && (tybVar = dxbVar.participants) != null) {
                                    i16 = tybVar.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = zt6.o(fj6.G(i16, "Members", new Object[0]), ", ", fj6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = fj6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                k2d b2 = mk7.w1(i10).b2(Long.valueOf(i11.id));
                                if (b2 != null) {
                                    i11 = b2;
                                }
                                if (!faf.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == t9f.h(i10).e()) {
                                            charSequence = z5 ? nm.I2(fj6.M0(2131745421, null), false) : fj6.M0(2131752112, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (mk7.O2(i11)) {
                                                    charSequence = fj6.M0(2131743740, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? fj6.H(',', "BotUsers", i17) : faf.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.i0) {
                                                        zArr = this.W;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = fj6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = fj6.M0(2131745084, null);
                                            }
                                        }
                                    }
                                }
                            } else {
                                z3 = false;
                            }
                            z4 = z3;
                        }
                        charSequence = G;
                    }
                    z4 = false;
                }
            }
            if (z4) {
                i8 = yle.ja;
            } else {
                i8 = yle.v8;
            }
            this.e0 = i8;
            if (this.d0 == null) {
                if (rt1Var != null) {
                    rt1Var.k(charSequence);
                    Integer num = this.f0;
                    if (num == null) {
                        ane.W(rt1Var, this.e0, uleVar);
                        rt1Var.setTag(Integer.valueOf(this.e0));
                    } else {
                        rt1Var.setTextColor(num.intValue());
                    }
                } else {
                    voVar.c(charSequence, z, true);
                    Integer num2 = this.f0;
                    if (num2 == null) {
                        ane.U(voVar, this.e0, uleVar);
                        voVar.setTag(Integer.valueOf(this.e0));
                    } else {
                        voVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.d0 = charSequence;
            }
            a aVar = this.D0;
            if (aVar != null) {
                aVar.q(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            int i = this.N;
            ex7.f(i).b(this, ex7.V1);
            ex7.e().b(this, ex7.r4);
            if (yv1Var.k4 == 3) {
                ex7.f(i).b(this, ex7.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        an anVar = this.j0;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.k0;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            int i = this.N;
            ex7.f(i).n(this, ex7.V1);
            ex7.e().n(this, ex7.r4);
            if (yv1Var.k4 == 3) {
                ex7.f(i).n(this, ex7.m3);
            }
        }
        an anVar = this.j0;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.k0;
        if (anVar2 != null) {
            anVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.t0 != null) {
            sb.append(", ");
            sb.append(this.t0);
        }
        if (this.u0 != null) {
            sb.append(", ");
            sb.append(this.u0);
        }
        sb.append("\n");
        rt1 rt1Var = this.r;
        if (rt1Var != null) {
            sb.append(rt1Var.getText());
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                sb.append(voVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(2131747318, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        s92 s92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - s92Var.getMeasuredHeight()) - 2) / 2;
        if (this.O) {
            i5 = nm.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.p0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = nm.M(f) + i6;
        int i7 = this.P + 1;
        int i8 = i6 + 1;
        s92Var.layout(i7, i8, s92Var.getMeasuredWidth() + i7, s92Var.getMeasuredHeight() + i8);
        int i9 = this.P;
        int visibility = s92Var.getVisibility();
        boolean z2 = this.p0;
        if (visibility == 0) {
            if (z2) {
                f2 = 49.66f;
            } else {
                f2 = 55.0f;
            }
        } else if (z2) {
            f2 = 13.0f;
        } else {
            f2 = 1.0f;
        }
        int M2 = i9 + nm.M(f2) + this.Q;
        bwa bwaVar = (bwa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        rt1 rt1Var = this.h;
        if (visibility2 != 8) {
            rt1Var.layout(M2, (nm.M(1.66f) + i6) - rt1Var.getPaddingTop(), rt1Var.getMeasuredWidth() + M2, rt1Var.getPaddingBottom() + ((nm.M(1.66f) + (rt1Var.getTextHeight() + i6)) - rt1Var.getPaddingTop()));
            if (bwaVar != null) {
                bwaVar.layout(M2, nm.M(1.66f) + i6, bwaVar.getMeasuredWidth() + M2, nm.M(1.66f) + bwaVar.getTextHeight() + i6);
            }
        } else {
            rt1Var.layout(M2, (nm.M(11.0f) + i6) - rt1Var.getPaddingTop(), rt1Var.getMeasuredWidth() + M2, rt1Var.getPaddingBottom() + ((nm.M(11.0f) + (rt1Var.getTextHeight() + i6)) - rt1Var.getPaddingTop()));
            if (bwaVar != null) {
                bwaVar.layout(M2, nm.M(10.0f) + i6, bwaVar.getMeasuredWidth() + M2, nm.M(10.0f) + bwaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(nm.M(29.0f) + this.P, nm.M(27.33f) + i6, imageView.getMeasuredWidth() + nm.M(29.0f) + this.P, imageView.getMeasuredHeight() + nm.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(nm.M(19.333f) + this.P, i6 - nm.M(8.0f), imageView2.getMeasuredWidth() + nm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (i6 - nm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(nm.M(28.0f) + this.P, nm.M(24.0f) + i6, imageView3.getMeasuredWidth() + nm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + nm.M(24.0f) + i6);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(nm.M(28.0f) + this.P, nm.M(24.0f) + i6, imageView4.getMeasuredWidth() + nm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + nm.M(24.0f) + i6);
        }
        rt1 rt1Var2 = this.r;
        if (rt1Var2 != null) {
            rt1Var2.layout(M2, M, rt1Var2.getMeasuredWidth() + M2, rt1Var2.getTextHeight() + M);
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                voVar.layout(M2, M, voVar.getMeasuredWidth() + M2, voVar.getTextHeight() + M);
            }
        }
        bwa bwaVar2 = (bwa) this.w.get();
        if (bwaVar2 != null) {
            bwaVar2.layout(M2, M, bwaVar2.getMeasuredWidth() + M2, bwaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        s92 s92Var = this.e;
        int i4 = 0;
        if (s92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - nm.M(i3 + 16);
        float f3 = this.d;
        s92Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), Integer.MIN_VALUE);
        rt1 rt1Var = this.h;
        rt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        vo voVar = this.s;
        rt1 rt1Var2 = this.r;
        if (rt1Var2 != null) {
            rt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), Integer.MIN_VALUE));
        } else if (voVar != null) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.S;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.T = i5;
            View view = (bwa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            bwa bwaVar = new bwa(getContext());
            atomicReference.set(bwaVar);
            int i6 = yle.u8;
            ule uleVar = this.h0;
            ane.W(bwaVar, i6, uleVar);
            if (this.p0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            bwaVar.setTextSizePx(nm.M(f));
            bwaVar.setGravity(3);
            bwaVar.setTypeface(nm.o());
            bwaVar.setLeftDrawableTopPadding(-nm.M(1.3f));
            bwaVar.i(rt1Var.getRightDrawable());
            bwaVar.j(rt1Var.getRightDrawable2());
            bwaVar.setRightDrawableOutside(rt1Var.getRightDrawableOutside());
            bwaVar.setLeftDrawable(rt1Var.getLeftDrawable());
            bwaVar.l(rt1Var.getText(), false);
            ViewPropertyAnimator duration = bwaVar.animate().alpha(0.0f).setDuration(350L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new o92(this, (byte) 0)).start();
            addView(bwaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (bwa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            bwa bwaVar2 = new bwa(getContext());
            atomicReference2.set(bwaVar2);
            int i7 = yle.v8;
            ane.W(bwaVar2, i7, uleVar);
            bwaVar2.setTag(Integer.valueOf(i7));
            if (this.p0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            bwaVar2.setTextSizePx(nm.M(f2));
            bwaVar2.setGravity(3);
            if (rt1Var2 != null) {
                bwaVar2.l(rt1Var2.getText(), false);
            } else if (voVar != null) {
                bwaVar2.l(voVar.getText(), false);
            }
            bwaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(i63Var).withEndAction(new o92(this, (byte) 1)).start();
            addView(bwaVar2);
            setClipChildren(false);
        }
        bwa bwaVar3 = (bwa) atomicReference.get();
        if (bwaVar3 != null) {
            int i8 = this.T;
            if (s92Var.getVisibility() == 0) {
                i4 = 54;
            }
            bwaVar3.measure(nu8.g(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), Integer.MIN_VALUE));
        }
        this.S = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        m61 m61Var = this.l0;
        o92 o92Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            m61Var.c(true);
            nm.r(o92Var);
            nm.i3(o92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            m61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            nm.r(o92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(bxb bxbVar) {
        float f;
        sd0 sd0Var = this.M;
        sd0Var.o(bxbVar);
        s92 s92Var = this.e;
        if (s92Var != null) {
            s92Var.g(bxbVar, sd0Var);
            if (qe2.c0(bxbVar)) {
                if (bxbVar != null && mk7.w1(t9f.w0).S1().J(-bxbVar.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            s92Var.setRoundRadius(nm.M(f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        int i;
        ImageView imageView = this.y;
        if (imageView != null) {
            if (z && !this.f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setLeftPadding(int i) {
        this.P = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.O = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.f0 = num;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.l0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.Q = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.d0 == null) {
            rt1 rt1Var = this.r;
            if (rt1Var != null) {
                rt1Var.k(charSequence);
            } else {
                vo voVar = this.s;
                if (voVar != null) {
                    voVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(k2d k2dVar) {
        k(k2dVar, false);
    }

    @Override
    public final void updateColors() {
        int i;
        xbb xbbVar = this.R;
        ule uleVar = this.h0;
        if (xbbVar != null) {
            xbbVar.b(yle.u0(yle.ja, uleVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = yle.u0(yle.ii, uleVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        an anVar = this.k0;
        if (anVar != null) {
            anVar.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
        }
        an anVar2 = this.j0;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = yle.u0(yle.ii, uleVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = yle.u0(yle.ji, uleVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        rt1 rt1Var = this.h;
        if (rt1Var != null) {
            try {
                if (rt1Var.getRightDrawable2() instanceof z3a) {
                    z3a z3aVar = (z3a) rt1Var.getRightDrawable2();
                    if (z3aVar.f == 2) {
                        i = yle.j7;
                    } else {
                        i = yle.v8;
                    }
                    z3aVar.b(yle.u0(i, uleVar));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void V(float f, int i) {
    }
}
