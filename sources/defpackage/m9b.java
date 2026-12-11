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
public abstract class m9b extends FrameLayout implements bwb {
    public final Window a;
    public final xg0 b;
    public final xg0 c;
    public final zl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final dz8 h;
    public final ArrayList n;
    public o9b r;
    public final int s;

    public m9b(Context context, int i, wg0 wg0Var, ewb ewbVar) {
        super(context);
        jya jyaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = gp9.j(context, 1);
        this.h = new dz8(context, (byte) 12);
        zl1 zl1Var = new zl1(getContext(), ewbVar);
        this.d = zl1Var;
        ?? obj = new Object();
        TextView textView = zl1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final m9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m9b m9bVar = this.b;
                switch (b) {
                    case 0:
                        m9bVar.h(true);
                        return;
                    case 1:
                        m9bVar.c();
                        return;
                    default:
                        m9bVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new xg0(getContext(), null);
                            xg0 xg0Var = new xg0(getContext(), null);
                            this.c = xg0Var;
                            xg0Var.u0.E = true;
                            jyaVar = xg0Var;
                        } else {
                            this.b = new xg0(getContext(), null);
                            xg0 xg0Var2 = new xg0(getContext(), null);
                            this.c = xg0Var2;
                            xg0Var2.u0.E = true;
                            jyaVar = xg0Var2;
                        }
                    } else {
                        nya nyaVar = new nya(getContext());
                        this.b = nyaVar;
                        nyaVar.u0.F = true;
                        ?? nyaVar2 = new nya(getContext());
                        nyaVar2.N1 = -1;
                        nyaVar2.O1 = new RectF();
                        nyaVar2.Q1 = am.M(9.0f);
                        nyaVar2.R1 = am.M(13.0f);
                        nyaVar2.S1 = new String[101];
                        nyaVar2.U1 = 1.0f;
                        nyaVar2.V1 = 0;
                        nyaVar2.W1 = -1;
                        nyaVar2.X1 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            nyaVar2.S1[i2] = kq1.p(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        nyaVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        nyaVar2.i1 = true;
                        this.c = nyaVar2;
                        jyaVar = nyaVar2;
                    }
                } else {
                    xg0 xg0Var3 = new xg0(getContext(), null);
                    xg0Var3.x0 = true;
                    xg0Var3.y0 = true;
                    this.b = xg0Var3;
                    xg0 xg0Var4 = new xg0(getContext(), null);
                    this.c = xg0Var4;
                    xg0Var4.u0.E = true;
                    jyaVar = xg0Var4;
                }
            } else {
                this.b = new jya(getContext(), ewbVar);
                jya jyaVar2 = new jya(getContext(), ewbVar);
                this.c = jyaVar2;
                jyaVar2.u0.E = true;
                jyaVar = jyaVar2;
            }
        } else {
            this.b = new xg0(getContext(), ewbVar);
            xg0 xg0Var5 = new xg0(getContext(), ewbVar);
            this.c = xg0Var5;
            xg0Var5.u0.E = true;
            jyaVar = xg0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = wg0Var;
        jyaVar.a = wg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(jyaVar);
        frameLayout.addView(jyaVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, b1f.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, b1f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        hxb.X(textView2, jwb.s5, ewbVar);
        this.b.setDateSelectionListener(new una(this, (byte) 13));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final m9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m9b m9bVar = this.b;
                switch (b) {
                    case 0:
                        m9bVar.h(true);
                        return;
                    case 1:
                        m9bVar.c();
                        return;
                    default:
                        m9bVar.c.c(false);
                        return;
                }
            }
        });
        jyaVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final m9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m9b m9bVar = this.b;
                switch (b) {
                    case 0:
                        m9bVar.h(true);
                        return;
                    case 1:
                        m9bVar.c();
                        return;
                    default:
                        m9bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        jyaVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, b1f.c(52.0f, -1));
        j.addView(frameLayout, b1f.c(-2.0f, -1));
        j.addView(this.h, b1f.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        xg0 xg0Var = this.b;
        xg0Var.K = false;
        xg0 xg0Var2 = this.c;
        xg0Var2.K = false;
        xg0Var.z0 = (byte) 2;
        xg0Var2.z0 = (byte) 1;
        final ?? obj = new Object();
        dm1 dm1Var = xg0Var.h0;
        obj.b = dm1Var.l;
        obj.a = dm1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        xg0Var2.setVisibility(0);
        xg0Var2.A0 = obj;
        xg0Var.A0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((wl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((wl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((wl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((wl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = xg0Var.x;
        final float f3 = (f - f2) / (xg0Var.w - f2);
        xg0Var.q(obj);
        xg0Var2.q(obj);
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
                m9b m9bVar = m9b.this;
                xg0 xg0Var3 = m9bVar.b;
                float f6 = xg0Var3.G0;
                dm1 dm1Var2 = xg0Var3.h0;
                float f7 = dm1Var2.l;
                float f8 = dm1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - xg0.l1;
                RectF rectF = xg0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                fbc fbcVar = obj;
                fbcVar.e = (height * (1.0f - f3)) + f10;
                fbcVar.d = (xg0Var3.H0 * fbcVar.c) - f9;
                fbcVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0 xg0Var4 = m9bVar.c;
                xg0Var4.invalidate();
                xg0Var4.q(fbcVar);
                xg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new eb4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        xl1 xl1Var;
        ArrayList arrayList;
        int i;
        xg0 xg0Var = this.b;
        xg0Var.G();
        xg0Var.invalidate();
        xg0 xg0Var2 = this.c;
        xg0Var2.G();
        xg0Var2.invalidate();
        zl1 zl1Var = this.d;
        zl1Var.a();
        zl1Var.invalidate();
        o9b o9bVar = this.r;
        if (o9bVar != null && (xl1Var = o9bVar.d) != null && (arrayList = xl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((wl1) this.r.d.d.get(i2)).g >= 0 && jwb.f1(((wl1) this.r.d.d.get(i2)).g)) {
                    i = jwb.x0(null, ((wl1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (vo2.h(jwb.x0(null, jwb.d6, false)) > 0.5d ? 1 : (vo2.h(jwb.x0(null, jwb.d6, false)) == 0.5d ? 0 : -1));
                    o9b o9bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((wl1) o9bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((wl1) o9bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    zn4 zn4Var = ((l9b) arrayList2.get(i2)).a;
                    zn4Var.getClass();
                    zn4Var.r = jwb.x0(null, jwb.d6, false);
                    zn4Var.w = -1;
                    zn4Var.s = i;
                    zn4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(jwb.x0(null, jwb.h6, false));
        this.f.setTextColor(jwb.x0(null, jwb.s5, false));
    }

    public final void e(o9b o9bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (o9bVar != null) {
            String str = o9bVar.j;
            zl1 zl1Var = this.d;
            zl1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            xg0 xg0Var = this.b;
            xg0Var.setLandscape(z2);
            ArrayList arrayList = xg0Var.d;
            dm1 dm1Var = xg0Var.h0;
            xg0 xg0Var2 = this.c;
            xg0Var2.setLandscape(z2);
            this.r = o9bVar;
            boolean z4 = o9bVar.l;
            ArrayList arrayList2 = this.n;
            dz8 dz8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !o9bVar.a) {
                textView.setVisibility(8);
                h86 h86Var = xg0Var.u0;
                boolean z5 = o9bVar.n;
                h86Var.a = z5;
                zl1Var.c(!z5);
                if (o9bVar.d == null && o9bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(o9bVar);
                    xg0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (xg0Var.D(o9bVar.d) && o9bVar.h) {
                    dm1Var.k = 0.0f;
                    dm1Var.l = 1.0f;
                    dm1Var.a.A(true, false, false);
                }
                zl1Var.setUseWeekInterval(o9bVar.o);
                xg0Var.u0.setUseWeek(o9bVar.o);
                h86 h86Var2 = xg0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                h86Var2.G = z3;
                xg0Var2.u0.G = false;
                h86Var2.setEnabled(h86Var2.G);
                h86 h86Var3 = xg0Var2.u0;
                h86Var3.setEnabled(h86Var3.G);
                int size = arrayList.size();
                dz8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        ga6 ga6Var = (ga6) arrayList.get(i);
                        l9b l9bVar = new l9b(this, i);
                        l9bVar.b = ga6Var;
                        String str2 = ga6Var.a.d;
                        zn4 zn4Var = l9bVar.a;
                        zn4Var.setText(str2);
                        zn4Var.a(ga6Var.n, false);
                        zn4Var.setOnTouchListener(new Object());
                        zn4Var.setOnClickListener(new gx8(l9bVar, ga6Var, (byte) 26));
                        zn4Var.setOnLongClickListener(new v0(l9bVar, ga6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    xg0Var.t0 = Arrays.binarySearch(xg0Var.i0.a, j);
                    xg0Var.v0 = true;
                    xg0Var.u0.setVisibility(0);
                    xg0Var.w0 = 1.0f;
                    xg0Var.x((xg0Var.H0 * dm1Var.k) - xg0.l1);
                    try {
                        xg0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    xg0Var.invalidate();
                }
                d();
                if (z) {
                    xg0Var.z0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    xg0Var.A0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new oaa(this, (byte) 19));
                    ofFloat.addListener(new k9b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = o9bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            dz8Var.removeAllViews();
            arrayList2.clear();
            xg0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        xg0 xg0Var = this.b;
        long selectedDate = xg0Var.getSelectedDate();
        xl1 xl1Var = this.r.e;
        xg0 xg0Var2 = this.c;
        if (!z || xg0Var2.getVisibility() != 0) {
            xg0Var2.J(xl1Var, selectedDate);
        }
        xg0Var2.D(xl1Var);
        ArrayList arrayList2 = xg0Var2.d;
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
                    if (i3 < xl1Var.d.size()) {
                        if (((wl1) xl1Var.d.get(i3)).c.equals(((wl1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((l9b) arrayList.get(i)).a.b;
                            ((ga6) arrayList2.get(i3)).n = z3;
                            ga6 ga6Var = (ga6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            ga6Var.o = f;
                            ((l9b) arrayList.get(i)).a.c = true;
                            ((l9b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((l9b) arrayList.get(i)).a.c = false;
                    ((l9b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((l9b) arrayList.get(i4)).a.c = true;
                    ((l9b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        xg0Var.u0.setAlpha(0.0f);
        xg0Var.w0 = 0.0f;
        xg0Var.v0 = false;
        xg0Var.j1 = false;
        xg0Var2.G();
        zl1 zl1Var = this.d;
        if (!z) {
            xg0Var2.d();
            zl1Var.d(selectedDate, true);
        }
        xg0Var2.setHeader(zl1Var);
        xg0Var.setHeader(null);
        if (z) {
            xg0Var.setVisibility(4);
            xg0Var2.setVisibility(0);
            xg0Var.z0 = (byte) 0;
            xg0Var2.z0 = (byte) 0;
            xg0Var.K = false;
            xg0Var2.K = true;
            zl1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new k9b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        xl1 xl1Var;
        o9b o9bVar = this.r;
        if (o9bVar != null && (xl1Var = o9bVar.d) != null && xl1Var.a != null) {
            zl1 zl1Var = this.d;
            TextView textView = zl1Var.d;
            xg0 xg0Var = this.b;
            zl1Var.b(xg0Var.getStartDate(), xg0Var.getEndDate());
            TextView textView2 = zl1Var.a;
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
                textView.setPivotY(am.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            xg0Var.u0.f.setAlpha(1.0f);
            xg0 xg0Var2 = this.c;
            xg0Var2.setHeader(null);
            long selectedDate = xg0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            xg0Var.setVisibility(0);
            xg0Var2.d();
            xg0Var2.setHeader(null);
            xg0Var.setHeader(zl1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                xg0Var2.setVisibility(4);
                xg0Var.K = true;
                xg0Var2.K = false;
                xg0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l9b l9bVar = (l9b) obj;
                    l9bVar.a.setAlpha(1.0f);
                    l9bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new k9b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                l9b l9bVar2 = (l9b) obj2;
                l9bVar2.a.animate().alpha(1.0f).start();
                l9bVar2.a.c = true;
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
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(o9b o9bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
