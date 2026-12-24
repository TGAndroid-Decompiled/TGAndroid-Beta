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
public final class dz0 extends FrameLayout {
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
    public final bz0 e;
    public int f;
    public final fm h;
    public int n;
    public final fm r;
    public boolean s;
    public final gn w;
    public int x;
    public boolean y;

    public dz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        a73 a73Var = a73.h;
        this.h = new fm(this, 200L, a73Var, 0);
        this.r = new fm(this, 200L, a73Var, 0);
        this.w = new gn(this, 0L, 200L, a73Var);
        this.x = znc.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(p0c.v0(null, p0c.U6, false));
        bz0 bz0Var = new bz0(this, this);
        this.e = bz0Var;
        cvc.l(this, bz0Var);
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
        lz0 lz0Var;
        ValueAnimator valueAnimator;
        ArrayList<cz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        cz0 cz0Var = (cz0) o40.h(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            lz0Var = null;
        } else {
            lz0Var = launchActivity.x0;
        }
        if (lz0Var != null && (valueAnimator = lz0Var.d) != null) {
            valueAnimator.cancel();
            lz0Var.d = null;
        }
        if (size != 1 && lz0Var != null) {
            lz0Var.f();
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
        rectF.set(bm.M(4.0f), (getHeight() - bm.M(4.0f)) - bm.M(50.0f), getWidth() - bm.M(4.0f), getHeight() - bm.M(4.0f));
        rectF.offset(0.0f, (-bm.M(8.0f)) * f);
        float V1 = bm.V1(1.0f, 0.95f, Math.abs(f));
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
        if (this.H > 0.0f) {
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
                        RectF rectF = this.F;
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
                        az0Var.a(bm.M(18.0f), b, 1.0f, canvas2, rectF);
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
        zv1 zv1Var;
        ps1 ps1Var;
        e R = LaunchActivity.R();
        if (R != null && R.getParentActivity() != null) {
            boolean z = R instanceof zv1;
            if (z && (ps1Var = (zv1Var = (zv1) R).b0) != null) {
                ps1Var.V();
                zv1Var.b0.O0(true, false, true);
            }
            if (cz0Var.J != null) {
                r54 sheetFragment = this.d.getSheetFragment();
                o oVar = cz0Var.J;
                px pxVar = oVar.L;
                xy0.a(pxVar);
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
                h(this.x, cz0Var, false);
                return;
            }
            new y0(this, cz0Var, (byte) 9).a(R);
            if (cz0Var.C) {
                if (!z || ((zv1) R).a() != cz0Var.a.c) {
                    this.c = true;
                    bm.h3(new tw0(this, R, zv1.fa(cz0Var.a.c), (byte) 2), 220L);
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

    public final void g(cz0 cz0Var, cqc cqcVar) {
        String str;
        if (cz0Var == null) {
            cqcVar.a(Boolean.TRUE);
        } else if (!cz0Var.y) {
            h(this.x, cz0Var, true);
            cqcVar.a(Boolean.TRUE);
        } else {
            TLRPC.User Z1 = pk7.u1(cz0Var.a.a).Z1(Long.valueOf(cz0Var.a.c));
            if (Z1 != null) {
                str = yx2.m(0, Z1.first_name, Z1.last_name);
            } else {
                sdd sddVar = cz0Var.a;
                if (sddVar.g == 6) {
                    str = sddVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = str;
            deVar.U = wi6.M0(2131752892, null);
            alertDialog$Builder.j(wi6.M0(2131752891, null), new rh(this, zArr, cz0Var, cqcVar, r9));
            alertDialog$Builder.g(wi6.M0(2131752564, null), new cf(zArr, (Object) cqcVar, (Object) r9, (byte) 8));
            de[] deVarArr = {deVar};
            deVar.setOnDismissListener(new yy0(zArr, cqcVar));
            deVarArr[0].show();
            r1c.X((TextView) deVarArr[0].d(-1), p0c.k7, null);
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

    public ArrayList<az0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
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
        HashMap hashMap = L;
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
        bm.h3(new tw0(this, arrayList3, cz0Var, (byte) 3), 320L);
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
            int s = p0c.s(i, p0c.p1(f, -1));
            this.n = s;
            if (bm.B(s) < 0.721f) {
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
                tx9 tx9Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.E && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(cz0Var, new hn0((byte) 2));
                        }
                        this.y = false;
                        this.E = false;
                        tx9Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = tx9Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.E = z;
                    tx9Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final cz0 k(fc7 fc7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (fc7Var == null || (message = fc7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final cz0 l(sdd sddVar) {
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
            cz0 cz0Var = (cz0) arrayList.get(i);
            if (sddVar.equals(cz0Var.a)) {
                e(cz0Var);
                return cz0Var;
            }
        }
        return null;
    }

    public final cz0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<cz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            cz0 cz0Var = tabs.get(i);
            o oVar = cz0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object h = o40.h(1, cz0Var.J.e0);
                if ((h instanceof TLRPC.WebPage) && ((TLRPC.WebPage) h).id == webPage.id) {
                    e(cz0Var);
                    return cz0Var;
                }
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
                m = sy3.m(wi6.G(tabs.size() - 1, "BotMoreTabs", az0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    az0Var.v = null;
                } else {
                    az0Var.v = new dxb(m, 17.0f, bm.o());
                }
            } else {
                m = sy3.m(az0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                az0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(wi6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(wi6.a0(null, null, 2131754744, charSequence));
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
                WeakHashMap weakHashMap = cvc.a;
                suc.c((View) parent);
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
