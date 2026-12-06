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
public final class kra extends FrameLayout implements kvb {
    public final nvb E;
    public int F;
    public final jra G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public kg0 a;
    public int b;
    public final gf0 c;
    public final tta d;
    public int e;
    public final TextView f;
    public boolean h;
    public uc0 n;
    public final byte r;
    public final RectF s;
    public yh6 w;
    public gh6 x;
    public final Location y;

    public kra(int i, nvb nvbVar, Context context, boolean z) {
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
        this.F = uic.t0;
        this.G = new jra(this, (byte) 0);
        this.L = "";
        this.E = nvbVar;
        this.r = i;
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(21.0f));
        this.n = new uc0((nvb) null);
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        yt7.i(ttaVar);
        ttaVar.setTextSize(16);
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setTypeface(ul.o());
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ttaVar.setGravity(i2);
        ttaVar.setScrollNonFitText(true);
        boolean z2 = fg6.a0;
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
            addView(gf0Var, n0f.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = fg6.a0;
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
            addView(ttaVar, n0f.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            qwb.X(textView, svb.A6, nvbVar);
            if (fg6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = fg6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, n0f.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(gf0Var, n0f.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = fg6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(ttaVar, n0f.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        kra kraVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            kraVar = this;
        } else {
            this.H = true;
            kraVar = this;
            Utilities.e.b(new ira(kraVar, d, d2, (byte) 0));
        }
        return kraVar.L;
    }

    public final void b(k97 k97Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        tta ttaVar = this.d;
        gf0 gf0Var = this.c;
        nvb nvbVar = this.E;
        TextView textView = this.f;
        if (k97Var != null && (message = k97Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232563);
            qwb.x(this, drawable, svb.cj, nvbVar, PorterDuff.Mode.MULTIPLY);
            int w0 = svb.w0(svb.ij, nvbVar);
            kg0 h0 = svb.h0(ul.M(42.0f), w0, w0);
            this.a = h0;
            this.b = w0;
            uo2 uo2Var = new uo2(h0, drawable);
            int M = ul.M(42.0f);
            int M2 = ul.M(42.0f);
            uo2Var.h = M;
            uo2Var.n = M2;
            int M3 = ul.M(24.0f);
            int M4 = ul.M(24.0f);
            uo2Var.e = M3;
            uo2Var.f = M4;
            gf0Var.setImageDrawable(uo2Var);
            ttaVar.l(f10.f(ttaVar, qh7.s1(this.F).A1(ai3.n(k97Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = k97Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), ul.q.x - ul.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = k97Var.a1();
        if (k97.m3(k97Var.k)) {
            a1 = k97.C1(k97Var.k.fwd_from.from_id);
        }
        this.F = k97Var.K1;
        if (!TextUtils.isEmpty(k97Var.k.media.address)) {
            str = k97Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(k97Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new uc0(0, X1);
                    charSequence = ijc.r(X1);
                    gf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = k97Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    uc0 uc0Var = new uc0(M0);
                    this.n = uc0Var;
                    charSequence = M0.title;
                    gf0Var.g(M0, uc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = k97Var.k.media.geo;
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
                spannableString.setSpan(new of6(ttaVar, ul.M(100.0f), 0, nvbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(k97Var.k.media.title)) {
                charSequence = k97Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232563);
            qwb.x(this, drawable2, svb.cj, nvbVar, PorterDuff.Mode.MULTIPLY);
            int w02 = svb.w0(svb.ij, nvbVar);
            kg0 h02 = svb.h0(ul.M(f), w02, w02);
            this.a = h02;
            this.b = w02;
            uo2 uo2Var2 = new uo2(h02, drawable2);
            int M5 = ul.M(f);
            int M6 = ul.M(f);
            uo2Var2.h = M5;
            uo2Var2.n = M6;
            int M7 = ul.M(24.0f);
            int M8 = ul.M(24.0f);
            uo2Var2.e = M7;
            uo2Var2.f = M8;
            gf0Var.setImageDrawable(uo2Var2);
        }
        ttaVar.l(charSequence, false);
        double d = k97Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(k97Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + fg6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(fg6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(fg6.M0(2131748523, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ul.e3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int w0;
        float f;
        yh6 yh6Var = this.w;
        if (yh6Var == null) {
            gh6 gh6Var = this.x;
            if (gh6Var != null) {
                TLRPC.Message message = gh6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = yh6Var.c;
            i2 = yh6Var.d;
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
        boolean z3 = fg6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = ul.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = ul.M(f4);
            float M3 = ul.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, ul.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - ul.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = ul.M(f4);
            float measuredWidth2 = getMeasuredWidth() - ul.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, ul.M(f3));
        }
        nvb nvbVar = this.E;
        if (textView == null) {
            w0 = svb.w0(svb.nj, nvbVar);
        } else {
            w0 = svb.w0(svb.hj, nvbVar);
        }
        svb.l2.setColor(w0);
        svb.F2.setColor(w0);
        int alpha = svb.l2.getAlpha();
        svb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, svb.l2);
        svb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, svb.l2);
        svb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (svb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = svb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(iq1.A(2, (int) rectF.centerX(), this.M), iq1.z(2, (int) rectF.centerY(), this.M), iq1.x(2, (int) rectF.centerX(), this.M), iq1.k(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = fg6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (svb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, ul.M(f), svb.F2);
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
        int M = ul.M(f);
        if (textView != null && !this.h) {
            i3 = (-ul.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(yh6 yh6Var) {
        this.w = yh6Var;
        this.F = yh6Var.e;
        gf0 gf0Var = this.c;
        gf0Var.getImageReceiver().d = this.F;
        boolean D = ai3.D(yh6Var.a);
        int i = this.F;
        tta ttaVar = this.d;
        if (D) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(yh6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                ttaVar.l(nx2.m(0, X1.first_name, X1.last_name), false);
                gf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-yh6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            ttaVar.l(M0.title, false);
            gf0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        try {
            if (this.a != null && (w0 = svb.w0(svb.ij, this.E)) != this.b) {
                this.b = w0;
                svb.H1(this.a, w0, false);
                svb.H1(this.a, w0, true);
                this.a.invalidateSelf();
                gf0 gf0Var = this.c;
                if (gf0Var != null) {
                    gf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
