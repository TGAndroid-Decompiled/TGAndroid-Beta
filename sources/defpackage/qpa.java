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
public final class qpa extends FrameLayout implements ptb {
    public final stb E;
    public int F;
    public final ppa G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public fg0 a;
    public int b;
    public final bf0 c;
    public final ura d;
    public int e;
    public final TextView f;
    public boolean h;
    public pc0 n;
    public final byte r;
    public final RectF s;
    public jh6 w;
    public rg6 x;
    public final Location y;

    public qpa(int i, stb stbVar, Context context, boolean z) {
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
        this.F = ygc.t0;
        this.G = new ppa(this, (byte) 0);
        this.L = "";
        this.E = stbVar;
        this.r = i;
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(21.0f));
        this.n = new pc0((stb) null);
        ura uraVar = new ura(context);
        this.d = uraVar;
        es7.i(uraVar);
        uraVar.setTextSize(16);
        uub.W(uraVar, wtb.G6, stbVar);
        uraVar.setTypeface(pl.o());
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        uraVar.setGravity(i2);
        uraVar.setScrollNonFitText(true);
        boolean z2 = qf6.a0;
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
            addView(bf0Var, sye.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = qf6.a0;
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
            addView(uraVar, sye.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            uub.X(textView, wtb.A6, stbVar);
            if (qf6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = qf6.a0;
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
            addView(bf0Var, sye.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = qf6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(uraVar, sye.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        qpa qpaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            qpaVar = this;
        } else {
            this.H = true;
            qpaVar = this;
            Utilities.e.b(new opa(qpaVar, d, d2, (byte) 0));
        }
        return qpaVar.L;
    }

    public final void b(u87 u87Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        ura uraVar = this.d;
        bf0 bf0Var = this.c;
        stb stbVar = this.E;
        TextView textView = this.f;
        if (u87Var != null && (message = u87Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232559);
            uub.x(this, drawable, wtb.ej, stbVar, PorterDuff.Mode.MULTIPLY);
            int v0 = wtb.v0(wtb.kj, stbVar);
            fg0 h0 = wtb.h0(pl.M(42.0f), v0, v0);
            this.a = h0;
            this.b = v0;
            qo2 qo2Var = new qo2(h0, drawable);
            int M = pl.M(42.0f);
            int M2 = pl.M(42.0f);
            qo2Var.h = M;
            qo2Var.n = M2;
            int M3 = pl.M(24.0f);
            int M4 = pl.M(24.0f);
            qo2Var.e = M3;
            qo2Var.f = M4;
            bf0Var.setImageDrawable(qo2Var);
            uraVar.l(a10.f(uraVar, ah7.s1(this.F).A1(vh3.n(u87Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = u87Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), pl.q.x - pl.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = u87Var.a1();
        if (u87.m3(u87Var.k)) {
            a1 = u87.C1(u87Var.k.fwd_from.from_id);
        }
        this.F = u87Var.K1;
        if (!TextUtils.isEmpty(u87Var.k.media.address)) {
            str = u87Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(u87Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new pc0(0, X1);
                    charSequence = mhc.r(X1);
                    bf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = u87Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    pc0 pc0Var = new pc0(M0);
                    this.n = pc0Var;
                    charSequence = M0.title;
                    bf0Var.g(M0, pc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = u87Var.k.media.geo;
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
                spannableString.setSpan(new ze6(uraVar, pl.M(100.0f), 0, stbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(u87Var.k.media.title)) {
                charSequence = u87Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232559);
            uub.x(this, drawable2, wtb.ej, stbVar, PorterDuff.Mode.MULTIPLY);
            int v02 = wtb.v0(wtb.kj, stbVar);
            fg0 h02 = wtb.h0(pl.M(f), v02, v02);
            this.a = h02;
            this.b = v02;
            qo2 qo2Var2 = new qo2(h02, drawable2);
            int M5 = pl.M(f);
            int M6 = pl.M(f);
            qo2Var2.h = M5;
            qo2Var2.n = M6;
            int M7 = pl.M(24.0f);
            int M8 = pl.M(24.0f);
            qo2Var2.e = M7;
            qo2Var2.f = M8;
            bf0Var.setImageDrawable(qo2Var2);
        }
        uraVar.l(charSequence, false);
        double d = u87Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(u87Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + qf6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(qf6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(qf6.M0(2131748522, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pl.e3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int v0;
        float f;
        jh6 jh6Var = this.w;
        if (jh6Var == null) {
            rg6 rg6Var = this.x;
            if (rg6Var != null) {
                TLRPC.Message message = rg6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = jh6Var.c;
            i2 = jh6Var.d;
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
        boolean z3 = qf6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = pl.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = pl.M(f4);
            float M3 = pl.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, pl.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - pl.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = pl.M(f4);
            float measuredWidth2 = getMeasuredWidth() - pl.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, pl.M(f3));
        }
        stb stbVar = this.E;
        if (textView == null) {
            v0 = wtb.v0(wtb.pj, stbVar);
        } else {
            v0 = wtb.v0(wtb.jj, stbVar);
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
            this.M.setBounds(dq1.A(2, (int) rectF.centerX(), this.M), dq1.y(2, (int) rectF.centerY(), this.M), dq1.w(2, (int) rectF.centerX(), this.M), dq1.j(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = qf6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (wtb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, pl.M(f), wtb.F2);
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
        int M = pl.M(f);
        if (textView != null && !this.h) {
            i3 = (-pl.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(jh6 jh6Var) {
        this.w = jh6Var;
        this.F = jh6Var.e;
        bf0 bf0Var = this.c;
        bf0Var.getImageReceiver().d = this.F;
        boolean D = vh3.D(jh6Var.a);
        int i = this.F;
        ura uraVar = this.d;
        if (D) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(jh6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                uraVar.l(jx2.m(0, X1.first_name, X1.last_name), false);
                bf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-jh6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            uraVar.l(M0.title, false);
            bf0Var.g(M0, this.n);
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
                bf0 bf0Var = this.c;
                if (bf0Var != null) {
                    bf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
