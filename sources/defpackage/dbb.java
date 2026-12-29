package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public abstract class dbb extends FrameLayout implements rle {
    public final Window a;
    public final nh0 b;
    public final nh0 c;
    public final gm1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final sn8 h;
    public final ArrayList n;
    public fbb r;
    public final int s;

    public dbb(Context context, int i, mh0 mh0Var, ule uleVar) {
        super(context);
        c0b c0bVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = y69.j(context, 1);
        this.h = new sn8(context, (byte) 17);
        gm1 gm1Var = new gm1(getContext(), uleVar);
        this.d = gm1Var;
        ?? obj = new Object();
        TextView textView = gm1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final dbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dbb dbbVar = this.b;
                switch (b) {
                    case 0:
                        dbbVar.h(true);
                        return;
                    case 1:
                        dbbVar.c();
                        return;
                    default:
                        dbbVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new nh0(getContext(), null);
                            nh0 nh0Var = new nh0(getContext(), null);
                            this.c = nh0Var;
                            nh0Var.x0.H = true;
                            c0bVar = nh0Var;
                        } else {
                            this.b = new nh0(getContext(), null);
                            nh0 nh0Var2 = new nh0(getContext(), null);
                            this.c = nh0Var2;
                            nh0Var2.x0.H = true;
                            c0bVar = nh0Var2;
                        }
                    } else {
                        g0b g0bVar = new g0b(getContext());
                        this.b = g0bVar;
                        g0bVar.x0.I = true;
                        ?? g0bVar2 = new g0b(getContext());
                        g0bVar2.Q1 = -1;
                        g0bVar2.R1 = new RectF();
                        g0bVar2.T1 = nm.M(9.0f);
                        g0bVar2.U1 = nm.M(13.0f);
                        g0bVar2.V1 = new String[101];
                        g0bVar2.X1 = 1.0f;
                        g0bVar2.Y1 = 0;
                        g0bVar2.Z1 = -1;
                        g0bVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            g0bVar2.V1[i2] = oq1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        g0bVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        g0bVar2.l1 = true;
                        this.c = g0bVar2;
                        c0bVar = g0bVar2;
                    }
                } else {
                    nh0 nh0Var3 = new nh0(getContext(), null);
                    nh0Var3.A0 = true;
                    nh0Var3.B0 = true;
                    this.b = nh0Var3;
                    nh0 nh0Var4 = new nh0(getContext(), null);
                    this.c = nh0Var4;
                    nh0Var4.x0.H = true;
                    c0bVar = nh0Var4;
                }
            } else {
                this.b = new c0b(getContext(), uleVar);
                c0b c0bVar2 = new c0b(getContext(), uleVar);
                this.c = c0bVar2;
                c0bVar2.x0.H = true;
                c0bVar = c0bVar2;
            }
        } else {
            this.b = new nh0(getContext(), uleVar);
            nh0 nh0Var5 = new nh0(getContext(), uleVar);
            this.c = nh0Var5;
            nh0Var5.x0.H = true;
            c0bVar = nh0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = mh0Var;
        c0bVar.a = mh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(c0bVar);
        frameLayout.addView(c0bVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, euh.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, euh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        ane.X(textView2, yle.m5, uleVar);
        this.b.setDateSelectionListener(new w6a(this, (byte) 20));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final dbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dbb dbbVar = this.b;
                switch (b) {
                    case 0:
                        dbbVar.h(true);
                        return;
                    case 1:
                        dbbVar.c();
                        return;
                    default:
                        dbbVar.c.c(false);
                        return;
                }
            }
        });
        c0bVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final dbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dbb dbbVar = this.b;
                switch (b) {
                    case 0:
                        dbbVar.h(true);
                        return;
                    case 1:
                        dbbVar.c();
                        return;
                    default:
                        dbbVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        c0bVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, euh.c(52.0f, -1));
        j.addView(frameLayout, euh.c(-2.0f, -1));
        j.addView(this.h, euh.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            j.setClipChildren(false);
            j.setClipToPadding(false);
        }
        addView(j);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        nh0 nh0Var = this.b;
        nh0Var.N = false;
        nh0 nh0Var2 = this.c;
        nh0Var2.N = false;
        nh0Var.C0 = (byte) 2;
        nh0Var2.C0 = (byte) 1;
        final ?? obj = new Object();
        km1 km1Var = nh0Var.k0;
        obj.b = km1Var.l;
        obj.a = km1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        nh0Var2.setVisibility(0);
        nh0Var2.D0 = obj;
        nh0Var.D0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((dm1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((dm1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((dm1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((dm1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = nh0Var.x;
        final float f3 = (f - f2) / (nh0Var.w - f2);
        nh0Var.q(obj);
        nh0Var2.q(obj);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                dbb dbbVar = dbb.this;
                nh0 nh0Var3 = dbbVar.b;
                float f6 = nh0Var3.J0;
                km1 km1Var2 = nh0Var3.k0;
                float f7 = km1Var2.l;
                float f8 = km1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - nh0.o1;
                RectF rectF = nh0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                m1f m1fVar = obj;
                m1fVar.e = (height * (1.0f - f3)) + f10;
                m1fVar.d = (nh0Var3.K0 * m1fVar.c) - f9;
                m1fVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0 nh0Var4 = dbbVar.c;
                nh0Var4.invalidate();
                nh0Var4.q(m1fVar);
                nh0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new qc4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        em1 em1Var;
        ArrayList arrayList;
        int i;
        nh0 nh0Var = this.b;
        nh0Var.G();
        nh0Var.invalidate();
        nh0 nh0Var2 = this.c;
        nh0Var2.G();
        nh0Var2.invalidate();
        gm1 gm1Var = this.d;
        gm1Var.a();
        gm1Var.invalidate();
        fbb fbbVar = this.r;
        if (fbbVar != null && (em1Var = fbbVar.d) != null && (arrayList = em1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((dm1) this.r.d.d.get(i2)).g >= 0 && yle.e1(((dm1) this.r.d.d.get(i2)).g)) {
                    i = yle.v0(null, ((dm1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (so2.h(yle.v0(null, yle.X5, false)) > 0.5d ? 1 : (so2.h(yle.v0(null, yle.X5, false)) == 0.5d ? 0 : -1));
                    fbb fbbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((dm1) fbbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((dm1) fbbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    kp4 kp4Var = ((cbb) arrayList2.get(i2)).a;
                    kp4Var.getClass();
                    kp4Var.r = yle.v0(null, yle.X5, false);
                    kp4Var.w = -1;
                    kp4Var.s = i;
                    kp4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(yle.v0(null, yle.b6, false));
        this.f.setTextColor(yle.v0(null, yle.m5, false));
    }

    public final void e(fbb fbbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (fbbVar != null) {
            String str = fbbVar.j;
            gm1 gm1Var = this.d;
            gm1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            nh0 nh0Var = this.b;
            nh0Var.setLandscape(z2);
            ArrayList arrayList = nh0Var.d;
            km1 km1Var = nh0Var.k0;
            nh0 nh0Var2 = this.c;
            nh0Var2.setLandscape(z2);
            this.r = fbbVar;
            boolean z4 = fbbVar.l;
            ArrayList arrayList2 = this.n;
            sn8 sn8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !fbbVar.a) {
                textView.setVisibility(8);
                p96 p96Var = nh0Var.x0;
                boolean z5 = fbbVar.n;
                p96Var.a = z5;
                gm1Var.c(!z5);
                if (fbbVar.d == null && fbbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(fbbVar);
                    nh0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (nh0Var.D(fbbVar.d) && fbbVar.h) {
                    km1Var.k = 0.0f;
                    km1Var.l = 1.0f;
                    km1Var.a.A(true, false, false);
                }
                gm1Var.setUseWeekInterval(fbbVar.o);
                nh0Var.x0.setUseWeek(fbbVar.o);
                p96 p96Var2 = nh0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                p96Var2.J = z3;
                nh0Var2.x0.J = false;
                p96Var2.setEnabled(p96Var2.J);
                p96 p96Var3 = nh0Var2.x0;
                p96Var3.setEnabled(p96Var3.J);
                int size = arrayList.size();
                sn8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        nb6 nb6Var = (nb6) arrayList.get(i);
                        cbb cbbVar = new cbb(this, i);
                        cbbVar.b = nb6Var;
                        String str2 = nb6Var.a.d;
                        kp4 kp4Var = cbbVar.a;
                        kp4Var.setText(str2);
                        kp4Var.a(nb6Var.n, false);
                        kp4Var.setOnTouchListener(new Object());
                        kp4Var.setOnClickListener(new rz8(cbbVar, nb6Var, (byte) 25));
                        kp4Var.setOnLongClickListener(new u0(cbbVar, nb6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    nh0Var.w0 = Arrays.binarySearch(nh0Var.l0.a, j);
                    nh0Var.y0 = true;
                    nh0Var.x0.setVisibility(0);
                    nh0Var.z0 = 1.0f;
                    nh0Var.x((nh0Var.K0 * km1Var.k) - nh0.o1);
                    try {
                        nh0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    nh0Var.invalidate();
                }
                d();
                if (z) {
                    nh0Var.C0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    nh0Var.D0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new f8a(this, (byte) 23));
                    ofFloat.addListener(new bbb(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = fbbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            sn8Var.removeAllViews();
            arrayList2.clear();
            nh0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        nh0 nh0Var = this.b;
        long selectedDate = nh0Var.getSelectedDate();
        em1 em1Var = this.r.e;
        nh0 nh0Var2 = this.c;
        if (!z || nh0Var2.getVisibility() != 0) {
            nh0Var2.J(em1Var, selectedDate);
        }
        nh0Var2.D(em1Var);
        ArrayList arrayList2 = nh0Var2.d;
        if (this.r.d.d.size() > 1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int size = this.r.d.d.size();
                arrayList = this.n;
                if (i >= size) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < em1Var.d.size()) {
                        if (((dm1) em1Var.d.get(i3)).c.equals(((dm1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((cbb) arrayList.get(i)).a.b;
                            ((nb6) arrayList2.get(i3)).n = z3;
                            nb6 nb6Var = (nb6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            nb6Var.o = f;
                            ((cbb) arrayList.get(i)).a.c = true;
                            ((cbb) arrayList.get(i)).a.animate().alpha(1.0f).start();
                            if (z3) {
                                i2++;
                            }
                            z2 = true;
                        } else {
                            i3++;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (!z2) {
                    ((cbb) arrayList.get(i)).a.c = false;
                    ((cbb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((cbb) arrayList.get(i4)).a.c = true;
                    ((cbb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        nh0Var.x0.setAlpha(0.0f);
        nh0Var.z0 = 0.0f;
        nh0Var.y0 = false;
        nh0Var.m1 = false;
        nh0Var2.G();
        gm1 gm1Var = this.d;
        if (!z) {
            nh0Var2.d();
            gm1Var.d(selectedDate, true);
        }
        nh0Var2.setHeader(gm1Var);
        nh0Var.setHeader(null);
        if (z) {
            nh0Var.setVisibility(4);
            nh0Var2.setVisibility(0);
            nh0Var.C0 = (byte) 0;
            nh0Var2.C0 = (byte) 0;
            nh0Var.N = false;
            nh0Var2.N = true;
            gm1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new bbb(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        em1 em1Var;
        fbb fbbVar = this.r;
        if (fbbVar != null && (em1Var = fbbVar.d) != null && em1Var.a != null) {
            gm1 gm1Var = this.d;
            TextView textView = gm1Var.d;
            nh0 nh0Var = this.b;
            gm1Var.b(nh0Var.getStartDate(), nh0Var.getEndDate());
            TextView textView2 = gm1Var.a;
            if (z) {
                textView2.setAlpha(0.0f);
                textView2.setScaleX(0.3f);
                textView2.setScaleY(0.3f);
                textView2.setPivotX(0.0f);
                textView2.setPivotY(0.0f);
                textView2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).start();
                textView.setAlpha(1.0f);
                textView.setTranslationX(0.0f);
                textView.setTranslationY(0.0f);
                textView.setScaleX(1.0f);
                textView.setScaleY(1.0f);
                textView.setPivotY(nm.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            nh0Var.x0.f.setAlpha(1.0f);
            nh0 nh0Var2 = this.c;
            nh0Var2.setHeader(null);
            long selectedDate = nh0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            nh0Var.setVisibility(0);
            nh0Var2.d();
            nh0Var2.setHeader(null);
            nh0Var.setHeader(gm1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                nh0Var2.setVisibility(4);
                nh0Var.N = true;
                nh0Var2.N = false;
                nh0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cbb cbbVar = (cbb) obj;
                    cbbVar.a.setAlpha(1.0f);
                    cbbVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new bbb(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                cbb cbbVar2 = (cbb) obj2;
                cbbVar2.a.animate().alpha(1.0f).start();
                cbbVar2.a.c = true;
            }
            a.start();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.b != null && this.c != null && this.d != null && this.e != null && this.f != null) {
                d();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(fbb fbbVar) {
    }
}
