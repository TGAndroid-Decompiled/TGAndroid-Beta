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
public final class g1b extends FrameLayout implements c6c {
    public final f6c H;
    public int I;
    public final zi7 J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public w2a a;
    public int b;
    public final xf0 c;
    public final t3b d;
    public int e;
    public final TextView f;
    public boolean h;
    public ld0 n;
    public final byte r;
    public final RectF s;
    public ip6 w;
    public qo6 x;
    public final Location y;

    public g1b(int i, f6c f6cVar, Context context, boolean z) {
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
        this.I = ztc.w0;
        this.J = new zi7(this, (byte) 29);
        this.O = "";
        this.H = f6cVar;
        this.r = i;
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(21.0f));
        this.n = new ld0((f6c) null);
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        v18.i(t3bVar);
        t3bVar.setTextSize(16);
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTypeface(cm.o());
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        t3bVar.setGravity(i2);
        t3bVar.setScrollNonFitText(true);
        boolean z2 = on6.a0;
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
            addView(xf0Var, zdf.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = on6.a0;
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
            addView(t3bVar, zdf.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            m7c.X(textView, j6c.u6, f6cVar);
            if (on6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = on6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, zdf.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(xf0Var, zdf.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = on6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(t3bVar, zdf.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        g1b g1bVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) <= 1.0E-6d && Math.abs(this.M - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.O)) {
            g1bVar = this;
        } else {
            this.K = true;
            g1bVar = this;
            Utilities.e.b(new f1b(g1bVar, d, d2, (byte) 0));
        }
        return g1bVar.O;
    }

    public final void b(ug7 ug7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        t3b t3bVar = this.d;
        xf0 xf0Var = this.c;
        f6c f6cVar = this.H;
        TextView textView = this.f;
        if (ug7Var != null && (message = ug7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232569);
            m7c.x(this, drawable, j6c.Wi, f6cVar, PorterDuff.Mode.MULTIPLY);
            int u0 = j6c.u0(j6c.cj, f6cVar);
            w2a f0 = j6c.f0(cm.M(42.0f), u0, u0);
            this.a = f0;
            this.b = u0;
            pq2 pq2Var = new pq2(f0, drawable);
            int M = cm.M(42.0f);
            int M2 = cm.M(42.0f);
            pq2Var.h = M;
            pq2Var.n = M2;
            int M3 = cm.M(24.0f);
            int M4 = cm.M(24.0f);
            pq2Var.e = M3;
            pq2Var.f = M4;
            xf0Var.setImageDrawable(pq2Var);
            t3bVar.l(y40.f(t3bVar, ep7.s1(this.I).A1(gl3.n(ug7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = ug7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), cm.q.x - cm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = ug7Var.a1();
        if (ug7.q3(ug7Var.k)) {
            a1 = ug7.C1(ug7Var.k.fwd_from.from_id);
        }
        this.I = ug7Var.K1;
        if (!TextUtils.isEmpty(ug7Var.k.media.address)) {
            str = ug7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(ug7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.I;
            if (i > 0) {
                TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new ld0(0, X1);
                    charSequence = muc.r(X1);
                    xf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = ug7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    ld0 ld0Var = new ld0(M0);
                    this.n = ld0Var;
                    charSequence = M0.title;
                    xf0Var.g(M0, ld0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = ug7Var.k.media.geo;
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
                spannableString.setSpan(new xm6(t3bVar, cm.M(100.0f), 0, f6cVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(ug7Var.k.media.title)) {
                charSequence = ug7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232569);
            m7c.x(this, drawable2, j6c.Wi, f6cVar, PorterDuff.Mode.MULTIPLY);
            int u02 = j6c.u0(j6c.cj, f6cVar);
            w2a f02 = j6c.f0(cm.M(f), u02, u02);
            this.a = f02;
            this.b = u02;
            pq2 pq2Var2 = new pq2(f02, drawable2);
            int M5 = cm.M(f);
            int M6 = cm.M(f);
            pq2Var2.h = M5;
            pq2Var2.n = M6;
            int M7 = cm.M(24.0f);
            int M8 = cm.M(24.0f);
            pq2Var2.e = M7;
            pq2Var2.f = M8;
            xf0Var.setImageDrawable(pq2Var2);
        }
        t3bVar.l(charSequence, false);
        double d = ug7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(ug7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + on6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(on6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(on6.M0(2131748461, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm.f3(this.J);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.J);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int u0;
        float f;
        ip6 ip6Var = this.w;
        if (ip6Var == null) {
            qo6 qo6Var = this.x;
            if (qo6Var != null) {
                TLRPC.Message message = qo6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = ip6Var.c;
            i2 = ip6Var.d;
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
        boolean z3 = on6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = cm.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = cm.M(f4);
            float M3 = cm.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, cm.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - cm.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = cm.M(f4);
            float measuredWidth2 = getMeasuredWidth() - cm.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, cm.M(f3));
        }
        f6c f6cVar = this.H;
        if (textView == null) {
            u0 = j6c.u0(j6c.hj, f6cVar);
        } else {
            u0 = j6c.u0(j6c.bj, f6cVar);
        }
        j6c.f2.setColor(u0);
        j6c.z2.setColor(u0);
        int alpha = j6c.f2.getAlpha();
        j6c.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, j6c.f2);
        j6c.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, j6c.f2);
        j6c.f2.setAlpha(alpha);
        if (z2) {
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (j6c.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = j6c.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(fr1.z(2, (int) rectF.centerX(), this.P), fr1.y(2, (int) rectF.centerY(), this.P), fr1.w(2, (int) rectF.centerX(), this.P), fr1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
            return;
        }
        String C = on6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (j6c.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, cm.M(f), j6c.z2);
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
        int M = cm.M(f);
        if (textView != null && !this.h) {
            i3 = (-cm.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(ip6 ip6Var) {
        this.w = ip6Var;
        this.I = ip6Var.e;
        xf0 xf0Var = this.c;
        xf0Var.getImageReceiver().d = this.I;
        boolean D = gl3.D(ip6Var.a);
        int i = this.I;
        t3b t3bVar = this.d;
        if (D) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ip6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                t3bVar.l(gz2.m(0, X1.first_name, X1.last_name), false);
                xf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-ip6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            t3bVar.l(M0.title, false);
            xf0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = j6c.u0(j6c.cj, this.H)) != this.b) {
                this.b = u0;
                j6c.F1(this.a, u0, false);
                j6c.F1(this.a, u0, true);
                this.a.invalidateSelf();
                xf0 xf0Var = this.c;
                if (xf0Var != null) {
                    xf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
