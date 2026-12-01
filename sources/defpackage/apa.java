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
public final class apa extends FrameLayout implements vsb {
    public final ysb E;
    public int F;
    public final zoa G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public rf0 a;
    public int b;
    public final ne0 c;
    public final dra d;
    public int e;
    public final TextView f;
    public boolean h;
    public bc0 n;
    public final byte r;
    public final RectF s;
    public og6 w;
    public wf6 x;
    public final Location y;

    public apa(int i, ysb ysbVar, Context context, boolean z) {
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
        this.F = bgc.t0;
        this.G = new zoa(this, (byte) 0);
        this.L = "";
        this.E = ysbVar;
        this.r = i;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(21.0f));
        this.n = new bc0((ysb) null);
        dra draVar = new dra(context);
        this.d = draVar;
        nr7.i(draVar);
        draVar.setTextSize(16);
        aub.W(draVar, ctb.G6, ysbVar);
        draVar.setTypeface(gl.o());
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        draVar.setGravity(i2);
        draVar.setScrollNonFitText(true);
        boolean z2 = ve6.a0;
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
            addView(ne0Var, uxe.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = ve6.a0;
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
            addView(draVar, uxe.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            aub.X(textView, ctb.A6, ysbVar);
            if (ve6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = ve6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, uxe.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(ne0Var, uxe.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = ve6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(draVar, uxe.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        apa apaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            apaVar = this;
        } else {
            this.H = true;
            apaVar = this;
            Utilities.e.c(new yoa(apaVar, d, d2, (byte) 0));
        }
        return apaVar.L;
    }

    public final void b(a87 a87Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        dra draVar = this.d;
        ne0 ne0Var = this.c;
        ysb ysbVar = this.E;
        TextView textView = this.f;
        if (a87Var != null && (message = a87Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232558);
            aub.x(this, drawable, ctb.ej, ysbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = ctb.v0(ctb.kj, ysbVar);
            rf0 h0 = ctb.h0(gl.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            co2 co2Var = new co2(h0, drawable);
            int M = gl.M(42.0f);
            int M2 = gl.M(42.0f);
            co2Var.h = M;
            co2Var.n = M2;
            int M3 = gl.M(24.0f);
            int M4 = gl.M(24.0f);
            co2Var.e = M3;
            co2Var.f = M4;
            ne0Var.setImageDrawable(co2Var);
            draVar.l(m00.f(draVar, fg7.s1(this.F).A1(bh3.n(a87Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = a87Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), gl.q.x - gl.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = a87Var.Z0();
        if (a87.l3(a87Var.k)) {
            Z0 = a87.B1(a87Var.k.fwd_from.from_id);
        }
        this.F = a87Var.K1;
        if (!TextUtils.isEmpty(a87Var.k.media.address)) {
            str = a87Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(a87Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new bc0(0, X1);
                    charSequence = ogc.r(X1);
                    ne0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = a87Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    bc0 bc0Var = new bc0(M0);
                    this.n = bc0Var;
                    charSequence = M0.title;
                    ne0Var.g(M0, bc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = a87Var.k.media.geo;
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
                spannableString.setSpan(new ee6(draVar, gl.M(100.0f), 0, ysbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(a87Var.k.media.title)) {
                charSequence = a87Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232558);
            aub.x(this, drawable2, ctb.ej, ysbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = ctb.v0(ctb.kj, ysbVar);
            rf0 h02 = ctb.h0(gl.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            co2 co2Var2 = new co2(h02, drawable2);
            int M5 = gl.M(f);
            int M6 = gl.M(f);
            co2Var2.h = M5;
            co2Var2.n = M6;
            int M7 = gl.M(24.0f);
            int M8 = gl.M(24.0f);
            co2Var2.e = M7;
            co2Var2.f = M8;
            ne0Var.setImageDrawable(co2Var2);
        }
        draVar.l(charSequence, false);
        double d = a87Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(a87Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + ve6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(ve6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(ve6.M0(2131748525, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.d3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int v0;
        float f;
        og6 og6Var = this.w;
        if (og6Var == null) {
            wf6 wf6Var = this.x;
            if (wf6Var != null) {
                TLRPC.Message message = wf6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = og6Var.c;
            i2 = og6Var.d;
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
        boolean z3 = ve6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = gl.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = gl.M(f4);
            float M3 = gl.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, gl.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - gl.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = gl.M(f4);
            float measuredWidth2 = getMeasuredWidth() - gl.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, gl.M(f3));
        }
        ysb ysbVar = this.E;
        if (textView == null) {
            v0 = ctb.v0(ctb.pj, ysbVar);
        } else {
            v0 = ctb.v0(ctb.jj, ysbVar);
        }
        ctb.l2.setColor(v0);
        ctb.F2.setColor(v0);
        int alpha = ctb.l2.getAlpha();
        ctb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, ctb.l2);
        ctb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, ctb.l2);
        ctb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (ctb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = ctb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(pp1.A(2, (int) rectF.centerX(), this.M), pp1.y(2, (int) rectF.centerY(), this.M), pp1.w(2, (int) rectF.centerX(), this.M), pp1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = ve6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (ctb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, gl.M(f), ctb.F2);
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
        int M = gl.M(f);
        if (textView != null && !this.h) {
            i3 = (-gl.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(og6 og6Var) {
        this.w = og6Var;
        this.F = og6Var.e;
        ne0 ne0Var = this.c;
        ne0Var.getImageReceiver().d = this.F;
        boolean D = bh3.D(og6Var.a);
        int i = this.F;
        dra draVar = this.d;
        if (D) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(og6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                draVar.l(pw2.m(0, X1.first_name, X1.last_name), false);
                ne0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-og6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            draVar.l(M0.title, false);
            ne0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (this.a != null && (v0 = ctb.v0(ctb.kj, this.E)) != this.b) {
                this.b = v0;
                ctb.F1(this.a, v0, false);
                ctb.F1(this.a, v0, true);
                this.a.invalidateSelf();
                ne0 ne0Var = this.c;
                if (ne0Var != null) {
                    ne0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
