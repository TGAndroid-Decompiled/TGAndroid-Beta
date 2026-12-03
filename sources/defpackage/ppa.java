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
public final class ppa extends FrameLayout implements otb {
    public final rtb E;
    public int F;
    public final opa G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public eg0 a;
    public int b;
    public final af0 c;
    public final tra d;
    public int e;
    public final TextView f;
    public boolean h;
    public oc0 n;
    public final byte r;
    public final RectF s;
    public hh6 w;
    public pg6 x;
    public final Location y;

    public ppa(int i, rtb rtbVar, Context context, boolean z) {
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
        this.F = xgc.t0;
        this.G = new opa(this, (byte) 0);
        this.L = "";
        this.E = rtbVar;
        this.r = i;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(21.0f));
        this.n = new oc0((rtb) null);
        tra traVar = new tra(context);
        this.d = traVar;
        ds7.i(traVar);
        traVar.setTextSize(16);
        uub.W(traVar, wtb.G6, rtbVar);
        traVar.setTypeface(ol.o());
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        traVar.setGravity(i2);
        traVar.setScrollNonFitText(true);
        boolean z2 = of6.a0;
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
            addView(af0Var, sye.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = of6.a0;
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
            addView(traVar, sye.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            uub.X(textView, wtb.A6, rtbVar);
            if (of6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = of6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, sye.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(af0Var, sye.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = of6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(traVar, sye.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        ppa ppaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            ppaVar = this;
        } else {
            this.H = true;
            ppaVar = this;
            Utilities.e.c(new npa(ppaVar, d, d2, (byte) 0));
        }
        return ppaVar.L;
    }

    public final void b(s87 s87Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        tra traVar = this.d;
        af0 af0Var = this.c;
        rtb rtbVar = this.E;
        TextView textView = this.f;
        if (s87Var != null && (message = s87Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232559);
            uub.x(this, drawable, wtb.ej, rtbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = wtb.v0(wtb.kj, rtbVar);
            eg0 h0 = wtb.h0(ol.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            po2 po2Var = new po2(h0, drawable);
            int M = ol.M(42.0f);
            int M2 = ol.M(42.0f);
            po2Var.h = M;
            po2Var.n = M2;
            int M3 = ol.M(24.0f);
            int M4 = ol.M(24.0f);
            po2Var.e = M3;
            po2Var.f = M4;
            af0Var.setImageDrawable(po2Var);
            traVar.l(z00.f(traVar, yg7.s1(this.F).A1(uh3.n(s87Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = s87Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), ol.q.x - ol.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = s87Var.Z0();
        if (s87.l3(s87Var.k)) {
            Z0 = s87.B1(s87Var.k.fwd_from.from_id);
        }
        this.F = s87Var.K1;
        if (!TextUtils.isEmpty(s87Var.k.media.address)) {
            str = s87Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(s87Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new oc0(0, X1);
                    charSequence = lhc.r(X1);
                    af0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = s87Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    oc0 oc0Var = new oc0(M0);
                    this.n = oc0Var;
                    charSequence = M0.title;
                    af0Var.g(M0, oc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = s87Var.k.media.geo;
                    charSequence = a(geoPoint2.lat, geoPoint2._long);
                    isEmpty = false;
                }
            }
        } else {
            f = 42.0f;
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (this.K == null) {
                SpannableString spannableString = new SpannableString("dkaraush has been here");
                this.K = spannableString;
                spannableString.setSpan(new xe6(traVar, ol.M(100.0f), 0, rtbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(s87Var.k.media.title)) {
                charSequence = s87Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232559);
            uub.x(this, drawable2, wtb.ej, rtbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = wtb.v0(wtb.kj, rtbVar);
            eg0 h02 = wtb.h0(ol.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            po2 po2Var2 = new po2(h02, drawable2);
            int M5 = ol.M(f);
            int M6 = ol.M(f);
            po2Var2.h = M5;
            po2Var2.n = M6;
            int M7 = ol.M(24.0f);
            int M8 = ol.M(24.0f);
            po2Var2.e = M7;
            po2Var2.f = M8;
            af0Var.setImageDrawable(po2Var2);
        }
        traVar.l(charSequence, false);
        double d = s87Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(s87Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + of6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(of6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(of6.M0(2131748522, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ol.d3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int v0;
        float f;
        hh6 hh6Var = this.w;
        if (hh6Var == null) {
            pg6 pg6Var = this.x;
            if (pg6Var != null) {
                TLRPC.Message message = pg6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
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
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 < currentTime && !z2) {
            return;
        }
        if (z2) {
            abs = 1.0f;
        } else {
            abs = Math.abs(i4 - currentTime) / i2;
        }
        float f2 = abs;
        boolean z3 = of6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = ol.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = ol.M(f4);
            float M3 = ol.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, ol.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - ol.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = ol.M(f4);
            float measuredWidth2 = getMeasuredWidth() - ol.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, ol.M(f3));
        }
        rtb rtbVar = this.E;
        if (textView == null) {
            v0 = wtb.v0(wtb.pj, rtbVar);
        } else {
            v0 = wtb.v0(wtb.jj, rtbVar);
        }
        wtb.l2.setColor(v0);
        wtb.F2.setColor(v0);
        int alpha = wtb.l2.getAlpha();
        wtb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, wtb.l2);
        wtb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, wtb.l2);
        wtb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (wtb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = wtb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(cq1.A(2, (int) rectF.centerX(), this.M), cq1.y(2, (int) rectF.centerY(), this.M), cq1.w(2, (int) rectF.centerX(), this.M), cq1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = of6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (wtb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, ol.M(f), wtb.F2);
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
        int M = ol.M(f);
        if (textView != null && !this.h) {
            i3 = (-ol.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(hh6 hh6Var) {
        this.w = hh6Var;
        this.F = hh6Var.e;
        af0 af0Var = this.c;
        af0Var.getImageReceiver().d = this.F;
        boolean D = uh3.D(hh6Var.a);
        int i = this.F;
        tra traVar = this.d;
        if (D) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(hh6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                traVar.l(ix2.m(0, X1.first_name, X1.last_name), false);
                af0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-hh6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            traVar.l(M0.title, false);
            af0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (this.a != null && (v0 = wtb.v0(wtb.kj, this.E)) != this.b) {
                this.b = v0;
                wtb.F1(this.a, v0, false);
                wtb.F1(this.a, v0, true);
                this.a.invalidateSelf();
                af0 af0Var = this.c;
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
