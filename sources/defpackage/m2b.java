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
public final class m2b extends FrameLayout implements hrd {
    public final krd H;
    public int I;
    public final ak7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public e4a a;
    public int b;
    public final vg0 c;
    public final i5b d;
    public int e;
    public final TextView f;
    public boolean h;
    public je0 n;
    public final byte r;
    public final RectF s;
    public kq6 w;
    public sp6 x;
    public final Location y;

    public m2b(int i, krd krdVar, Context context, boolean z) {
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
        this.I = mfe.w0;
        this.J = new ak7(this, (byte) 29);
        this.O = "";
        this.H = krdVar;
        this.r = i;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(21.0f));
        this.n = new je0((krd) null);
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        e38.i(i5bVar);
        i5bVar.setTextSize(16);
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setTypeface(an.o());
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        i5bVar.setGravity(i2);
        i5bVar.setScrollNonFitText(true);
        boolean z2 = qo6.a0;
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
            addView(vg0Var, tzg.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = qo6.a0;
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
            addView(i5bVar, tzg.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            qsd.X(textView, ord.u6, krdVar);
            if (qo6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = qo6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, tzg.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(vg0Var, tzg.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = qo6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(i5bVar, tzg.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        m2b m2bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) <= 1.0E-6d && Math.abs(this.M - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.O)) {
            m2bVar = this;
        } else {
            this.K = true;
            m2bVar = this;
            Utilities.e.b(new l2b(m2bVar, d, d2, (byte) 0));
        }
        return m2bVar.O;
    }

    public final void b(vh7 vh7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        i5b i5bVar = this.d;
        vg0 vg0Var = this.c;
        krd krdVar = this.H;
        TextView textView = this.f;
        if (vh7Var != null && (message = vh7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232570);
            qsd.x(this, drawable, ord.Wi, krdVar, PorterDuff.Mode.MULTIPLY);
            int u0 = ord.u0(ord.cj, krdVar);
            e4a g0 = ord.g0(an.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            kr2 kr2Var = new kr2(g0, drawable);
            int M = an.M(42.0f);
            int M2 = an.M(42.0f);
            kr2Var.h = M;
            kr2Var.n = M2;
            int M3 = an.M(24.0f);
            int M4 = an.M(24.0f);
            kr2Var.e = M3;
            kr2Var.f = M4;
            vg0Var.setImageDrawable(kr2Var);
            i5bVar.l(w50.f(i5bVar, kq7.w1(this.I).E1(dm3.n(vh7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = vh7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), an.q.x - an.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = vh7Var.d1();
        if (vh7.x3(vh7Var.k)) {
            d1 = vh7.F1(vh7Var.k.fwd_from.from_id);
        }
        this.I = vh7Var.K1;
        if (!TextUtils.isEmpty(vh7Var.k.media.address)) {
            str = vh7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(vh7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.I;
            if (i > 0) {
                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new je0(0, b2);
                    charSequence = zfe.r(b2);
                    vg0Var.g(b2, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = vh7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    je0 je0Var = new je0(O0);
                    this.n = je0Var;
                    charSequence = O0.title;
                    vg0Var.g(O0, je0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = vh7Var.k.media.geo;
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
                spannableString.setSpan(new zn6(i5bVar, an.M(100.0f), 0, krdVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(vh7Var.k.media.title)) {
                charSequence = vh7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232570);
            qsd.x(this, drawable2, ord.Wi, krdVar, PorterDuff.Mode.MULTIPLY);
            int u02 = ord.u0(ord.cj, krdVar);
            e4a g02 = ord.g0(an.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            kr2 kr2Var2 = new kr2(g02, drawable2);
            int M5 = an.M(f);
            int M6 = an.M(f);
            kr2Var2.h = M5;
            kr2Var2.n = M6;
            int M7 = an.M(24.0f);
            int M8 = an.M(24.0f);
            kr2Var2.e = M7;
            kr2Var2.f = M8;
            vg0Var.setImageDrawable(kr2Var2);
        }
        i5bVar.l(charSequence, false);
        double d = vh7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(vh7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + qo6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(qo6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(qo6.M0(2131748418, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an.h3(this.J);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.J);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int u0;
        float f;
        kq6 kq6Var = this.w;
        if (kq6Var == null) {
            sp6 sp6Var = this.x;
            if (sp6Var != null) {
                TLRPC.Message message = sp6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = kq6Var.c;
            i2 = kq6Var.d;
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
        boolean z3 = qo6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = an.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = an.M(f4);
            float M3 = an.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, an.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - an.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = an.M(f4);
            float measuredWidth2 = getMeasuredWidth() - an.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, an.M(f3));
        }
        krd krdVar = this.H;
        if (textView == null) {
            u0 = ord.u0(ord.hj, krdVar);
        } else {
            u0 = ord.u0(ord.bj, krdVar);
        }
        ord.f2.setColor(u0);
        ord.z2.setColor(u0);
        int alpha = ord.f2.getAlpha();
        ord.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, ord.f2);
        ord.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, ord.f2);
        ord.f2.setAlpha(alpha);
        if (z2) {
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(2131231136).mutate();
            }
            if (ord.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = ord.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(xr1.z(2, (int) rectF.centerX(), this.P), xr1.y(2, (int) rectF.centerY(), this.P), xr1.w(2, (int) rectF.centerX(), this.P), xr1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
            return;
        }
        String C = qo6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (ord.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, an.M(f), ord.z2);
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
        int M = an.M(f);
        if (textView != null && !this.h) {
            i3 = (-an.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(kq6 kq6Var) {
        this.w = kq6Var;
        this.I = kq6Var.e;
        vg0 vg0Var = this.c;
        vg0Var.getImageReceiver().d = this.I;
        boolean D = dm3.D(kq6Var.a);
        int i = this.I;
        i5b i5bVar = this.d;
        if (D) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(kq6Var.a));
            if (b2 != null) {
                this.n.q(b2);
                i5bVar.l(b03.m(0, b2.first_name, b2.last_name), false);
                vg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-kq6Var.a));
        if (O0 != null) {
            this.n.p(O0);
            i5bVar.l(O0.title, false);
            vg0Var.g(O0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = ord.u0(ord.cj, this.H)) != this.b) {
                this.b = u0;
                ord.G1(this.a, u0, false);
                ord.G1(this.a, u0, true);
                this.a.invalidateSelf();
                vg0 vg0Var = this.c;
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
