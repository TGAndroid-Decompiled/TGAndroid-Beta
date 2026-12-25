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
public final class gvc extends View implements r28 {
    public static final int U = 0;
    public final t71 H;
    public final RectF I;
    public final k3a J;
    public final t71 K;
    public final cf0 L;
    public final Drawable M;
    public int N;
    public gp7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final z6c b;
    public final oqa c;
    public long d;
    public t3c e;
    public t3c f;
    public t3c h;
    public final ArrayList n;
    public fvc r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public gvc(int i, z6c z6cVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new t71(this);
        this.I = new RectF();
        this.K = new t71(this);
        cf0 cf0Var = new cf0(this, false);
        this.L = cf0Var;
        this.N = -1;
        this.a = i;
        this.b = z6cVar;
        this.c = new oqa(z6cVar);
        k3a W = d7c.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        cf0Var.p = cn.M(50.0f);
        cf0Var.o = cn.M(13.0f);
        cf0Var.x = false;
        cf0Var.s = cn.M(13.0f);
        cf0Var.h(cn.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(2131232256).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final fvc a(CharSequence charSequence, String str, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += cn.M(7.0f);
        }
        fvc fvcVar = new fvc(charSequence, str, z);
        arrayList.add(fvcVar);
        this.P += cn.M(14.0f);
        this.w = Math.max(this.w, fvcVar.a.c);
        float f = this.x;
        float f2 = fvcVar.b.c;
        if (z) {
            i = cn.M(38.0f);
        } else {
            i = 0;
        }
        this.x = Math.max(f, f2 + i);
        return fvcVar;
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
        int i2 = (int) (cn.q.x * 0.95f);
        this.P += cn.M(14.0f);
        t3c t3cVar = new t3c(im3.k(yuc.w0, j), 14.0f, cn.o());
        this.e = t3cVar;
        this.P = t3cVar.h() + cn.M(3.0f) + this.P;
        int i3 = this.a;
        if (h03.r(i3).x(j)) {
            i = 2131751724;
        } else {
            i = 2131751723;
        }
        t3c t3cVar2 = new t3c(uo6.M0(i, null), 14.0f, null);
        this.f = t3cVar2;
        this.P = t3cVar2.h() + cn.M(11.0f) + this.P;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = uo6.M0(2131751720, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = uo6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = uo6.i0(2131751719, str);
            if (!TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) i0);
            } else {
                spannableStringBuilder.append((CharSequence) str);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(12.0f));
            a(s24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = uo6.M0(2131751718, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = uo6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 < 0) {
            b2 = null;
            c2 = null;
        } else {
            b2 = cq7.w1(i3).b2(Long.valueOf(j));
            c2 = cq7.w1(i3).c2(j);
        }
        if (c2 == null && i4 > 0) {
            f = 14.0f;
            cq7.w1(i3).t3(0, cq7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            f = 14.0f;
        }
        if (c2 != null) {
            gp7 R0 = cq7.w1(i3).R0(j);
            this.O = R0;
            int max = Math.max(c2.common_chats_count, R0.g);
            if (max > 0) {
                this.r = a(uo6.G(max, "Groups", new Object[0]), uo6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                cf0 cf0Var = this.L;
                cf0Var.i(min);
                for (int i5 = 0; i5 < Math.min(3, this.O.e.size()); i5++) {
                    cf0Var.j(i5, i3, (TLObject) this.O.e.get(i5));
                }
                cf0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + cn.M(7.66f) + this.x;
        if (b2 != null && !b2.verified && !lvc.C(b2.id)) {
            if (b2.bot_verification_icon != 0) {
                if (c2 != null && (botVerification = c2.bot_verification) != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
                    this.h = new t3c(spannableStringBuilder2, 12.0f, null);
                    spannableStringBuilder2.setSpan(new co(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
                    spannableStringBuilder2.append(qh7.i0(botVerification.description, false));
                    t3c t3cVar3 = new t3c(spannableStringBuilder2, 12.0f, null);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    t3cVar3.a();
                    t3cVar3.l(5);
                    Point point = cn.q;
                    t3cVar3.o(Math.min(point.x, point.y) * 0.5f);
                    t3cVar3.q(this);
                    this.h = t3cVar3;
                    this.P = this.h.h() + cn.M(12.0f) + cn.M(15.33f) + this.P;
                } else {
                    this.h = null;
                    this.P += cn.M(f);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
                nr2 nr2Var = new nr2(2131231132, 0);
                nr2Var.L = 0.55f;
                nr2Var.M = -0.55f;
                nr2Var.r = cn.M(1.0f);
                nr2Var.s = cn.M(-1.0f);
                spannableStringBuilder3.setSpan(nr2Var, 0, 1, 33);
                spannableStringBuilder3.append((CharSequence) uo6.M0(2131751721, null));
                this.h = new t3c(spannableStringBuilder3, 12.0f, null);
                this.P = this.h.h() + cn.M(12.0f) + cn.M(15.33f) + this.P;
            }
        } else {
            this.h = null;
            this.P += cn.M(f);
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + cn.M(32.0f), i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, cq7.w1(i4).F1(this.d));
            }
        } else if (i == v28.V3 && ((Long) objArr[0]).longValue() == this.d) {
            gp7 R0 = cq7.w1(i4).R0(this.d);
            this.O = R0;
            int i5 = R0.g;
            fvc fvcVar = this.r;
            if (fvcVar != null && i5 > 0) {
                fvcVar.b = new t3c(uo6.G(i5, "Groups", new Object[0]), 12.0f, cn.o());
                int min = Math.min(3, this.O.e.size());
                cf0 cf0Var = this.L;
                cf0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    cf0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                cf0Var.a(true, true);
            } else {
                b(this.d, cq7.w1(i4).F1(this.d));
                requestLayout();
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        v28.f(i).b(this, v28.G0);
        v28.f(i).b(this, v28.V3);
        this.L.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v28.f(i).n(this, v28.G0);
        v28.f(i).n(this, v28.V3);
        this.L.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        super.onDraw(canvas);
        z6c z6cVar = this.b;
        if (d7c.h1(z6cVar)) {
            i = d7c.u0(d7c.za, z6cVar);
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
        oqa oqaVar = this.c;
        oqaVar.c(measuredWidth, i4, x, f4);
        float f5 = 16.0f;
        float f6 = 1.0f;
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), oqaVar.b(1.0f, 1));
        float f7 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = bs1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f8 = 14.0f;
        canvas.translate(0.0f, cn.M(14.0f));
        float M = x2 + cn.M(14.0f);
        t3c t3cVar = this.e;
        t3cVar.p = this.Q - cn.M(32.0f);
        t3cVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, this.e.h() + cn.M(3.0f));
        float h = this.e.h() + cn.M(3.0f) + M;
        t3c t3cVar2 = this.f;
        t3cVar2.p = this.Q - cn.M(32.0f);
        t3cVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, i2, canvas);
        canvas.translate(0.0f, this.f.h() + cn.M(11.0f));
        float h2 = this.f.h() + cn.M(11.0f) + h;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i5 >= arrayList.size()) {
                break;
            }
            if (i5 > 0) {
                canvas.translate(f7, cn.M(7.0f));
                h2 += cn.M(7.0f);
            }
            canvas.save();
            fvc fvcVar = (fvc) arrayList.get(i5);
            float f9 = f3;
            float M2 = (width - (this.Q / f3)) + cn.M(f5) + this.w;
            float f10 = h2;
            t3c t3cVar3 = fvcVar.a;
            float f11 = f8;
            boolean z2 = fvcVar.c;
            float f12 = f5;
            RectF rectF2 = fvcVar.d;
            float f13 = f6;
            float f14 = M2 - t3cVar3.c;
            float M3 = (width - (this.Q / f9)) + cn.M(f12) + this.w + cn.M(7.66f);
            t3cVar3.p = (M3 - f14) - cn.M(7.66f);
            int i6 = i5;
            t3cVar3.c(f14, t3cVar3.h() / f9, 0.7f, i2, canvas);
            float M4 = (width - (this.Q / f9)) + cn.M(f12) + this.w + cn.M(7.66f);
            float M5 = (width - (this.Q / f9)) + cn.M(f12) + this.w + cn.M(7.66f) + fvcVar.b.c;
            cf0 cf0Var = this.L;
            if (z2) {
                f = cf0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + cn.M(5.0f);
            } else {
                f = 0.0f;
            }
            rectF2.set(M4, f10, M5 + f, fvcVar.b.h() + f10);
            if (this.r == fvcVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-cn.M(4.0f), -cn.M(f9));
                float a2 = this.K.a(0.025f);
                f2 = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), fvcVar.b.h() / f9);
                k3a k3aVar = this.J;
                if (k3aVar != null) {
                    k3aVar.setBounds((int) rectF3.left, (int) (rectF3.top - f10), (int) rectF3.right, (int) (rectF3.bottom - f10));
                    k3aVar.draw(canvas);
                }
            } else {
                f2 = 4.0f;
            }
            t3c t3cVar4 = fvcVar.b;
            t3cVar4.p = (((this.Q / f9) + width) - cn.M(8.0f)) - M3;
            t3cVar4.c(M3, fvcVar.b.h() / f9, 1.0f, i2, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.Q / f9)) + cn.M(f12) + this.w + cn.M(7.66f) + fvcVar.b.c + cn.M(f2), cn.M(f13));
                cf0Var.g(canvas);
                canvas.translate(cf0Var.A + cn.M(f13), cn.M(13.0f) / f9);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f9), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f9));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, cn.M(f11));
            h2 = cn.M(f11) + f10;
            i5 = i6 + 1;
            f3 = f9;
            f8 = f11;
            f5 = f12;
            f6 = f13;
            f7 = 0.0f;
        }
        float f15 = f3;
        if (this.h != null) {
            canvas.translate(0.0f, cn.M(12.0f));
            t3c t3cVar5 = this.h;
            if (t3cVar5.f > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                t3cVar5.c(width - (t3cVar5.j() / f15), 0.0f, 0.7f, i2, canvas);
            } else {
                t3cVar5.p = this.Q - cn.M(32.0f);
                t3cVar5.c(width - (this.h.j() / f15), this.h.h() / f15, 0.7f, i2, canvas);
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), jz6.d(16.0f, (int) this.P, 0));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        ot1 ot1Var;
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
        k3a k3aVar = this.J;
        t71 t71Var = this.K;
        t71 t71Var2 = this.H;
        if (action == 0) {
            t71Var2.c(z2);
            t71Var.c(z);
            k3aVar.setState(z ? new int[]{16842919, 16842910} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (t71Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof wx1) && (ot1Var = ((wx1) T).t1) != null) {
                    ot1Var.e(true, false);
                }
            } else if (t71Var.i) {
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
            t71Var.c(false);
            t71Var2.c(false);
            k3aVar.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            t71Var.c(false);
            t71Var2.c(false);
            k3aVar.setState(new int[0]);
        }
        if (t71Var.i || t71Var2.i) {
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
