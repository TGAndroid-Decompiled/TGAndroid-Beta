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
public final class mjc extends View implements nu7 {
    public static final int Q = 0;
    public final RectF E;
    public final pg0 F;
    public final e61 G;
    public final qd0 H;
    public final Drawable I;
    public int J;
    public oh7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final ewb b;
    public long c;
    public ysb d;
    public ysb e;
    public ysb f;
    public final ArrayList h;
    public ljc n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final e61 y;

    public mjc(int i, ewb ewbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new e61(this);
        this.E = new RectF();
        this.G = new e61(this);
        qd0 qd0Var = new qd0(this, false);
        this.H = qd0Var;
        this.J = -1;
        this.a = i;
        this.b = ewbVar;
        pg0 Y = jwb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        qd0Var.p = am.M(50.0f);
        qd0Var.o = am.M(13.0f);
        qd0Var.x = false;
        qd0Var.s = am.M(13.0f);
        qd0Var.h(am.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232251).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final ljc a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += am.M(7.0f);
        }
        ljc ljcVar = new ljc(charSequence, str, z);
        arrayList.add(ljcVar);
        this.L += am.M(14.0f);
        this.s = Math.max(this.s, ljcVar.a.c);
        float f = this.w;
        float f2 = ljcVar.b.c;
        if (z) {
            i = am.M(38.0f);
        } else {
            i = 0;
        }
        this.w = Math.max(f, f2 + i);
        return ljcVar;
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
        int i2 = (int) (am.q.x * 0.95f);
        this.L += am.M(14.0f);
        ysb ysbVar = new ysb(fi3.k(djc.t0, j), 14.0f, am.o());
        this.d = ysbVar;
        this.L = ysbVar.h() + am.M(3.0f) + this.L;
        int i3 = this.a;
        if (px2.r(i3).x(j)) {
            i = 2131751760;
        } else {
            i = 2131751759;
        }
        ysb ysbVar2 = new ysb(jh6.M0(i, null), 14.0f, null);
        this.e = ysbVar2;
        this.L = ysbVar2.h() + am.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = jh6.M0(2131751756, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = jh6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = jh6.i0(2131751755, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(am.M(12.0f));
            a(ay3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = jh6.M0(2131751754, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = jh6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = li7.s1(i3).X1(Long.valueOf(j));
            Y1 = li7.s1(i3).Y1(j);
        }
        if (Y1 == null && i4 > 0) {
            f = 14.0f;
            li7.s1(i3).o3(0, li7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (Y1 != null) {
            oh7 P0 = li7.s1(i3).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(jh6.G(max, "Groups", new Object[0]), jh6.M0(2131751761, null), true);
                int min = Math.min(3, this.K.e.size());
                qd0 qd0Var = this.H;
                qd0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.K.e.size()); i5++) {
                    qd0Var.j(i5, i3, (TLObject) this.K.e.get(i5));
                }
                qd0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + am.M(7.66f) + this.w;
        if (X1 != null && !X1.verified && !rjc.C(X1.id)) {
            if (X1.bot_verification_icon != 0) {
                if (Y1 != null && (botVerification = Y1.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.f = new ysb(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new an(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(ca7.h0(botVerification.description, false));
                    ysb ysbVar3 = new ysb(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    ysbVar3.a();
                    ysbVar3.l(5);
                    Point point = am.q;
                    ysbVar3.o(Math.min(point.x, point.y) * 0.5f);
                    ysbVar3.q(this);
                    this.f = ysbVar3;
                    this.L = this.f.h() + am.M(12.0f) + am.M(15.33f) + this.L;
                } else {
                    this.f = null;
                    this.L += am.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                wo2 wo2Var = new wo2(2131231131, 0);
                wo2Var.I = 0.55f;
                wo2Var.J = -0.55f;
                wo2Var.r = am.M(1.0f);
                wo2Var.s = am.M(-1.0f);
                spannableStringBuilder3.setSpan(wo2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) jh6.M0(2131751757, null));
                this.f = new ysb(spannableStringBuilder3, 12.0f, null);
                this.L = this.f.h() + am.M(12.0f) + am.M(15.33f) + this.L;
            }
        } else {
            this.f = null;
            this.L += am.M(f);
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + am.M(32.0f), i2);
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
        int i3 = ru7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, li7.s1(i4).B1(this.c));
            }
        } else if (i == ru7.S3 && ((Long) objArr[0]).longValue() == this.c) {
            oh7 P0 = li7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            ljc ljcVar = this.n;
            if (ljcVar != null && i5 > 0) {
                ljcVar.b = new ysb(jh6.G(i5, "Groups", new Object[0]), 12.0f, am.o());
                int min = Math.min(3, this.K.e.size());
                qd0 qd0Var = this.H;
                qd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    qd0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                qd0Var.a(true, true);
            } else {
                b(this.c, li7.s1(i4).B1(this.c));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ru7.f(i).b(this, ru7.G0);
        ru7.f(i).b(this, ru7.S3);
        this.H.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ru7.f(i).n(this, ru7.G0);
        ru7.f(i).n(this, ru7.S3);
        this.H.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean d1;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        ewb ewbVar = this.b;
        if (jwb.i1(ewbVar)) {
            i = jwb.w0(jwb.Fa, ewbVar);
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
        if (ewbVar != null) {
            ewbVar.c(x, f4, measuredWidth, i4);
        } else {
            jwb.q(x, f4, measuredWidth, i4);
        }
        float f5 = 16.0f;
        canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.V0("paintChatActionBackground", ewbVar));
        if (ewbVar != null) {
            d1 = ewbVar.h();
        } else {
            d1 = jwb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.V0("paintChatActionBackgroundDarken", ewbVar));
        }
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float y = kq1.y(getHeight(), this.L, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, am.M(14.0f));
        float M = y + am.M(14.0f);
        ysb ysbVar = this.d;
        float f8 = 32.0f;
        ysbVar.p = this.M - am.M(32.0f);
        ysbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.d.h() + am.M(3.0f));
        float h = M + this.d.h() + am.M(3.0f);
        ysb ysbVar2 = this.e;
        ysbVar2.p = this.M - am.M(32.0f);
        ysbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + am.M(11.0f));
        float h2 = this.e.h() + am.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f6, am.M(7.0f));
                h2 += am.M(7.0f);
            }
            canvas.save();
            ljc ljcVar = (ljc) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.M / f3)) + am.M(f5) + this.s;
            float f10 = h2;
            ysb ysbVar3 = ljcVar.a;
            float f11 = f5;
            boolean z2 = ljcVar.c;
            float f12 = f7;
            RectF rectF2 = ljcVar.d;
            float f13 = f8;
            float f14 = M2 - ysbVar3.c;
            float M3 = (width - (this.M / f9)) + am.M(f11) + this.s + am.M(7.66f);
            ysbVar3.p = (M3 - f14) - am.M(7.66f);
            int i6 = i5;
            ysbVar3.c(f14, ysbVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.M / f9)) + am.M(f11) + this.s + am.M(7.66f);
            float M5 = (width - (this.M / f9)) + am.M(f11) + this.s + am.M(7.66f) + ljcVar.b.c;
            qd0 qd0Var = this.H;
            if (z2) {
                f = qd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + am.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, ljcVar.b.h() + f10);
            if (this.n == ljcVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-am.M(4.0f), -am.M(f9));
                float a2 = this.G.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), ljcVar.b.h() / f9);
                pg0 pg0Var = this.F;
                if (pg0Var != null) {
                    pg0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    pg0Var.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            ysb ysbVar4 = ljcVar.b;
            ysbVar4.p = (((this.M / f9) + width) - am.M(8.0f)) - M3;
            ysbVar4.c(M3, ljcVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.M / f9)) + am.M(f11) + this.s + am.M(7.66f) + ljcVar.b.c + am.M(f2), am.M(1.0f));
                qd0Var.g(canvas);
                canvas.translate(qd0Var.A + am.M(1.0f), am.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, am.M(f12));
            h2 = am.M(f12) + f10;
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
            canvas.translate(0.0f, am.M(12.0f));
            ysb ysbVar5 = this.f;
            if (ysbVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ysbVar5.c(width - (ysbVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                ysbVar5.p = this.M - am.M(f16);
                ysbVar5.c(width - (this.f.j() / f15), this.f.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), xz6.e(16.0f, (int) this.L, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        as1 as1Var;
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
        pg0 pg0Var = this.F;
        e61 e61Var = this.G;
        e61 e61Var2 = this.y;
        if (action == 0) {
            e61Var2.c(z2);
            e61Var.c(z);
            pg0Var.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (e61Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof hw1) && (as1Var = ((hw1) S).p1) != null) {
                    as1Var.e(true, false);
                }
            } else if (e61Var.i) {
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
            e61Var.c(false);
            e61Var2.c(false);
            pg0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
            e61Var2.c(false);
            pg0Var.setState(new int[0]);
        }
        if (e61Var.i || e61Var2.i) {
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
