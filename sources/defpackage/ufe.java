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
public final class ufe extends View implements a38 {
    public static final int U = 0;
    public final p71 H;
    public final RectF I;
    public final e4a J;
    public final p71 K;
    public final af0 L;
    public final Drawable M;
    public int N;
    public op7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final krd b;
    public final gra c;
    public long d;
    public eod e;
    public eod f;
    public eod h;
    public final ArrayList n;
    public tfe r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public ufe(int i, krd krdVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new p71(this);
        this.I = new RectF();
        this.K = new p71(this);
        af0 af0Var = new af0(this, false);
        this.L = af0Var;
        this.N = -1;
        this.a = i;
        this.b = krdVar;
        this.c = new gra(krdVar);
        e4a W = ord.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        af0Var.p = an.M(50.0f);
        af0Var.o = an.M(13.0f);
        af0Var.x = false;
        af0Var.s = an.M(13.0f);
        af0Var.h(an.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232256).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final tfe a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += an.M(7.0f);
        }
        tfe tfeVar = new tfe(charSequence, str, z);
        arrayList.add(tfeVar);
        this.P += an.M(14.0f);
        this.w = Math.max(this.w, tfeVar.a.c);
        float f = this.x;
        float f2 = tfeVar.b.c;
        if (z) {
            i = an.M(38.0f);
        } else {
            i = 0;
        }
        this.x = Math.max(f, f2 + i);
        return tfeVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        int i;
        TLRPC.User b2;
        TLRPC.UserFull c2;
        float f;
        TL_bots.BotVerification botVerification;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i2 = (int) (an.q.x * 0.95f);
        this.P += an.M(14.0f);
        eod eodVar = new eod(dm3.k(mfe.w0, j), 14.0f, an.o());
        this.e = eodVar;
        this.P = eodVar.h() + an.M(3.0f) + this.P;
        int i3 = this.a;
        if (b03.r(i3).x(j)) {
            i = 2131751724;
        } else {
            i = 2131751723;
        }
        eod eodVar2 = new eod(qo6.M0(i, null), 14.0f, null);
        this.f = eodVar2;
        this.P = eodVar2.h() + an.M(11.0f) + this.P;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = qo6.M0(2131751720, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = qo6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = qo6.i0(2131751719, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(an.M(12.0f));
            a(p24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = qo6.M0(2131751718, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = qo6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            b2 = null;
            c2 = null;
        } else {
            b2 = kq7.w1(i3).b2(Long.valueOf(j));
            c2 = kq7.w1(i3).c2(j);
        }
        if (c2 == null && i4 > 0) {
            f = 14.0f;
            kq7.w1(i3).t3(0, kq7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (c2 != null) {
            op7 R0 = kq7.w1(i3).R0(j);
            this.O = R0;
            int max = Math.max(c2.common_chats_count, R0.g);
            if (max > 0) {
                this.r = a(qo6.G(max, "Groups", new Object[0]), qo6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                af0 af0Var = this.L;
                af0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.O.e.size()); i5++) {
                    af0Var.j(i5, i3, (TLObject) this.O.e.get(i5));
                }
                af0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + an.M(7.66f) + this.x;
        if (b2 != null && !b2.verified && !zfe.C(b2.id)) {
            if (b2.bot_verification_icon != 0) {
                if (c2 != null && (botVerification = c2.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.h = new eod(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new ao(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(vh7.i0(botVerification.description, false));
                    eod eodVar3 = new eod(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    eodVar3.a();
                    eodVar3.l(5);
                    Point point = an.q;
                    eodVar3.o(Math.min(point.x, point.y) * 0.5f);
                    eodVar3.q(this);
                    this.h = eodVar3;
                    this.P = this.h.h() + an.M(12.0f) + an.M(15.33f) + this.P;
                } else {
                    this.h = null;
                    this.P += an.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                hr2 hr2Var = new hr2(2131231132, 0);
                hr2Var.L = 0.55f;
                hr2Var.M = -0.55f;
                hr2Var.r = an.M(1.0f);
                hr2Var.s = an.M(-1.0f);
                spannableStringBuilder3.setSpan(hr2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) qo6.M0(2131751721, null));
                this.h = new eod(spannableStringBuilder3, 12.0f, null);
                this.P = this.h.h() + an.M(12.0f) + an.M(15.33f) + this.P;
            }
        } else {
            this.h = null;
            this.P += an.M(f);
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + an.M(32.0f), i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, kq7.w1(i4).F1(this.d));
            }
        } else if (i == e38.V3 && ((Long) objArr[0]).longValue() == this.d) {
            op7 R0 = kq7.w1(i4).R0(this.d);
            this.O = R0;
            int i5 = R0.g;
            tfe tfeVar = this.r;
            if (tfeVar != null && i5 > 0) {
                tfeVar.b = new eod(qo6.G(i5, "Groups", new Object[0]), 12.0f, an.o());
                int min = Math.min(3, this.O.e.size());
                af0 af0Var = this.L;
                af0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    af0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                af0Var.a(true, true);
            } else {
                b(this.d, kq7.w1(i4).F1(this.d));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        e38.f(i).b(this, e38.G0);
        e38.f(i).b(this, e38.V3);
        this.L.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        e38.f(i).n(this, e38.G0);
        e38.f(i).n(this, e38.V3);
        this.L.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        krd krdVar = this.b;
        if (ord.h1(krdVar)) {
            i = ord.u0(ord.za, krdVar);
        } else {
            i = -1;
        }
        int i2 = i;
        int i3 = this.N;
        Drawable drawable = this.M;
        if (i3 != i2) {
            this.N = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f3 = 2.0f;
        float width = getWidth() / 2.0f;
        RectF rectF = this.y;
        rectF.set((getWidth() - this.Q) / 2.0f, (getHeight() - this.P) / 2.0f, (getWidth() + this.Q) / 2.0f, (getHeight() + this.P) / 2.0f);
        float a = this.H.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i4 = this.S;
        float x = getX();
        float f4 = this.R;
        gra graVar = this.c;
        graVar.c(measuredWidth, i4, x, f4);
        float f5 = 16.0f;
        float f6 = 1.0f;
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), graVar.b(1.0f, 1));
        float f7 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = xr1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f8 = 14.0f;
        canvas.translate(0.0f, an.M(14.0f));
        float M = x2 + an.M(14.0f);
        eod eodVar = this.e;
        eodVar.p = this.Q - an.M(32.0f);
        eodVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + an.M(3.0f));
        float h = this.e.h() + an.M(3.0f) + M;
        eod eodVar2 = this.f;
        eodVar2.p = this.Q - an.M(32.0f);
        eodVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.f.h() + an.M(11.0f));
        float h2 = this.f.h() + an.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f7, an.M(7.0f));
                h2 += an.M(7.0f);
            }
            canvas.save();
            tfe tfeVar = (tfe) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.Q / f3)) + an.M(f5) + this.w;
            float f10 = h2;
            eod eodVar3 = tfeVar.a;
            float f11 = f8;
            boolean z2 = tfeVar.c;
            float f12 = f5;
            RectF rectF2 = tfeVar.d;
            float f13 = f6;
            float f14 = M2 - eodVar3.c;
            float M3 = (width - (this.Q / f9)) + an.M(f12) + this.w + an.M(7.66f);
            eodVar3.p = (M3 - f14) - an.M(7.66f);
            int i6 = i5;
            eodVar3.c(f14, eodVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.Q / f9)) + an.M(f12) + this.w + an.M(7.66f);
            float M5 = (width - (this.Q / f9)) + an.M(f12) + this.w + an.M(7.66f) + tfeVar.b.c;
            af0 af0Var = this.L;
            if (z2) {
                f = af0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + an.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, tfeVar.b.h() + f10);
            if (this.r == tfeVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-an.M(4.0f), -an.M(f9));
                float a2 = this.K.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), tfeVar.b.h() / f9);
                e4a e4aVar = this.J;
                if (e4aVar != null) {
                    e4aVar.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    e4aVar.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            eod eodVar4 = tfeVar.b;
            eodVar4.p = (((this.Q / f9) + width) - an.M(8.0f)) - M3;
            eodVar4.c(M3, tfeVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.Q / f9)) + an.M(f12) + this.w + an.M(7.66f) + tfeVar.b.c + an.M(f2), an.M(f13));
                af0Var.g(canvas);
                canvas.translate(af0Var.A + an.M(f13), an.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, an.M(f11));
            h2 = an.M(f11) + f10;
            i5 = i6 + 1;
            f3 = f9;
            f8 = f11;
            f5 = f12;
            f6 = f13;
            f7 = 0.0f;
        }
        float f15 = f3;
        if (this.h != null) {
            canvas.translate(0.0f, an.M(12.0f));
            eod eodVar5 = this.h;
            if (eodVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                eodVar5.c(width - (eodVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                eodVar5.p = this.Q - an.M(32.0f);
                eodVar5.c(width - (this.h.j() / f15), this.h.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), qz6.d(16.0f, (int) this.P, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        kt1 kt1Var;
        if (this.r != null && this.I.contains(motionEvent.getX(), motionEvent.getY())) {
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
        e4a e4aVar = this.J;
        p71 p71Var = this.K;
        p71 p71Var2 = this.H;
        if (action == 0) {
            p71Var2.c(z2);
            p71Var.c(z);
            e4aVar.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (p71Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof rx1) && (kt1Var = ((rx1) T).t1) != null) {
                    kt1Var.e(true, false);
                }
            } else if (p71Var.i) {
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.d;
                    if (j >= 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putBoolean("open_common", true);
                    T2.presentFragment(new ProfileActivity(bundle, null));
                }
                invalidate();
            }
            p71Var.c(false);
            p71Var2.c(false);
            e4aVar.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            p71Var.c(false);
            p71Var2.c(false);
            e4aVar.setState(new int[0]);
        }
        if (p71Var.i || p71Var2.i) {
            return true;
        }
        return false;
    }

    public void setAnimating(boolean z) {
        this.T = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.J && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
