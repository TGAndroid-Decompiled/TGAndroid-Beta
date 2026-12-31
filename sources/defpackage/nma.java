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
public final class nma extends FrameLayout implements tue {
    public final wue H;
    public int I;
    public final o6a J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public rq9 a;
    public int b;
    public final wf0 c;
    public final kpa d;
    public int e;
    public final TextView f;
    public boolean h;
    public nd0 n;
    public final byte r;
    public final RectF s;
    public hh6 w;
    public qg6 x;
    public final Location y;

    public nma(int i, wue wueVar, Context context, boolean z) {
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
        this.I = zhf.w0;
        this.J = new o6a(this, (byte) 3);
        this.O = "";
        this.H = wueVar;
        this.r = i;
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(21.0f));
        this.n = new nd0((wue) null);
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        ws7.i(kpaVar);
        kpaVar.setTextSize(16);
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTypeface(pm.o());
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kpaVar.setGravity(i2);
        kpaVar.setScrollNonFitText(true);
        boolean z2 = rf6.a0;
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
            addView(wf0Var, g2i.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = rf6.a0;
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
            addView(kpaVar, g2i.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            bwe.X(textView, ave.u6, wueVar);
            if (rf6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = rf6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, g2i.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(wf0Var, g2i.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = rf6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(kpaVar, g2i.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        nma nmaVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) <= 1.0E-6d && Math.abs(this.M - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.O)) {
            nmaVar = this;
        } else {
            this.K = true;
            nmaVar = this;
            Utilities.e.b(new mma(nmaVar, d, d2, (byte) 0));
        }
        return nmaVar.O;
    }

    public final void b(z77 z77Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        fac facVar;
        kpa kpaVar = this.d;
        wf0 wf0Var = this.c;
        wue wueVar = this.H;
        TextView textView = this.f;
        if (z77Var != null && (facVar = z77Var.k) != null && facVar.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232570);
            bwe.x(this, drawable, ave.Wi, wueVar, PorterDuff.Mode.MULTIPLY);
            int u0 = ave.u0(ave.cj, wueVar);
            rq9 g0 = ave.g0(pm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            in2 in2Var = new in2(g0, drawable);
            int M = pm.M(42.0f);
            int M2 = pm.M(42.0f);
            in2Var.h = M;
            in2Var.n = M2;
            int M3 = pm.M(24.0f);
            int M4 = pm.M(24.0f);
            in2Var.e = M3;
            in2Var.f = M4;
            wf0Var.setImageDrawable(in2Var);
            kpaVar.l(c50.f(kpaVar, gg7.w1(this.I).E1(nth.n(z77Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = z77Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), pm.q.x - pm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = z77Var.d1();
        if (z77.z3(z77Var.k)) {
            d1 = z77.G1(z77Var.k.fwd_from.from_id);
        }
        this.I = z77Var.K1;
        if (!TextUtils.isEmpty(z77Var.k.media.address)) {
            str = z77Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(z77Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.I;
            if (i > 0) {
                s8d b2 = gg7.w1(i2).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new nd0(0, b2);
                    charSequence = iif.r(b2);
                    wf0Var.g(b2, this.n);
                } else {
                    lyb lybVar = z77Var.k.media.geo;
                    charSequence = a(lybVar.lat, lybVar._long);
                    isEmpty = false;
                }
            } else {
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    nd0 nd0Var = new nd0(O0);
                    this.n = nd0Var;
                    charSequence = O0.title;
                    wf0Var.g(O0, nd0Var);
                } else {
                    lyb lybVar2 = z77Var.k.media.geo;
                    charSequence = a(lybVar2.lat, lybVar2._long);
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
                spannableString.setSpan(new je6(kpaVar, pm.M(100.0f), 0, wueVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(z77Var.k.media.title)) {
                charSequence = z77Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232570);
            bwe.x(this, drawable2, ave.Wi, wueVar, PorterDuff.Mode.MULTIPLY);
            int u02 = ave.u0(ave.cj, wueVar);
            rq9 g02 = ave.g0(pm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            in2 in2Var2 = new in2(g02, drawable2);
            int M5 = pm.M(f);
            int M6 = pm.M(f);
            in2Var2.h = M5;
            in2Var2.n = M6;
            int M7 = pm.M(24.0f);
            int M8 = pm.M(24.0f);
            in2Var2.e = M7;
            in2Var2.f = M8;
            wf0Var.setImageDrawable(in2Var2);
        }
        kpaVar.l(charSequence, false);
        double d = z77Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(z77Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + rf6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(rf6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(rf6.M0(2131748415, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm.h3(this.J);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.J);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int u0;
        float f;
        hh6 hh6Var = this.w;
        if (hh6Var == null) {
            qg6 qg6Var = this.x;
            if (qg6Var != null) {
                fac facVar = qg6Var.b;
                int i3 = facVar.date;
                i2 = facVar.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = hh6Var.c;
            i2 = hh6Var.d;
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
        boolean z3 = rf6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = pm.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = pm.M(f4);
            float M3 = pm.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, pm.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - pm.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = pm.M(f4);
            float measuredWidth2 = getMeasuredWidth() - pm.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, pm.M(f3));
        }
        wue wueVar = this.H;
        if (textView == null) {
            u0 = ave.u0(ave.hj, wueVar);
        } else {
            u0 = ave.u0(ave.bj, wueVar);
        }
        ave.f2.setColor(u0);
        ave.z2.setColor(u0);
        int alpha = ave.f2.getAlpha();
        ave.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, ave.f2);
        ave.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, ave.f2);
        ave.f2.setAlpha(alpha);
        if (z2) {
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(2131231136).mutate();
            }
            if (ave.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = ave.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(vp1.z(2, (int) rectF.centerX(), this.P), vp1.y(2, (int) rectF.centerY(), this.P), vp1.w(2, (int) rectF.centerX(), this.P), vp1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
            return;
        }
        String C = rf6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (ave.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, pm.M(f), ave.z2);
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
        int M = pm.M(f);
        if (textView != null && !this.h) {
            i3 = (-pm.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(hh6 hh6Var) {
        this.w = hh6Var;
        this.I = hh6Var.e;
        wf0 wf0Var = this.c;
        wf0Var.getImageReceiver().d = this.I;
        boolean D = nth.D(hh6Var.a);
        int i = this.I;
        kpa kpaVar = this.d;
        if (D) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(hh6Var.a));
            if (b2 != null) {
                this.n.p(b2);
                kpaVar.l(uv2.m(0, b2.first_name, b2.last_name), false);
                wf0Var.g(b2, this.n);
                return;
            }
            return;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-hh6Var.a));
        if (O0 != null) {
            this.n.o(O0);
            kpaVar.l(O0.title, false);
            wf0Var.g(O0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = ave.u0(ave.cj, this.H)) != this.b) {
                this.b = u0;
                ave.G1(this.a, u0, false);
                ave.G1(this.a, u0, true);
                this.a.invalidateSelf();
                wf0 wf0Var = this.c;
                if (wf0Var != null) {
                    wf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
