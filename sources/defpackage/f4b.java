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
public abstract class f4b extends FrameLayout implements tue {
    public final Window a;
    public final hh0 b;
    public final hh0 c;
    public final nl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final yi8 h;
    public final ArrayList n;
    public g4b r;
    public final int s;

    public f4b(Context context, int i, gh0 gh0Var, wue wueVar) {
        super(context);
        kta ktaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = dd8.j(context, 1);
        this.h = new yi8(context, (byte) 17);
        nl1 nl1Var = new nl1(getContext(), wueVar);
        this.d = nl1Var;
        ?? obj = new Object();
        TextView textView = nl1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final f4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f4b f4bVar = this.b;
                switch (b) {
                    case 0:
                        f4bVar.h(true);
                        return;
                    case 1:
                        f4bVar.c();
                        return;
                    default:
                        f4bVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new hh0(getContext(), null);
                            hh0 hh0Var = new hh0(getContext(), null);
                            this.c = hh0Var;
                            hh0Var.x0.H = true;
                            ktaVar = hh0Var;
                        } else {
                            this.b = new hh0(getContext(), null);
                            hh0 hh0Var2 = new hh0(getContext(), null);
                            this.c = hh0Var2;
                            hh0Var2.x0.H = true;
                            ktaVar = hh0Var2;
                        }
                    } else {
                        ota otaVar = new ota(getContext());
                        this.b = otaVar;
                        otaVar.x0.I = true;
                        ?? otaVar2 = new ota(getContext());
                        otaVar2.Q1 = -1;
                        otaVar2.R1 = new RectF();
                        otaVar2.T1 = pm.M(9.0f);
                        otaVar2.U1 = pm.M(13.0f);
                        otaVar2.V1 = new String[101];
                        otaVar2.X1 = 1.0f;
                        otaVar2.Y1 = 0;
                        otaVar2.Z1 = -1;
                        otaVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            otaVar2.V1[i2] = vp1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        otaVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        otaVar2.l1 = true;
                        this.c = otaVar2;
                        ktaVar = otaVar2;
                    }
                } else {
                    hh0 hh0Var3 = new hh0(getContext(), null);
                    hh0Var3.A0 = true;
                    hh0Var3.B0 = true;
                    this.b = hh0Var3;
                    hh0 hh0Var4 = new hh0(getContext(), null);
                    this.c = hh0Var4;
                    hh0Var4.x0.H = true;
                    ktaVar = hh0Var4;
                }
            } else {
                this.b = new kta(getContext(), wueVar);
                kta ktaVar2 = new kta(getContext(), wueVar);
                this.c = ktaVar2;
                ktaVar2.x0.H = true;
                ktaVar = ktaVar2;
            }
        } else {
            this.b = new hh0(getContext(), wueVar);
            hh0 hh0Var5 = new hh0(getContext(), wueVar);
            this.c = hh0Var5;
            hh0Var5.x0.H = true;
            ktaVar = hh0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = gh0Var;
        ktaVar.a = gh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(ktaVar);
        frameLayout.addView(ktaVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, g2i.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, g2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        bwe.X(textView2, ave.m5, wueVar);
        this.b.setDateSelectionListener(new uv9(this, (byte) 23));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final f4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f4b f4bVar = this.b;
                switch (b) {
                    case 0:
                        f4bVar.h(true);
                        return;
                    case 1:
                        f4bVar.c();
                        return;
                    default:
                        f4bVar.c.c(false);
                        return;
                }
            }
        });
        ktaVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final f4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f4b f4bVar = this.b;
                switch (b) {
                    case 0:
                        f4bVar.h(true);
                        return;
                    case 1:
                        f4bVar.c();
                        return;
                    default:
                        f4bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        ktaVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, g2i.c(52.0f, -1));
        j.addView(frameLayout, g2i.c(-2.0f, -1));
        j.addView(this.h, g2i.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        hh0 hh0Var = this.b;
        hh0Var.N = false;
        hh0 hh0Var2 = this.c;
        hh0Var2.N = false;
        hh0Var.C0 = (byte) 2;
        hh0Var2.C0 = (byte) 1;
        final ?? obj = new Object();
        rl1 rl1Var = hh0Var.k0;
        obj.b = rl1Var.l;
        obj.a = rl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        hh0Var2.setVisibility(0);
        hh0Var2.D0 = obj;
        hh0Var.D0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((kl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((kl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((kl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((kl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = hh0Var.x;
        final float f3 = (f - f2) / (hh0Var.w - f2);
        hh0Var.q(obj);
        hh0Var2.q(obj);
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
                f4b f4bVar = f4b.this;
                hh0 hh0Var3 = f4bVar.b;
                float f6 = hh0Var3.J0;
                rl1 rl1Var2 = hh0Var3.k0;
                float f7 = rl1Var2.l;
                float f8 = rl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - hh0.o1;
                RectF rectF = hh0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                w9f w9fVar = obj;
                w9fVar.e = (height * (1.0f - f3)) + f10;
                w9fVar.d = (hh0Var3.K0 * w9fVar.c) - f9;
                w9fVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0 hh0Var4 = f4bVar.c;
                hh0Var4.invalidate();
                hh0Var4.q(w9fVar);
                hh0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new pa4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        ll1 ll1Var;
        ArrayList arrayList;
        int i;
        hh0 hh0Var = this.b;
        hh0Var.G();
        hh0Var.invalidate();
        hh0 hh0Var2 = this.c;
        hh0Var2.G();
        hh0Var2.invalidate();
        nl1 nl1Var = this.d;
        nl1Var.a();
        nl1Var.invalidate();
        g4b g4bVar = this.r;
        if (g4bVar != null && (ll1Var = g4bVar.d) != null && (arrayList = ll1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((kl1) this.r.d.d.get(i2)).g >= 0 && ave.e1(((kl1) this.r.d.d.get(i2)).g)) {
                    i = ave.v0(null, ((kl1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (en2.h(ave.v0(null, ave.X5, false)) > 0.5d ? 1 : (en2.h(ave.v0(null, ave.X5, false)) == 0.5d ? 0 : -1));
                    g4b g4bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((kl1) g4bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((kl1) g4bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ym4 ym4Var = ((e4b) arrayList2.get(i2)).a;
                    ym4Var.getClass();
                    ym4Var.r = ave.v0(null, ave.X5, false);
                    ym4Var.w = -1;
                    ym4Var.s = i;
                    ym4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(ave.v0(null, ave.b6, false));
        this.f.setTextColor(ave.v0(null, ave.m5, false));
    }

    public final void e(g4b g4bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (g4bVar != null) {
            String str = g4bVar.j;
            nl1 nl1Var = this.d;
            nl1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            hh0 hh0Var = this.b;
            hh0Var.setLandscape(z2);
            ArrayList arrayList = hh0Var.d;
            rl1 rl1Var = hh0Var.k0;
            hh0 hh0Var2 = this.c;
            hh0Var2.setLandscape(z2);
            this.r = g4bVar;
            boolean z4 = g4bVar.l;
            ArrayList arrayList2 = this.n;
            yi8 yi8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !g4bVar.a) {
                textView.setVisibility(8);
                e66 e66Var = hh0Var.x0;
                boolean z5 = g4bVar.n;
                e66Var.a = z5;
                nl1Var.c(!z5);
                if (g4bVar.d == null && g4bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(g4bVar);
                    hh0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (hh0Var.D(g4bVar.d) && g4bVar.h) {
                    rl1Var.k = 0.0f;
                    rl1Var.l = 1.0f;
                    rl1Var.a.A(true, false, false);
                }
                nl1Var.setUseWeekInterval(g4bVar.o);
                hh0Var.x0.setUseWeek(g4bVar.o);
                e66 e66Var2 = hh0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                e66Var2.J = z3;
                hh0Var2.x0.J = false;
                e66Var2.setEnabled(e66Var2.J);
                e66 e66Var3 = hh0Var2.x0;
                e66Var3.setEnabled(e66Var3.J);
                int size = arrayList.size();
                yi8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        c86 c86Var = (c86) arrayList.get(i);
                        e4b e4bVar = new e4b(this, i);
                        e4bVar.b = c86Var;
                        String str2 = c86Var.a.d;
                        ym4 ym4Var = e4bVar.a;
                        ym4Var.setText(str2);
                        ym4Var.a(c86Var.n, false);
                        ym4Var.setOnTouchListener(new Object());
                        ym4Var.setOnClickListener(new su8(e4bVar, c86Var, (byte) 24));
                        ym4Var.setOnLongClickListener(new u0(e4bVar, c86Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    hh0Var.w0 = Arrays.binarySearch(hh0Var.l0.a, j);
                    hh0Var.y0 = true;
                    hh0Var.x0.setVisibility(0);
                    hh0Var.z0 = 1.0f;
                    hh0Var.x((hh0Var.K0 * rl1Var.k) - hh0.o1);
                    try {
                        hh0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    hh0Var.invalidate();
                }
                d();
                if (z) {
                    hh0Var.C0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    hh0Var.D0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new f2a(this, (byte) 23));
                    ofFloat.addListener(new d4b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = g4bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            yi8Var.removeAllViews();
            arrayList2.clear();
            hh0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        hh0 hh0Var = this.b;
        long selectedDate = hh0Var.getSelectedDate();
        ll1 ll1Var = this.r.e;
        hh0 hh0Var2 = this.c;
        if (!z || hh0Var2.getVisibility() != 0) {
            hh0Var2.J(ll1Var, selectedDate);
        }
        hh0Var2.D(ll1Var);
        ArrayList arrayList2 = hh0Var2.d;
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
                    if (i3 < ll1Var.d.size()) {
                        if (((kl1) ll1Var.d.get(i3)).c.equals(((kl1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((e4b) arrayList.get(i)).a.b;
                            ((c86) arrayList2.get(i3)).n = z3;
                            c86 c86Var = (c86) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            c86Var.o = f;
                            ((e4b) arrayList.get(i)).a.c = true;
                            ((e4b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((e4b) arrayList.get(i)).a.c = false;
                    ((e4b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((e4b) arrayList.get(i4)).a.c = true;
                    ((e4b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        hh0Var.x0.setAlpha(0.0f);
        hh0Var.z0 = 0.0f;
        hh0Var.y0 = false;
        hh0Var.m1 = false;
        hh0Var2.G();
        nl1 nl1Var = this.d;
        if (!z) {
            hh0Var2.d();
            nl1Var.d(selectedDate, true);
        }
        hh0Var2.setHeader(nl1Var);
        hh0Var.setHeader(null);
        if (z) {
            hh0Var.setVisibility(4);
            hh0Var2.setVisibility(0);
            hh0Var.C0 = (byte) 0;
            hh0Var2.C0 = (byte) 0;
            hh0Var.N = false;
            hh0Var2.N = true;
            nl1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new d4b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        ll1 ll1Var;
        g4b g4bVar = this.r;
        if (g4bVar != null && (ll1Var = g4bVar.d) != null && ll1Var.a != null) {
            nl1 nl1Var = this.d;
            TextView textView = nl1Var.d;
            hh0 hh0Var = this.b;
            nl1Var.b(hh0Var.getStartDate(), hh0Var.getEndDate());
            TextView textView2 = nl1Var.a;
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
                textView.setPivotY(pm.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            hh0Var.x0.f.setAlpha(1.0f);
            hh0 hh0Var2 = this.c;
            hh0Var2.setHeader(null);
            long selectedDate = hh0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            hh0Var.setVisibility(0);
            hh0Var2.d();
            hh0Var2.setHeader(null);
            hh0Var.setHeader(nl1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                hh0Var2.setVisibility(4);
                hh0Var.N = true;
                hh0Var2.N = false;
                hh0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    e4b e4bVar = (e4b) obj;
                    e4bVar.a.setAlpha(1.0f);
                    e4bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new d4b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                e4b e4bVar2 = (e4b) obj2;
                e4bVar2.a.animate().alpha(1.0f).start();
                e4bVar2.a.c = true;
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
            qe4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(g4b g4bVar) {
    }
}
