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
public final class hoc extends View implements tw7 {
    public static final int R = 0;
    public final b61 E;
    public final RectF F;
    public final tx9 G;
    public final b61 H;
    public final rd0 I;
    public final Drawable J;
    public int K;
    public tj7 L;
    public float M;
    public float N;
    public float O;
    public int P;
    public boolean Q;
    public final int a;
    public final k0c b;
    public final wja c;
    public long d;
    public dxb e;
    public dxb f;
    public dxb h;
    public final ArrayList n;
    public goc r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public hoc(int i, k0c k0cVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.E = new b61(this);
        this.F = new RectF();
        this.H = new b61(this);
        rd0 rd0Var = new rd0(this, false);
        this.I = rd0Var;
        this.K = -1;
        this.a = i;
        this.b = k0cVar;
        this.c = new wja(k0cVar);
        tx9 W = p0c.W(822083583, 8, 8);
        this.G = W;
        W.setCallback(this);
        rd0Var.p = bm.M(50.0f);
        rd0Var.o = bm.M(13.0f);
        rd0Var.x = false;
        rd0Var.s = bm.M(13.0f);
        rd0Var.h(bm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232255).mutate();
        this.J = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final goc a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.M += bm.M(7.0f);
        }
        goc gocVar = new goc(charSequence, str, z);
        arrayList.add(gocVar);
        this.M += bm.M(14.0f);
        this.w = Math.max(this.w, gocVar.a.c);
        float f = this.x;
        float f2 = gocVar.b.c;
        if (z) {
            i = bm.M(38.0f);
        } else {
            i = 0;
        }
        this.x = Math.max(f, f2 + i);
        return gocVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        int i;
        TLRPC.User Z1;
        TLRPC.UserFull a2;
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
        dxb dxbVar = new dxb(qi3.k(znc.t0, j), 14.0f, bm.o());
        this.e = dxbVar;
        this.M = dxbVar.h() + bm.M(3.0f) + this.M;
        int i3 = this.a;
        if (yx2.r(i3).x(j)) {
            i = 2131751757;
        } else {
            i = 2131751756;
        }
        dxb dxbVar2 = new dxb(wi6.M0(i, null), 14.0f, null);
        this.f = dxbVar2;
        this.M = dxbVar2.h() + bm.M(11.0f) + this.M;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = wi6.M0(2131751753, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = wi6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = wi6.i0(2131751752, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(12.0f));
            a(sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = wi6.M0(2131751751, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = wi6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            Z1 = null;
            a2 = null;
        } else {
            Z1 = pk7.u1(i3).Z1(Long.valueOf(j));
            a2 = pk7.u1(i3).a2(j);
        }
        if (a2 == null && i4 > 0) {
            f = 14.0f;
            pk7.u1(i3).q3(0, pk7.u1(i3).Z1(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (a2 != null) {
            tj7 P0 = pk7.u1(i3).P0(j);
            this.L = P0;
            int max = Math.max(a2.common_chats_count, P0.g);
            if (max > 0) {
                this.r = a(wi6.G(max, "Groups", new Object[0]), wi6.M0(2131751758, null), true);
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
        if (Z1 != null && !Z1.verified && !moc.C(Z1.id)) {
            if (Z1.bot_verification_icon != 0) {
                if (a2 != null && (botVerification = a2.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.h = new dxb(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new bn(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(fc7.i0(botVerification.description, false));
                    dxb dxbVar3 = new dxb(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    dxbVar3.a();
                    dxbVar3.l(5);
                    Point point = bm.q;
                    dxbVar3.o(Math.min(point.x, point.y) * 0.5f);
                    dxbVar3.q(this);
                    this.h = dxbVar3;
                    this.M = this.h.h() + bm.M(12.0f) + bm.M(15.33f) + this.M;
                } else {
                    this.h = null;
                    this.M += bm.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                gp2 gp2Var = new gp2(2131231131, 0);
                gp2Var.I = 0.55f;
                gp2Var.J = -0.55f;
                gp2Var.r = bm.M(1.0f);
                gp2Var.s = bm.M(-1.0f);
                spannableStringBuilder3.setSpan(gp2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) wi6.M0(2131751754, null));
                this.h = new dxb(spannableStringBuilder3, 12.0f, null);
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
        int i3 = xw7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, pk7.u1(i4).D1(this.d));
            }
        } else if (i == xw7.V3 && ((Long) objArr[0]).longValue() == this.d) {
            tj7 P0 = pk7.u1(i4).P0(this.d);
            this.L = P0;
            int i5 = P0.g;
            goc gocVar = this.r;
            if (gocVar != null && i5 > 0) {
                gocVar.b = new dxb(wi6.G(i5, "Groups", new Object[0]), 12.0f, bm.o());
                int min = Math.min(3, this.L.e.size());
                rd0 rd0Var = this.I;
                rd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.L.e.size()); i6++) {
                    rd0Var.j(i6, i4, (TLObject) this.L.e.get(i6));
                }
                rd0Var.a(true, true);
            } else {
                b(this.d, pk7.u1(i4).D1(this.d));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        xw7.f(i).b(this, xw7.G0);
        xw7.f(i).b(this, xw7.V3);
        this.I.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        xw7.f(i).n(this, xw7.G0);
        xw7.f(i).n(this, xw7.V3);
        this.I.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        k0c k0cVar = this.b;
        if (p0c.g1(k0cVar)) {
            i = p0c.u0(p0c.za, k0cVar);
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
        wja wjaVar = this.c;
        wjaVar.c(measuredWidth, i4, x, f4);
        float f5 = 16.0f;
        float f6 = 1.0f;
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), wjaVar.b(1.0f, 1));
        float f7 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.M) / 2.0f);
        float y = xr1.y(getHeight(), this.M, 2.0f, 0.0f);
        float f8 = 14.0f;
        canvas.translate(0.0f, bm.M(14.0f));
        float M = y + bm.M(14.0f);
        dxb dxbVar = this.e;
        dxbVar.p = this.N - bm.M(32.0f);
        dxbVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + bm.M(3.0f));
        float h = this.e.h() + bm.M(3.0f) + M;
        dxb dxbVar2 = this.f;
        dxbVar2.p = this.N - bm.M(32.0f);
        dxbVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, i2, canvas);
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
            goc gocVar = (goc) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.N / f3)) + bm.M(f5) + this.w;
            float f10 = h2;
            dxb dxbVar3 = gocVar.a;
            float f11 = f8;
            boolean z2 = gocVar.c;
            float f12 = f5;
            RectF rectF2 = gocVar.d;
            float f13 = f6;
            float f14 = M2 - dxbVar3.c;
            float M3 = (width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f);
            dxbVar3.p = (M3 - f14) - bm.M(7.66f);
            int i6 = i5;
            dxbVar3.c(f14, dxbVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f);
            float M5 = (width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f) + gocVar.b.c;
            rd0 rd0Var = this.I;
            if (z2) {
                f = rd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + bm.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, gocVar.b.h() + f10);
            if (this.r == gocVar) {
                RectF rectF3 = this.F;
                rectF3.set(rectF2);
                rectF3.inset(-bm.M(4.0f), -bm.M(f9));
                float a2 = this.H.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), gocVar.b.h() / f9);
                tx9 tx9Var = this.G;
                if (tx9Var != null) {
                    tx9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    tx9Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            dxb dxbVar4 = gocVar.b;
            dxbVar4.p = (((this.N / f9) + width) - bm.M(8.0f)) - M3;
            dxbVar4.c(M3, gocVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.N / f9)) + bm.M(f12) + this.w + bm.M(7.66f) + gocVar.b.c + bm.M(f2), bm.M(f13));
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
            dxb dxbVar5 = this.h;
            if (dxbVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                dxbVar5.c(width - (dxbVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                dxbVar5.p = this.N - bm.M(32.0f);
                dxbVar5.c(width - (this.h.j() / f15), this.h.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), j47.e(16.0f, (int) this.M, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        sr1 sr1Var;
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
        tx9 tx9Var = this.G;
        b61 b61Var = this.H;
        b61 b61Var2 = this.E;
        if (action == 0) {
            b61Var2.c(z2);
            b61Var.c(z);
            tx9Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (b61Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof zv1) && (sr1Var = ((zv1) T).q1) != null) {
                    sr1Var.e(true, false);
                }
            } else if (b61Var.i) {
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
            b61Var.c(false);
            b61Var2.c(false);
            tx9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            b61Var.c(false);
            b61Var2.c(false);
            tx9Var.setState(new int[0]);
        }
        if (b61Var.i || b61Var2.i) {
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
