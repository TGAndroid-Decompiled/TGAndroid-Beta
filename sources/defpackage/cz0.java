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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class cz0 extends FrameLayout {
    public static final HashMap L = new HashMap();
    public static final HashMap M = new HashMap();
    public static TextPaint N;
    public boolean E;
    public final RectF F;
    public ValueAnimator G;
    public float H;
    public int I;
    public final HashSet J;
    public final HashSet K;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final az0 e;
    public int f;
    public final yl h;
    public int n;
    public final yl r;
    public boolean s;
    public final zm w;
    public int x;
    public boolean y;

    public cz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        n63 n63Var = n63.h;
        this.h = new yl(this, 200L, n63Var, 0);
        this.r = new yl(this, 200L, n63Var, 0);
        this.w = new zm(this, 0L, 200L, n63Var);
        this.x = uic.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(svb.x0(null, svb.a7, false));
        az0 az0Var = new az0(this, this);
        this.e = az0Var;
        gpc.l(this, az0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(ul.o());
            N.setTextSize(ul.M(17.0f));
        }
        return N;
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
        kz0 kz0Var;
        ValueAnimator valueAnimator;
        ArrayList<bz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        bz0 bz0Var = (bz0) f10.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            kz0Var = null;
        } else {
            kz0Var = launchActivity.x0;
        }
        if (kz0Var != null && (valueAnimator = kz0Var.d) != null) {
            valueAnimator.cancel();
            kz0Var.d = null;
        }
        if (size != 1 && kz0Var != null) {
            kz0Var.f();
        } else {
            e(bz0Var);
        }
    }

    public final zy0 c(bz0 bz0Var) {
        ArrayList<zy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == bz0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(ul.M(4.0f), (getHeight() - ul.M(4.0f)) - ul.M(50.0f), getWidth() - ul.M(4.0f), getHeight() - ul.M(4.0f));
        rectF.offset(0.0f, (-ul.M(8.0f)) * f);
        float T1 = ul.T1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * T1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * T1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        getTabs();
        ArrayList<zy0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    zy0 zy0Var = tabDrawables.get(i);
                    float c = zy0Var.c();
                    float b = zy0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        zy0Var.w = 0.0f;
                        if (d > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zy0Var.m = a;
                        zy0Var.o = z;
                        canvas2 = canvas;
                        zy0Var.a(ul.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        az0 az0Var;
        if (this.b && !getTabs().isEmpty() && (az0Var = this.e) != null && az0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(bz0 bz0Var) {
        gw1 gw1Var;
        ts1 ts1Var;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.getParentActivity() != null) {
            boolean z = Q instanceof gw1;
            if (z && (ts1Var = (gw1Var = (gw1) Q).a0) != null) {
                ts1Var.V();
                gw1Var.a0.N0(true, false, true);
            }
            if (bz0Var.J != null) {
                a54 sheetFragment = this.d.getSheetFragment();
                o oVar = bz0Var.J;
                kx kxVar = oVar.L;
                wy0.a(kxVar);
                sheetFragment.addSheet(kxVar);
                jx jxVar = kxVar.c;
                kxVar.h = false;
                kxVar.n = false;
                ValueAnimator valueAnimator = kxVar.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = kxVar.F;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                kxVar.y = 0.0f;
                kxVar.x = 0.0f;
                kxVar.r();
                kxVar.A();
                jxVar.invalidate();
                jxVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                kxVar.q(sheetFragment);
                kxVar.o();
                h(this.x, bz0Var, false);
                return;
            }
            new y0(this, bz0Var, (byte) 8).a(Q);
            if (bz0Var.C) {
                if (!z || ((gw1) Q).a() != bz0Var.a.c) {
                    this.c = true;
                    ul.f3(new xv0(this, Q, gw1.ga(bz0Var.a.c), (byte) 3), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<bz0> tabs = getTabs();
        ArrayList<zy0> tabDrawables = getTabDrawables();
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

    public final void g(bz0 bz0Var, mkc mkcVar) {
        String str;
        if (bz0Var == null) {
            mkcVar.a(Boolean.TRUE);
        } else if (!bz0Var.y) {
            h(this.x, bz0Var, true);
            mkcVar.a(Boolean.TRUE);
        } else {
            TLRPC.User X1 = qh7.s1(bz0Var.a.a).X1(Long.valueOf(bz0Var.a.c));
            if (X1 != null) {
                str = nx2.m(0, X1.first_name, X1.last_name);
            } else {
                t7d t7dVar = bz0Var.a;
                if (t7dVar.g == 6) {
                    str = t7dVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = str;
            wdVar.U = fg6.M0(2131752891, null);
            alertDialog$Builder.j(fg6.M0(2131752890, null), new lh(this, zArr, bz0Var, mkcVar, r9));
            alertDialog$Builder.g(fg6.M0(2131752563, null), new we(zArr, (Object) mkcVar, (Object) r9, (byte) 8));
            wd[] wdVarArr = {wdVar};
            wdVar.setOnDismissListener(new xy0(zArr, mkcVar));
            wdVarArr[0].show();
            qwb.X((TextView) wdVarArr[0].f(-1), svb.q7, null);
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
            return ul.M(60.0f);
        }
        return ul.M(68.0f);
    }

    public ArrayList<zy0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<zy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<zy0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<bz0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<bz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<bz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, bz0 bz0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = M;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(bz0Var);
        if (z) {
            bz0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            zy0 zy0Var = (zy0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(zy0Var.a);
            zy0Var.d = indexOf;
            if (indexOf >= 0) {
                zy0Var.c = indexOf;
            }
        }
        n();
        ul.f3(new xv0(this, arrayList3, bz0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        az0 az0Var = this.e;
        if (az0Var != null) {
            az0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        boolean z2;
        float f;
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            boolean z3 = false;
            if (!actionBarLayout.R || actionBarLayout.U) {
                z = false;
            }
            this.f = i;
            if (ul.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int v = svb.v(i, svb.r1(f, -1));
            this.n = v;
            if (ul.B(v) < 0.721f) {
                z3 = true;
            }
            this.s = z3;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.f(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        bz0 bz0Var;
        boolean z;
        ArrayList<bz0> tabs = getTabs();
        ArrayList<zy0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                bz0Var = null;
            } else {
                bz0Var = tabs.get(0);
            }
            zy0 c = c(bz0Var);
            if (c != null) {
                kg0 kg0Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.E && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(bz0Var, new en0((byte) 2));
                        }
                        this.y = false;
                        this.E = false;
                        kg0Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = kg0Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.E = z;
                    kg0Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.E = false;
                this.y = false;
            }
        } else {
            this.E = false;
            this.y = false;
        }
        if (this.E || this.y) {
            return true;
        }
        return false;
    }

    public final bz0 k(k97 k97Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (k97Var == null || (message = k97Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final bz0 l(t7d t7dVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            bz0 bz0Var = (bz0) arrayList.get(i);
            if (t7dVar.equals(bz0Var.a)) {
                e(bz0Var);
                return bz0Var;
            }
        }
        return null;
    }

    public final bz0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<bz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            bz0 bz0Var = tabs.get(i);
            o oVar = bz0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object g = f10.g(1, bz0Var.J.e0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(bz0Var);
                    return bz0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<bz0> tabs = getTabs();
        ArrayList<zy0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            zy0 zy0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && zy0Var.c == 0) {
                m = yx3.m(fg6.G(tabs.size() - 1, "BotMoreTabs", zy0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    zy0Var.v = null;
                } else {
                    zy0Var.v = new hsb(m, 17.0f, ul.o());
                }
            } else {
                m = yx3.m(zy0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                zy0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(fg6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(fg6.a0(null, null, 2131754744, charSequence));
    }

    public final void o(boolean z) {
        if (this.I != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                this.G = null;
                valueAnimator.cancel();
            }
            this.I = getExpandedHeight();
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, this.I);
                this.G = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 21));
                this.G.addListener(new h0(this, (byte) 28));
                this.G.setDuration(250L);
                this.G.setInterpolator(jb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = gpc.a;
                woc.c((View) parent);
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

    public void setupTab(zy0 zy0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        zy0Var.w = 0.0f;
        if (d > 0.5f) {
            z = true;
        }
        zy0Var.m = a;
        zy0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
