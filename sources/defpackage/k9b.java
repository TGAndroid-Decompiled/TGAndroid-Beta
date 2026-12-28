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
public abstract class k9b extends FrameLayout implements tie {
    public final Window a;
    public final nh0 b;
    public final nh0 c;
    public final fm1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final am8 h;
    public final ArrayList n;
    public m9b r;
    public final int s;

    public k9b(Context context, int i, mh0 mh0Var, wie wieVar) {
        super(context);
        hya hyaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = g59.j(context, 1);
        this.h = new am8(context, (byte) 17);
        fm1 fm1Var = new fm1(getContext(), wieVar);
        this.d = fm1Var;
        ?? obj = new Object();
        TextView textView = fm1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final k9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k9b k9bVar = this.b;
                switch (b) {
                    case 0:
                        k9bVar.h(true);
                        return;
                    case 1:
                        k9bVar.c();
                        return;
                    default:
                        k9bVar.c.c(false);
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
                            hyaVar = nh0Var;
                        } else {
                            this.b = new nh0(getContext(), null);
                            nh0 nh0Var2 = new nh0(getContext(), null);
                            this.c = nh0Var2;
                            nh0Var2.x0.H = true;
                            hyaVar = nh0Var2;
                        }
                    } else {
                        lya lyaVar = new lya(getContext());
                        this.b = lyaVar;
                        lyaVar.x0.I = true;
                        ?? lyaVar2 = new lya(getContext());
                        lyaVar2.Q1 = -1;
                        lyaVar2.R1 = new RectF();
                        lyaVar2.T1 = nm.M(9.0f);
                        lyaVar2.U1 = nm.M(13.0f);
                        lyaVar2.V1 = new String[101];
                        lyaVar2.X1 = 1.0f;
                        lyaVar2.Y1 = 0;
                        lyaVar2.Z1 = -1;
                        lyaVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            lyaVar2.V1[i2] = mq1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        lyaVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        lyaVar2.l1 = true;
                        this.c = lyaVar2;
                        hyaVar = lyaVar2;
                    }
                } else {
                    nh0 nh0Var3 = new nh0(getContext(), null);
                    nh0Var3.A0 = true;
                    nh0Var3.B0 = true;
                    this.b = nh0Var3;
                    nh0 nh0Var4 = new nh0(getContext(), null);
                    this.c = nh0Var4;
                    nh0Var4.x0.H = true;
                    hyaVar = nh0Var4;
                }
            } else {
                this.b = new hya(getContext(), wieVar);
                hya hyaVar2 = new hya(getContext(), wieVar);
                this.c = hyaVar2;
                hyaVar2.x0.H = true;
                hyaVar = hyaVar2;
            }
        } else {
            this.b = new nh0(getContext(), wieVar);
            nh0 nh0Var5 = new nh0(getContext(), wieVar);
            this.c = nh0Var5;
            nh0Var5.x0.H = true;
            hyaVar = nh0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = mh0Var;
        hyaVar.a = mh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(hyaVar);
        frameLayout.addView(hyaVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, nqh.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, nqh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        cke.X(textView2, aje.m5, wieVar);
        this.b.setDateSelectionListener(new saa(this, (byte) 17));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final k9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k9b k9bVar = this.b;
                switch (b) {
                    case 0:
                        k9bVar.h(true);
                        return;
                    case 1:
                        k9bVar.c();
                        return;
                    default:
                        k9bVar.c.c(false);
                        return;
                }
            }
        });
        hyaVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final k9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k9b k9bVar = this.b;
                switch (b) {
                    case 0:
                        k9bVar.h(true);
                        return;
                    case 1:
                        k9bVar.c();
                        return;
                    default:
                        k9bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        hyaVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, nqh.c(52.0f, -1));
        j.addView(frameLayout, nqh.c(-2.0f, -1));
        j.addView(this.h, nqh.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        jm1 jm1Var = nh0Var.k0;
        obj.b = jm1Var.l;
        obj.a = jm1Var.k;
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
            if (((cm1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((cm1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((cm1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((cm1) this.r.d.d.get(i)).a[binarySearch];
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
                k9b k9bVar = k9b.this;
                nh0 nh0Var3 = k9bVar.b;
                float f6 = nh0Var3.J0;
                jm1 jm1Var2 = nh0Var3.k0;
                float f7 = jm1Var2.l;
                float f8 = jm1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - nh0.o1;
                RectF rectF = nh0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                jye jyeVar = obj;
                jyeVar.e = (height * (1.0f - f3)) + f10;
                jyeVar.d = (nh0Var3.K0 * jyeVar.c) - f9;
                jyeVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0 nh0Var4 = k9bVar.c;
                nh0Var4.invalidate();
                nh0Var4.q(jyeVar);
                nh0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new pc4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        dm1 dm1Var;
        ArrayList arrayList;
        int i;
        nh0 nh0Var = this.b;
        nh0Var.G();
        nh0Var.invalidate();
        nh0 nh0Var2 = this.c;
        nh0Var2.G();
        nh0Var2.invalidate();
        fm1 fm1Var = this.d;
        fm1Var.a();
        fm1Var.invalidate();
        m9b m9bVar = this.r;
        if (m9bVar != null && (dm1Var = m9bVar.d) != null && (arrayList = dm1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((cm1) this.r.d.d.get(i2)).g >= 0 && aje.e1(((cm1) this.r.d.d.get(i2)).g)) {
                    i = aje.v0(null, ((cm1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (ro2.h(aje.v0(null, aje.X5, false)) > 0.5d ? 1 : (ro2.h(aje.v0(null, aje.X5, false)) == 0.5d ? 0 : -1));
                    m9b m9bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((cm1) m9bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((cm1) m9bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    jp4 jp4Var = ((j9b) arrayList2.get(i2)).a;
                    jp4Var.getClass();
                    jp4Var.r = aje.v0(null, aje.X5, false);
                    jp4Var.w = -1;
                    jp4Var.s = i;
                    jp4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(aje.v0(null, aje.b6, false));
        this.f.setTextColor(aje.v0(null, aje.m5, false));
    }

    public final void e(m9b m9bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (m9bVar != null) {
            String str = m9bVar.j;
            fm1 fm1Var = this.d;
            fm1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            nh0 nh0Var = this.b;
            nh0Var.setLandscape(z2);
            ArrayList arrayList = nh0Var.d;
            jm1 jm1Var = nh0Var.k0;
            nh0 nh0Var2 = this.c;
            nh0Var2.setLandscape(z2);
            this.r = m9bVar;
            boolean z4 = m9bVar.l;
            ArrayList arrayList2 = this.n;
            am8 am8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !m9bVar.a) {
                textView.setVisibility(8);
                l96 l96Var = nh0Var.x0;
                boolean z5 = m9bVar.n;
                l96Var.a = z5;
                fm1Var.c(!z5);
                if (m9bVar.d == null && m9bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(m9bVar);
                    nh0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (nh0Var.D(m9bVar.d) && m9bVar.h) {
                    jm1Var.k = 0.0f;
                    jm1Var.l = 1.0f;
                    jm1Var.a.A(true, false, false);
                }
                fm1Var.setUseWeekInterval(m9bVar.o);
                nh0Var.x0.setUseWeek(m9bVar.o);
                l96 l96Var2 = nh0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                l96Var2.J = z3;
                nh0Var2.x0.J = false;
                l96Var2.setEnabled(l96Var2.J);
                l96 l96Var3 = nh0Var2.x0;
                l96Var3.setEnabled(l96Var3.J);
                int size = arrayList.size();
                am8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        jb6 jb6Var = (jb6) arrayList.get(i);
                        j9b j9bVar = new j9b(this, i);
                        j9bVar.b = jb6Var;
                        String str2 = jb6Var.a.d;
                        jp4 jp4Var = j9bVar.a;
                        jp4Var.setText(str2);
                        jp4Var.a(jb6Var.n, false);
                        jp4Var.setOnTouchListener(new Object());
                        jp4Var.setOnClickListener(new zx8(j9bVar, jb6Var, (byte) 25));
                        jp4Var.setOnLongClickListener(new u0(j9bVar, jb6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    nh0Var.w0 = Arrays.binarySearch(nh0Var.l0.a, j);
                    nh0Var.y0 = true;
                    nh0Var.x0.setVisibility(0);
                    nh0Var.z0 = 1.0f;
                    nh0Var.x((nh0Var.K0 * jm1Var.k) - nh0.o1);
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
                    ofFloat.addUpdateListener(new k6a(this, (byte) 23));
                    ofFloat.addListener(new i9b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = m9bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            am8Var.removeAllViews();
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
        dm1 dm1Var = this.r.e;
        nh0 nh0Var2 = this.c;
        if (!z || nh0Var2.getVisibility() != 0) {
            nh0Var2.J(dm1Var, selectedDate);
        }
        nh0Var2.D(dm1Var);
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
                    if (i3 < dm1Var.d.size()) {
                        if (((cm1) dm1Var.d.get(i3)).c.equals(((cm1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((j9b) arrayList.get(i)).a.b;
                            ((jb6) arrayList2.get(i3)).n = z3;
                            jb6 jb6Var = (jb6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            jb6Var.o = f;
                            ((j9b) arrayList.get(i)).a.c = true;
                            ((j9b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((j9b) arrayList.get(i)).a.c = false;
                    ((j9b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((j9b) arrayList.get(i4)).a.c = true;
                    ((j9b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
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
        fm1 fm1Var = this.d;
        if (!z) {
            nh0Var2.d();
            fm1Var.d(selectedDate, true);
        }
        nh0Var2.setHeader(fm1Var);
        nh0Var.setHeader(null);
        if (z) {
            nh0Var.setVisibility(4);
            nh0Var2.setVisibility(0);
            nh0Var.C0 = (byte) 0;
            nh0Var2.C0 = (byte) 0;
            nh0Var.N = false;
            nh0Var2.N = true;
            fm1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new i9b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        dm1 dm1Var;
        m9b m9bVar = this.r;
        if (m9bVar != null && (dm1Var = m9bVar.d) != null && dm1Var.a != null) {
            fm1 fm1Var = this.d;
            TextView textView = fm1Var.d;
            nh0 nh0Var = this.b;
            fm1Var.b(nh0Var.getStartDate(), nh0Var.getEndDate());
            TextView textView2 = fm1Var.a;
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
            nh0Var.setHeader(fm1Var);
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
                    j9b j9bVar = (j9b) obj;
                    j9bVar.a.setAlpha(1.0f);
                    j9bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new i9b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                j9b j9bVar2 = (j9b) obj2;
                j9bVar2.a.animate().alpha(1.0f).start();
                j9bVar2.a.c = true;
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
            tg4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(m9b m9bVar) {
    }
}
