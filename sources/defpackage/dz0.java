package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class dz0 extends FrameLayout {
    public static final HashMap O = new HashMap();
    public static final HashMap P = new HashMap();
    public static TextPaint Q;
    public boolean H;
    public final RectF I;
    public ValueAnimator J;
    public float K;
    public int L;
    public final HashSet M;
    public final HashSet N;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final bz0 e;
    public int f;
    public final tm h;
    public int n;
    public final tm r;
    public boolean s;
    public final un w;
    public int x;
    public boolean y;

    public dz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        t43 t43Var = t43.h;
        this.h = new tm(this, 200L, t43Var, 0);
        this.r = new tm(this, 200L, t43Var, 0);
        this.w = new un(this, 0L, 200L, t43Var);
        this.x = zhf.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(ave.v0(null, ave.U6, false));
        bz0 bz0Var = new bz0(this, this);
        this.e = bz0Var;
        fqf.l(this, bz0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (Q == null) {
            TextPaint textPaint = new TextPaint(1);
            Q = textPaint;
            textPaint.setTypeface(pm.o());
            Q.setTextSize(pm.M(17.0f));
        }
        return Q;
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(35);
        if (indexOf >= 0) {
            return str.substring(0, indexOf + 1);
        }
        return str;
    }

    public final void b() {
        mz0 mz0Var;
        ValueAnimator valueAnimator;
        ArrayList<cz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        cz0 cz0Var = (cz0) c50.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            mz0Var = null;
        } else {
            mz0Var = launchActivity.A0;
        }
        if (mz0Var != null && (valueAnimator = mz0Var.d) != null) {
            valueAnimator.cancel();
            mz0Var.d = null;
        }
        if (size != 1 && mz0Var != null) {
            mz0Var.f();
        } else {
            e(cz0Var);
        }
    }

    public final az0 c(cz0 cz0Var) {
        ArrayList<az0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == cz0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(pm.M(4.0f), (getHeight() - pm.M(4.0f)) - pm.M(50.0f), getWidth() - pm.M(4.0f), getHeight() - pm.M(4.0f));
        rectF.offset(0.0f, (-pm.M(8.0f)) * f);
        float V1 = pm.V1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * V1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * V1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        getTabs();
        ArrayList<az0> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float e = this.w.e(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    az0 az0Var = tabDrawables.get(i);
                    float c = az0Var.c();
                    float b = az0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        az0Var.w = 0.0f;
                        if (e > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        az0Var.m = a;
                        az0Var.o = z;
                        canvas2 = canvas;
                        az0Var.a(pm.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        bz0 bz0Var;
        if (this.b && !getTabs().isEmpty() && (bz0Var = this.e) != null && bz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(cz0 cz0Var) {
        wu1 wu1Var;
        xr1 xr1Var;
        e R = LaunchActivity.R();
        if (R != null && R.getParentActivity() != null) {
            boolean z = R instanceof wu1;
            if (z && (xr1Var = (wu1Var = (wu1) R).e0) != null) {
                xr1Var.W();
                wu1Var.e0.Q0();
            }
            if (cz0Var.J != null) {
                a44 sheetFragment = this.d.getSheetFragment();
                l lVar = cz0Var.J;
                wx wxVar = lVar.O;
                xy0.a(wxVar);
                sheetFragment.addSheet(wxVar);
                vx vxVar = wxVar.c;
                wxVar.h = false;
                wxVar.n = false;
                ValueAnimator valueAnimator = wxVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = wxVar.I;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                wxVar.y = 0.0f;
                wxVar.x = 0.0f;
                wxVar.r();
                wxVar.A();
                vxVar.invalidate();
                vxVar.requestLayout();
                lVar.W(sheetFragment.getParentActivity(), sheetFragment);
                wxVar.q(sheetFragment);
                wxVar.o();
                h(this.x, cz0Var, false);
                return;
            }
            new x0(this, cz0Var, (byte) 10).a(R);
            if (cz0Var.C) {
                if (!z || ((wu1) R).a() != cz0Var.a.c) {
                    this.c = true;
                    pm.i3(new zv0(this, R, wu1.ra(cz0Var.a.c), (byte) 3), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<cz0> tabs = getTabs();
        ArrayList<az0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabs.size(); i++) {
            tabs.get(i).a();
        }
        tabs.clear();
        for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
            tabDrawables.get(i2).d = -1;
        }
        n();
        o(true);
        invalidate();
        tabs.isEmpty();
    }

    public final void g(cz0 cz0Var, yjf yjfVar) {
        String str;
        if (cz0Var == null) {
            yjfVar.a(Boolean.TRUE);
        } else if (!cz0Var.y) {
            h(this.x, cz0Var, true);
            yjfVar.a(Boolean.TRUE);
        } else {
            s8d b2 = gg7.w1(cz0Var.a.a).b2(Long.valueOf(cz0Var.a.c));
            if (b2 != null) {
                str = uv2.m(0, b2.first_name, b2.last_name);
            } else {
                m8g m8gVar = cz0Var.a;
                if (m8gVar.g == 6) {
                    str = m8gVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = str;
            bfVar.X = rf6.M0(2131752860, null);
            alertDialog$Builder.j(rf6.M0(2131752859, null), new si(this, zArr, cz0Var, yjfVar, r9));
            alertDialog$Builder.g(rf6.M0(2131752532, null), new cg(zArr, (Object) yjfVar, (Object) r9, (byte) 8));
            bf[] bfVarArr = {bfVar};
            bfVar.setOnDismissListener(new yy0(zArr, yjfVar));
            bfVarArr[0].show();
            bwe.X((TextView) bfVarArr[0].d(-1), ave.k7, null);
        }
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        if (size == 1) {
            return pm.M(60.0f);
        }
        return pm.M(68.0f);
    }

    public ArrayList<az0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<az0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<az0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<cz0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<cz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<cz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, cz0 cz0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = P;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(cz0Var);
        if (z) {
            cz0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            az0 az0Var = (az0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(az0Var.a);
            az0Var.d = indexOf;
            if (indexOf >= 0) {
                az0Var.c = indexOf;
            }
        }
        n();
        pm.i3(new zv0(this, arrayList3, cz0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        bz0 bz0Var = this.e;
        if (bz0Var != null) {
            bz0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        boolean z2;
        float f;
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            boolean z3 = false;
            if (!actionBarLayout.U || actionBarLayout.a0) {
                z = false;
            }
            this.f = i;
            if (pm.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int s = ave.s(i, ave.q1(f, -1));
            this.n = s;
            if (pm.B(s) < 0.721f) {
                z3 = true;
            }
            this.s = z3;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.g(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        cz0 cz0Var;
        boolean z;
        ArrayList<cz0> tabs = getTabs();
        ArrayList<az0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                cz0Var = null;
            } else {
                cz0Var = tabs.get(0);
            }
            az0 c = c(cz0Var);
            if (c != null) {
                rq9 rq9Var = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.H && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(cz0Var, new un0((byte) 2));
                        }
                        this.y = false;
                        this.H = false;
                        rq9Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = rq9Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.H = z;
                    rq9Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.H = false;
                this.y = false;
            }
        } else {
            this.H = false;
            this.y = false;
        }
        if (this.H || this.y) {
            return true;
        }
        return false;
    }

    public final cz0 k(z77 z77Var) {
        fac facVar;
        mfc mfcVar;
        tcd tcdVar;
        if (z77Var == null || (facVar = z77Var.k) == null || (mfcVar = facVar.media) == null || (tcdVar = mfcVar.webpage) == null) {
            return null;
        }
        return l(tcdVar);
    }

    public final cz0 l(tcd tcdVar) {
        if (tcdVar == null) {
            return null;
        }
        ArrayList<cz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            cz0 cz0Var = tabs.get(i);
            l lVar = cz0Var.J;
            if (lVar != null && !lVar.h0.isEmpty()) {
                Object g = c50.g(1, cz0Var.J.h0);
                if ((g instanceof tcd) && ((tcd) g).id == tcdVar.id) {
                    e(cz0Var);
                    return cz0Var;
                }
            }
        }
        return null;
    }

    public final cz0 m(m8g m8gVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = O;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            cz0 cz0Var = (cz0) arrayList.get(i);
            if (m8gVar.equals(cz0Var.a)) {
                e(cz0Var);
                return cz0Var;
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<cz0> tabs = getTabs();
        ArrayList<az0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            az0 az0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && az0Var.c == 0) {
                m = wx3.m(rf6.G(tabs.size() - 1, "BotMoreTabs", az0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    az0Var.v = null;
                } else {
                    az0Var.v = new ore(m, 17.0f, pm.o());
                }
            } else {
                m = wx3.m(az0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                az0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(rf6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(rf6.a0(null, null, 2131754744, charSequence));
    }

    public final void o(boolean z) {
        if (this.L != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                this.J = null;
                valueAnimator.cancel();
            }
            this.L = getExpandedHeight();
            Iterator it = this.N.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, this.L);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 22));
                this.J.addListener(new g0(this, (byte) 29));
                this.J.setDuration(250L);
                this.J.setInterpolator(kb.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = fqf.a;
                vpf.c((View) parent);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!j(motionEvent.getX(), motionEvent.getY(), motionEvent.getAction()) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setCurrentAccount(int i) {
        if (this.x != i) {
            this.x = i;
            o(false);
            invalidate();
        }
    }

    public void setNavigationBarColor(int i) {
        i(i, true);
    }

    public void setupTab(az0 az0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float e = this.w.e(this.s);
        az0Var.w = 0.0f;
        if (e > 0.5f) {
            z = true;
        }
        az0Var.m = a;
        az0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
