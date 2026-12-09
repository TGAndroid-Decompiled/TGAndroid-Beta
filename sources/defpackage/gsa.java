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
public final class gsa extends FrameLayout implements fwb {
    public final iwb E;
    public int F;
    public final fsa G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public pg0 a;
    public int b;
    public final lf0 c;
    public final qua d;
    public int e;
    public final TextView f;
    public boolean h;
    public zc0 n;
    public final byte r;
    public final RectF s;
    public dj6 w;
    public li6 x;
    public final Location y;

    public gsa(int i, iwb iwbVar, Context context, boolean z) {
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
        this.F = njc.t0;
        this.G = new fsa(this, (byte) 0);
        this.L = "";
        this.E = iwbVar;
        this.r = i;
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(21.0f));
        this.n = new zc0((iwb) null);
        qua quaVar = new qua(context);
        this.d = quaVar;
        dv7.i(quaVar);
        quaVar.setTextSize(16);
        lxb.W(quaVar, nwb.G6, iwbVar);
        quaVar.setTypeface(bm.o());
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        quaVar.setGravity(i2);
        quaVar.setScrollNonFitText(true);
        boolean z2 = kh6.a0;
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
            addView(lf0Var, k1f.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = kh6.a0;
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
            addView(quaVar, k1f.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            lxb.X(textView, nwb.A6, iwbVar);
            if (kh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = kh6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, k1f.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(lf0Var, k1f.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = kh6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(quaVar, k1f.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        gsa gsaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            gsaVar = this;
        } else {
            this.H = true;
            gsaVar = this;
            Utilities.e.b(new esa(gsaVar, d, d2, (byte) 0));
        }
        return gsaVar.L;
    }

    public final void b(pa7 pa7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        qua quaVar = this.d;
        lf0 lf0Var = this.c;
        iwb iwbVar = this.E;
        TextView textView = this.f;
        if (pa7Var != null && (message = pa7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232565);
            lxb.x(this, drawable, nwb.cj, iwbVar, PorterDuff.Mode.MULTIPLY);
            int w0 = nwb.w0(nwb.ij, iwbVar);
            pg0 h0 = nwb.h0(bm.M(42.0f), w0, w0);
            this.a = h0;
            this.b = w0;
            zo2 zo2Var = new zo2(h0, drawable);
            int M = bm.M(42.0f);
            int M2 = bm.M(42.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            int M3 = bm.M(24.0f);
            int M4 = bm.M(24.0f);
            zo2Var.e = M3;
            zo2Var.f = M4;
            lf0Var.setImageDrawable(zo2Var);
            quaVar.l(k10.f(quaVar, xi7.s1(this.F).A1(gi3.n(pa7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = pa7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), bm.q.x - bm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = pa7Var.a1();
        if (pa7.m3(pa7Var.k)) {
            a1 = pa7.C1(pa7Var.k.fwd_from.from_id);
        }
        this.F = pa7Var.K1;
        if (!TextUtils.isEmpty(pa7Var.k.media.address)) {
            str = pa7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(pa7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new zc0(0, X1);
                    charSequence = bkc.r(X1);
                    lf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = pa7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    zc0 zc0Var = new zc0(M0);
                    this.n = zc0Var;
                    charSequence = M0.title;
                    lf0Var.g(M0, zc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = pa7Var.k.media.geo;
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
                spannableString.setSpan(new tg6(quaVar, bm.M(100.0f), 0, iwbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(pa7Var.k.media.title)) {
                charSequence = pa7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232565);
            lxb.x(this, drawable2, nwb.cj, iwbVar, PorterDuff.Mode.MULTIPLY);
            int w02 = nwb.w0(nwb.ij, iwbVar);
            pg0 h02 = nwb.h0(bm.M(f), w02, w02);
            this.a = h02;
            this.b = w02;
            zo2 zo2Var2 = new zo2(h02, drawable2);
            int M5 = bm.M(f);
            int M6 = bm.M(f);
            zo2Var2.h = M5;
            zo2Var2.n = M6;
            int M7 = bm.M(24.0f);
            int M8 = bm.M(24.0f);
            zo2Var2.e = M7;
            zo2Var2.f = M8;
            lf0Var.setImageDrawable(zo2Var2);
        }
        quaVar.l(charSequence, false);
        double d = pa7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(pa7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + kh6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(kh6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(kh6.M0(2131748514, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.f3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int w0;
        float f;
        dj6 dj6Var = this.w;
        if (dj6Var == null) {
            li6 li6Var = this.x;
            if (li6Var != null) {
                TLRPC.Message message = li6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = dj6Var.c;
            i2 = dj6Var.d;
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
        boolean z3 = kh6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = bm.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = bm.M(f4);
            float M3 = bm.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, bm.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - bm.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = bm.M(f4);
            float measuredWidth2 = getMeasuredWidth() - bm.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, bm.M(f3));
        }
        iwb iwbVar = this.E;
        if (textView == null) {
            w0 = nwb.w0(nwb.nj, iwbVar);
        } else {
            w0 = nwb.w0(nwb.hj, iwbVar);
        }
        nwb.l2.setColor(w0);
        nwb.F2.setColor(w0);
        int alpha = nwb.l2.getAlpha();
        nwb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, nwb.l2);
        nwb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, nwb.l2);
        nwb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (nwb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = nwb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(nq1.A(2, (int) rectF.centerX(), this.M), nq1.z(2, (int) rectF.centerY(), this.M), nq1.x(2, (int) rectF.centerX(), this.M), nq1.k(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = kh6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (nwb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, bm.M(f), nwb.F2);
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
        int M = bm.M(f);
        if (textView != null && !this.h) {
            i3 = (-bm.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(dj6 dj6Var) {
        this.w = dj6Var;
        this.F = dj6Var.e;
        lf0 lf0Var = this.c;
        lf0Var.getImageReceiver().d = this.F;
        boolean D = gi3.D(dj6Var.a);
        int i = this.F;
        qua quaVar = this.d;
        if (D) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(dj6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                quaVar.l(sx2.m(0, X1.first_name, X1.last_name), false);
                lf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-dj6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            quaVar.l(M0.title, false);
            lf0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        try {
            if (this.a != null && (w0 = nwb.w0(nwb.ij, this.E)) != this.b) {
                this.b = w0;
                nwb.H1(this.a, w0, false);
                nwb.H1(this.a, w0, true);
                this.a.invalidateSelf();
                lf0 lf0Var = this.c;
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
