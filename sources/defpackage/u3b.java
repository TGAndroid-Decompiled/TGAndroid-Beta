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
public abstract class u3b extends FrameLayout implements hqb {
    public final Window a;
    public final pf0 b;
    public final pf0 c;
    public final sk1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final ot8 h;
    public final ArrayList n;
    public w3b r;
    public final int s;

    public u3b(Context context, int i, of0 of0Var, kqb kqbVar) {
        super(context);
        rsa rsaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = ck9.j(context, 1);
        this.h = new ot8(context, (byte) 12);
        sk1 sk1Var = new sk1(getContext(), kqbVar);
        this.d = sk1Var;
        ?? obj = new Object();
        TextView textView = sk1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final u3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u3b u3bVar = this.b;
                switch (b) {
                    case 0:
                        u3bVar.h(true);
                        return;
                    case 1:
                        u3bVar.c();
                        return;
                    default:
                        u3bVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new pf0(getContext(), null);
                            pf0 pf0Var = new pf0(getContext(), null);
                            this.c = pf0Var;
                            pf0Var.u0.E = true;
                            rsaVar = pf0Var;
                        } else {
                            this.b = new pf0(getContext(), null);
                            pf0 pf0Var2 = new pf0(getContext(), null);
                            this.c = pf0Var2;
                            pf0Var2.u0.E = true;
                            rsaVar = pf0Var2;
                        }
                    } else {
                        vsa vsaVar = new vsa(getContext());
                        this.b = vsaVar;
                        vsaVar.u0.F = true;
                        ?? vsaVar2 = new vsa(getContext());
                        vsaVar2.N1 = -1;
                        vsaVar2.O1 = new RectF();
                        vsaVar2.Q1 = gl.M(9.0f);
                        vsaVar2.R1 = gl.M(13.0f);
                        vsaVar2.S1 = new String[101];
                        vsaVar2.U1 = 1.0f;
                        vsaVar2.V1 = 0;
                        vsaVar2.W1 = -1;
                        vsaVar2.X1 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            vsaVar2.S1[i2] = dp1.n(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        vsaVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        vsaVar2.i1 = true;
                        this.c = vsaVar2;
                        rsaVar = vsaVar2;
                    }
                } else {
                    pf0 pf0Var3 = new pf0(getContext(), null);
                    pf0Var3.x0 = true;
                    pf0Var3.y0 = true;
                    this.b = pf0Var3;
                    pf0 pf0Var4 = new pf0(getContext(), null);
                    this.c = pf0Var4;
                    pf0Var4.u0.E = true;
                    rsaVar = pf0Var4;
                }
            } else {
                this.b = new rsa(getContext(), kqbVar);
                rsa rsaVar2 = new rsa(getContext(), kqbVar);
                this.c = rsaVar2;
                rsaVar2.u0.E = true;
                rsaVar = rsaVar2;
            }
        } else {
            this.b = new pf0(getContext(), kqbVar);
            pf0 pf0Var5 = new pf0(getContext(), kqbVar);
            this.c = pf0Var5;
            pf0Var5.u0.E = true;
            rsaVar = pf0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = of0Var;
        rsaVar.a = of0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(rsaVar);
        frameLayout.addView(rsaVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, que.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, que.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        nrb.X(textView2, pqb.s5, kqbVar);
        this.b.setDateSelectionListener(new qia(this, (byte) 12));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final u3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u3b u3bVar = this.b;
                switch (b) {
                    case 0:
                        u3bVar.h(true);
                        return;
                    case 1:
                        u3bVar.c();
                        return;
                    default:
                        u3bVar.c.c(false);
                        return;
                }
            }
        });
        rsaVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final u3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u3b u3bVar = this.b;
                switch (b) {
                    case 0:
                        u3bVar.h(true);
                        return;
                    case 1:
                        u3bVar.c();
                        return;
                    default:
                        u3bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        rsaVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, que.c(52.0f, -1));
        j.addView(frameLayout, que.c(-2.0f, -1));
        j.addView(this.h, que.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        pf0 pf0Var = this.b;
        pf0Var.K = false;
        pf0 pf0Var2 = this.c;
        pf0Var2.K = false;
        pf0Var.z0 = (byte) 2;
        pf0Var2.z0 = (byte) 1;
        final ?? obj = new Object();
        wk1 wk1Var = pf0Var.h0;
        obj.b = wk1Var.l;
        obj.a = wk1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        pf0Var2.setVisibility(0);
        pf0Var2.A0 = obj;
        pf0Var.A0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((pk1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((pk1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((pk1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((pk1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = pf0Var.x;
        final float f3 = (f - f2) / (pf0Var.w - f2);
        pf0Var.q(obj);
        pf0Var2.q(obj);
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
                u3b u3bVar = u3b.this;
                pf0 pf0Var3 = u3bVar.b;
                float f6 = pf0Var3.G0;
                wk1 wk1Var2 = pf0Var3.h0;
                float f7 = wk1Var2.l;
                float f8 = wk1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - pf0.l1;
                RectF rectF = pf0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                q5c q5cVar = obj;
                q5cVar.e = (height * (1.0f - f3)) + f10;
                q5cVar.d = (pf0Var3.H0 * q5cVar.c) - f9;
                q5cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf0 pf0Var4 = u3bVar.c;
                pf0Var4.invalidate();
                pf0Var4.q(q5cVar);
                pf0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new g94());
        return ofFloat;
    }

    public final void d() {
        qk1 qk1Var;
        ArrayList arrayList;
        int i;
        pf0 pf0Var = this.b;
        pf0Var.G();
        pf0Var.invalidate();
        pf0 pf0Var2 = this.c;
        pf0Var2.G();
        pf0Var2.invalidate();
        sk1 sk1Var = this.d;
        sk1Var.a();
        sk1Var.invalidate();
        w3b w3bVar = this.r;
        if (w3bVar != null && (qk1Var = w3bVar.d) != null && (arrayList = qk1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((pk1) this.r.d.d.get(i2)).g >= 0 && pqb.d1(((pk1) this.r.d.d.get(i2)).g)) {
                    i = pqb.w0(null, ((pk1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (en2.h(pqb.w0(null, pqb.d6, false)) > 0.5d ? 1 : (en2.h(pqb.w0(null, pqb.d6, false)) == 0.5d ? 0 : -1));
                    w3b w3bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((pk1) w3bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((pk1) w3bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ol4 ol4Var = ((t3b) arrayList2.get(i2)).a;
                    ol4Var.getClass();
                    ol4Var.r = pqb.w0(null, pqb.d6, false);
                    ol4Var.w = -1;
                    ol4Var.s = i;
                    ol4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(pqb.w0(null, pqb.h6, false));
        this.f.setTextColor(pqb.w0(null, pqb.s5, false));
    }

    public final void e(w3b w3bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (w3bVar != null) {
            String str = w3bVar.j;
            sk1 sk1Var = this.d;
            sk1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            pf0 pf0Var = this.b;
            pf0Var.setLandscape(z2);
            ArrayList arrayList = pf0Var.d;
            wk1 wk1Var = pf0Var.h0;
            pf0 pf0Var2 = this.c;
            pf0Var2.setLandscape(z2);
            this.r = w3bVar;
            boolean z4 = w3bVar.l;
            ArrayList arrayList2 = this.n;
            ot8 ot8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !w3bVar.a) {
                textView.setVisibility(8);
                s36 s36Var = pf0Var.u0;
                boolean z5 = w3bVar.n;
                s36Var.a = z5;
                sk1Var.c(!z5);
                if (w3bVar.d == null && w3bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(w3bVar);
                    pf0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (pf0Var.D(w3bVar.d) && w3bVar.h) {
                    wk1Var.k = 0.0f;
                    wk1Var.l = 1.0f;
                    wk1Var.a.A(true, false, false);
                }
                sk1Var.setUseWeekInterval(w3bVar.o);
                pf0Var.u0.setUseWeek(w3bVar.o);
                s36 s36Var2 = pf0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                s36Var2.G = z3;
                pf0Var2.u0.G = false;
                s36Var2.setEnabled(s36Var2.G);
                s36 s36Var3 = pf0Var2.u0;
                s36Var3.setEnabled(s36Var3.G);
                int size = arrayList.size();
                ot8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        r56 r56Var = (r56) arrayList.get(i);
                        t3b t3bVar = new t3b(this, i);
                        t3bVar.b = r56Var;
                        String str2 = r56Var.a.d;
                        ol4 ol4Var = t3bVar.a;
                        ol4Var.setText(str2);
                        ol4Var.a(r56Var.n, false);
                        ol4Var.setOnTouchListener(new Object());
                        ol4Var.setOnClickListener(new sz8(t3bVar, r56Var, (byte) 23));
                        ol4Var.setOnLongClickListener(new v0(t3bVar, r56Var, (byte) 7));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    pf0Var.t0 = Arrays.binarySearch(pf0Var.i0.a, j);
                    pf0Var.v0 = true;
                    pf0Var.u0.setVisibility(0);
                    pf0Var.w0 = 1.0f;
                    pf0Var.x((pf0Var.H0 * wk1Var.k) - pf0.l1);
                    try {
                        pf0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    pf0Var.invalidate();
                }
                d();
                if (z) {
                    pf0Var.z0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    pf0Var.A0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new hoa(this, (byte) 9));
                    ofFloat.addListener(new s3b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = w3bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            ot8Var.removeAllViews();
            arrayList2.clear();
            pf0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        pf0 pf0Var = this.b;
        long selectedDate = pf0Var.getSelectedDate();
        qk1 qk1Var = this.r.e;
        pf0 pf0Var2 = this.c;
        if (!z || pf0Var2.getVisibility() != 0) {
            pf0Var2.J(qk1Var, selectedDate);
        }
        pf0Var2.D(qk1Var);
        ArrayList arrayList2 = pf0Var2.d;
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
                    if (i3 < qk1Var.d.size()) {
                        if (((pk1) qk1Var.d.get(i3)).c.equals(((pk1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((t3b) arrayList.get(i)).a.b;
                            ((r56) arrayList2.get(i3)).n = z3;
                            r56 r56Var = (r56) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            r56Var.o = f;
                            ((t3b) arrayList.get(i)).a.c = true;
                            ((t3b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((t3b) arrayList.get(i)).a.c = false;
                    ((t3b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((t3b) arrayList.get(i4)).a.c = true;
                    ((t3b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        pf0Var.u0.setAlpha(0.0f);
        pf0Var.w0 = 0.0f;
        pf0Var.v0 = false;
        pf0Var.j1 = false;
        pf0Var2.G();
        sk1 sk1Var = this.d;
        if (!z) {
            pf0Var2.d();
            sk1Var.d(selectedDate, true);
        }
        pf0Var2.setHeader(sk1Var);
        pf0Var.setHeader(null);
        if (z) {
            pf0Var.setVisibility(4);
            pf0Var2.setVisibility(0);
            pf0Var.z0 = (byte) 0;
            pf0Var2.z0 = (byte) 0;
            pf0Var.K = false;
            pf0Var2.K = true;
            sk1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new s3b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        qk1 qk1Var;
        w3b w3bVar = this.r;
        if (w3bVar != null && (qk1Var = w3bVar.d) != null && qk1Var.a != null) {
            sk1 sk1Var = this.d;
            TextView textView = sk1Var.d;
            pf0 pf0Var = this.b;
            sk1Var.b(pf0Var.getStartDate(), pf0Var.getEndDate());
            TextView textView2 = sk1Var.a;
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
            pf0Var.u0.f.setAlpha(1.0f);
            pf0 pf0Var2 = this.c;
            pf0Var2.setHeader(null);
            long selectedDate = pf0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            pf0Var.setVisibility(0);
            pf0Var2.d();
            pf0Var2.setHeader(null);
            pf0Var.setHeader(sk1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                pf0Var2.setVisibility(4);
                pf0Var.K = true;
                pf0Var2.K = false;
                pf0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    t3b t3bVar = (t3b) obj;
                    t3bVar.a.setAlpha(1.0f);
                    t3bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new s3b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                t3b t3bVar2 = (t3b) obj2;
                t3bVar2.a.animate().alpha(1.0f).start();
                t3bVar2.a.c = true;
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
            yc4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(w3b w3bVar) {
    }
}
