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
public final class u2b extends FrameLayout implements e8c {
    public final h8c H;
    public int I;
    public final kk7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public l4a a;
    public int b;
    public final yg0 c;
    public final p5b d;
    public int e;
    public final TextView f;
    public boolean h;
    public le0 n;
    public final byte r;
    public final RectF s;
    public rq6 w;
    public zp6 x;
    public final Location y;

    public u2b(int i, h8c h8cVar, Context context, boolean z) {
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
        this.I = hwc.w0;
        this.J = new kk7(this, (byte) 29);
        this.O = "";
        this.H = h8cVar;
        this.r = i;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        this.n = new le0((h8c) null);
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        j38.i(p5bVar);
        p5bVar.setTextSize(16);
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTypeface(cn.o());
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        p5bVar.setGravity(i2);
        p5bVar.setScrollNonFitText(true);
        boolean z2 = xo6.a0;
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
            addView(yg0Var, mgf.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = xo6.a0;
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
            addView(p5bVar, mgf.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            n9c.X(textView, l8c.u6, h8cVar);
            if (xo6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = xo6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, mgf.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(yg0Var, mgf.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = xo6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(p5bVar, mgf.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        u2b u2bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) <= 1.0E-6d && Math.abs(this.M - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.O)) {
            u2bVar = this;
        } else {
            this.K = true;
            u2bVar = this;
            Utilities.e.b(new t2b(u2bVar, d, d2, (byte) 0));
        }
        return u2bVar.O;
    }

    public final void b(fi7 fi7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        p5b p5bVar = this.d;
        yg0 yg0Var = this.c;
        h8c h8cVar = this.H;
        TextView textView = this.f;
        if (fi7Var != null && (message = fi7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232570);
            n9c.x(this, drawable, l8c.Wi, h8cVar, PorterDuff.Mode.MULTIPLY);
            int u0 = l8c.u0(l8c.cj, h8cVar);
            l4a g0 = l8c.g0(cn.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            sr2 sr2Var = new sr2(g0, drawable);
            int M = cn.M(42.0f);
            int M2 = cn.M(42.0f);
            sr2Var.h = M;
            sr2Var.n = M2;
            int M3 = cn.M(24.0f);
            int M4 = cn.M(24.0f);
            sr2Var.e = M3;
            sr2Var.f = M4;
            yg0Var.setImageDrawable(sr2Var);
            p5bVar.l(y50.f(p5bVar, pq7.v1(this.I).D1(km3.n(fi7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = fi7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), cn.q.x - cn.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = fi7Var.d1();
        if (fi7.x3(fi7Var.k)) {
            d1 = fi7.F1(fi7Var.k.fwd_from.from_id);
        }
        this.I = fi7Var.K1;
        if (!TextUtils.isEmpty(fi7Var.k.media.address)) {
            str = fi7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(fi7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.I;
            if (i > 0) {
                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(d1));
                if (a2 != null) {
                    this.n = new le0(0, a2);
                    charSequence = uwc.r(a2);
                    yg0Var.g(a2, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = fi7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-d1));
                if (N0 != null) {
                    le0 le0Var = new le0(N0);
                    this.n = le0Var;
                    charSequence = N0.title;
                    yg0Var.g(N0, le0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = fi7Var.k.media.geo;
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
                spannableString.setSpan(new go6(p5bVar, cn.M(100.0f), 0, h8cVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(fi7Var.k.media.title)) {
                charSequence = fi7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232570);
            n9c.x(this, drawable2, l8c.Wi, h8cVar, PorterDuff.Mode.MULTIPLY);
            int u02 = l8c.u0(l8c.cj, h8cVar);
            l4a g02 = l8c.g0(cn.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            sr2 sr2Var2 = new sr2(g02, drawable2);
            int M5 = cn.M(f);
            int M6 = cn.M(f);
            sr2Var2.h = M5;
            sr2Var2.n = M6;
            int M7 = cn.M(24.0f);
            int M8 = cn.M(24.0f);
            sr2Var2.e = M7;
            sr2Var2.f = M8;
            yg0Var.setImageDrawable(sr2Var2);
        }
        p5bVar.l(charSequence, false);
        double d = fi7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(fi7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + xo6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(xo6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(xo6.M0(2131748415, null));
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
        rq6 rq6Var = this.w;
        if (rq6Var == null) {
            zp6 zp6Var = this.x;
            if (zp6Var != null) {
                TLRPC.Message message = zp6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = rq6Var.c;
            i2 = rq6Var.d;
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
        boolean z3 = xo6.a0;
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
        h8c h8cVar = this.H;
        if (textView == null) {
            u0 = l8c.u0(l8c.hj, h8cVar);
        } else {
            u0 = l8c.u0(l8c.bj, h8cVar);
        }
        l8c.f2.setColor(u0);
        l8c.z2.setColor(u0);
        int alpha = l8c.f2.getAlpha();
        l8c.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, l8c.f2);
        l8c.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, l8c.f2);
        l8c.f2.setAlpha(alpha);
        if (z2) {
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(2131231136).mutate();
            }
            if (l8c.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = l8c.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(ds1.z(2, (int) rectF.centerX(), this.P), ds1.y(2, (int) rectF.centerY(), this.P), ds1.w(2, (int) rectF.centerX(), this.P), ds1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
            return;
        }
        String C = xo6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (l8c.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, cn.M(f), l8c.z2);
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

    public void setDialog(rq6 rq6Var) {
        this.w = rq6Var;
        this.I = rq6Var.e;
        yg0 yg0Var = this.c;
        yg0Var.getImageReceiver().d = this.I;
        boolean D = km3.D(rq6Var.a);
        int i = this.I;
        p5b p5bVar = this.d;
        if (D) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(rq6Var.a));
            if (a2 != null) {
                this.n.q(a2);
                p5bVar.l(j03.m(0, a2.first_name, a2.last_name), false);
                yg0Var.g(a2, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-rq6Var.a));
        if (N0 != null) {
            this.n.p(N0);
            p5bVar.l(N0.title, false);
            yg0Var.g(N0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = l8c.u0(l8c.cj, this.H)) != this.b) {
                this.b = u0;
                l8c.G1(this.a, u0, false);
                l8c.G1(this.a, u0, true);
                this.a.invalidateSelf();
                yg0 yg0Var = this.c;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
