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
public final class efc extends View implements hq7 {
    public static final int Q = 0;
    public final RectF E;
    public final hf0 F;
    public final w41 G;
    public final ic0 H;
    public final Drawable I;
    public int J;
    public ie7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final trb b;
    public long c;
    public mob d;
    public mob e;
    public mob f;
    public final ArrayList h;
    public dfc n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final w41 y;

    public efc(int i, trb trbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new w41(this);
        this.E = new RectF();
        this.G = new w41(this);
        ic0 ic0Var = new ic0(this, false);
        this.H = ic0Var;
        this.J = -1;
        this.a = i;
        this.b = trbVar;
        hf0 Y = xrb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        ic0Var.p = hl.M(50.0f);
        ic0Var.o = hl.M(13.0f);
        ic0Var.x = false;
        ic0Var.s = hl.M(13.0f);
        ic0Var.h(hl.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232249).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final dfc a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += hl.M(7.0f);
        }
        dfc dfcVar = new dfc(charSequence, str, z);
        arrayList.add(dfcVar);
        this.L += hl.M(14.0f);
        this.s = Math.max(this.s, dfcVar.a.c);
        float f = this.w;
        float f2 = dfcVar.b.c;
        if (z) {
            i = hl.M(38.0f);
        } else {
            i = 0;
        }
        this.w = Math.max(f, f2 + i);
        return dfcVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        int i;
        TLRPC.User X1;
        TLRPC.UserFull Y1;
        float f;
        TL_bots.BotVerification botVerification;
        this.c = j;
        this.M = 0.0f;
        this.L = 0.0f;
        this.s = 0.0f;
        this.w = 0.0f;
        this.h.clear();
        int i2 = (int) (hl.q.x * 0.95f);
        this.L += hl.M(14.0f);
        mob mobVar = new mob(ig3.k(wec.t0, j), 14.0f, hl.o());
        this.d = mobVar;
        this.L = mobVar.h() + hl.M(3.0f) + this.L;
        int i3 = this.a;
        if (wv2.r(i3).x(j)) {
            i = 2131751758;
        } else {
            i = 2131751757;
        }
        mob mobVar2 = new mob(xd6.M0(i, null), 14.0f, null);
        this.e = mobVar2;
        this.L = mobVar2.h() + hl.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = xd6.M0(2131751754, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = xd6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = xd6.i0(2131751753, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(hl.M(12.0f));
            a(bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = xd6.M0(2131751752, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = xd6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = ef7.s1(i3).X1(Long.valueOf(j));
            Y1 = ef7.s1(i3).Y1(j);
        }
        if (Y1 == null && i4 > 0) {
            f = 14.0f;
            ef7.s1(i3).o3(0, ef7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (Y1 != null) {
            ie7 P0 = ef7.s1(i3).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(xd6.G(max, "Groups", new Object[0]), xd6.M0(2131751759, null), true);
                int min = Math.min(3, this.K.e.size());
                ic0 ic0Var = this.H;
                ic0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.K.e.size()); i5++) {
                    ic0Var.j(i5, i3, (TLObject) this.K.e.get(i5));
                }
                ic0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + hl.M(7.66f) + this.w;
        if (X1 != null && !X1.verified && !jfc.C(X1.id)) {
            if (X1.bot_verification_icon != 0) {
                if (Y1 != null && (botVerification = Y1.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.f = new mob(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new hm(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(a77.h0(botVerification.description, false));
                    mob mobVar3 = new mob(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    mobVar3.a();
                    mobVar3.l(5);
                    Point point = hl.q;
                    mobVar3.o(Math.min(point.x, point.y) * 0.5f);
                    mobVar3.q(this);
                    this.f = mobVar3;
                    this.L = this.f.h() + hl.M(12.0f) + hl.M(15.33f) + this.L;
                } else {
                    this.f = null;
                    this.L += hl.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                gn2 gn2Var = new gn2(2131231131, 0);
                gn2Var.I = 0.55f;
                gn2Var.J = -0.55f;
                gn2Var.r = hl.M(1.0f);
                gn2Var.s = hl.M(-1.0f);
                spannableStringBuilder3.setSpan(gn2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) xd6.M0(2131751755, null));
                this.f = new mob(spannableStringBuilder3, 12.0f, null);
                this.L = this.f.h() + hl.M(12.0f) + hl.M(15.33f) + this.L;
            }
        } else {
            this.f = null;
            this.L += hl.M(f);
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + hl.M(32.0f), i2);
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
        int i3 = lq7.E0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, ef7.s1(i4).B1(this.c));
            }
        } else if (i == lq7.Q3 && ((Long) objArr[0]).longValue() == this.c) {
            ie7 P0 = ef7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            dfc dfcVar = this.n;
            if (dfcVar != null && i5 > 0) {
                dfcVar.b = new mob(xd6.G(i5, "Groups", new Object[0]), 12.0f, hl.o());
                int min = Math.min(3, this.K.e.size());
                ic0 ic0Var = this.H;
                ic0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    ic0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                ic0Var.a(true, true);
            } else {
                b(this.c, ef7.s1(i4).B1(this.c));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        lq7.f(i).b(this, lq7.E0);
        lq7.f(i).b(this, lq7.Q3);
        this.H.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        lq7.f(i).n(this, lq7.E0);
        lq7.f(i).n(this, lq7.Q3);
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
        trb trbVar = this.b;
        if (xrb.g1(trbVar)) {
            i = xrb.v0(xrb.Fa, trbVar);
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
        if (trbVar != null) {
            trbVar.b(x, f4, measuredWidth, i4);
        } else {
            xrb.q(x, f4, measuredWidth, i4);
        }
        float f5 = 16.0f;
        canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), xrb.U0("paintChatActionBackground", trbVar));
        if (trbVar != null) {
            b1 = trbVar.g();
        } else {
            b1 = xrb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), xrb.U0("paintChatActionBackgroundDarken", trbVar));
        }
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float z2 = dp1.z(getHeight(), this.L, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, hl.M(14.0f));
        float M = z2 + hl.M(14.0f);
        mob mobVar = this.d;
        float f8 = 32.0f;
        mobVar.p = this.M - hl.M(32.0f);
        mobVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.d.h() + hl.M(3.0f));
        float h = M + this.d.h() + hl.M(3.0f);
        mob mobVar2 = this.e;
        mobVar2.p = this.M - hl.M(32.0f);
        mobVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + hl.M(11.0f));
        float h2 = this.e.h() + hl.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f6, hl.M(7.0f));
                h2 += hl.M(7.0f);
            }
            canvas.save();
            dfc dfcVar = (dfc) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.M / f3)) + hl.M(f5) + this.s;
            float f10 = h2;
            mob mobVar3 = dfcVar.a;
            float f11 = f5;
            boolean z3 = dfcVar.c;
            float f12 = f7;
            RectF rectF2 = dfcVar.d;
            float f13 = f8;
            float f14 = M2 - mobVar3.c;
            float M3 = (width - (this.M / f9)) + hl.M(f11) + this.s + hl.M(7.66f);
            mobVar3.p = (M3 - f14) - hl.M(7.66f);
            int i6 = i5;
            mobVar3.c(f14, mobVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.M / f9)) + hl.M(f11) + this.s + hl.M(7.66f);
            float M5 = (width - (this.M / f9)) + hl.M(f11) + this.s + hl.M(7.66f) + dfcVar.b.c;
            ic0 ic0Var = this.H;
            if (z3) {
                f = ic0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + hl.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, dfcVar.b.h() + f10);
            if (this.n == dfcVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-hl.M(4.0f), -hl.M(f9));
                float a2 = this.G.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), dfcVar.b.h() / f9);
                hf0 hf0Var = this.F;
                if (hf0Var != null) {
                    hf0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    hf0Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            mob mobVar4 = dfcVar.b;
            mobVar4.p = (((this.M / f9) + width) - hl.M(8.0f)) - M3;
            mobVar4.c(M3, dfcVar.b.h() / f9, 1.0f, i2, canvas);
            if (z3) {
                canvas.save();
                canvas.translate((width - (this.M / f9)) + hl.M(f11) + this.s + hl.M(7.66f) + dfcVar.b.c + hl.M(f2), hl.M(1.0f));
                ic0Var.g(canvas);
                canvas.translate(ic0Var.A + hl.M(1.0f), hl.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, hl.M(f12));
            h2 = hl.M(f12) + f10;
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
            canvas.translate(0.0f, hl.M(12.0f));
            mob mobVar5 = this.f;
            if (mobVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                mobVar5.c(width - (mobVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                mobVar5.p = this.M - hl.M(f16);
                mobVar5.c(width - (this.f.j() / f15), this.f.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), uv6.e(16.0f, (int) this.L, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        sq1 sq1Var;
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
        hf0 hf0Var = this.F;
        w41 w41Var = this.G;
        w41 w41Var2 = this.y;
        if (action == 0) {
            w41Var2.c(z2);
            w41Var.c(z);
            hf0Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (w41Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof cv1) && (sq1Var = ((cv1) S).p1) != null) {
                    sq1Var.e(true, false);
                }
            } else if (w41Var.i) {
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
            w41Var.c(false);
            w41Var2.c(false);
            hf0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            w41Var.c(false);
            w41Var2.c(false);
            hf0Var.setState(new int[0]);
        }
        if (w41Var.i || w41Var2.i) {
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
