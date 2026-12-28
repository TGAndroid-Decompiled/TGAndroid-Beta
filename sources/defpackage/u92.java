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
public class u92 extends FrameLayout implements kc4, uv7, tie {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final xne J;
    public final yv1 K;
    public final eab[] L;
    public final sd0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public eab R;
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
    public final r92 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final nqa g0;
    public final pt1 h;
    public final wie h0;
    public boolean i0;
    public final an j0;
    public final an k0;
    public final l61 l0;
    public final n92 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final pt1 r;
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

    public u92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.wie r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, wie):void");
    }

    private void setTypingAnimation(boolean z) {
        yv1 yv1Var = this.K;
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            int i = 0;
            eab[] eabVarArr = this.L;
            if (z) {
                try {
                    int intValue = gj7.w1(this.N).H1(yv1Var.a(), yv1Var.w4).intValue();
                    eab eabVar = eabVarArr[intValue];
                    if (eabVar != null) {
                        wie wieVar = this.h0;
                        if (intValue == 5) {
                            pt1Var.g(eabVar, "**oo**");
                            eabVarArr[intValue].b(aje.u0(aje.ja, wieVar));
                            pt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            pt1Var.g(null, null);
                            eabVarArr[intValue].b(aje.u0(aje.ja, wieVar));
                            pt1Var.setLeftDrawable(eabVarArr[intValue]);
                        }
                        this.R = eabVarArr[intValue];
                        while (i < eabVarArr.length) {
                            eab eabVar2 = eabVarArr[i];
                            if (eabVar2 != null) {
                                if (i == intValue) {
                                    eabVar2.d();
                                } else {
                                    eabVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
            this.R = null;
            pt1Var.setLeftDrawable((Drawable) null);
            pt1Var.g(null, null);
            while (i < eabVarArr.length) {
                eab eabVar3 = eabVarArr[i];
                if (eabVar3 != null) {
                    eabVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
        qzc qzcVar;
        int M;
        float f;
        int i;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            qzc i2 = yv1Var.i();
            tub tubVar = yv1Var.e;
            if (yv1Var.k4 == 3) {
                long o7 = yv1Var.o7();
                if (o7 >= 0) {
                    qzcVar = yv1Var.getMessagesController().b2(Long.valueOf(o7));
                    tubVar = null;
                } else {
                    tubVar = yv1Var.getMessagesController().O0(Long.valueOf(-o7));
                    qzcVar = null;
                }
            } else {
                qzcVar = i2;
            }
            sd0 sd0Var = this.M;
            r92 r92Var = this.e;
            if (qzcVar != null) {
                sd0Var.p(qzcVar);
                if (n6f.B(qzcVar)) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(12);
                    if (r92Var != null) {
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.m(null, null, sd0Var, qzcVar);
                    }
                } else if (n6f.u(qzcVar)) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(21);
                    if (r92Var != null) {
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.m(null, null, sd0Var, qzcVar);
                    }
                } else if (n6f.D(qzcVar) && yv1Var.k4 == 3) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(22);
                    if (r92Var != null) {
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.m(null, null, sd0Var, qzcVar);
                    }
                } else if (n6f.D(qzcVar)) {
                    sd0Var.p = 0.8f;
                    sd0Var.f(1);
                    if (r92Var != null) {
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.m(null, null, sd0Var, qzcVar);
                    }
                } else {
                    sd0Var.p = 1.0f;
                    if (r92Var != null) {
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.a.T(qzcVar, sd0Var, null, true, 3, false);
                    }
                }
            } else if (pe2.p0(tubVar)) {
                long b = yv1Var.b();
                int i3 = this.N;
                if (pe2.A(i3, tubVar, 24) && b != 0) {
                    if (i > 0) {
                        qzc b2 = yv1Var.getMessagesController().b2(Long.valueOf(b));
                        sd0Var.p(b2);
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.g(b2, sd0Var);
                    } else {
                        tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-b));
                        sd0Var.o(O0);
                        r92Var.setAnimatedEmojiDrawable(null);
                        r92Var.g(O0, sd0Var);
                    }
                } else {
                    r92Var.setAnimatedEmojiDrawable(null);
                    kt4.n(i3, tubVar, sd0Var, r92Var);
                }
                r92Var.setRoundRadius(nm.M(21.0f));
            } else if (tubVar != null) {
                sd0Var.p = 1.0f;
                sd0Var.o(tubVar);
                if (r92Var != null) {
                    r92Var.setAnimatedEmojiDrawable(null);
                    r92Var.g(tubVar, sd0Var);
                    if (tubVar.forum) {
                        if (gj7.w1(b6f.w0).S1().J(-tubVar.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = nm.M(f);
                    } else {
                        M = nm.M(21.0f);
                    }
                    r92Var.setRoundRadius(M);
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
        anVar.k(Integer.valueOf(aje.u0(aje.ii, this.h0)));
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
        if (i == yv7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
            }
        } else if (i == yv7.r4) {
            pt1 pt1Var = this.h;
            if (pt1Var != null) {
                pt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == yv7.m3) {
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
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - nm.O(0.33f), imageView.getScaleX() * nm.O(12.0f), aje.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * nm.O(7.66f), aje.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        xne xneVar = this.J;
        if (xneVar != null) {
            boolean z2 = this.q0;
            if (i == 0 && !this.a0) {
                return;
            }
            fo0 fo0Var = this.a;
            if (!z2) {
                fo0Var.a(true, z);
                xneVar.b(i);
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

    public nqa getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            return pt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            return pt1Var;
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

    public hua getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        pt1 pt1Var = this.h;
        if (pt1Var != null) {
            f = Math.max(0.0f, pt1Var.getExactWidthIncludeDrawables());
        }
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            f = Math.max(f, pt1Var2.getExactWidthIncludeDrawables());
        }
        r92 r92Var = this.e;
        if (r92Var != null && r92Var.getVisibility() == 0) {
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
            charSequence = nz3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232831).mutate();
                this.w0 = mutate;
                int i4 = aje.ii;
                wie wieVar = this.h0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cke.x(this, mutate, i4, wieVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232832).mutate();
                this.x0 = mutate2;
                cke.x(this, mutate2, aje.ji, this.h0, mode);
                this.h.j(new vo2(this.w0, this.x0));
                this.r0 = true;
                this.u0 = ki6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof e2a) {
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
            if (!(this.h.getRightDrawable2() instanceof e2a) || ((e2a) this.h.getRightDrawable2()).f != i) {
                e2a e2aVar = new e2a(i);
                if (i == 2) {
                    i2 = aje.j7;
                } else {
                    i2 = aje.v8;
                }
                e2aVar.b(aje.u0(i2, this.h0));
                this.h.j(e2aVar);
                if (i == 2) {
                    i3 = 2131744799;
                } else {
                    i3 = 2131745424;
                }
                this.u0 = ki6.M0(i3, null);
                this.r0 = true;
            }
        }
        if (!z5 && fj3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.t0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof bn) && (((bn) this.h.getRightDrawable()).a instanceof cn)) {
                ((cn) ((bn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fj3.f(emojiStatus) != 0) {
                this.j0.j(fj3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232322).mutate();
                this.v0 = mutate3;
                cke.x(this, mutate3, aje.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(aje.u0(aje.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = ki6.M0(2131754797, null);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(z6);
        }
    }

    public final void i(int i, int i2) {
        pt1 pt1Var = this.h;
        cke.q(pt1Var);
        pt1 pt1Var2 = this.r;
        cke.q(pt1Var2);
        pt1Var.setTextColor(i);
        pt1Var2.setTextColor(i2);
        pt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        pt1 pt1Var = this.h;
        pt1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = ki6.M0(2131747466, null);
            } else {
                this.u0 = null;
            }
            pt1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(qzc qzcVar, boolean z) {
        sd0 sd0Var = this.M;
        sd0Var.p(qzcVar);
        boolean B = n6f.B(qzcVar);
        r92 r92Var = this.e;
        if (B) {
            sd0Var.f(12);
            sd0Var.p = 0.8f;
            if (r92Var != null) {
                r92Var.m(null, null, sd0Var, qzcVar);
            }
        } else if (n6f.u(qzcVar)) {
            sd0Var.f(21);
            sd0Var.p = 0.8f;
            if (r92Var != null) {
                r92Var.m(null, null, sd0Var, qzcVar);
            }
        } else if (n6f.D(qzcVar) && !z) {
            sd0Var.f(1);
            sd0Var.p = 0.8f;
            if (r92Var != null) {
                r92Var.m(null, null, sd0Var, qzcVar);
            }
        } else {
            sd0Var.p = 1.0f;
            if (r92Var != null) {
                r92Var.g(qzcVar, sd0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.c0;
        if (i == 2) {
            str = ki6.M0(2131742657, null);
        } else if (i == 1) {
            str = ki6.M0(2131751732, null);
        } else if (i == 5) {
            str = ki6.M0(2131743259, null);
        } else if (i == 4) {
            str = ki6.M0(2131751730, null);
        } else {
            str = null;
        }
        wie wieVar = this.h0;
        vo voVar = this.s;
        pt1 pt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (pt1Var != null) {
                    pt1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        pt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            cke.W(pt1Var, i2, wieVar);
                            pt1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (voVar != null) {
                    voVar.c(charSequence, !ki6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        voVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            cke.U(voVar, i3, wieVar);
                            voVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (pt1Var != null) {
            if (this.d0 == null) {
                this.d0 = pt1Var.getText();
            }
            pt1Var.k(str);
            Integer num3 = this.f0;
            if (num3 != null) {
                pt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = aje.v8;
                cke.W(pt1Var, i4, wieVar);
                pt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (voVar != null) {
            if (this.d0 == null) {
                this.d0 = voVar.getText();
            }
            voVar.c(str, !ki6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                voVar.setTextColor(num4.intValue());
            } else {
                int i5 = aje.v8;
                cke.U(voVar, i5, wieVar);
                voVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        n0d n0dVar;
        boolean z;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            this.b0 = 0;
            vub vubVar = yv1Var.y8;
            if (vubVar != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(vubVar instanceof qvb) && (!((z = vubVar instanceof wub)) || vubVar.participants_count > 200 || vubVar.participants == null)) {
                    if (z && vubVar.participants_count > 200) {
                        this.b0 = vubVar.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < vubVar.participants.participants.size(); i2++) {
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(vubVar.participants.participants.get(i2).user_id));
                    if (b2 != null && (n0dVar = b2.status) != null && ((n0dVar.expires > currentTime || b2.id == b6f.h(i).e()) && b2.status.expires > 10000)) {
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
        lwb lwbVar;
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
        wie wieVar = this.h0;
        boolean[] zArr2 = this.V;
        vo voVar = this.s;
        pt1 pt1Var = this.r;
        pt1 pt1Var2 = this.h;
        int i10 = this.N;
        yv1 yv1Var = this.K;
        if (yv1Var != null) {
            if (yv1Var.k4 == 6) {
                String str = yv1Var.i4.link;
                i61[] i61VarArr = i61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            qzc i11 = yv1Var.i();
            tub tubVar = yv1Var.e;
            if (n6f.D(i11) && yv1Var.k4 == 0 && yv1Var.getMessagesController().J1().c() >= 3 && (this.y0 || gj7.g1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((n6f.D(i11) && !z2) || n6f.B(i11) || ((i11 != null && i11.id == 489000) || ((i = yv1Var.k4) != 0 && i != 8))) && yv1Var.k4 != 3) {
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
                    gj7.g1().edit().putInt("savedmsgschatshint", gj7.g1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = gj7.w1(i10).G1(yv1Var.a(), yv1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (G1 != null && G1.length() != 0 && (!pe2.T(tubVar) || tubVar.megagroup)) {
                if (yv1Var.u8() && pt1Var2.getTag() != null) {
                    pt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.U.addListener(new t92(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        pt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = gj7.w1(i10).H1(yv1Var.a(), yv1Var.w4);
                if (H1 != null && H1.intValue() == 5) {
                    charSequence = nz3.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = G1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (yv1Var.u8() && !yv1Var.B4) {
                if (pt1Var2.getTag() == null) {
                    pt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.U;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.U = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(pt1Var2, property2, nm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.U.addListener(new t92(this, (byte) 0));
                        this.U.setDuration(180L);
                        this.U.start();
                        return;
                    }
                    pt1Var2.setTranslationY(nm.M(9.7f));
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
                        charSequence = ki6.M0(2131752143, null);
                        z4 = false;
                    } else {
                        if (yv1Var.b() == 0) {
                            tte tteVar = yv1Var.getMessagesController().m4;
                            long j = -yv1Var.a();
                            if (tteVar.f(j) && (m = tteVar.m(j)) != null) {
                                i7 = m.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = ki6.H(',', "Chats", i7);
                            } else {
                                G = ki6.M0(2131752143, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic g = gj7.w1(i10).m4.g(tubVar.id, yv1Var.b());
                            if (g != null) {
                                i6 = g.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = ki6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = ki6.a0(null, null, 2131743461, kt4.i(i10, tubVar, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        s1a J1 = yv1Var.getMessagesController().J1();
                        long o7 = yv1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                r1a r1aVar = (r1a) arrayList.get(i13);
                                if (r1aVar.a == o7) {
                                    i5 = r1aVar.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = ki6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (yv1Var.B4 && tubVar != null) {
                            TLRPC.TL_forumTopic g2 = gj7.w1(i10).m4.g(tubVar.id, yv1Var.b());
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
                                G = ki6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = tubVar.title;
                                G = ki6.a0(null, null, 2131743461, objArr2);
                            }
                        } else if (tubVar != null) {
                            vub vubVar = yv1Var.y8;
                            int i14 = this.b0;
                            if (pe2.T(tubVar)) {
                                if (vubVar != null && (i2 = vubVar.participants_count) != 0) {
                                    if (tubVar.megagroup) {
                                        if (i14 > 1) {
                                            G = ss6.o(ki6.G(i2, "Members", new Object[0]), ", ", ki6.G(Math.min(i14, vubVar.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = ki6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean E1 = nm.E1();
                                        int i15 = vubVar.participants_count;
                                        if (E1) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = ki6.S(iArr, i15);
                                        }
                                        if (tubVar.megagroup) {
                                            G = ki6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = ki6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (tubVar.megagroup) {
                                    if (vubVar == null) {
                                        G = ki6.M0(2131748418, null).toLowerCase();
                                    } else if (tubVar.has_geo) {
                                        G = ki6.M0(2131748281, null).toLowerCase();
                                    } else if (pe2.t0(tubVar)) {
                                        G = ki6.M0(2131748277, null).toLowerCase();
                                    } else {
                                        G = ki6.M0(2131748280, null).toLowerCase();
                                    }
                                } else if (pe2.t0(tubVar)) {
                                    G = ki6.M0(2131752247, null).toLowerCase();
                                } else {
                                    G = ki6.M0(2131752258, null).toLowerCase();
                                }
                            } else if (pe2.k0(tubVar)) {
                                G = ki6.M0(2131742175, null);
                            } else if (pe2.l0(tubVar)) {
                                G = ki6.M0(2131742181, null);
                            } else {
                                int i16 = tubVar.participants_count;
                                if (vubVar != null && (lwbVar = vubVar.participants) != null) {
                                    i16 = lwbVar.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = ss6.o(ki6.G(i16, "Members", new Object[0]), ", ", ki6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = ki6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                qzc b2 = gj7.w1(i10).b2(Long.valueOf(i11.id));
                                if (b2 != null) {
                                    i11 = b2;
                                }
                                if (!n6f.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == b6f.h(i10).e()) {
                                            charSequence = z5 ? nm.I2(ki6.M0(2131745454, null), false) : ki6.M0(2131752112, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (gj7.O2(i11)) {
                                                    charSequence = ki6.M0(2131743774, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? ki6.H(',', "BotUsers", i17) : n6f.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.i0) {
                                                        zArr = this.W;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = ki6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = ki6.M0(2131745117, null);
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
                i8 = aje.ja;
            } else {
                i8 = aje.v8;
            }
            this.e0 = i8;
            if (this.d0 == null) {
                if (pt1Var != null) {
                    pt1Var.k(charSequence);
                    Integer num = this.f0;
                    if (num == null) {
                        cke.W(pt1Var, this.e0, wieVar);
                        pt1Var.setTag(Integer.valueOf(this.e0));
                    } else {
                        pt1Var.setTextColor(num.intValue());
                    }
                } else {
                    voVar.c(charSequence, z, true);
                    Integer num2 = this.f0;
                    if (num2 == null) {
                        cke.U(voVar, this.e0, wieVar);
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
            yv7.f(i).b(this, yv7.V1);
            yv7.e().b(this, yv7.r4);
            if (yv1Var.k4 == 3) {
                yv7.f(i).b(this, yv7.m3);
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
            yv7.f(i).n(this, yv7.V1);
            yv7.e().n(this, yv7.r4);
            if (yv1Var.k4 == 3) {
                yv7.f(i).n(this, yv7.m3);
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
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            sb.append(pt1Var.getText());
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                sb.append(voVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131747351, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        r92 r92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - r92Var.getMeasuredHeight()) - 2) / 2;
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
        r92Var.layout(i7, i8, r92Var.getMeasuredWidth() + i7, r92Var.getMeasuredHeight() + i8);
        int i9 = this.P;
        int visibility = r92Var.getVisibility();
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
        hua huaVar = (hua) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        pt1 pt1Var = this.h;
        if (visibility2 != 8) {
            pt1Var.layout(M2, (nm.M(1.66f) + i6) - pt1Var.getPaddingTop(), pt1Var.getMeasuredWidth() + M2, pt1Var.getPaddingBottom() + ((nm.M(1.66f) + (pt1Var.getTextHeight() + i6)) - pt1Var.getPaddingTop()));
            if (huaVar != null) {
                huaVar.layout(M2, nm.M(1.66f) + i6, huaVar.getMeasuredWidth() + M2, nm.M(1.66f) + huaVar.getTextHeight() + i6);
            }
        } else {
            pt1Var.layout(M2, (nm.M(11.0f) + i6) - pt1Var.getPaddingTop(), pt1Var.getMeasuredWidth() + M2, pt1Var.getPaddingBottom() + ((nm.M(11.0f) + (pt1Var.getTextHeight() + i6)) - pt1Var.getPaddingTop()));
            if (huaVar != null) {
                huaVar.layout(M2, nm.M(10.0f) + i6, huaVar.getMeasuredWidth() + M2, nm.M(10.0f) + huaVar.getTextHeight() + i6);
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
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            pt1Var2.layout(M2, M, pt1Var2.getMeasuredWidth() + M2, pt1Var2.getTextHeight() + M);
        } else {
            vo voVar = this.s;
            if (voVar != null) {
                voVar.layout(M2, M, voVar.getMeasuredWidth() + M2, voVar.getTextHeight() + M);
            }
        }
        hua huaVar2 = (hua) this.w.get();
        if (huaVar2 != null) {
            huaVar2.layout(M2, M, huaVar2.getMeasuredWidth() + M2, huaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        r92 r92Var = this.e;
        int i4 = 0;
        if (r92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - nm.M(i3 + 16);
        float f3 = this.d;
        r92Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), Integer.MIN_VALUE);
        pt1 pt1Var = this.h;
        pt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        vo voVar = this.s;
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            pt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), Integer.MIN_VALUE));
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
            View view = (hua) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            hua huaVar = new hua(getContext());
            atomicReference.set(huaVar);
            int i6 = aje.u8;
            wie wieVar = this.h0;
            cke.W(huaVar, i6, wieVar);
            if (this.p0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            huaVar.setTextSizePx(nm.M(f));
            huaVar.setGravity(3);
            huaVar.setTypeface(nm.o());
            huaVar.setLeftDrawableTopPadding(-nm.M(1.3f));
            huaVar.i(pt1Var.getRightDrawable());
            huaVar.j(pt1Var.getRightDrawable2());
            huaVar.setRightDrawableOutside(pt1Var.getRightDrawableOutside());
            huaVar.setLeftDrawable(pt1Var.getLeftDrawable());
            huaVar.l(pt1Var.getText(), false);
            ViewPropertyAnimator duration = huaVar.animate().alpha(0.0f).setDuration(350L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).withEndAction(new n92(this, (byte) 0)).start();
            addView(huaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (hua) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            hua huaVar2 = new hua(getContext());
            atomicReference2.set(huaVar2);
            int i7 = aje.v8;
            cke.W(huaVar2, i7, wieVar);
            huaVar2.setTag(Integer.valueOf(i7));
            if (this.p0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            huaVar2.setTextSizePx(nm.M(f2));
            huaVar2.setGravity(3);
            if (pt1Var2 != null) {
                huaVar2.l(pt1Var2.getText(), false);
            } else if (voVar != null) {
                huaVar2.l(voVar.getText(), false);
            }
            huaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).withEndAction(new n92(this, (byte) 1)).start();
            addView(huaVar2);
            setClipChildren(false);
        }
        hua huaVar3 = (hua) atomicReference.get();
        if (huaVar3 != null) {
            int i8 = this.T;
            if (r92Var.getVisibility() == 0) {
                i4 = 54;
            }
            huaVar3.measure(vs8.g(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), Integer.MIN_VALUE));
        }
        this.S = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        l61 l61Var = this.l0;
        n92 n92Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            l61Var.c(true);
            nm.r(n92Var);
            nm.i3(n92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            l61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            nm.r(n92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(tub tubVar) {
        float f;
        sd0 sd0Var = this.M;
        sd0Var.o(tubVar);
        r92 r92Var = this.e;
        if (r92Var != null) {
            r92Var.g(tubVar, sd0Var);
            if (pe2.c0(tubVar)) {
                if (tubVar != null && gj7.w1(b6f.w0).S1().J(-tubVar.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            r92Var.setRoundRadius(nm.M(f));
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
            pt1 pt1Var = this.r;
            if (pt1Var != null) {
                pt1Var.k(charSequence);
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

    public void setUserAvatar(qzc qzcVar) {
        k(qzcVar, false);
    }

    @Override
    public final void updateColors() {
        int i;
        eab eabVar = this.R;
        wie wieVar = this.h0;
        if (eabVar != null) {
            eabVar.b(aje.u0(aje.ja, wieVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = aje.u0(aje.ii, wieVar);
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
            anVar.k(Integer.valueOf(aje.u0(aje.ii, wieVar)));
        }
        an anVar2 = this.j0;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(aje.u0(aje.ii, wieVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = aje.u0(aje.ii, wieVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = aje.u0(aje.ji, wieVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        pt1 pt1Var = this.h;
        if (pt1Var != null) {
            try {
                if (pt1Var.getRightDrawable2() instanceof e2a) {
                    e2a e2aVar = (e2a) pt1Var.getRightDrawable2();
                    if (e2aVar.f == 2) {
                        i = aje.j7;
                    } else {
                        i = aje.v8;
                    }
                    e2aVar.b(aje.u0(i, wieVar));
                }
            } catch (Exception e) {
                tg4.g(e, true);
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
    public final void a0(float f, int i) {
    }
}
