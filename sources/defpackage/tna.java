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
public final class tna extends FrameLayout implements qrb {
    public final trb E;
    public int F;
    public final wk7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public hf0 a;
    public int b;
    public final de0 c;
    public final xpa d;
    public int e;
    public final TextView f;
    public boolean h;
    public rb0 n;
    public final byte r;
    public final RectF s;
    public qf6 w;
    public ye6 x;
    public final Location y;

    public tna(int i, trb trbVar, Context context, boolean z) {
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
        this.F = wec.t0;
        this.G = new wk7(this, (byte) 28);
        this.L = "";
        this.E = trbVar;
        this.r = i;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(21.0f));
        this.n = new rb0((trb) null);
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        lq7.i(xpaVar);
        xpaVar.setTextSize(16);
        vsb.W(xpaVar, xrb.G6, trbVar);
        xpaVar.setTypeface(hl.o());
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xpaVar.setGravity(i2);
        xpaVar.setScrollNonFitText(true);
        boolean z2 = xd6.a0;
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
            addView(de0Var, rwe.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = xd6.a0;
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
            addView(xpaVar, rwe.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            vsb.X(textView, xrb.A6, trbVar);
            if (xd6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = xd6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, rwe.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(de0Var, rwe.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = xd6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(xpaVar, rwe.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        tna tnaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            tnaVar = this;
        } else {
            this.H = true;
            tnaVar = this;
            Utilities.e.c(new sna(tnaVar, d, d2, (byte) 0));
        }
        return tnaVar.L;
    }

    public final void b(a77 a77Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        xpa xpaVar = this.d;
        de0 de0Var = this.c;
        trb trbVar = this.E;
        TextView textView = this.f;
        if (a77Var != null && (message = a77Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232558);
            vsb.x(this, drawable, xrb.ej, trbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = xrb.v0(xrb.kj, trbVar);
            hf0 h0 = xrb.h0(hl.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            jn2 jn2Var = new jn2(h0, drawable);
            int M = hl.M(42.0f);
            int M2 = hl.M(42.0f);
            jn2Var.h = M;
            jn2Var.n = M2;
            int M3 = hl.M(24.0f);
            int M4 = hl.M(24.0f);
            jn2Var.e = M3;
            jn2Var.f = M4;
            de0Var.setImageDrawable(jn2Var);
            xpaVar.l(b00.f(xpaVar, ef7.s1(this.F).A1(ig3.n(a77Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = a77Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), hl.q.x - hl.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = a77Var.Z0();
        if (a77.l3(a77Var.k)) {
            Z0 = a77.B1(a77Var.k.fwd_from.from_id);
        }
        this.F = a77Var.K1;
        if (!TextUtils.isEmpty(a77Var.k.media.address)) {
            str = a77Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(a77Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new rb0(0, X1);
                    charSequence = jfc.r(X1);
                    de0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = a77Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    rb0 rb0Var = new rb0(M0);
                    this.n = rb0Var;
                    charSequence = M0.title;
                    de0Var.g(M0, rb0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = a77Var.k.media.geo;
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
                spannableString.setSpan(new gd6(xpaVar, hl.M(100.0f), 0, trbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(a77Var.k.media.title)) {
                charSequence = a77Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232558);
            vsb.x(this, drawable2, xrb.ej, trbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = xrb.v0(xrb.kj, trbVar);
            hf0 h02 = xrb.h0(hl.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            jn2 jn2Var2 = new jn2(h02, drawable2);
            int M5 = hl.M(f);
            int M6 = hl.M(f);
            jn2Var2.h = M5;
            jn2Var2.n = M6;
            int M7 = hl.M(24.0f);
            int M8 = hl.M(24.0f);
            jn2Var2.e = M7;
            jn2Var2.f = M8;
            de0Var.setImageDrawable(jn2Var2);
        }
        xpaVar.l(charSequence, false);
        double d = a77Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(a77Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + xd6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(xd6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(xd6.M0(2131748525, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hl.d3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int v0;
        float f;
        qf6 qf6Var = this.w;
        if (qf6Var == null) {
            ye6 ye6Var = this.x;
            if (ye6Var != null) {
                TLRPC.Message message = ye6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = qf6Var.c;
            i2 = qf6Var.d;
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
        boolean z3 = xd6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = hl.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = hl.M(f4);
            float M3 = hl.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, hl.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - hl.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = hl.M(f4);
            float measuredWidth2 = getMeasuredWidth() - hl.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, hl.M(f3));
        }
        trb trbVar = this.E;
        if (textView == null) {
            v0 = xrb.v0(xrb.pj, trbVar);
        } else {
            v0 = xrb.v0(xrb.jj, trbVar);
        }
        xrb.l2.setColor(v0);
        xrb.F2.setColor(v0);
        int alpha = xrb.l2.getAlpha();
        xrb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, xrb.l2);
        xrb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, xrb.l2);
        xrb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (xrb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = xrb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(dp1.A(2, (int) rectF.centerX(), this.M), dp1.y(2, (int) rectF.centerY(), this.M), dp1.w(2, (int) rectF.centerX(), this.M), dp1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = xd6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (xrb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, hl.M(f), xrb.F2);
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
        int M = hl.M(f);
        if (textView != null && !this.h) {
            i3 = (-hl.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(qf6 qf6Var) {
        this.w = qf6Var;
        this.F = qf6Var.e;
        de0 de0Var = this.c;
        de0Var.getImageReceiver().d = this.F;
        boolean D = ig3.D(qf6Var.a);
        int i = this.F;
        xpa xpaVar = this.d;
        if (D) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(qf6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                xpaVar.l(wv2.m(0, X1.first_name, X1.last_name), false);
                de0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-qf6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            xpaVar.l(M0.title, false);
            de0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (this.a != null && (v0 = xrb.v0(xrb.kj, this.E)) != this.b) {
                this.b = v0;
                xrb.F1(this.a, v0, false);
                xrb.F1(this.a, v0, true);
                this.a.invalidateSelf();
                de0 de0Var = this.c;
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
