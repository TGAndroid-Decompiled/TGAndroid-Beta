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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class gif extends View implements ss7 {
    public static final int U = 0;
    public final a61 H;
    public final RectF I;
    public final rq9 J;
    public final a61 K;
    public final ce0 L;
    public final Drawable M;
    public int N;
    public kf7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final wue b;
    public final qca c;
    public long d;
    public ore e;
    public ore f;
    public ore h;
    public final ArrayList n;
    public fif r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public gif(int i, wue wueVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new a61(this);
        this.I = new RectF();
        this.K = new a61(this);
        ce0 ce0Var = new ce0(this, false);
        this.L = ce0Var;
        this.N = -1;
        this.a = i;
        this.b = wueVar;
        this.c = new qca(wueVar);
        rq9 W = ave.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        ce0Var.p = pm.M(50.0f);
        ce0Var.o = pm.M(13.0f);
        ce0Var.x = false;
        ce0Var.s = pm.M(13.0f);
        ce0Var.h(pm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232256).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final fif a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += pm.M(7.0f);
        }
        fif fifVar = new fif(charSequence, str, z);
        arrayList.add(fifVar);
        this.P += pm.M(14.0f);
        this.w = Math.max(this.w, fifVar.a.c);
        float f = this.x;
        float f2 = fifVar.b.c;
        if (z) {
            i = pm.M(38.0f);
        } else {
            i = 0;
        }
        this.x = Math.max(f, f2 + i);
        return fifVar;
    }

    public final void b(long j, nnc nncVar) {
        int i;
        s8d b2;
        t8d c2;
        float f;
        ymb ymbVar;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i2 = (int) (pm.q.x * 0.95f);
        this.P += pm.M(14.0f);
        ore oreVar = new ore(nth.k(zhf.w0, j), 14.0f, pm.o());
        this.e = oreVar;
        this.P = oreVar.h() + pm.M(3.0f) + this.P;
        int i3 = this.a;
        if (uv2.r(i3).x(j)) {
            i = 2131751724;
        } else {
            i = 2131751723;
        }
        ore oreVar2 = new ore(rf6.M0(i, null), 14.0f, null);
        this.f = oreVar2;
        this.P = oreVar2.h() + pm.M(11.0f) + this.P;
        if (nncVar != null && nncVar.phone_country != null) {
            String M0 = rf6.M0(2131751720, null);
            String str = nncVar.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = rf6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = rf6.i0(2131751719, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(12.0f));
            a(wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (nncVar != null && nncVar.registration_month != null) {
            String M02 = rf6.M0(2131751718, null);
            String str2 = nncVar.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = rf6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            b2 = null;
            c2 = null;
        } else {
            b2 = gg7.w1(i3).b2(Long.valueOf(j));
            c2 = gg7.w1(i3).c2(j);
        }
        if (c2 == null && i4 > 0) {
            f = 14.0f;
            gg7.w1(i3).r3(0, gg7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (c2 != null) {
            kf7 R0 = gg7.w1(i3).R0(j);
            this.O = R0;
            int max = Math.max(c2.common_chats_count, R0.g);
            if (max > 0) {
                this.r = a(rf6.G(max, "Groups", new Object[0]), rf6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                ce0 ce0Var = this.L;
                ce0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.O.e.size()); i5++) {
                    ce0Var.j(i5, i3, (TLObject) this.O.e.get(i5));
                }
                ce0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + pm.M(7.66f) + this.x;
        if (b2 != null && !b2.verified && !iif.C(b2.id)) {
            if (b2.bot_verification_icon != 0) {
                if (c2 != null && (ymbVar = c2.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.h = new ore(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new pn(ymbVar.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(z77.i0(ymbVar.description, false));
                    ore oreVar3 = new ore(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    oreVar3.a();
                    oreVar3.l(5);
                    Point point = pm.q;
                    oreVar3.o(Math.min(point.x, point.y) * 0.5f);
                    oreVar3.q(this);
                    this.h = oreVar3;
                    this.P = this.h.h() + pm.M(12.0f) + pm.M(15.33f) + this.P;
                } else {
                    this.h = null;
                    this.P += pm.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                fn2 fn2Var = new fn2(2131231132, 0);
                fn2Var.L = 0.55f;
                fn2Var.M = -0.55f;
                fn2Var.r = pm.M(1.0f);
                fn2Var.s = pm.M(-1.0f);
                spannableStringBuilder3.setSpan(fn2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) rf6.M0(2131751721, null));
                this.h = new ore(spannableStringBuilder3, 12.0f, null);
                this.P = this.h.h() + pm.M(12.0f) + pm.M(15.33f) + this.P;
            }
        } else {
            this.h = null;
            this.P += pm.M(f);
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + pm.M(32.0f), i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, gg7.w1(i4).F1(this.d));
            }
        } else if (i == ws7.V3 && ((Long) objArr[0]).longValue() == this.d) {
            kf7 R0 = gg7.w1(i4).R0(this.d);
            this.O = R0;
            int i5 = R0.g;
            fif fifVar = this.r;
            if (fifVar != null && i5 > 0) {
                fifVar.b = new ore(rf6.G(i5, "Groups", new Object[0]), 12.0f, pm.o());
                int min = Math.min(3, this.O.e.size());
                ce0 ce0Var = this.L;
                ce0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    ce0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                ce0Var.a(true, true);
            } else {
                b(this.d, gg7.w1(i4).F1(this.d));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ws7.f(i).b(this, ws7.G0);
        ws7.f(i).b(this, ws7.V3);
        this.L.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.G0);
        ws7.f(i).n(this, ws7.V3);
        this.L.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        wue wueVar = this.b;
        if (ave.h1(wueVar)) {
            i = ave.u0(ave.za, wueVar);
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
        qca qcaVar = this.c;
        qcaVar.c(measuredWidth, i4, x, f4);
        float f5 = 16.0f;
        float f6 = 1.0f;
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), qcaVar.b(1.0f, 1));
        float f7 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = vp1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f8 = 14.0f;
        canvas.translate(0.0f, pm.M(14.0f));
        float M = x2 + pm.M(14.0f);
        ore oreVar = this.e;
        oreVar.p = this.Q - pm.M(32.0f);
        oreVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + pm.M(3.0f));
        float h = this.e.h() + pm.M(3.0f) + M;
        ore oreVar2 = this.f;
        oreVar2.p = this.Q - pm.M(32.0f);
        oreVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.f.h() + pm.M(11.0f));
        float h2 = this.f.h() + pm.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f7, pm.M(7.0f));
                h2 += pm.M(7.0f);
            }
            canvas.save();
            fif fifVar = (fif) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.Q / f3)) + pm.M(f5) + this.w;
            float f10 = h2;
            ore oreVar3 = fifVar.a;
            float f11 = f8;
            boolean z2 = fifVar.c;
            float f12 = f5;
            RectF rectF2 = fifVar.d;
            float f13 = f6;
            float f14 = M2 - oreVar3.c;
            float M3 = (width - (this.Q / f9)) + pm.M(f12) + this.w + pm.M(7.66f);
            oreVar3.p = (M3 - f14) - pm.M(7.66f);
            int i6 = i5;
            oreVar3.c(f14, oreVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.Q / f9)) + pm.M(f12) + this.w + pm.M(7.66f);
            float M5 = (width - (this.Q / f9)) + pm.M(f12) + this.w + pm.M(7.66f) + fifVar.b.c;
            ce0 ce0Var = this.L;
            if (z2) {
                f = ce0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + pm.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, fifVar.b.h() + f10);
            if (this.r == fifVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-pm.M(4.0f), -pm.M(f9));
                float a2 = this.K.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), fifVar.b.h() / f9);
                rq9 rq9Var = this.J;
                if (rq9Var != null) {
                    rq9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    rq9Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            ore oreVar4 = fifVar.b;
            oreVar4.p = (((this.Q / f9) + width) - pm.M(8.0f)) - M3;
            oreVar4.c(M3, fifVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.Q / f9)) + pm.M(f12) + this.w + pm.M(7.66f) + fifVar.b.c + pm.M(f2), pm.M(f13));
                ce0Var.g(canvas);
                canvas.translate(ce0Var.A + pm.M(f13), pm.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, pm.M(f11));
            h2 = pm.M(f11) + f10;
            i5 = i6 + 1;
            f3 = f9;
            f8 = f11;
            f5 = f12;
            f6 = f13;
            f7 = 0.0f;
        }
        float f15 = f3;
        if (this.h != null) {
            canvas.translate(0.0f, pm.M(12.0f));
            ore oreVar5 = this.h;
            if (oreVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                oreVar5.c(width - (oreVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                oreVar5.p = this.Q - pm.M(32.0f);
                oreVar5.c(width - (this.h.j() / f15), this.h.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), zo6.f(16.0f, (int) this.P, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        fr1 fr1Var;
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
        rq9 rq9Var = this.J;
        a61 a61Var = this.K;
        a61 a61Var2 = this.H;
        if (action == 0) {
            a61Var2.c(z2);
            a61Var.c(z);
            rq9Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (a61Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof wu1) && (fr1Var = ((wu1) T).t1) != null) {
                    fr1Var.e(true, false);
                }
            } else if (a61Var.i) {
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
            a61Var.c(false);
            a61Var2.c(false);
            rq9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            a61Var.c(false);
            a61Var2.c(false);
            rq9Var.setState(new int[0]);
        }
        if (a61Var.i || a61Var2.i) {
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
