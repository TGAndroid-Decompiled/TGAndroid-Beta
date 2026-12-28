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
public final class ora extends FrameLayout implements tie {
    public final wie H;
    public int I;
    public final uaa J;
    public boolean K;
    public double L;
    public double M;
    public SpannableString N;
    public CharSequence O;
    public Drawable P;
    public int Q;
    public wu9 a;
    public int b;
    public final cg0 c;
    public final hua d;
    public int e;
    public final TextView f;
    public boolean h;
    public sd0 n;
    public final byte r;
    public final RectF s;
    public dk6 w;
    public lj6 x;
    public final Location y;

    public ora(int i, wie wieVar, Context context, boolean z) {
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
        this.I = b6f.w0;
        this.J = new uaa(this, (byte) 3);
        this.O = "";
        this.H = wieVar;
        this.r = i;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        this.n = new sd0((wie) null);
        hua huaVar = new hua(context);
        this.d = huaVar;
        yv7.i(huaVar);
        huaVar.setTextSize(16);
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTypeface(nm.o());
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        huaVar.setGravity(i2);
        huaVar.setScrollNonFitText(true);
        boolean z2 = ki6.a0;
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
            addView(cg0Var, nqh.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = ki6.a0;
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
            addView(huaVar, nqh.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            cke.X(textView, aje.u6, wieVar);
            if (ki6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = ki6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, nqh.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(cg0Var, nqh.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = ki6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(huaVar, nqh.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        ora oraVar;
        if (this.K) {
            return this.O;
        }
        if (Math.abs(this.L - d) <= 1.0E-6d && Math.abs(this.M - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.O)) {
            oraVar = this;
        } else {
            this.K = true;
            oraVar = this;
            Utilities.e.b(new nra(oraVar, d, d2, (byte) 0));
        }
        return oraVar.O;
    }

    public final void b(xa7 xa7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        hua huaVar = this.d;
        cg0 cg0Var = this.c;
        wie wieVar = this.H;
        TextView textView = this.f;
        if (xa7Var != null && (message = xa7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232570);
            cke.x(this, drawable, aje.Wi, wieVar, PorterDuff.Mode.MULTIPLY);
            int u0 = aje.u0(aje.cj, wieVar);
            wu9 g0 = aje.g0(nm.M(42.0f), u0, u0);
            this.a = g0;
            this.b = u0;
            vo2 vo2Var = new vo2(g0, drawable);
            int M = nm.M(42.0f);
            int M2 = nm.M(42.0f);
            vo2Var.h = M;
            vo2Var.n = M2;
            int M3 = nm.M(24.0f);
            int M4 = nm.M(24.0f);
            vo2Var.e = M3;
            vo2Var.f = M4;
            cg0Var.setImageDrawable(vo2Var);
            huaVar.l(h50.f(huaVar, gj7.w1(this.I).E1(fj3.n(xa7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = xa7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), nm.q.x - nm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long d1 = xa7Var.d1();
        if (xa7.y3(xa7Var.k)) {
            d1 = xa7.G1(xa7Var.k.fwd_from.from_id);
        }
        this.I = xa7Var.K1;
        if (!TextUtils.isEmpty(xa7Var.k.media.address)) {
            str = xa7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(xa7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.I;
            if (i > 0) {
                qzc b2 = gj7.w1(i2).b2(Long.valueOf(d1));
                if (b2 != null) {
                    this.n = new sd0(0, b2);
                    charSequence = n6f.r(b2);
                    cg0Var.g(b2, this.n);
                } else {
                    t0c t0cVar = xa7Var.k.media.geo;
                    charSequence = a(t0cVar.lat, t0cVar._long);
                    isEmpty = false;
                }
            } else {
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-d1));
                if (O0 != null) {
                    sd0 sd0Var = new sd0(O0);
                    this.n = sd0Var;
                    charSequence = O0.title;
                    cg0Var.g(O0, sd0Var);
                } else {
                    t0c t0cVar2 = xa7Var.k.media.geo;
                    charSequence = a(t0cVar2.lat, t0cVar2._long);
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
                spannableString.setSpan(new th6(huaVar, nm.M(100.0f), 0, wieVar), 0, this.N.length(), 33);
            }
            charSequence = this.N;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(xa7Var.k.media.title)) {
                charSequence = xa7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232570);
            cke.x(this, drawable2, aje.Wi, wieVar, PorterDuff.Mode.MULTIPLY);
            int u02 = aje.u0(aje.cj, wieVar);
            wu9 g02 = aje.g0(nm.M(f), u02, u02);
            this.a = g02;
            this.b = u02;
            vo2 vo2Var2 = new vo2(g02, drawable2);
            int M5 = nm.M(f);
            int M6 = nm.M(f);
            vo2Var2.h = M5;
            vo2Var2.n = M6;
            int M7 = nm.M(24.0f);
            int M8 = nm.M(24.0f);
            vo2Var2.e = M7;
            vo2Var2.f = M8;
            cg0Var.setImageDrawable(vo2Var2);
        }
        huaVar.l(charSequence, false);
        double d = xa7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(xa7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + ki6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(ki6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(ki6.M0(2131748418, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm.h3(this.J);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.J);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int u0;
        float f;
        dk6 dk6Var = this.w;
        if (dk6Var == null) {
            lj6 lj6Var = this.x;
            if (lj6Var != null) {
                TLRPC.Message message = lj6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = dk6Var.c;
            i2 = dk6Var.d;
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
        boolean z3 = ki6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = nm.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = nm.M(f4);
            float M3 = nm.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, nm.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - nm.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = nm.M(f4);
            float measuredWidth2 = getMeasuredWidth() - nm.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, nm.M(f3));
        }
        wie wieVar = this.H;
        if (textView == null) {
            u0 = aje.u0(aje.hj, wieVar);
        } else {
            u0 = aje.u0(aje.bj, wieVar);
        }
        aje.f2.setColor(u0);
        aje.z2.setColor(u0);
        int alpha = aje.f2.getAlpha();
        aje.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, aje.f2);
        aje.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, aje.f2);
        aje.f2.setAlpha(alpha);
        if (z2) {
            if (this.P == null) {
                this.P = getContext().getResources().getDrawable(2131231136).mutate();
            }
            if (aje.z2.getColor() != this.Q) {
                Drawable drawable = this.P;
                int color = aje.z2.getColor();
                this.Q = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.P.setBounds(mq1.z(2, (int) rectF.centerX(), this.P), mq1.y(2, (int) rectF.centerY(), this.P), mq1.w(2, (int) rectF.centerX(), this.P), mq1.j(2, (int) rectF.centerY(), this.P));
            this.P.draw(canvas);
            return;
        }
        String C = ki6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (aje.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, nm.M(f), aje.z2);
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
        int M = nm.M(f);
        if (textView != null && !this.h) {
            i3 = (-nm.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(dk6 dk6Var) {
        this.w = dk6Var;
        this.I = dk6Var.e;
        cg0 cg0Var = this.c;
        cg0Var.getImageReceiver().d = this.I;
        boolean D = fj3.D(dk6Var.a);
        int i = this.I;
        hua huaVar = this.d;
        if (D) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(dk6Var.a));
            if (b2 != null) {
                this.n.p(b2);
                huaVar.l(hx2.m(0, b2.first_name, b2.last_name), false);
                cg0Var.g(b2, this.n);
                return;
            }
            return;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-dk6Var.a));
        if (O0 != null) {
            this.n.o(O0);
            huaVar.l(O0.title, false);
            cg0Var.g(O0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = aje.u0(aje.cj, this.H)) != this.b) {
                this.b = u0;
                aje.G1(this.a, u0, false);
                aje.G1(this.a, u0, true);
                this.a.invalidateSelf();
                cg0 cg0Var = this.c;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
