package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class iec extends View implements kp7 {
    public static final int Q = 0;
    public final RectF E;
    public final hg0 F;
    public final v51 G;
    public final id0 H;
    public final Drawable I;
    public int J;
    public ce7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final wqb b;
    public long c;
    public qnb d;
    public qnb e;
    public qnb f;
    public final ArrayList h;
    public hec n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final v51 y;

    public iec(int i, wqb wqbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new v51(this);
        this.E = new RectF();
        this.G = new v51(this);
        id0 id0Var = new id0(this, false);
        this.H = id0Var;
        this.J = -1;
        this.a = i;
        this.b = wqbVar;
        hg0 Y = brb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        id0Var.p = hm.L(50.0f);
        id0Var.o = hm.L(13.0f);
        id0Var.x = false;
        id0Var.s = hm.L(13.0f);
        id0Var.h(hm.L(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232247).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final hec a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += hm.L(7.0f);
        }
        hec hecVar = new hec(charSequence, str, z);
        arrayList.add(hecVar);
        this.L += hm.L(14.0f);
        this.s = Math.max(this.s, hecVar.a.c);
        float f = this.w;
        float f2 = hecVar.b.c;
        if (z) {
            i = hm.L(38.0f);
        } else {
            i = 0;
        }
        this.w = Math.max(f, f2 + i);
        return hecVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        int i;
        TLRPC.User Y1;
        TLRPC.UserFull Z1;
        float f;
        TL_bots.BotVerification botVerification;
        this.c = j;
        this.M = 0.0f;
        this.L = 0.0f;
        this.s = 0.0f;
        this.w = 0.0f;
        this.h.clear();
        int i2 = (int) (hm.q.x * 0.95f);
        this.L += hm.L(14.0f);
        qnb qnbVar = new qnb(fh3.k(aec.t0, j), 14.0f, hm.o());
        this.d = qnbVar;
        this.L = qnbVar.h() + hm.L(3.0f) + this.L;
        int i3 = this.a;
        if (rw2.r(i3).x(j)) {
            i = 2131751734;
        } else {
            i = 2131751733;
        }
        qnb qnbVar2 = new qnb(nd6.M0(i, null), 14.0f, null);
        this.e = qnbVar2;
        this.L = qnbVar2.h() + hm.L(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = nd6.M0(2131751730, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = nd6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = nd6.i0(2131751729, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(hm.L(12.0f));
            a(uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = nd6.M0(2131751728, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = nd6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            Y1 = null;
            Z1 = null;
        } else {
            Y1 = ye7.t1(i3).Y1(Long.valueOf(j));
            Z1 = ye7.t1(i3).Z1(j);
        }
        if (Z1 == null && i4 > 0) {
            f = 14.0f;
            ye7.t1(i3).p3(0, ye7.t1(i3).Y1(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (Z1 != null) {
            ce7 Q0 = ye7.t1(i3).Q0(j);
            this.K = Q0;
            int max = Math.max(Z1.common_chats_count, Q0.g);
            if (max > 0) {
                this.n = a(nd6.G(max, "Groups", new Object[0]), nd6.M0(2131751735, null), true);
                int min = Math.min(3, this.K.e.size());
                id0 id0Var = this.H;
                id0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.K.e.size()); i5++) {
                    id0Var.j(i5, i3, (TLObject) this.K.e.get(i5));
                }
                id0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + hm.L(7.66f) + this.w;
        if (Y1 != null && !Y1.verified && !nec.C(Y1.id)) {
            if (Y1.bot_verification_icon != 0) {
                if (Z1 != null && (botVerification = Z1.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.f = new qnb(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new hn(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(s67.h0(botVerification.description, false));
                    qnb qnbVar3 = new qnb(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    qnbVar3.a();
                    qnbVar3.l(5);
                    Point point = hm.q;
                    qnbVar3.o(Math.min(point.x, point.y) * 0.5f);
                    qnbVar3.q(this);
                    this.f = qnbVar3;
                    this.L = this.f.h() + hm.L(12.0f) + hm.L(15.33f) + this.L;
                } else {
                    this.f = null;
                    this.L += hm.L(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                do2 do2Var = new do2(2131231129, 0);
                do2Var.I = 0.55f;
                do2Var.J = -0.55f;
                do2Var.r = hm.L(1.0f);
                do2Var.s = hm.L(-1.0f);
                spannableStringBuilder3.setSpan(do2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) nd6.M0(2131751731, null));
                this.f = new qnb(spannableStringBuilder3, 12.0f, null);
                this.L = this.f.h() + hm.L(12.0f) + hm.L(15.33f) + this.L;
            }
        } else {
            this.f = null;
            this.L += hm.L(f);
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + hm.L(32.0f), i2);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.E0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, ye7.t1(i4).C1(this.c));
            }
        } else if (i == op7.Q3 && ((Long) objArr[0]).longValue() == this.c) {
            ce7 Q0 = ye7.t1(i4).Q0(this.c);
            this.K = Q0;
            int i5 = Q0.g;
            hec hecVar = this.n;
            if (hecVar != null && i5 > 0) {
                hecVar.b = new qnb(nd6.G(i5, "Groups", new Object[0]), 12.0f, hm.o());
                int min = Math.min(3, this.K.e.size());
                id0 id0Var = this.H;
                id0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    id0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                id0Var.a(true, true);
            } else {
                b(this.c, ye7.t1(i4).C1(this.c));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        op7.f(i).b(this, op7.E0);
        op7.f(i).b(this, op7.Q3);
        this.H.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        op7.f(i).n(this, op7.E0);
        op7.f(i).n(this, op7.Q3);
        this.H.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean b1;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        wqb wqbVar = this.b;
        if (brb.g1(wqbVar)) {
            i = brb.v0(brb.Fa, wqbVar);
        } else {
            i = -1;
        }
        int i2 = i;
        int i3 = this.J;
        Drawable drawable = this.I;
        if (i3 != i2) {
            this.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f3 = 2.0f;
        float width = getWidth() / 2.0f;
        RectF rectF = this.x;
        rectF.set((getWidth() - this.M) / 2.0f, (getHeight() - this.L) / 2.0f, (getWidth() + this.M) / 2.0f, (getHeight() + this.L) / 2.0f);
        float a = this.y.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i4 = this.O;
        float x = getX();
        float f4 = this.N;
        if (wqbVar != null) {
            wqbVar.b(x, f4, measuredWidth, i4);
        } else {
            brb.q(x, f4, measuredWidth, i4);
        }
        float f5 = 16.0f;
        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.U0("paintChatActionBackground", wqbVar));
        if (wqbVar != null) {
            b1 = wqbVar.g();
        } else {
            b1 = brb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.U0("paintChatActionBackgroundDarken", wqbVar));
        }
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float z2 = bq1.z(getHeight(), this.L, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, hm.L(14.0f));
        float L = z2 + hm.L(14.0f);
        qnb qnbVar = this.d;
        float f8 = 32.0f;
        qnbVar.p = this.M - hm.L(32.0f);
        qnbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.d.h() + hm.L(3.0f));
        float h = L + this.d.h() + hm.L(3.0f);
        qnb qnbVar2 = this.e;
        qnbVar2.p = this.M - hm.L(32.0f);
        qnbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + hm.L(11.0f));
        float h2 = this.e.h() + hm.L(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f6, hm.L(7.0f));
                h2 += hm.L(7.0f);
            }
            canvas.save();
            hec hecVar = (hec) arrayList.get(i5);
            float f9 = f3;
            float L2 = (width - (this.M / f3)) + hm.L(f5) + this.s;
            float f10 = h2;
            qnb qnbVar3 = hecVar.a;
            float f11 = f5;
            boolean z3 = hecVar.c;
            float f12 = f7;
            RectF rectF2 = hecVar.d;
            float f13 = f8;
            float f14 = L2 - qnbVar3.c;
            float L3 = (width - (this.M / f9)) + hm.L(f11) + this.s + hm.L(7.66f);
            qnbVar3.p = (L3 - f14) - hm.L(7.66f);
            int i6 = i5;
            qnbVar3.c(f14, qnbVar3.h() / f9, 0.7f, i2, canvas);
            float L4 = (width - (this.M / f9)) + hm.L(f11) + this.s + hm.L(7.66f);
            float L5 = (width - (this.M / f9)) + hm.L(f11) + this.s + hm.L(7.66f) + hecVar.b.c;
            id0 id0Var = this.H;
            if (z3) {
                f = id0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + hm.L(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(L4, f10, L5 + f, hecVar.b.h() + f10);
            if (this.n == hecVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-hm.L(4.0f), -hm.L(f9));
                float a2 = this.G.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), hecVar.b.h() / f9);
                hg0 hg0Var = this.F;
                if (hg0Var != null) {
                    hg0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    hg0Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            qnb qnbVar4 = hecVar.b;
            qnbVar4.p = (((this.M / f9) + width) - hm.L(8.0f)) - L3;
            qnbVar4.c(L3, hecVar.b.h() / f9, 1.0f, i2, canvas);
            if (z3) {
                canvas.save();
                canvas.translate((width - (this.M / f9)) + hm.L(f11) + this.s + hm.L(7.66f) + hecVar.b.c + hm.L(f2), hm.L(1.0f));
                id0Var.g(canvas);
                canvas.translate(id0Var.A + hm.L(1.0f), hm.L(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, hm.L(f12));
            h2 = hm.L(f12) + f10;
            i5 = i6 + 1;
            f3 = f9;
            f5 = f11;
            f7 = f12;
            f8 = f13;
            f6 = 0.0f;
        }
        float f15 = f3;
        float f16 = f8;
        if (this.f != null) {
            canvas.translate(0.0f, hm.L(12.0f));
            qnb qnbVar5 = this.f;
            if (qnbVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                qnbVar5.c(width - (qnbVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                qnbVar5.p = this.M - hm.L(f16);
                qnbVar5.c(width - (this.f.j() / f15), this.f.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ow6.e(16.0f, (int) this.L, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        qr1 qr1Var;
        if (this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY())) {
            z = true;
        } else {
            z = false;
        }
        if (!z && this.x.contains(motionEvent.getX(), motionEvent.getY())) {
            z2 = true;
        } else {
            z2 = false;
        }
        int action = motionEvent.getAction();
        hg0 hg0Var = this.F;
        v51 v51Var = this.G;
        v51 v51Var2 = this.y;
        if (action == 0) {
            v51Var2.c(z2);
            v51Var.c(z);
            hg0Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (v51Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof zv1) && (qr1Var = ((zv1) S).p1) != null) {
                    qr1Var.e(true, false);
                }
            } else if (v51Var.i) {
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.c;
                    if (j >= 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putBoolean("open_common", true);
                    S2.presentFragment(new ProfileActivity(bundle, null));
                }
                invalidate();
            }
            v51Var.c(false);
            v51Var2.c(false);
            hg0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            v51Var.c(false);
            v51Var2.c(false);
            hg0Var.setState(new int[0]);
        }
        if (v51Var.i || v51Var2.i) {
            return true;
        }
        return false;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.F && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
