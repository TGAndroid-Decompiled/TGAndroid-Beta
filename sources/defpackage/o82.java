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
import org.telegram.ui.ActionBar.a;
public class o82 extends FrameLayout implements ka4, ss7, tue {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final vze J;
    public final wu1 K;
    public final x4b[] L;
    public final nd0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public x4b R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final zn0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final l82 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final nla g0;
    public final ts1 h;
    public final wue h0;
    public boolean i0;
    public final cn j0;
    public final cn k0;
    public final a61 l0;
    public final h82 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final ts1 r;
    public boolean r0;
    public final xo s;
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

    public o82(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.wue r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, wue):void");
    }

    private void setTypingAnimation(boolean z) {
        wu1 wu1Var = this.K;
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            int i = 0;
            x4b[] x4bVarArr = this.L;
            if (z) {
                try {
                    int intValue = gg7.w1(this.N).H1(wu1Var.a(), wu1Var.w4).intValue();
                    x4b x4bVar = x4bVarArr[intValue];
                    if (x4bVar != null) {
                        wue wueVar = this.h0;
                        if (intValue == 5) {
                            ts1Var.g(x4bVar, "**oo**");
                            x4bVarArr[intValue].b(ave.u0(ave.ja, wueVar));
                            ts1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ts1Var.g(null, null);
                            x4bVarArr[intValue].b(ave.u0(ave.ja, wueVar));
                            ts1Var.setLeftDrawable(x4bVarArr[intValue]);
                        }
                        this.R = x4bVarArr[intValue];
                        while (i < x4bVarArr.length) {
                            x4b x4bVar2 = x4bVarArr[i];
                            if (x4bVar2 != null) {
                                if (i == intValue) {
                                    x4bVar2.d();
                                } else {
                                    x4bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            this.R = null;
            ts1Var.setLeftDrawable((Drawable) null);
            ts1Var.g(null, null);
            while (i < x4bVarArr.length) {
                x4b x4bVar3 = x4bVarArr[i];
                if (x4bVar3 != null) {
                    x4bVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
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
        s8d s8dVar;
        int M;
        float f;
        int i;
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            s8d h = wu1Var.h();
            iqb iqbVar = wu1Var.e;
            if (wu1Var.k4 == 3) {
                long o7 = wu1Var.o7();
                if (o7 >= 0) {
                    s8dVar = wu1Var.getMessagesController().b2(Long.valueOf(o7));
                    iqbVar = null;
                } else {
                    iqbVar = wu1Var.getMessagesController().O0(Long.valueOf(-o7));
                    s8dVar = null;
                }
            } else {
                s8dVar = h;
            }
            nd0 nd0Var = this.M;
            l82 l82Var = this.e;
            if (s8dVar != null) {
                nd0Var.p(s8dVar);
                if (iif.B(s8dVar)) {
                    nd0Var.p = 0.8f;
                    nd0Var.f(12);
                    if (l82Var != null) {
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.n(null, null, nd0Var, s8dVar);
                    }
                } else if (iif.u(s8dVar)) {
                    nd0Var.p = 0.8f;
                    nd0Var.f(21);
                    if (l82Var != null) {
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.n(null, null, nd0Var, s8dVar);
                    }
                } else if (iif.D(s8dVar) && wu1Var.k4 == 3) {
                    nd0Var.p = 0.8f;
                    nd0Var.f(22);
                    if (l82Var != null) {
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.n(null, null, nd0Var, s8dVar);
                    }
                } else if (iif.D(s8dVar)) {
                    nd0Var.p = 0.8f;
                    nd0Var.f(1);
                    if (l82Var != null) {
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.n(null, null, nd0Var, s8dVar);
                    }
                } else {
                    nd0Var.p = 1.0f;
                    if (l82Var != null) {
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.a.T(s8dVar, nd0Var, null, true, 3, false);
                    }
                }
            } else if (gd2.p0(iqbVar)) {
                long b = wu1Var.b();
                int i2 = this.N;
                if (gd2.A(i2, iqbVar, 24) && b != 0) {
                    if (i > 0) {
                        s8d b2 = wu1Var.getMessagesController().b2(Long.valueOf(b));
                        nd0Var.p(b2);
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.g(b2, nd0Var);
                    } else {
                        iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-b));
                        nd0Var.o(O0);
                        l82Var.setAnimatedEmojiDrawable(null);
                        l82Var.g(O0, nd0Var);
                    }
                } else {
                    l82Var.setAnimatedEmojiDrawable(null);
                    xq4.n(i2, iqbVar, nd0Var, l82Var);
                }
                l82Var.setRoundRadius(pm.M(21.0f));
            } else if (iqbVar != null) {
                nd0Var.p = 1.0f;
                nd0Var.o(iqbVar);
                if (l82Var != null) {
                    l82Var.setAnimatedEmojiDrawable(null);
                    l82Var.g(iqbVar, nd0Var);
                    if (iqbVar.forum) {
                        if (gg7.w1(zhf.w0).S1().J(-iqbVar.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = pm.M(f);
                    } else {
                        M = pm.M(21.0f);
                    }
                    l82Var.setRoundRadius(M);
                }
            }
        }
    }

    public final cn c(long j) {
        if (j == 0) {
            return null;
        }
        cn cnVar = this.k0;
        cnVar.j(j, false);
        cnVar.k(Integer.valueOf(ave.u0(ave.ii, this.h0)));
        int M = pm.M(1.0f);
        cnVar.M = 0;
        cnVar.N = M;
        return cnVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
            }
        } else if (i == ws7.r4) {
            ts1 ts1Var = this.h;
            if (ts1Var != null) {
                ts1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == ws7.m3) {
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
                RectF rectF = pm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-pm.M(3.0f), -pm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - pm.O(0.33f), imageView.getScaleX() * pm.O(12.0f), ave.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * pm.O(7.66f), ave.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        vze vzeVar = this.J;
        if (vzeVar != null) {
            boolean z2 = this.q0;
            if (i == 0 && !this.a0) {
                return;
            }
            zn0 zn0Var = this.a;
            if (!z2) {
                zn0Var.a(true, z);
                vzeVar.b(i);
                return;
            }
            zn0Var.a(false, z);
        }
    }

    public wf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public nla getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            return ts1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            return ts1Var;
        }
        xo xoVar = this.s;
        if (xoVar != null) {
            return xoVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public kpa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        ts1 ts1Var = this.h;
        if (ts1Var != null) {
            f = Math.max(0.0f, ts1Var.getExactWidthIncludeDrawables());
        }
        ts1 ts1Var2 = this.r;
        if (ts1Var2 != null) {
            f = Math.max(f, ts1Var2.getExactWidthIncludeDrawables());
        }
        l82 l82Var = this.e;
        if (l82Var != null && l82Var.getVisibility() == 0) {
            M = pm.M(70.0f);
        } else {
            M = pm.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, rwb rwbVar, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = wx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232831).mutate();
                this.w0 = mutate;
                int i4 = ave.ii;
                wue wueVar = this.h0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.x(this, mutate, i4, wueVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232832).mutate();
                this.x0 = mutate2;
                bwe.x(this, mutate2, ave.ji, this.h0, mode);
                this.h.j(new in2(this.w0, this.x0));
                this.r0 = true;
                this.u0 = rf6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof by9) {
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
            if (!(this.h.getRightDrawable2() instanceof by9) || ((by9) this.h.getRightDrawable2()).f != i) {
                by9 by9Var = new by9(i);
                if (i == 2) {
                    i2 = ave.j7;
                } else {
                    i2 = ave.v8;
                }
                by9Var.b(ave.u0(i2, this.h0));
                this.h.j(by9Var);
                if (i == 2) {
                    i3 = 2131744764;
                } else {
                    i3 = 2131745391;
                }
                this.u0 = rf6.M0(i3, null);
                this.r0 = true;
            }
        }
        if (!z5 && nth.f(rwbVar) == 0) {
            this.h.i(null);
            this.t0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof dn) && (((dn) this.h.getRightDrawable()).a instanceof en)) {
                ((en) ((dn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (nth.f(rwbVar) != 0) {
                this.j0.j(nth.f(rwbVar), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232322).mutate();
                this.v0 = mutate3;
                bwe.x(this, mutate3, ave.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(ave.u0(ave.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = rf6.M0(2131754797, null);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(z6);
        }
    }

    public final void i(int i, int i2) {
        ts1 ts1Var = this.h;
        bwe.q(ts1Var);
        ts1 ts1Var2 = this.r;
        bwe.q(ts1Var2);
        ts1Var.setTextColor(i);
        ts1Var2.setTextColor(i2);
        ts1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ts1 ts1Var = this.h;
        ts1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = rf6.M0(2131747433, null);
            } else {
                this.u0 = null;
            }
            ts1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(s8d s8dVar, boolean z) {
        nd0 nd0Var = this.M;
        nd0Var.p(s8dVar);
        boolean B = iif.B(s8dVar);
        l82 l82Var = this.e;
        if (B) {
            nd0Var.f(12);
            nd0Var.p = 0.8f;
            if (l82Var != null) {
                l82Var.n(null, null, nd0Var, s8dVar);
            }
        } else if (iif.u(s8dVar)) {
            nd0Var.f(21);
            nd0Var.p = 0.8f;
            if (l82Var != null) {
                l82Var.n(null, null, nd0Var, s8dVar);
            }
        } else if (iif.D(s8dVar) && !z) {
            nd0Var.f(1);
            nd0Var.p = 0.8f;
            if (l82Var != null) {
                l82Var.n(null, null, nd0Var, s8dVar);
            }
        } else {
            nd0Var.p = 1.0f;
            if (l82Var != null) {
                l82Var.g(s8dVar, nd0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.c0;
        if (i == 2) {
            str = rf6.M0(2131742620, null);
        } else if (i == 1) {
            str = rf6.M0(2131751732, null);
        } else if (i == 5) {
            str = rf6.M0(2131743223, null);
        } else if (i == 4) {
            str = rf6.M0(2131751730, null);
        } else {
            str = null;
        }
        wue wueVar = this.h0;
        xo xoVar = this.s;
        ts1 ts1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (ts1Var != null) {
                    ts1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        ts1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            bwe.W(ts1Var, i2, wueVar);
                            ts1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (xoVar != null) {
                    xoVar.c(charSequence, !rf6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        xoVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            bwe.U(xoVar, i3, wueVar);
                            xoVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (ts1Var != null) {
            if (this.d0 == null) {
                this.d0 = ts1Var.getText();
            }
            ts1Var.k(str);
            Integer num3 = this.f0;
            if (num3 != null) {
                ts1Var.setTextColor(num3.intValue());
            } else {
                int i4 = ave.v8;
                bwe.W(ts1Var, i4, wueVar);
                ts1Var.setTag(Integer.valueOf(i4));
            }
        } else if (xoVar != null) {
            if (this.d0 == null) {
                this.d0 = xoVar.getText();
            }
            xoVar.c(str, !rf6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                xoVar.setTextColor(num4.intValue());
            } else {
                int i5 = ave.v8;
                bwe.U(xoVar, i5, wueVar);
                xoVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        t9d t9dVar;
        boolean z;
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            this.b0 = 0;
            lqb lqbVar = wu1Var.y8;
            if (lqbVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(lqbVar instanceof lrb) && (!((z = lqbVar instanceof mqb)) || lqbVar.participants_count > 200 || lqbVar.participants == null)) {
                    if (z && lqbVar.participants_count > 200) {
                        this.b0 = lqbVar.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < lqbVar.participants.participants.size(); i2++) {
                    s8d b2 = gg7.w1(i).b2(Long.valueOf(lqbVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (t9dVar = b2.status) != null && ((t9dVar.expires > currentTime || b2.id == zhf.h(i).e()) && b2.status.expires > 10000)) {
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
        rsb rsbVar;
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
        wue wueVar = this.h0;
        boolean[] zArr2 = this.V;
        xo xoVar = this.s;
        ts1 ts1Var = this.r;
        ts1 ts1Var2 = this.h;
        int i10 = this.N;
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            if (wu1Var.k4 == 6) {
                String str = wu1Var.i4.link;
                x51[] x51VarArr = x51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            s8d h = wu1Var.h();
            iqb iqbVar = wu1Var.e;
            if (iif.D(h) && wu1Var.k4 == 0 && wu1Var.getMessagesController().J1().c() >= 3 && (this.y0 || gg7.g1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((iif.D(h) && !z2) || iif.B(h) || ((h != null && h.id == 489000) || ((i = wu1Var.k4) != 0 && i != 8))) && wu1Var.k4 != 3) {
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
                    gg7.g1().edit().putInt("savedmsgschatshint", gg7.g1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = gg7.w1(i10).G1(wu1Var.a(), wu1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (G1 != null && G1.length() != 0 && (!gd2.T(iqbVar) || iqbVar.megagroup)) {
                if (wu1Var.u8() && ts1Var2.getTag() != null) {
                    ts1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ts1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.U.addListener(new n82(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        ts1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = gg7.w1(i10).H1(wu1Var.a(), wu1Var.w4);
                if (H1 != null && H1.intValue() == 5) {
                    charSequence = wx3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = G1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (wu1Var.u8() && !wu1Var.B4) {
                if (ts1Var2.getTag() == null) {
                    ts1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.U;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.U = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ts1Var2, property2, pm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.U.addListener(new n82(this, (byte) 0));
                        this.U.setDuration(180L);
                        this.U.start();
                        return;
                    }
                    ts1Var2.setTranslationY(pm.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = wu1Var.k4;
                if (i11 == 8) {
                    if (wu1Var.m4) {
                        charSequence = rf6.M0(2131752143, null);
                        z4 = false;
                    } else {
                        if (wu1Var.b() == 0) {
                            r5f r5fVar = wu1Var.getMessagesController().m4;
                            long j = -wu1Var.a();
                            if (r5fVar.f(j) && (m = r5fVar.m(j)) != null) {
                                i7 = m.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = rf6.H(',', "Chats", i7);
                            } else {
                                G = rf6.M0(2131752143, null);
                            }
                        } else {
                            fyb g = gg7.w1(i10).m4.g(iqbVar.id, wu1Var.b());
                            if (g != null) {
                                i6 = g.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = rf6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = rf6.a0(null, null, 2131743425, xq4.i(i10, iqbVar, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        px9 J1 = wu1Var.getMessagesController().J1();
                        long o7 = wu1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                ox9 ox9Var = (ox9) arrayList.get(i12);
                                if (ox9Var.a == o7) {
                                    i5 = ox9Var.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = rf6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (wu1Var.B4 && iqbVar != null) {
                            fyb g2 = gg7.w1(i10).m4.g(iqbVar.id, wu1Var.b());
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
                                G = rf6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = iqbVar.title;
                                G = rf6.a0(null, null, 2131743425, objArr2);
                            }
                        } else if (iqbVar != null) {
                            lqb lqbVar = wu1Var.y8;
                            int i13 = this.b0;
                            if (gd2.T(iqbVar)) {
                                if (lqbVar != null && (i2 = lqbVar.participants_count) != 0) {
                                    if (iqbVar.megagroup) {
                                        if (i13 > 1) {
                                            G = zo6.o(rf6.G(i2, "Members", new Object[0]), ", ", rf6.G(Math.min(i13, lqbVar.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = rf6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean E1 = pm.E1();
                                        int i14 = lqbVar.participants_count;
                                        if (E1) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = rf6.S(iArr, i14);
                                        }
                                        if (iqbVar.megagroup) {
                                            G = rf6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = rf6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (iqbVar.megagroup) {
                                    if (lqbVar == null) {
                                        G = rf6.M0(2131748415, null).toLowerCase();
                                    } else if (iqbVar.has_geo) {
                                        G = rf6.M0(2131748248, null).toLowerCase();
                                    } else if (gd2.t0(iqbVar)) {
                                        G = rf6.M0(2131748244, null).toLowerCase();
                                    } else {
                                        G = rf6.M0(2131748247, null).toLowerCase();
                                    }
                                } else if (gd2.t0(iqbVar)) {
                                    G = rf6.M0(2131752247, null).toLowerCase();
                                } else {
                                    G = rf6.M0(2131752258, null).toLowerCase();
                                }
                            } else if (gd2.k0(iqbVar)) {
                                G = rf6.M0(2131742138, null);
                            } else if (gd2.l0(iqbVar)) {
                                G = rf6.M0(2131742144, null);
                            } else {
                                int i15 = iqbVar.participants_count;
                                if (lqbVar != null && (rsbVar = lqbVar.participants) != null) {
                                    i15 = rsbVar.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = zo6.o(rf6.G(i15, "Members", new Object[0]), ", ", rf6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = rf6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (h != null) {
                                s8d b2 = gg7.w1(i10).b2(Long.valueOf(h.id));
                                if (b2 != null) {
                                    h = b2;
                                }
                                if (!iif.B(h)) {
                                    long j2 = h.id;
                                    if (j2 != 489000) {
                                        if (j2 == zhf.h(i10).e()) {
                                            charSequence = z5 ? pm.I2(rf6.M0(2131745421, null), false) : rf6.M0(2131752112, null);
                                        } else {
                                            long j3 = h.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (gg7.O2(h)) {
                                                    charSequence = rf6.M0(2131743738, null);
                                                } else if (h.bot) {
                                                    int i16 = h.bot_active_users;
                                                    charSequence = i16 != 0 ? rf6.H(',', "BotUsers", i16) : iif.e(h);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.i0) {
                                                        zArr = this.W;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = rf6.d0(i10, h, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = rf6.M0(2131745084, null);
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
                i8 = ave.ja;
            } else {
                i8 = ave.v8;
            }
            this.e0 = i8;
            if (this.d0 == null) {
                if (ts1Var != null) {
                    ts1Var.k(charSequence);
                    Integer num = this.f0;
                    if (num == null) {
                        bwe.W(ts1Var, this.e0, wueVar);
                        ts1Var.setTag(Integer.valueOf(this.e0));
                    } else {
                        ts1Var.setTextColor(num.intValue());
                    }
                } else {
                    xoVar.c(charSequence, z, true);
                    Integer num2 = this.f0;
                    if (num2 == null) {
                        bwe.U(xoVar, this.e0, wueVar);
                        xoVar.setTag(Integer.valueOf(this.e0));
                    } else {
                        xoVar.setTextColor(num2.intValue());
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
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            int i = this.N;
            ws7.f(i).b(this, ws7.V1);
            ws7.e().b(this, ws7.r4);
            if (wu1Var.k4 == 3) {
                ws7.f(i).b(this, ws7.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        cn cnVar = this.j0;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = this.k0;
        if (cnVar2 != null) {
            cnVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wu1 wu1Var = this.K;
        if (wu1Var != null) {
            int i = this.N;
            ws7.f(i).n(this, ws7.V1);
            ws7.e().n(this, ws7.r4);
            if (wu1Var.k4 == 3) {
                ws7.f(i).n(this, ws7.m3);
            }
        }
        cn cnVar = this.j0;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.k0;
        if (cnVar2 != null) {
            cnVar2.b();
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
        ts1 ts1Var = this.r;
        if (ts1Var != null) {
            sb.append(ts1Var.getText());
        } else {
            xo xoVar = this.s;
            if (xoVar != null) {
                sb.append(xoVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, rf6.M0(2131747318, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        l82 l82Var = this.e;
        int measuredHeight = ((currentActionBarHeight - l82Var.getMeasuredHeight()) - 2) / 2;
        if (this.O) {
            i5 = pm.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.p0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = pm.M(f) + i6;
        int i7 = this.P + 1;
        int i8 = i6 + 1;
        l82Var.layout(i7, i8, l82Var.getMeasuredWidth() + i7, l82Var.getMeasuredHeight() + i8);
        int i9 = this.P;
        int visibility = l82Var.getVisibility();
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
        int M2 = i9 + pm.M(f2) + this.Q;
        kpa kpaVar = (kpa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ts1 ts1Var = this.h;
        if (visibility2 != 8) {
            ts1Var.layout(M2, (pm.M(1.66f) + i6) - ts1Var.getPaddingTop(), ts1Var.getMeasuredWidth() + M2, ts1Var.getPaddingBottom() + ((pm.M(1.66f) + (ts1Var.getTextHeight() + i6)) - ts1Var.getPaddingTop()));
            if (kpaVar != null) {
                kpaVar.layout(M2, pm.M(1.66f) + i6, kpaVar.getMeasuredWidth() + M2, pm.M(1.66f) + kpaVar.getTextHeight() + i6);
            }
        } else {
            ts1Var.layout(M2, (pm.M(11.0f) + i6) - ts1Var.getPaddingTop(), ts1Var.getMeasuredWidth() + M2, ts1Var.getPaddingBottom() + ((pm.M(11.0f) + (ts1Var.getTextHeight() + i6)) - ts1Var.getPaddingTop()));
            if (kpaVar != null) {
                kpaVar.layout(M2, pm.M(10.0f) + i6, kpaVar.getMeasuredWidth() + M2, pm.M(10.0f) + kpaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(pm.M(29.0f) + this.P, pm.M(27.33f) + i6, imageView.getMeasuredWidth() + pm.M(29.0f) + this.P, imageView.getMeasuredHeight() + pm.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(pm.M(19.333f) + this.P, i6 - pm.M(8.0f), imageView2.getMeasuredWidth() + pm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (i6 - pm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(pm.M(28.0f) + this.P, pm.M(24.0f) + i6, imageView3.getMeasuredWidth() + pm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + pm.M(24.0f) + i6);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(pm.M(28.0f) + this.P, pm.M(24.0f) + i6, imageView4.getMeasuredWidth() + pm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + pm.M(24.0f) + i6);
        }
        ts1 ts1Var2 = this.r;
        if (ts1Var2 != null) {
            ts1Var2.layout(M2, M, ts1Var2.getMeasuredWidth() + M2, ts1Var2.getTextHeight() + M);
        } else {
            xo xoVar = this.s;
            if (xoVar != null) {
                xoVar.layout(M2, M, xoVar.getMeasuredWidth() + M2, xoVar.getTextHeight() + M);
            }
        }
        kpa kpaVar2 = (kpa) this.w.get();
        if (kpaVar2 != null) {
            kpaVar2.layout(M2, M, kpaVar2.getMeasuredWidth() + M2, kpaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        l82 l82Var = this.e;
        int i4 = 0;
        if (l82Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - pm.M(i3 + 16);
        float f3 = this.d;
        l82Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), Integer.MIN_VALUE);
        ts1 ts1Var = this.h;
        ts1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        xo xoVar = this.s;
        ts1 ts1Var2 = this.r;
        if (ts1Var2 != null) {
            ts1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), Integer.MIN_VALUE));
        } else if (xoVar != null) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.S;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.T = i5;
            View view = (kpa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            kpa kpaVar = new kpa(getContext());
            atomicReference.set(kpaVar);
            int i6 = ave.u8;
            wue wueVar = this.h0;
            bwe.W(kpaVar, i6, wueVar);
            if (this.p0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            kpaVar.setTextSizePx(pm.M(f));
            kpaVar.setGravity(3);
            kpaVar.setTypeface(pm.o());
            kpaVar.setLeftDrawableTopPadding(-pm.M(1.3f));
            kpaVar.i(ts1Var.getRightDrawable());
            kpaVar.j(ts1Var.getRightDrawable2());
            kpaVar.setRightDrawableOutside(ts1Var.getRightDrawableOutside());
            kpaVar.setLeftDrawable(ts1Var.getLeftDrawable());
            kpaVar.l(ts1Var.getText(), false);
            ViewPropertyAnimator duration = kpaVar.animate().alpha(0.0f).setDuration(350L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new h82(this, (byte) 0)).start();
            addView(kpaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (kpa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            kpa kpaVar2 = new kpa(getContext());
            atomicReference2.set(kpaVar2);
            int i7 = ave.v8;
            bwe.W(kpaVar2, i7, wueVar);
            kpaVar2.setTag(Integer.valueOf(i7));
            if (this.p0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            kpaVar2.setTextSizePx(pm.M(f2));
            kpaVar2.setGravity(3);
            if (ts1Var2 != null) {
                kpaVar2.l(ts1Var2.getText(), false);
            } else if (xoVar != null) {
                kpaVar2.l(xoVar.getText(), false);
            }
            kpaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).withEndAction(new h82(this, (byte) 1)).start();
            addView(kpaVar2);
            setClipChildren(false);
        }
        kpa kpaVar3 = (kpa) atomicReference.get();
        if (kpaVar3 != null) {
            int i8 = this.T;
            if (l82Var.getVisibility() == 0) {
                i4 = 54;
            }
            kpaVar3.measure(qp8.g(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), Integer.MIN_VALUE));
        }
        this.S = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        a61 a61Var = this.l0;
        h82 h82Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            a61Var.c(true);
            pm.r(h82Var);
            pm.i3(h82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            a61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            pm.r(h82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(iqb iqbVar) {
        float f;
        nd0 nd0Var = this.M;
        nd0Var.o(iqbVar);
        l82 l82Var = this.e;
        if (l82Var != null) {
            l82Var.g(iqbVar, nd0Var);
            if (gd2.c0(iqbVar)) {
                if (iqbVar != null && gg7.w1(zhf.w0).S1().J(-iqbVar.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            l82Var.setRoundRadius(pm.M(f));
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
            ts1 ts1Var = this.r;
            if (ts1Var != null) {
                ts1Var.k(charSequence);
            } else {
                xo xoVar = this.s;
                if (xoVar != null) {
                    xoVar.setText(charSequence);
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

    public void setUserAvatar(s8d s8dVar) {
        k(s8dVar, false);
    }

    @Override
    public final void updateColors() {
        int i;
        x4b x4bVar = this.R;
        wue wueVar = this.h0;
        if (x4bVar != null) {
            x4bVar.b(ave.u0(ave.ja, wueVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = ave.u0(ave.ii, wueVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        cn cnVar = this.k0;
        if (cnVar != null) {
            cnVar.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        cn cnVar2 = this.j0;
        if (cnVar2 != null) {
            cnVar2.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = ave.u0(ave.ii, wueVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = ave.u0(ave.ji, wueVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        ts1 ts1Var = this.h;
        if (ts1Var != null) {
            try {
                if (ts1Var.getRightDrawable2() instanceof by9) {
                    by9 by9Var = (by9) ts1Var.getRightDrawable2();
                    if (by9Var.f == 2) {
                        i = ave.j7;
                    } else {
                        i = ave.v8;
                    }
                    by9Var.b(ave.u0(i, wueVar));
                }
            } catch (Exception e) {
                qe4.g(e, true);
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
    public final void G0(float f, int i) {
    }
}
