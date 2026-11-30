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
public final class mma extends FrameLayout implements hqb {
    public final kqb E;
    public int F;
    public final uj7 G;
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
    public final qoa d;
    public int e;
    public final TextView f;
    public boolean h;
    public rb0 n;
    public final byte r;
    public final RectF s;
    public le6 w;
    public td6 x;
    public final Location y;

    public mma(int i, kqb kqbVar, Context context, boolean z) {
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
        this.F = pdc.t0;
        this.G = new uj7(this, (byte) 28);
        this.L = "";
        this.E = kqbVar;
        this.r = i;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(21.0f));
        this.n = new rb0((kqb) null);
        qoa qoaVar = new qoa(context);
        this.d = qoaVar;
        ep7.i(qoaVar);
        qoaVar.setTextSize(16);
        nrb.W(qoaVar, pqb.G6, kqbVar);
        qoaVar.setTypeface(gl.o());
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        qoaVar.setGravity(i2);
        qoaVar.setScrollNonFitText(true);
        boolean z2 = sc6.a0;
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
            addView(de0Var, que.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = sc6.a0;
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
            addView(qoaVar, que.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            nrb.X(textView, pqb.A6, kqbVar);
            if (sc6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = sc6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, que.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(de0Var, que.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = sc6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(qoaVar, que.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        mma mmaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            mmaVar = this;
        } else {
            this.H = true;
            mmaVar = this;
            Utilities.e.c(new lma(mmaVar, d, d2, (byte) 0));
        }
        return mmaVar.L;
    }

    public final void b(y57 y57Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        qoa qoaVar = this.d;
        de0 de0Var = this.c;
        kqb kqbVar = this.E;
        TextView textView = this.f;
        if (y57Var != null && (message = y57Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232558);
            nrb.x(this, drawable, pqb.ej, kqbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = pqb.v0(pqb.kj, kqbVar);
            hf0 h0 = pqb.h0(gl.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            in2 in2Var = new in2(h0, drawable);
            int M = gl.M(42.0f);
            int M2 = gl.M(42.0f);
            in2Var.h = M;
            in2Var.n = M2;
            int M3 = gl.M(24.0f);
            int M4 = gl.M(24.0f);
            in2Var.e = M3;
            in2Var.f = M4;
            de0Var.setImageDrawable(in2Var);
            qoaVar.l(b00.f(qoaVar, ce7.s1(this.F).A1(fg3.n(y57Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = y57Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), gl.q.x - gl.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long Z0 = y57Var.Z0();
        if (y57.l3(y57Var.k)) {
            Z0 = y57.B1(y57Var.k.fwd_from.from_id);
        }
        this.F = y57Var.K1;
        if (!TextUtils.isEmpty(y57Var.k.media.address)) {
            str = y57Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(y57Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(Z0));
                if (X1 != null) {
                    this.n = new rb0(0, X1);
                    charSequence = cec.r(X1);
                    de0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = y57Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-Z0));
                if (M0 != null) {
                    rb0 rb0Var = new rb0(M0);
                    this.n = rb0Var;
                    charSequence = M0.title;
                    de0Var.g(M0, rb0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = y57Var.k.media.geo;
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
                spannableString.setSpan(new cc6(qoaVar, gl.M(100.0f), 0, kqbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(y57Var.k.media.title)) {
                charSequence = y57Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232558);
            nrb.x(this, drawable2, pqb.ej, kqbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = pqb.v0(pqb.kj, kqbVar);
            hf0 h02 = pqb.h0(gl.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            in2 in2Var2 = new in2(h02, drawable2);
            int M5 = gl.M(f);
            int M6 = gl.M(f);
            in2Var2.h = M5;
            in2Var2.n = M6;
            int M7 = gl.M(24.0f);
            int M8 = gl.M(24.0f);
            in2Var2.e = M7;
            in2Var2.f = M8;
            de0Var.setImageDrawable(in2Var2);
        }
        qoaVar.l(charSequence, false);
        double d = y57Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(y57Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + sc6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(sc6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(sc6.M0(2131748525, null));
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
        le6 le6Var = this.w;
        if (le6Var == null) {
            td6 td6Var = this.x;
            if (td6Var != null) {
                TLRPC.Message message = td6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = le6Var.c;
            i2 = le6Var.d;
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
        boolean z3 = sc6.a0;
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
        kqb kqbVar = this.E;
        if (textView == null) {
            v0 = pqb.v0(pqb.pj, kqbVar);
        } else {
            v0 = pqb.v0(pqb.jj, kqbVar);
        }
        pqb.l2.setColor(v0);
        pqb.F2.setColor(v0);
        int alpha = pqb.l2.getAlpha();
        pqb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, pqb.l2);
        pqb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, pqb.l2);
        pqb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (pqb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = pqb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(dp1.A(2, (int) rectF.centerX(), this.M), dp1.y(2, (int) rectF.centerY(), this.M), dp1.w(2, (int) rectF.centerX(), this.M), dp1.i(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = sc6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (pqb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, gl.M(f), pqb.F2);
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

    public void setDialog(le6 le6Var) {
        this.w = le6Var;
        this.F = le6Var.e;
        de0 de0Var = this.c;
        de0Var.getImageReceiver().d = this.F;
        boolean D = fg3.D(le6Var.a);
        int i = this.F;
        qoa qoaVar = this.d;
        if (D) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(le6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                qoaVar.l(uv2.m(0, X1.first_name, X1.last_name), false);
                de0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-le6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            qoaVar.l(M0.title, false);
            de0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (this.a != null && (v0 = pqb.v0(pqb.kj, this.E)) != this.b) {
                this.b = v0;
                pqb.F1(this.a, v0, false);
                pqb.F1(this.a, v0, true);
                this.a.invalidateSelf();
                de0 de0Var = this.c;
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
