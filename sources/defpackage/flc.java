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
public final class flc extends View implements kv7 {
    public static final int R = 0;
    public final e61 E;
    public final RectF F;
    public final tv9 G;
    public final e61 H;
    public final rd0 I;
    public final Drawable J;
    public int K;
    public li7 L;
    public float M;
    public float N;
    public float O;
    public int P;
    public boolean Q;
    public final int a;
    public final rxb b;
    public final uha c;
    public long d;
    public mub e;
    public mub f;
    public mub h;
    public final ArrayList n;
    public elc r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public flc(int i, rxb rxbVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.E = new e61(this);
        this.F = new RectF();
        this.H = new e61(this);
        rd0 rd0Var = new rd0(this, false);
        this.I = rd0Var;
        this.K = -1;
        this.a = i;
        this.b = rxbVar;
        this.c = new uha(rxbVar);
        tv9 V = vxb.V(822083583, 8, 8);
        this.G = V;
        V.setCallback(this);
        rd0Var.p = bm.M(50.0f);
        rd0Var.o = bm.M(13.0f);
        rd0Var.x = false;
        rd0Var.s = bm.M(13.0f);
        rd0Var.h(bm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232251).mutate();
        this.J = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final elc a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.M += bm.M(7.0f);
        }
        elc elcVar = new elc(charSequence, str, z);
        arrayList.add(elcVar);
        this.M += bm.M(14.0f);
        this.w = Math.max(this.w, elcVar.a.c);
        float f = this.x;
        float f2 = elcVar.b.c;
        if (z) {
            i = bm.M(38.0f);
        } else {
            i = 0;
        }
        this.x = Math.max(f, f2 + i);
        return elcVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        int i;
        TLRPC.User X1;
        TLRPC.UserFull Y1;
        float f;
        TL_bots.BotVerification botVerification;
        this.d = j;
        this.N = 0.0f;
        this.M = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i2 = (int) (bm.q.x * 0.95f);
        this.M += bm.M(14.0f);
        mub mubVar = new mub(ri3.k(wkc.t0, j), 14.0f, bm.o());
        this.e = mubVar;
        this.M = mubVar.h() + bm.M(3.0f) + this.M;
        int i3 = this.a;
        if (by2.r(i3).x(j)) {
            i = 2131751760;
        } else {
            i = 2131751759;
        }
        mub mubVar2 = new mub(fi6.M0(i, null), 14.0f, null);
        this.f = mubVar2;
        this.M = mubVar2.h() + bm.M(11.0f) + this.M;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = fi6.M0(2131751756, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = fi6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = fi6.i0(2131751755, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(12.0f));
            a(oy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = fi6.M0(2131751754, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = fi6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = ij7.s1(i3).X1(Long.valueOf(j));
            Y1 = ij7.s1(i3).Y1(j);
        }
        if (Y1 == null && i4 > 0) {
            f = 14.0f;
            ij7.s1(i3).o3(0, ij7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (Y1 != null) {
            li7 P0 = ij7.s1(i3).P0(j);
            this.L = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.r = a(fi6.G(max, "Groups", new Object[0]), fi6.M0(2131751761, null), true);
                int min = Math.min(3, this.L.e.size());
                rd0 rd0Var = this.I;
                rd0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.L.e.size()); i5++) {
                    rd0Var.j(i5, i3, (TLObject) this.L.e.get(i5));
                }
                rd0Var.a(true, true);
            } else {
                this.L = null;
                this.r = null;
            }
        } else {
            this.L = null;
            this.r = null;
        }
        this.s = this.w + bm.M(7.66f) + this.x;
        if (X1 != null && !X1.verified && !klc.C(X1.id)) {
            if (X1.bot_verification_icon != 0) {
                if (Y1 != null && (botVerification = Y1.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.h = new mub(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new bn(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(xa7.h0(botVerification.description, false));
                    mub mubVar3 = new mub(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    mubVar3.a();
                    mubVar3.l(5);
                    Point point = bm.q;
                    mubVar3.o(Math.min(point.x, point.y) * 0.5f);
                    mubVar3.q(this);
                    this.h = mubVar3;
                    this.M = this.h.h() + bm.M(12.0f) + bm.M(15.33f) + this.M;
                } else {
                    this.h = null;
                    this.M += bm.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                ip2 ip2Var = new ip2(2131231131, 0);
                ip2Var.I = 0.55f;
                ip2Var.J = -0.55f;
                ip2Var.r = bm.M(1.0f);
                ip2Var.s = bm.M(-1.0f);
                spannableStringBuilder3.setSpan(ip2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) fi6.M0(2131751757, null));
                this.h = new mub(spannableStringBuilder3, 12.0f, null);
                this.M = this.h.h() + bm.M(12.0f) + bm.M(15.33f) + this.M;
            }
        } else {
            this.h = null;
            this.M += bm.M(f);
        }
        float max2 = Math.max(this.N, this.e.j());
        this.N = max2;
        float max3 = Math.max(max2, this.f.j());
        this.N = max3;
        float max4 = Math.max(max3, this.s);
        this.N = max4;
        this.N = Math.min(max4 + bm.M(32.0f), i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, ij7.s1(i4).B1(this.d));
            }
        } else if (i == ov7.S3 && ((Long) objArr[0]).longValue() == this.d) {
            li7 P0 = ij7.s1(i4).P0(this.d);
            this.L = P0;
            int i5 = P0.g;
            elc elcVar = this.r;
            if (elcVar != null && i5 > 0) {
                elcVar.b = new mub(fi6.G(i5, "Groups", new Object[0]), 12.0f, bm.o());
                int min = Math.min(3, this.L.e.size());
                rd0 rd0Var = this.I;
                rd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.L.e.size()); i6++) {
                    rd0Var.j(i6, i4, (TLObject) this.L.e.get(i6));
                }
                rd0Var.a(true, true);
            } else {
                b(this.d, ij7.s1(i4).B1(this.d));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ov7.f(i).b(this, ov7.G0);
        ov7.f(i).b(this, ov7.S3);
        this.I.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ov7.f(i).n(this, ov7.G0);
        ov7.f(i).n(this, ov7.S3);
        this.I.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        rxb rxbVar = this.b;
        if (vxb.g1(rxbVar)) {
            i = vxb.u0(vxb.za, rxbVar);
        } else {
            i = -1;
        }
        int i2 = i;
        int i3 = this.K;
        Drawable drawable = this.J;
        if (i3 != i2) {
            this.K = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f3 = 2.0f;
        float width = getWidth() / 2.0f;
        RectF rectF = this.y;
        rectF.set((getWidth() - this.N) / 2.0f, (getHeight() - this.M) / 2.0f, (getWidth() + this.N) / 2.0f, (getHeight() + this.M) / 2.0f);
        float a = this.E.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i4 = this.P;
        float x = getX();
        float f4 = this.O;
        uha uhaVar = this.c;
        uhaVar.c(measuredWidth, i4, x, f4);
        float f5 = 16.0f;
        float f6 = 1.0f;
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), uhaVar.b(1.0f, 1));
        float f7 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.M) / 2.0f);
        float y = ds1.y(getHeight(), this.M, 2.0f, 0.0f);
        float f8 = 14.0f;
        canvas.translate(0.0f, bm.M(14.0f));
        float M = y + bm.M(14.0f);
        mub mubVar = this.e;
        mubVar.p = this.N - bm.M(32.0f);
        mubVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + bm.M(3.0f));
        float h = this.e.h() + bm.M(3.0f) + M;
        mub mubVar2 = this.f;
        mubVar2.p = this.N - bm.M(32.0f);
        mubVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.f.h() + bm.M(11.0f));
        float h2 = this.f.h() + bm.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f7, bm.M(7.0f));
                h2 += bm.M(7.0f);
            }
            canvas.save();
            elc elcVar = (elc) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.N / f3)) + bm.M(f5) + this.w;
            float f10 = h2;
            mub mubVar3 = elcVar.a;
            float f11 = f8;
            boolean z2 = elcVar.c;
            float f12 = f5;
            RectF rectF2 = elcVar.d;
            float f13 = f6;
            float f14 = M2 - mubVar3.c;
            float M3 = (width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f);
            mubVar3.p = (M3 - f14) - bm.M(7.66f);
            int i6 = i5;
            mubVar3.c(f14, mubVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f);
            float M5 = (width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f) + elcVar.b.c;
            rd0 rd0Var = this.I;
            if (z2) {
                f = rd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + bm.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, elcVar.b.h() + f10);
            if (this.r == elcVar) {
                RectF rectF3 = this.F;
                rectF3.set(rectF2);
                rectF3.inset(-bm.M(4.0f), -bm.M(f9));
                float a2 = this.H.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), elcVar.b.h() / f9);
                tv9 tv9Var = this.G;
                if (tv9Var != null) {
                    tv9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    tv9Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            mub mubVar4 = elcVar.b;
            mubVar4.p = (((this.N / f9) + width) - bm.M(8.0f)) - M3;
            mubVar4.c(M3, elcVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f) + elcVar.b.c + bm.M(f2), bm.M(f13));
                rd0Var.g(canvas);
                canvas.translate(rd0Var.A + bm.M(f13), bm.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, bm.M(f11));
            h2 = bm.M(f11) + f10;
            i5 = i6 + 1;
            f3 = f9;
            f8 = f11;
            f5 = f12;
            f6 = f13;
            f7 = 0.0f;
        }
        float f15 = f3;
        if (this.h != null) {
            canvas.translate(0.0f, bm.M(12.0f));
            mub mubVar5 = this.h;
            if (mubVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                mubVar5.c(width - (mubVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                mubVar5.p = this.N - bm.M(32.0f);
                mubVar5.c(width - (this.h.j() / f15), this.h.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), a37.e(16.0f, (int) this.M, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        yr1 yr1Var;
        if (this.r != null && this.F.contains(motionEvent.getX(), motionEvent.getY())) {
            z = true;
        } else {
            z = false;
        }
        if (!z && this.y.contains(motionEvent.getX(), motionEvent.getY())) {
            z2 = true;
        } else {
            z2 = false;
        }
        int action = motionEvent.getAction();
        tv9 tv9Var = this.G;
        e61 e61Var = this.H;
        e61 e61Var2 = this.E;
        if (action == 0) {
            e61Var2.c(z2);
            e61Var.c(z);
            tv9Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (e61Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof gw1) && (yr1Var = ((gw1) S).p1) != null) {
                    yr1Var.e(true, false);
                }
            } else if (e61Var.i) {
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.d;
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
            e61Var.c(false);
            e61Var2.c(false);
            tv9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
            e61Var2.c(false);
            tv9Var.setState(new int[0]);
        }
        if (e61Var.i || e61Var2.i) {
            return true;
        }
        return false;
    }

    public void setAnimating(boolean z) {
        this.Q = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.G && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
