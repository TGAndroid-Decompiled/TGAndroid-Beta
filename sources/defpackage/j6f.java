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
public final class j6f extends View implements uv7 {
    public static final int U = 0;
    public final l61 H;
    public final RectF I;
    public final wu9 J;
    public final l61 K;
    public final he0 L;
    public final Drawable M;
    public int N;
    public li7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final wie b;
    public final dha c;
    public long d;
    public qfe e;
    public qfe f;
    public qfe h;
    public final ArrayList n;
    public i6f r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public j6f(int i, wie wieVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new l61(this);
        this.I = new RectF();
        this.K = new l61(this);
        he0 he0Var = new he0(this, false);
        this.L = he0Var;
        this.N = -1;
        this.a = i;
        this.b = wieVar;
        this.c = new dha(wieVar);
        wu9 W = aje.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        he0Var.p = nm.M(50.0f);
        he0Var.o = nm.M(13.0f);
        he0Var.x = false;
        he0Var.s = nm.M(13.0f);
        he0Var.h(nm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232256).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final i6f a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += nm.M(7.0f);
        }
        i6f i6fVar = new i6f(charSequence, str, z);
        arrayList.add(i6fVar);
        this.P += nm.M(14.0f);
        this.w = Math.max(this.w, i6fVar.a.c);
        float f = this.x;
        float f2 = i6fVar.b.c;
        if (z) {
            i = nm.M(38.0f);
        } else {
            i = 0;
        }
        this.x = Math.max(f, f2 + i);
        return i6fVar;
    }

    public final void b(long j, kic kicVar) {
        int i;
        qzc b2;
        rzc c2;
        float f;
        orb orbVar;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i2 = (int) (nm.q.x * 0.95f);
        this.P += nm.M(14.0f);
        qfe qfeVar = new qfe(fj3.k(b6f.w0, j), 14.0f, nm.o());
        this.e = qfeVar;
        this.P = qfeVar.h() + nm.M(3.0f) + this.P;
        int i3 = this.a;
        if (hx2.r(i3).x(j)) {
            i = 2131751724;
        } else {
            i = 2131751723;
        }
        qfe qfeVar2 = new qfe(ki6.M0(i, null), 14.0f, null);
        this.f = qfeVar2;
        this.P = qfeVar2.h() + nm.M(11.0f) + this.P;
        if (kicVar != null && kicVar.phone_country != null) {
            String M0 = ki6.M0(2131751720, null);
            String str = kicVar.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = ki6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = ki6.i0(2131751719, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(nm.M(12.0f));
            a(nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (kicVar != null && kicVar.registration_month != null) {
            String M02 = ki6.M0(2131751718, null);
            String str2 = kicVar.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = ki6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            b2 = null;
            c2 = null;
        } else {
            b2 = gj7.w1(i3).b2(Long.valueOf(j));
            c2 = gj7.w1(i3).c2(j);
        }
        if (c2 == null && i4 > 0) {
            f = 14.0f;
            gj7.w1(i3).t3(0, gj7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (c2 != null) {
            li7 R0 = gj7.w1(i3).R0(j);
            this.O = R0;
            int max = Math.max(c2.common_chats_count, R0.g);
            if (max > 0) {
                this.r = a(ki6.G(max, "Groups", new Object[0]), ki6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                he0 he0Var = this.L;
                he0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.O.e.size()); i5++) {
                    he0Var.j(i5, i3, (TLObject) this.O.e.get(i5));
                }
                he0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + nm.M(7.66f) + this.x;
        if (b2 != null && !b2.verified && !n6f.C(b2.id)) {
            if (b2.bot_verification_icon != 0) {
                if (c2 != null && (orbVar = c2.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.h = new qfe(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new nn(orbVar.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(xa7.i0(orbVar.description, false));
                    qfe qfeVar3 = new qfe(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    qfeVar3.a();
                    qfeVar3.l(5);
                    Point point = nm.q;
                    qfeVar3.o(Math.min(point.x, point.y) * 0.5f);
                    qfeVar3.q(this);
                    this.h = qfeVar3;
                    this.P = this.h.h() + nm.M(12.0f) + nm.M(15.33f) + this.P;
                } else {
                    this.h = null;
                    this.P += nm.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                so2 so2Var = new so2(2131231132, 0);
                so2Var.L = 0.55f;
                so2Var.M = -0.55f;
                so2Var.r = nm.M(1.0f);
                so2Var.s = nm.M(-1.0f);
                spannableStringBuilder3.setSpan(so2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) ki6.M0(2131751721, null));
                this.h = new qfe(spannableStringBuilder3, 12.0f, null);
                this.P = this.h.h() + nm.M(12.0f) + nm.M(15.33f) + this.P;
            }
        } else {
            this.h = null;
            this.P += nm.M(f);
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + nm.M(32.0f), i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, gj7.w1(i4).F1(this.d));
            }
        } else if (i == yv7.V3 && ((Long) objArr[0]).longValue() == this.d) {
            li7 R0 = gj7.w1(i4).R0(this.d);
            this.O = R0;
            int i5 = R0.g;
            i6f i6fVar = this.r;
            if (i6fVar != null && i5 > 0) {
                i6fVar.b = new qfe(ki6.G(i5, "Groups", new Object[0]), 12.0f, nm.o());
                int min = Math.min(3, this.O.e.size());
                he0 he0Var = this.L;
                he0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    he0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                he0Var.a(true, true);
            } else {
                b(this.d, gj7.w1(i4).F1(this.d));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        yv7.f(i).b(this, yv7.G0);
        yv7.f(i).b(this, yv7.V3);
        this.L.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.G0);
        yv7.f(i).n(this, yv7.V3);
        this.L.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        wie wieVar = this.b;
        if (aje.h1(wieVar)) {
            i = aje.u0(aje.za, wieVar);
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
        dha dhaVar = this.c;
        dhaVar.c(measuredWidth, i4, x, f4);
        float f5 = 16.0f;
        float f6 = 1.0f;
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), dhaVar.b(1.0f, 1));
        float f7 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = mq1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f8 = 14.0f;
        canvas.translate(0.0f, nm.M(14.0f));
        float M = x2 + nm.M(14.0f);
        qfe qfeVar = this.e;
        qfeVar.p = this.Q - nm.M(32.0f);
        qfeVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + nm.M(3.0f));
        float h = this.e.h() + nm.M(3.0f) + M;
        qfe qfeVar2 = this.f;
        qfeVar2.p = this.Q - nm.M(32.0f);
        qfeVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.f.h() + nm.M(11.0f));
        float h2 = this.f.h() + nm.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f7, nm.M(7.0f));
                h2 += nm.M(7.0f);
            }
            canvas.save();
            i6f i6fVar = (i6f) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.Q / f3)) + nm.M(f5) + this.w;
            float f10 = h2;
            qfe qfeVar3 = i6fVar.a;
            float f11 = f8;
            boolean z2 = i6fVar.c;
            float f12 = f5;
            RectF rectF2 = i6fVar.d;
            float f13 = f6;
            float f14 = M2 - qfeVar3.c;
            float M3 = (width - (this.Q / f9)) + nm.M(f12) + this.w + nm.M(7.66f);
            qfeVar3.p = (M3 - f14) - nm.M(7.66f);
            int i6 = i5;
            qfeVar3.c(f14, qfeVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.Q / f9)) + nm.M(f12) + this.w + nm.M(7.66f);
            float M5 = (width - (this.Q / f9)) + nm.M(f12) + this.w + nm.M(7.66f) + i6fVar.b.c;
            he0 he0Var = this.L;
            if (z2) {
                f = he0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + nm.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, i6fVar.b.h() + f10);
            if (this.r == i6fVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-nm.M(4.0f), -nm.M(f9));
                float a2 = this.K.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), i6fVar.b.h() / f9);
                wu9 wu9Var = this.J;
                if (wu9Var != null) {
                    wu9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    wu9Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            qfe qfeVar4 = i6fVar.b;
            qfeVar4.p = (((this.Q / f9) + width) - nm.M(8.0f)) - M3;
            qfeVar4.c(M3, i6fVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.Q / f9)) + nm.M(f12) + this.w + nm.M(7.66f) + i6fVar.b.c + nm.M(f2), nm.M(f13));
                he0Var.g(canvas);
                canvas.translate(he0Var.A + nm.M(f13), nm.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, nm.M(f11));
            h2 = nm.M(f11) + f10;
            i5 = i6 + 1;
            f3 = f9;
            f8 = f11;
            f5 = f12;
            f6 = f13;
            f7 = 0.0f;
        }
        float f15 = f3;
        if (this.h != null) {
            canvas.translate(0.0f, nm.M(12.0f));
            qfe qfeVar5 = this.h;
            if (qfeVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                qfeVar5.c(width - (qfeVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                qfeVar5.p = this.Q - nm.M(32.0f);
                qfeVar5.c(width - (this.h.j() / f15), this.h.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ss6.e(16.0f, (int) this.P, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        xr1 xr1Var;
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
        wu9 wu9Var = this.J;
        l61 l61Var = this.K;
        l61 l61Var2 = this.H;
        if (action == 0) {
            l61Var2.c(z2);
            l61Var.c(z);
            wu9Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (l61Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof yv1) && (xr1Var = ((yv1) T).t1) != null) {
                    xr1Var.e(true, false);
                }
            } else if (l61Var.i) {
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
            l61Var.c(false);
            l61Var2.c(false);
            wu9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            l61Var.c(false);
            l61Var2.c(false);
            wu9Var.setState(new int[0]);
        }
        if (l61Var.i || l61Var2.i) {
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
