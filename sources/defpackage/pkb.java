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
public abstract class pkb extends FrameLayout implements hrd {
    public final Window a;
    public final gi0 b;
    public final gi0 c;
    public final qn1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final k79 h;
    public final ArrayList n;
    public rkb r;
    public final int s;

    public pkb(Context context, int i, fi0 fi0Var, krd krdVar) {
        super(context);
        j9b j9bVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = de9.j(context, 1);
        this.h = new k79(context, (byte) 12);
        qn1 qn1Var = new qn1(getContext(), krdVar);
        this.d = qn1Var;
        ?? obj = new Object();
        TextView textView = qn1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final pkb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pkb pkbVar = this.b;
                switch (b) {
                    case 0:
                        pkbVar.h(true);
                        return;
                    case 1:
                        pkbVar.c();
                        return;
                    default:
                        pkbVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new gi0(getContext(), null);
                            gi0 gi0Var = new gi0(getContext(), null);
                            this.c = gi0Var;
                            gi0Var.x0.H = true;
                            j9bVar = gi0Var;
                        } else {
                            this.b = new gi0(getContext(), null);
                            gi0 gi0Var2 = new gi0(getContext(), null);
                            this.c = gi0Var2;
                            gi0Var2.x0.H = true;
                            j9bVar = gi0Var2;
                        }
                    } else {
                        n9b n9bVar = new n9b(getContext());
                        this.b = n9bVar;
                        n9bVar.x0.I = true;
                        ?? n9bVar2 = new n9b(getContext());
                        n9bVar2.Q1 = -1;
                        n9bVar2.R1 = new RectF();
                        n9bVar2.T1 = an.M(9.0f);
                        n9bVar2.U1 = an.M(13.0f);
                        n9bVar2.V1 = new String[101];
                        n9bVar2.X1 = 1.0f;
                        n9bVar2.Y1 = 0;
                        n9bVar2.Z1 = -1;
                        n9bVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            n9bVar2.V1[i2] = xr1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        n9bVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        n9bVar2.l1 = true;
                        this.c = n9bVar2;
                        j9bVar = n9bVar2;
                    }
                } else {
                    gi0 gi0Var3 = new gi0(getContext(), null);
                    gi0Var3.A0 = true;
                    gi0Var3.B0 = true;
                    this.b = gi0Var3;
                    gi0 gi0Var4 = new gi0(getContext(), null);
                    this.c = gi0Var4;
                    gi0Var4.x0.H = true;
                    j9bVar = gi0Var4;
                }
            } else {
                this.b = new j9b(getContext(), krdVar);
                j9b j9bVar2 = new j9b(getContext(), krdVar);
                this.c = j9bVar2;
                j9bVar2.x0.H = true;
                j9bVar = j9bVar2;
            }
        } else {
            this.b = new gi0(getContext(), krdVar);
            gi0 gi0Var5 = new gi0(getContext(), krdVar);
            this.c = gi0Var5;
            gi0Var5.x0.H = true;
            j9bVar = gi0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = fi0Var;
        j9bVar.a = fi0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(j9bVar);
        frameLayout.addView(j9bVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, tzg.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, tzg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        qsd.X(textView2, ord.m5, krdVar);
        this.b.setDateSelectionListener(new qha(this, (byte) 19));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final pkb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pkb pkbVar = this.b;
                switch (b) {
                    case 0:
                        pkbVar.h(true);
                        return;
                    case 1:
                        pkbVar.c();
                        return;
                    default:
                        pkbVar.c.c(false);
                        return;
                }
            }
        });
        j9bVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final pkb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pkb pkbVar = this.b;
                switch (b) {
                    case 0:
                        pkbVar.h(true);
                        return;
                    case 1:
                        pkbVar.c();
                        return;
                    default:
                        pkbVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        j9bVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, tzg.c(52.0f, -1));
        j.addView(frameLayout, tzg.c(-2.0f, -1));
        j.addView(this.h, tzg.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        gi0 gi0Var = this.b;
        gi0Var.N = false;
        gi0 gi0Var2 = this.c;
        gi0Var2.N = false;
        gi0Var.C0 = (byte) 2;
        gi0Var2.C0 = (byte) 1;
        final ?? obj = new Object();
        un1 un1Var = gi0Var.k0;
        obj.b = un1Var.l;
        obj.a = un1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        gi0Var2.setVisibility(0);
        gi0Var2.D0 = obj;
        gi0Var.D0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((nn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((nn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((nn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((nn1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = gi0Var.x;
        final float f3 = (f - f2) / (gi0Var.w - f2);
        gi0Var.q(obj);
        gi0Var2.q(obj);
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
                pkb pkbVar = pkb.this;
                gi0 gi0Var3 = pkbVar.b;
                float f6 = gi0Var3.J0;
                un1 un1Var2 = gi0Var3.k0;
                float f7 = un1Var2.l;
                float f8 = un1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - gi0.o1;
                RectF rectF = gi0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                h7e h7eVar = obj;
                h7eVar.e = (height * (1.0f - f3)) + f10;
                h7eVar.d = (gi0Var3.K0 * h7eVar.c) - f9;
                h7eVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0 gi0Var4 = pkbVar.c;
                gi0Var4.invalidate();
                gi0Var4.q(h7eVar);
                gi0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new fg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        on1 on1Var;
        ArrayList arrayList;
        int i;
        gi0 gi0Var = this.b;
        gi0Var.G();
        gi0Var.invalidate();
        gi0 gi0Var2 = this.c;
        gi0Var2.G();
        gi0Var2.invalidate();
        qn1 qn1Var = this.d;
        qn1Var.a();
        qn1Var.invalidate();
        rkb rkbVar = this.r;
        if (rkbVar != null && (on1Var = rkbVar.d) != null && (arrayList = on1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((nn1) this.r.d.d.get(i2)).g >= 0 && ord.e1(((nn1) this.r.d.d.get(i2)).g)) {
                    i = ord.v0(null, ((nn1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (gr2.h(ord.v0(null, ord.X5, false)) > 0.5d ? 1 : (gr2.h(ord.v0(null, ord.X5, false)) == 0.5d ? 0 : -1));
                    rkb rkbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((nn1) rkbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((nn1) rkbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ht4 ht4Var = ((okb) arrayList2.get(i2)).a;
                    ht4Var.getClass();
                    ht4Var.r = ord.v0(null, ord.X5, false);
                    ht4Var.w = -1;
                    ht4Var.s = i;
                    ht4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(ord.v0(null, ord.b6, false));
        this.f.setTextColor(ord.v0(null, ord.m5, false));
    }

    public final void e(rkb rkbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (rkbVar != null) {
            String str = rkbVar.j;
            qn1 qn1Var = this.d;
            qn1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            gi0 gi0Var = this.b;
            gi0Var.setLandscape(z2);
            ArrayList arrayList = gi0Var.d;
            un1 un1Var = gi0Var.k0;
            gi0 gi0Var2 = this.c;
            gi0Var2.setLandscape(z2);
            this.r = rkbVar;
            boolean z4 = rkbVar.l;
            ArrayList arrayList2 = this.n;
            k79 k79Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !rkbVar.a) {
                textView.setVisibility(8);
                nf6 nf6Var = gi0Var.x0;
                boolean z5 = rkbVar.n;
                nf6Var.a = z5;
                qn1Var.c(!z5);
                if (rkbVar.d == null && rkbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(rkbVar);
                    gi0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (gi0Var.D(rkbVar.d) && rkbVar.h) {
                    un1Var.k = 0.0f;
                    un1Var.l = 1.0f;
                    un1Var.a.A(true, false, false);
                }
                qn1Var.setUseWeekInterval(rkbVar.o);
                gi0Var.x0.setUseWeek(rkbVar.o);
                nf6 nf6Var2 = gi0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                nf6Var2.J = z3;
                gi0Var2.x0.J = false;
                nf6Var2.setEnabled(nf6Var2.J);
                nf6 nf6Var3 = gi0Var2.x0;
                nf6Var3.setEnabled(nf6Var3.J);
                int size = arrayList.size();
                k79Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        nh6 nh6Var = (nh6) arrayList.get(i);
                        okb okbVar = new okb(this, i);
                        okbVar.b = nh6Var;
                        String str2 = nh6Var.a.d;
                        ht4 ht4Var = okbVar.a;
                        ht4Var.setText(str2);
                        ht4Var.a(nh6Var.n, false);
                        ht4Var.setOnTouchListener(new Object());
                        ht4Var.setOnClickListener(new n69(okbVar, nh6Var, (byte) 25));
                        ht4Var.setOnLongClickListener(new u0(okbVar, nh6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    gi0Var.w0 = Arrays.binarySearch(gi0Var.l0.a, j);
                    gi0Var.y0 = true;
                    gi0Var.x0.setVisibility(0);
                    gi0Var.z0 = 1.0f;
                    gi0Var.x((gi0Var.K0 * un1Var.k) - gi0.o1);
                    try {
                        gi0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    gi0Var.invalidate();
                }
                d();
                if (z) {
                    gi0Var.C0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    gi0Var.D0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new fga(this, (byte) 23));
                    ofFloat.addListener(new nkb(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = rkbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            k79Var.removeAllViews();
            arrayList2.clear();
            gi0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        gi0 gi0Var = this.b;
        long selectedDate = gi0Var.getSelectedDate();
        on1 on1Var = this.r.e;
        gi0 gi0Var2 = this.c;
        if (!z || gi0Var2.getVisibility() != 0) {
            gi0Var2.J(on1Var, selectedDate);
        }
        gi0Var2.D(on1Var);
        ArrayList arrayList2 = gi0Var2.d;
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
                    if (i3 < on1Var.d.size()) {
                        if (((nn1) on1Var.d.get(i3)).c.equals(((nn1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((okb) arrayList.get(i)).a.b;
                            ((nh6) arrayList2.get(i3)).n = z3;
                            nh6 nh6Var = (nh6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            nh6Var.o = f;
                            ((okb) arrayList.get(i)).a.c = true;
                            ((okb) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((okb) arrayList.get(i)).a.c = false;
                    ((okb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((okb) arrayList.get(i4)).a.c = true;
                    ((okb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        gi0Var.x0.setAlpha(0.0f);
        gi0Var.z0 = 0.0f;
        gi0Var.y0 = false;
        gi0Var.m1 = false;
        gi0Var2.G();
        qn1 qn1Var = this.d;
        if (!z) {
            gi0Var2.d();
            qn1Var.d(selectedDate, true);
        }
        gi0Var2.setHeader(qn1Var);
        gi0Var.setHeader(null);
        if (z) {
            gi0Var.setVisibility(4);
            gi0Var2.setVisibility(0);
            gi0Var.C0 = (byte) 0;
            gi0Var2.C0 = (byte) 0;
            gi0Var.N = false;
            gi0Var2.N = true;
            qn1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new nkb(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        on1 on1Var;
        rkb rkbVar = this.r;
        if (rkbVar != null && (on1Var = rkbVar.d) != null && on1Var.a != null) {
            qn1 qn1Var = this.d;
            TextView textView = qn1Var.d;
            gi0 gi0Var = this.b;
            qn1Var.b(gi0Var.getStartDate(), gi0Var.getEndDate());
            TextView textView2 = qn1Var.a;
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
                textView.setPivotY(an.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            gi0Var.x0.f.setAlpha(1.0f);
            gi0 gi0Var2 = this.c;
            gi0Var2.setHeader(null);
            long selectedDate = gi0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            gi0Var.setVisibility(0);
            gi0Var2.d();
            gi0Var2.setHeader(null);
            gi0Var.setHeader(qn1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                gi0Var2.setVisibility(4);
                gi0Var.N = true;
                gi0Var2.N = false;
                gi0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    okb okbVar = (okb) obj;
                    okbVar.a.setAlpha(1.0f);
                    okbVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new nkb(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                okb okbVar2 = (okb) obj2;
                okbVar2.a.animate().alpha(1.0f).start();
                okbVar2.a.c = true;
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
            mk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(rkb rkbVar) {
    }
}
