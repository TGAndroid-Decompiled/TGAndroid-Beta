package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class u1b extends FrameLayout implements w6c {
    public final z6c H;
    public int I;
    public final vj7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public k3a a;
    public int b;
    public final yg0 c;
    public final q4b d;
    public int e;
    public final TextView f;
    public boolean h;
    public le0 n;
    public final byte r;
    public final RectF s;
    public oq6 w;
    public wp6 x;
    public final Location y;

    public u1b(int i, z6c z6cVar, Context context, boolean z) {
        super(context);
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        int i4;
        float f4;
        float f5;
        int i5;
        float f6;
        float f7;
        int i6;
        float f8;
        this.s = new RectF();
        this.y = new Location("network");
        this.I = yuc.w0;
        this.J = new vj7(this, (byte) 29);
        this.O = "";
        this.H = z6cVar;
        this.r = i;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        this.n = new le0((z6c) null);
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        v28.i(q4bVar);
        q4bVar.setTextSize(16);
        f8c.W(q4bVar, d7c.A6, z6cVar);
        q4bVar.setTypeface(cn.o());
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        q4bVar.setGravity(i2);
        q4bVar.setScrollNonFitText(true);
        boolean z2 = uo6.a0;
        if (z) {
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            if (z2) {
                f4 = 0.0f;
            } else {
                f4 = 15.0f;
            }
            if (z2) {
                f5 = 15.0f;
            } else {
                f5 = 0.0f;
            }
            addView(yg0Var, eff.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = uo6.a0;
            if (z3) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            int i8 = i5 | 48;
            if (z3) {
                f6 = i;
            } else {
                f6 = 73.0f;
            }
            if (z3) {
                f7 = 73.0f;
            } else {
                f7 = 16.0f;
            }
            addView(q4bVar, eff.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            f8c.X(textView, d7c.u6, z6cVar);
            if (uo6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = uo6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, eff.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            if (z2) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i10 = i3 | 48;
            if (z2) {
                f = 0.0f;
            } else {
                f = 15.0f;
            }
            if (z2) {
                f2 = 15.0f;
            } else {
                f2 = 0.0f;
            }
            addView(yg0Var, eff.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = uo6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(q4bVar, eff.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        u1b u1bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) <= 1.0E-6d && Math.abs(this.M - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.O)) {
            u1bVar = this;
        } else {
            this.K = true;
            u1bVar = this;
            Utilities.e.b(new t1b(u1bVar, d, d2, (byte) 0));
        }
        return u1bVar.O;
    }

    public final void b(qh7 qh7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        q4b q4bVar = this.d;
        yg0 yg0Var = this.c;
        z6c z6cVar = this.H;
        TextView textView = this.f;
        if (qh7Var != null && (message = qh7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232570);
            f8c.x(this, drawable, d7c.Wi, z6cVar, PorterDuff.Mode.MULTIPLY);
            int u0 = d7c.u0(d7c.cj, z6cVar);
            k3a g0 = d7c.g0(cn.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            qr2 qr2Var = new qr2(g0, drawable);
            int M = cn.M(42.0f);
            int M2 = cn.M(42.0f);
            qr2Var.h = M;
            qr2Var.n = M2;
            int M3 = cn.M(24.0f);
            int M4 = cn.M(24.0f);
            qr2Var.e = M3;
            qr2Var.f = M4;
            yg0Var.setImageDrawable(qr2Var);
            q4bVar.l(y50.f(q4bVar, cq7.w1(this.I).E1(im3.n(qh7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = qh7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), cn.q.x - cn.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = qh7Var.d1();
        if (qh7.x3(qh7Var.k)) {
            d1 = qh7.F1(qh7Var.k.fwd_from.from_id);
        }
        this.I = qh7Var.K1;
        if (!TextUtils.isEmpty(qh7Var.k.media.address)) {
            str = qh7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(qh7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.I;
            if (i > 0) {
                TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new le0(0, b2);
                    charSequence = lvc.r(b2);
                    yg0Var.g(b2, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = qh7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    le0 le0Var = new le0(O0);
                    this.n = le0Var;
                    charSequence = O0.title;
                    yg0Var.g(O0, le0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = qh7Var.k.media.geo;
                    charSequence = a(geoPoint2.lat, geoPoint2._long);
                    isEmpty = false;
                }
            }
        } else {
            f = 42.0f;
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (this.N == null) {
                SpannableString spannableString = new SpannableString("dkaraush has been here");
                this.N = spannableString;
                spannableString.setSpan(new do6(q4bVar, cn.M(100.0f), 0, z6cVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(qh7Var.k.media.title)) {
                charSequence = qh7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232570);
            f8c.x(this, drawable2, d7c.Wi, z6cVar, PorterDuff.Mode.MULTIPLY);
            int u02 = d7c.u0(d7c.cj, z6cVar);
            k3a g02 = d7c.g0(cn.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            qr2 qr2Var2 = new qr2(g02, drawable2);
            int M5 = cn.M(f);
            int M6 = cn.M(f);
            qr2Var2.h = M5;
            qr2Var2.n = M6;
            int M7 = cn.M(24.0f);
            int M8 = cn.M(24.0f);
            qr2Var2.e = M7;
            qr2Var2.f = M8;
            yg0Var.setImageDrawable(qr2Var2);
        }
        q4bVar.l(charSequence, false);
        double d = qh7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(qh7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + uo6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(uo6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(uo6.M0(2131748418, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn.g3(this.J);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.J);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int u0;
        float f;
        oq6 oq6Var = this.w;
        if (oq6Var == null) {
            wp6 wp6Var = this.x;
            if (wp6Var != null) {
                TLRPC.Message message = wp6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = oq6Var.c;
            i2 = oq6Var.d;
        }
        int i4 = i;
        if (i2 == Integer.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        int currentTime = ConnectionsManager.getInstance(this.I).getCurrentTime();
        if (i4 < currentTime && !z2) {
            return;
        }
        if (z2) {
            abs = 1.0f;
        } else {
            abs = Math.abs(i4 - currentTime) / i2;
        }
        float f2 = abs;
        boolean z3 = uo6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = cn.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = cn.M(f4);
            float M3 = cn.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, cn.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - cn.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = cn.M(f4);
            float measuredWidth2 = getMeasuredWidth() - cn.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, cn.M(f3));
        }
        z6c z6cVar = this.H;
        if (textView == null) {
            u0 = d7c.u0(d7c.hj, z6cVar);
        } else {
            u0 = d7c.u0(d7c.bj, z6cVar);
        }
        d7c.f2.setColor(u0);
        d7c.z2.setColor(u0);
        int alpha = d7c.f2.getAlpha();
        d7c.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, d7c.f2);
        d7c.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, d7c.f2);
        d7c.f2.setAlpha(alpha);
        if (z2) {
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(2131231136).mutate();
            }
            if (d7c.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = d7c.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(bs1.z(2, (int) rectF.centerX(), this.P), bs1.y(2, (int) rectF.centerY(), this.P), bs1.w(2, (int) rectF.centerX(), this.P), bs1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
            return;
        }
        String C = uo6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (d7c.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, cn.M(f), d7c.z2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        TextView textView = this.f;
        if (textView != null) {
            f = 66.0f;
        } else {
            f = 54.0f;
        }
        int M = cn.M(f);
        if (textView != null && !this.h) {
            i3 = (-cn.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(oq6 oq6Var) {
        this.w = oq6Var;
        this.I = oq6Var.e;
        yg0 yg0Var = this.c;
        yg0Var.getImageReceiver().d = this.I;
        boolean D = im3.D(oq6Var.a);
        int i = this.I;
        q4b q4bVar = this.d;
        if (D) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(oq6Var.a));
            if (b2 != null) {
                this.n.q(b2);
                q4bVar.l(h03.m(0, b2.first_name, b2.last_name), false);
                yg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-oq6Var.a));
        if (O0 != null) {
            this.n.p(O0);
            q4bVar.l(O0.title, false);
            yg0Var.g(O0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = d7c.u0(d7c.cj, this.H)) != this.b) {
                this.b = u0;
                d7c.G1(this.a, u0, false);
                d7c.G1(this.a, u0, true);
                this.a.invalidateSelf();
                yg0 yg0Var = this.c;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
