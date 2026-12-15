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
public final class lta extends FrameLayout implements xxb {
    public final ayb E;
    public int F;
    public final hd7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public xv9 a;
    public int b;
    public final mf0 c;
    public final wva d;
    public int e;
    public final TextView f;
    public boolean h;
    public ad0 n;
    public final byte r;
    public final RectF s;
    public bk6 w;
    public jj6 x;
    public final Location y;

    public lta(int i, ayb aybVar, Context context, boolean z) {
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
        this.F = glc.t0;
        this.G = new hd7(this, (byte) 29);
        this.L = "";
        this.E = aybVar;
        this.r = i;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        this.n = new ad0((ayb) null);
        wva wvaVar = new wva(context);
        this.d = wvaVar;
        sv7.i(wvaVar);
        wvaVar.setTextSize(16);
        gzb.W(wvaVar, eyb.A6, aybVar);
        wvaVar.setTypeface(bm.o());
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        wvaVar.setGravity(i2);
        wvaVar.setScrollNonFitText(true);
        boolean z2 = ii6.a0;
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
            addView(mf0Var, j3f.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = ii6.a0;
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
            addView(wvaVar, j3f.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            gzb.X(textView, eyb.u6, aybVar);
            if (ii6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = ii6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, j3f.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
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
            addView(mf0Var, j3f.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = ii6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(wvaVar, j3f.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        lta ltaVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            ltaVar = this;
        } else {
            this.H = true;
            ltaVar = this;
            Utilities.e.b(new kta(ltaVar, d, d2, (byte) 0));
        }
        return ltaVar.L;
    }

    public final void b(bb7 bb7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        wva wvaVar = this.d;
        mf0 mf0Var = this.c;
        ayb aybVar = this.E;
        TextView textView = this.f;
        if (bb7Var != null && (message = bb7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232565);
            gzb.x(this, drawable, eyb.Wi, aybVar, PorterDuff.Mode.MULTIPLY);
            int u0 = eyb.u0(eyb.cj, aybVar);
            xv9 f0 = eyb.f0(bm.M(42.0f), u0, u0);
            this.a = f0;
            this.b = u0;
            lp2 lp2Var = new lp2(f0, drawable);
            int M = bm.M(42.0f);
            int M2 = bm.M(42.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            int M3 = bm.M(24.0f);
            int M4 = bm.M(24.0f);
            lp2Var.e = M3;
            lp2Var.f = M4;
            mf0Var.setImageDrawable(lp2Var);
            wvaVar.l(o40.f(wvaVar, mj7.s1(this.F).A1(si3.n(bb7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = bb7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), bm.q.x - bm.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = bb7Var.a1();
        if (bb7.n3(bb7Var.k)) {
            a1 = bb7.C1(bb7Var.k.fwd_from.from_id);
        }
        this.F = bb7Var.K1;
        if (!TextUtils.isEmpty(bb7Var.k.media.address)) {
            str = bb7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(bb7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new ad0(0, X1);
                    charSequence = tlc.r(X1);
                    mf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = bb7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    ad0 ad0Var = new ad0(M0);
                    this.n = ad0Var;
                    charSequence = M0.title;
                    mf0Var.g(M0, ad0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = bb7Var.k.media.geo;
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
                spannableString.setSpan(new rh6(wvaVar, bm.M(100.0f), 0, aybVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(bb7Var.k.media.title)) {
                charSequence = bb7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232565);
            gzb.x(this, drawable2, eyb.Wi, aybVar, PorterDuff.Mode.MULTIPLY);
            int u02 = eyb.u0(eyb.cj, aybVar);
            xv9 f02 = eyb.f0(bm.M(f), u02, u02);
            this.a = f02;
            this.b = u02;
            lp2 lp2Var2 = new lp2(f02, drawable2);
            int M5 = bm.M(f);
            int M6 = bm.M(f);
            lp2Var2.h = M5;
            lp2Var2.n = M6;
            int M7 = bm.M(24.0f);
            int M8 = bm.M(24.0f);
            lp2Var2.e = M7;
            lp2Var2.f = M8;
            mf0Var.setImageDrawable(lp2Var2);
        }
        wvaVar.l(charSequence, false);
        double d = bb7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(bb7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + ii6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(ii6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(ii6.M0(2131748497, null));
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
        int u0;
        float f;
        bk6 bk6Var = this.w;
        if (bk6Var == null) {
            jj6 jj6Var = this.x;
            if (jj6Var != null) {
                TLRPC.Message message = jj6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = bk6Var.c;
            i2 = bk6Var.d;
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
        boolean z3 = ii6.a0;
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
        ayb aybVar = this.E;
        if (textView == null) {
            u0 = eyb.u0(eyb.hj, aybVar);
        } else {
            u0 = eyb.u0(eyb.bj, aybVar);
        }
        eyb.f2.setColor(u0);
        eyb.z2.setColor(u0);
        int alpha = eyb.f2.getAlpha();
        eyb.f2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, eyb.f2);
        eyb.f2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, eyb.f2);
        eyb.f2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (eyb.z2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = eyb.z2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(ds1.A(2, (int) rectF.centerX(), this.M), ds1.z(2, (int) rectF.centerY(), this.M), ds1.x(2, (int) rectF.centerX(), this.M), ds1.m(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = ii6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (eyb.z2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, bm.M(f), eyb.z2);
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

    public void setDialog(bk6 bk6Var) {
        this.w = bk6Var;
        this.F = bk6Var.e;
        mf0 mf0Var = this.c;
        mf0Var.getImageReceiver().d = this.F;
        boolean D = si3.D(bk6Var.a);
        int i = this.F;
        wva wvaVar = this.d;
        if (D) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(bk6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                wvaVar.l(by2.m(0, X1.first_name, X1.last_name), false);
                mf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-bk6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            wvaVar.l(M0.title, false);
            mf0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (this.a != null && (u0 = eyb.u0(eyb.cj, this.E)) != this.b) {
                this.b = u0;
                eyb.F1(this.a, u0, false);
                eyb.F1(this.a, u0, true);
                this.a.invalidateSelf();
                mf0 mf0Var = this.c;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
