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
public abstract class f6b extends FrameLayout implements vsb {
    public final Window a;
    public final zf0 b;
    public final zf0 c;
    public final el1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final aw8 h;
    public final ArrayList n;
    public h6b r;
    public final int s;

    public f6b(Context context, int i, yf0 yf0Var, ysb ysbVar) {
        super(context);
        dva dvaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout i2 = mm9.i(context, 1);
        this.h = new aw8(context, (byte) 12);
        el1 el1Var = new el1(getContext(), ysbVar);
        this.d = el1Var;
        ?? obj = new Object();
        TextView textView = el1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final f6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f6b f6bVar = this.b;
                switch (b) {
                    case 0:
                        f6bVar.h(true);
                        return;
                    case 1:
                        f6bVar.c();
                        return;
                    default:
                        f6bVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new zf0(getContext(), null);
                            zf0 zf0Var = new zf0(getContext(), null);
                            this.c = zf0Var;
                            zf0Var.u0.E = true;
                            dvaVar = zf0Var;
                        } else {
                            this.b = new zf0(getContext(), null);
                            zf0 zf0Var2 = new zf0(getContext(), null);
                            this.c = zf0Var2;
                            zf0Var2.u0.E = true;
                            dvaVar = zf0Var2;
                        }
                    } else {
                        hva hvaVar = new hva(getContext());
                        this.b = hvaVar;
                        hvaVar.u0.F = true;
                        ?? hvaVar2 = new hva(getContext());
                        hvaVar2.N1 = -1;
                        hvaVar2.O1 = new RectF();
                        hvaVar2.Q1 = gl.M(9.0f);
                        hvaVar2.R1 = gl.M(13.0f);
                        hvaVar2.S1 = new String[101];
                        hvaVar2.U1 = 1.0f;
                        hvaVar2.V1 = 0;
                        hvaVar2.W1 = -1;
                        hvaVar2.X1 = -1;
                        for (int i3 = 1; i3 <= 100; i3++) {
                            hvaVar2.S1[i3] = pp1.n(i3, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        hvaVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        hvaVar2.i1 = true;
                        this.c = hvaVar2;
                        dvaVar = hvaVar2;
                    }
                } else {
                    zf0 zf0Var3 = new zf0(getContext(), null);
                    zf0Var3.x0 = true;
                    zf0Var3.y0 = true;
                    this.b = zf0Var3;
                    zf0 zf0Var4 = new zf0(getContext(), null);
                    this.c = zf0Var4;
                    zf0Var4.u0.E = true;
                    dvaVar = zf0Var4;
                }
            } else {
                this.b = new dva(getContext(), ysbVar);
                dva dvaVar2 = new dva(getContext(), ysbVar);
                this.c = dvaVar2;
                dvaVar2.u0.E = true;
                dvaVar = dvaVar2;
            }
        } else {
            this.b = new zf0(getContext(), ysbVar);
            zf0 zf0Var5 = new zf0(getContext(), ysbVar);
            this.c = zf0Var5;
            zf0Var5.u0.E = true;
            dvaVar = zf0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = yf0Var;
        dvaVar.a = yf0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(dvaVar);
        frameLayout.addView(dvaVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, uxe.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, uxe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        aub.X(textView2, ctb.s5, ysbVar);
        this.b.setDateSelectionListener(new cla(this, (byte) 12));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final f6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f6b f6bVar = this.b;
                switch (b) {
                    case 0:
                        f6bVar.h(true);
                        return;
                    case 1:
                        f6bVar.c();
                        return;
                    default:
                        f6bVar.c.c(false);
                        return;
                }
            }
        });
        dvaVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final f6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f6b f6bVar = this.b;
                switch (b) {
                    case 0:
                        f6bVar.h(true);
                        return;
                    case 1:
                        f6bVar.c();
                        return;
                    default:
                        f6bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        dvaVar.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, uxe.c(52.0f, -1));
        i2.addView(frameLayout, uxe.c(-2.0f, -1));
        i2.addView(this.h, uxe.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
        }
        addView(i2);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        zf0 zf0Var = this.b;
        zf0Var.K = false;
        zf0 zf0Var2 = this.c;
        zf0Var2.K = false;
        zf0Var.z0 = (byte) 2;
        zf0Var2.z0 = (byte) 1;
        final ?? obj = new Object();
        il1 il1Var = zf0Var.h0;
        obj.b = il1Var.l;
        obj.a = il1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        zf0Var2.setVisibility(0);
        zf0Var2.A0 = obj;
        zf0Var.A0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((bl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((bl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((bl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((bl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = zf0Var.x;
        final float f3 = (f - f2) / (zf0Var.w - f2);
        zf0Var.q(obj);
        zf0Var2.q(obj);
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
                f6b f6bVar = f6b.this;
                zf0 zf0Var3 = f6bVar.b;
                float f6 = zf0Var3.G0;
                il1 il1Var2 = zf0Var3.h0;
                float f7 = il1Var2.l;
                float f8 = il1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - zf0.l1;
                RectF rectF = zf0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                c8c c8cVar = obj;
                c8cVar.e = (height * (1.0f - f3)) + f10;
                c8cVar.d = (zf0Var3.H0 * c8cVar.c) - f9;
                c8cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0 zf0Var4 = f6bVar.c;
                zf0Var4.invalidate();
                zf0Var4.q(c8cVar);
                zf0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new ea4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        cl1 cl1Var;
        ArrayList arrayList;
        int i;
        zf0 zf0Var = this.b;
        zf0Var.G();
        zf0Var.invalidate();
        zf0 zf0Var2 = this.c;
        zf0Var2.G();
        zf0Var2.invalidate();
        el1 el1Var = this.d;
        el1Var.a();
        el1Var.invalidate();
        h6b h6bVar = this.r;
        if (h6bVar != null && (cl1Var = h6bVar.d) != null && (arrayList = cl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((bl1) this.r.d.d.get(i2)).g >= 0 && ctb.d1(((bl1) this.r.d.d.get(i2)).g)) {
                    i = ctb.w0(null, ((bl1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (yn2.h(ctb.w0(null, ctb.d6, false)) > 0.5d ? 1 : (yn2.h(ctb.w0(null, ctb.d6, false)) == 0.5d ? 0 : -1));
                    h6b h6bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((bl1) h6bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((bl1) h6bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    rm4 rm4Var = ((e6b) arrayList2.get(i2)).a;
                    rm4Var.getClass();
                    rm4Var.r = ctb.w0(null, ctb.d6, false);
                    rm4Var.w = -1;
                    rm4Var.s = i;
                    rm4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(ctb.w0(null, ctb.h6, false));
        this.f.setTextColor(ctb.w0(null, ctb.s5, false));
    }

    public final void e(h6b h6bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (h6bVar != null) {
            String str = h6bVar.j;
            el1 el1Var = this.d;
            el1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            zf0 zf0Var = this.b;
            zf0Var.setLandscape(z2);
            ArrayList arrayList = zf0Var.d;
            il1 il1Var = zf0Var.h0;
            zf0 zf0Var2 = this.c;
            zf0Var2.setLandscape(z2);
            this.r = h6bVar;
            boolean z4 = h6bVar.l;
            ArrayList arrayList2 = this.n;
            aw8 aw8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !h6bVar.a) {
                textView.setVisibility(8);
                t56 t56Var = zf0Var.u0;
                boolean z5 = h6bVar.n;
                t56Var.a = z5;
                el1Var.c(!z5);
                if (h6bVar.d == null && h6bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(h6bVar);
                    zf0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (zf0Var.D(h6bVar.d) && h6bVar.h) {
                    il1Var.k = 0.0f;
                    il1Var.l = 1.0f;
                    il1Var.a.A(true, false, false);
                }
                el1Var.setUseWeekInterval(h6bVar.o);
                zf0Var.u0.setUseWeek(h6bVar.o);
                t56 t56Var2 = zf0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                t56Var2.G = z3;
                zf0Var2.u0.G = false;
                t56Var2.setEnabled(t56Var2.G);
                t56 t56Var3 = zf0Var2.u0;
                t56Var3.setEnabled(t56Var3.G);
                int size = arrayList.size();
                aw8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        s76 s76Var = (s76) arrayList.get(i);
                        e6b e6bVar = new e6b(this, i);
                        e6bVar.b = s76Var;
                        String str2 = s76Var.a.d;
                        rm4 rm4Var = e6bVar.a;
                        rm4Var.setText(str2);
                        rm4Var.a(s76Var.n, false);
                        rm4Var.setOnTouchListener(new Object());
                        rm4Var.setOnClickListener(new e29(e6bVar, s76Var, (byte) 24));
                        rm4Var.setOnLongClickListener(new v0(e6bVar, s76Var, (byte) 8));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    zf0Var.t0 = Arrays.binarySearch(zf0Var.i0.a, j);
                    zf0Var.v0 = true;
                    zf0Var.u0.setVisibility(0);
                    zf0Var.w0 = 1.0f;
                    zf0Var.x((zf0Var.H0 * il1Var.k) - zf0.l1);
                    try {
                        zf0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    zf0Var.invalidate();
                }
                d();
                if (z) {
                    zf0Var.z0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    zf0Var.A0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new mia(this, (byte) 13));
                    ofFloat.addListener(new d6b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = h6bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            aw8Var.removeAllViews();
            arrayList2.clear();
            zf0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        zf0 zf0Var = this.b;
        long selectedDate = zf0Var.getSelectedDate();
        cl1 cl1Var = this.r.e;
        zf0 zf0Var2 = this.c;
        if (!z || zf0Var2.getVisibility() != 0) {
            zf0Var2.J(cl1Var, selectedDate);
        }
        zf0Var2.D(cl1Var);
        ArrayList arrayList2 = zf0Var2.d;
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
                    if (i3 < cl1Var.d.size()) {
                        if (((bl1) cl1Var.d.get(i3)).c.equals(((bl1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((e6b) arrayList.get(i)).a.b;
                            ((s76) arrayList2.get(i3)).n = z3;
                            s76 s76Var = (s76) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            s76Var.o = f;
                            ((e6b) arrayList.get(i)).a.c = true;
                            ((e6b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((e6b) arrayList.get(i)).a.c = false;
                    ((e6b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((e6b) arrayList.get(i4)).a.c = true;
                    ((e6b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        zf0Var.u0.setAlpha(0.0f);
        zf0Var.w0 = 0.0f;
        zf0Var.v0 = false;
        zf0Var.j1 = false;
        zf0Var2.G();
        el1 el1Var = this.d;
        if (!z) {
            zf0Var2.d();
            el1Var.d(selectedDate, true);
        }
        zf0Var2.setHeader(el1Var);
        zf0Var.setHeader(null);
        if (z) {
            zf0Var.setVisibility(4);
            zf0Var2.setVisibility(0);
            zf0Var.z0 = (byte) 0;
            zf0Var2.z0 = (byte) 0;
            zf0Var.K = false;
            zf0Var2.K = true;
            el1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new d6b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        cl1 cl1Var;
        h6b h6bVar = this.r;
        if (h6bVar != null && (cl1Var = h6bVar.d) != null && cl1Var.a != null) {
            el1 el1Var = this.d;
            TextView textView = el1Var.d;
            zf0 zf0Var = this.b;
            el1Var.b(zf0Var.getStartDate(), zf0Var.getEndDate());
            TextView textView2 = el1Var.a;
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
                textView.setPivotY(gl.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            zf0Var.u0.f.setAlpha(1.0f);
            zf0 zf0Var2 = this.c;
            zf0Var2.setHeader(null);
            long selectedDate = zf0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            zf0Var.setVisibility(0);
            zf0Var2.d();
            zf0Var2.setHeader(null);
            zf0Var.setHeader(el1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                zf0Var2.setVisibility(4);
                zf0Var.K = true;
                zf0Var2.K = false;
                zf0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    e6b e6bVar = (e6b) obj;
                    e6bVar.a.setAlpha(1.0f);
                    e6bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new d6b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                e6b e6bVar2 = (e6b) obj2;
                e6bVar2.a.animate().alpha(1.0f).start();
                e6bVar2.a.c = true;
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
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(h6b h6bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
