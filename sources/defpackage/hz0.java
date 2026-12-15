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
public final class hz0 extends FrameLayout {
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
    public final fz0 e;
    public int f;
    public final fm h;
    public int n;
    public final fm r;
    public boolean s;
    public final gn w;
    public int x;
    public boolean y;

    public hz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        f73 f73Var = f73.h;
        this.h = new fm(this, 200L, f73Var, 0);
        this.r = new fm(this, 200L, f73Var, 0);
        this.w = new gn(this, 0L, 200L, f73Var);
        this.x = ilc.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(gyb.v0(null, gyb.U6, false));
        fz0 fz0Var = new fz0(this, this);
        this.e = fz0Var;
        vrc.l(this, fz0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(bm.o());
            N.setTextSize(bm.M(17.0f));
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
        pz0 pz0Var;
        ValueAnimator valueAnimator;
        ArrayList<gz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        gz0 gz0Var = (gz0) o40.h(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            pz0Var = null;
        } else {
            pz0Var = launchActivity.x0;
        }
        if (pz0Var != null && (valueAnimator = pz0Var.d) != null) {
            valueAnimator.cancel();
            pz0Var.d = null;
        }
        if (size != 1 && pz0Var != null) {
            pz0Var.f();
        } else {
            e(gz0Var);
        }
    }

    public final ez0 c(gz0 gz0Var) {
        ArrayList<ez0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == gz0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(bm.M(4.0f), (getHeight() - bm.M(4.0f)) - bm.M(50.0f), getWidth() - bm.M(4.0f), getHeight() - bm.M(4.0f));
        rectF.offset(0.0f, (-bm.M(8.0f)) * f);
        float U1 = bm.U1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * U1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * U1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    ez0 ez0Var = tabDrawables.get(i);
                    float c = ez0Var.c();
                    float b = ez0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        ez0Var.w = 0.0f;
                        if (d > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ez0Var.m = a;
                        ez0Var.o = z;
                        canvas2 = canvas;
                        ez0Var.a(bm.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        fz0 fz0Var;
        if (this.b && !getTabs().isEmpty() && (fz0Var = this.e) != null && fz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(gz0 gz0Var) {
        gw1 gw1Var;
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.getParentActivity() != null) {
            boolean z = Q instanceof gw1;
            if (z && (ws1Var = (gw1Var = (gw1) Q).a0) != null) {
                ws1Var.V();
                gw1Var.a0.N0(true, false, true);
            }
            if (gz0Var.J != null) {
                t54 sheetFragment = this.d.getSheetFragment();
                o oVar = gz0Var.J;
                px pxVar = oVar.L;
                bz0.a(pxVar);
                sheetFragment.addSheet(pxVar);
                ox oxVar = pxVar.c;
                pxVar.h = false;
                pxVar.n = false;
                ValueAnimator valueAnimator = pxVar.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = pxVar.F;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                pxVar.y = 0.0f;
                pxVar.x = 0.0f;
                pxVar.r();
                pxVar.A();
                oxVar.invalidate();
                oxVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                pxVar.q(sheetFragment);
                pxVar.o();
                h(this.x, gz0Var, false);
                return;
            }
            new y0(this, gz0Var, (byte) 9).a(Q);
            if (gz0Var.C) {
                if (!z || ((gw1) Q).a() != gz0Var.a.c) {
                    this.c = true;
                    bm.g3(new xw0(this, Q, gw1.da(gz0Var.a.c), (byte) 2), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<gz0> tabs = getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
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

    public final void g(gz0 gz0Var, cnc cncVar) {
        String str;
        if (gz0Var == null) {
            cncVar.a(Boolean.TRUE);
        } else if (!gz0Var.y) {
            h(this.x, gz0Var, true);
            cncVar.a(Boolean.TRUE);
        } else {
            TLRPC.User X1 = oj7.s1(gz0Var.a.a).X1(Long.valueOf(gz0Var.a.c));
            if (X1 != null) {
                str = by2.m(0, X1.first_name, X1.last_name);
            } else {
                mad madVar = gz0Var.a;
                if (madVar.g == 6) {
                    str = madVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = str;
            deVar.U = ki6.M0(2131752892, null);
            alertDialog$Builder.j(ki6.M0(2131752891, null), new rh(this, zArr, gz0Var, cncVar, r9));
            alertDialog$Builder.g(ki6.M0(2131752564, null), new cf(zArr, (Object) cncVar, (Object) r9, (byte) 8));
            de[] deVarArr = {deVar};
            deVar.setOnDismissListener(new cz0(zArr, cncVar));
            deVarArr[0].show();
            izb.X((TextView) deVarArr[0].d(-1), gyb.k7, null);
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
            return bm.M(60.0f);
        }
        return bm.M(68.0f);
    }

    public ArrayList<ez0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<ez0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<ez0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<gz0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<gz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<gz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, gz0 gz0Var, boolean z) {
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
        arrayList.remove(gz0Var);
        if (z) {
            gz0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ez0 ez0Var = (ez0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(ez0Var.a);
            ez0Var.d = indexOf;
            if (indexOf >= 0) {
                ez0Var.c = indexOf;
            }
        }
        n();
        bm.g3(new xw0(this, arrayList3, gz0Var, (byte) 3), 320L);
        o(true);
        invalidate();
        fz0 fz0Var = this.e;
        if (fz0Var != null) {
            fz0Var.i();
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
            if (bm.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int s = gyb.s(i, gyb.p1(f, -1));
            this.n = s;
            if (bm.B(s) < 0.721f) {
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
        gz0 gz0Var;
        boolean z;
        ArrayList<gz0> tabs = getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                gz0Var = null;
            } else {
                gz0Var = tabs.get(0);
            }
            ez0 c = c(gz0Var);
            if (c != null) {
                zv9 zv9Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.E && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(gz0Var, new jn0((byte) 2));
                        }
                        this.y = false;
                        this.E = false;
                        zv9Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = zv9Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.E = z;
                    zv9Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final gz0 k(db7 db7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (db7Var == null || (message = db7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final gz0 l(mad madVar) {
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
            gz0 gz0Var = (gz0) arrayList.get(i);
            if (madVar.equals(gz0Var.a)) {
                e(gz0Var);
                return gz0Var;
            }
        }
        return null;
    }

    public final gz0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<gz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            gz0 gz0Var = tabs.get(i);
            o oVar = gz0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object h = o40.h(1, gz0Var.J.e0);
                if ((h instanceof TLRPC.WebPage) && ((TLRPC.WebPage) h).id == webPage.id) {
                    e(gz0Var);
                    return gz0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<gz0> tabs = getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            ez0 ez0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && ez0Var.c == 0) {
                m = ry3.m(ki6.G(tabs.size() - 1, "BotMoreTabs", ez0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    ez0Var.v = null;
                } else {
                    ez0Var.v = new xub(m, 17.0f, bm.o());
                }
            } else {
                m = ry3.m(ez0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                ez0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(ki6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(ki6.a0(null, null, 2131754744, charSequence));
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
                this.G.setInterpolator(kb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = vrc.a;
                lrc.c((View) parent);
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

    public void setupTab(ez0 ez0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        ez0Var.w = 0.0f;
        if (d > 0.5f) {
            z = true;
        }
        ez0Var.m = a;
        ez0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
