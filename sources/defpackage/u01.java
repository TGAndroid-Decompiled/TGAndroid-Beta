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
public final class u01 extends FrameLayout {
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
    public final s01 e;
    public int f;
    public final gn h;
    public int n;
    public final gn r;
    public boolean s;
    public final io w;
    public int x;
    public boolean y;

    public u01(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        k93 k93Var = k93.h;
        this.h = new gn(this, 200L, k93Var, 0);
        this.r = new gn(this, 200L, k93Var, 0);
        this.w = new io(this, 0L, 200L, k93Var);
        this.x = yuc.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(d7c.v0(null, d7c.U6, false));
        s01 s01Var = new s01(this, this);
        this.e = s01Var;
        b3d.l(this, s01Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (Q == null) {
            TextPaint textPaint = new TextPaint(1);
            Q = textPaint;
            textPaint.setTypeface(cn.o());
            Q.setTextSize(cn.M(17.0f));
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
        c11 c11Var;
        ValueAnimator valueAnimator;
        ArrayList<t01> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        t01 t01Var = (t01) y50.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            c11Var = null;
        } else {
            c11Var = launchActivity.A0;
        }
        if (c11Var != null && (valueAnimator = c11Var.d) != null) {
            valueAnimator.cancel();
            c11Var.d = null;
        }
        if (size != 1 && c11Var != null) {
            c11Var.f();
        } else {
            e(t01Var);
        }
    }

    public final r01 c(t01 t01Var) {
        ArrayList<r01> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == t01Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(cn.M(4.0f), (getHeight() - cn.M(4.0f)) - cn.M(50.0f), getWidth() - cn.M(4.0f), getHeight() - cn.M(4.0f));
        rectF.offset(0.0f, (-cn.M(8.0f)) * f);
        float V1 = cn.V1(1.0f, 0.95f, Math.abs(f));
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
        ArrayList<r01> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float e = this.w.e(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    r01 r01Var = tabDrawables.get(i);
                    float c = r01Var.c();
                    float b = r01Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        r01Var.w = 0.0f;
                        if (e > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r01Var.m = a;
                        r01Var.o = z;
                        canvas2 = canvas;
                        r01Var.a(cn.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        s01 s01Var;
        if (this.b && !getTabs().isEmpty() && (s01Var = this.e) != null && s01Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(t01 t01Var) {
        wx1 wx1Var;
        ju1 ju1Var;
        e R = LaunchActivity.R();
        if (R != null && R.getParentActivity() != null) {
            boolean z = R instanceof wx1;
            if (z && (ju1Var = (wx1Var = (wx1) R).e0) != null) {
                ju1Var.W();
                wx1Var.e0.R0(true, false, true);
            }
            if (t01Var.J != null) {
                r94 sheetFragment = this.d.getSheetFragment();
                o oVar = t01Var.J;
                sy syVar = oVar.O;
                n01.a(syVar);
                sheetFragment.addSheet(syVar);
                ry ryVar = syVar.c;
                syVar.h = false;
                syVar.n = false;
                ValueAnimator valueAnimator = syVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = syVar.I;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                syVar.y = 0.0f;
                syVar.x = 0.0f;
                syVar.r();
                syVar.A();
                ryVar.invalidate();
                ryVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                syVar.q(sheetFragment);
                syVar.o();
                h(this.x, t01Var, false);
                return;
            }
            new x0(this, t01Var, (byte) 10).a(R);
            if (t01Var.C) {
                if (!z || ((wx1) R).a() != t01Var.a.c) {
                    this.c = true;
                    cn.h3(new jy0(this, R, wx1.oa(t01Var.a.c), (byte) 2), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<t01> tabs = getTabs();
        ArrayList<r01> tabDrawables = getTabDrawables();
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

    public final void g(t01 t01Var, cxc cxcVar) {
        String str;
        if (t01Var == null) {
            cxcVar.a(Boolean.TRUE);
        } else if (!t01Var.y) {
            h(this.x, t01Var, true);
            cxcVar.a(Boolean.TRUE);
        } else {
            TLRPC.User b2 = cq7.w1(t01Var.a.a).b2(Long.valueOf(t01Var.a.c));
            if (b2 != null) {
                str = h03.m(0, b2.first_name, b2.last_name);
            } else {
                amd amdVar = t01Var.a;
                if (amdVar.g == 6) {
                    str = amdVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = uo6.M0(2131752860, null);
            alertDialog$Builder.j(uo6.M0(2131752859, null), new si(this, zArr, t01Var, cxcVar, r9));
            alertDialog$Builder.g(uo6.M0(2131752532, null), new eg(zArr, (Object) cxcVar, (Object) r9, (byte) 8));
            ef[] efVarArr = {efVar};
            efVar.setOnDismissListener(new o01(zArr, cxcVar));
            efVarArr[0].show();
            f8c.X((TextView) efVarArr[0].d(-1), d7c.k7, null);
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
            return cn.M(60.0f);
        }
        return cn.M(68.0f);
    }

    public ArrayList<r01> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<r01> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<r01> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<t01> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<t01> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<t01> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, t01 t01Var, boolean z) {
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
        arrayList.remove(t01Var);
        if (z) {
            t01Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            r01 r01Var = (r01) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(r01Var.a);
            r01Var.d = indexOf;
            if (indexOf >= 0) {
                r01Var.c = indexOf;
            }
        }
        n();
        cn.h3(new jy0(this, arrayList3, t01Var, (byte) 3), 320L);
        o(true);
        invalidate();
        s01 s01Var = this.e;
        if (s01Var != null) {
            s01Var.i();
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
            if (cn.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int s = d7c.s(i, d7c.q1(f, -1));
            this.n = s;
            if (cn.B(s) < 0.721f) {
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
        t01 t01Var;
        boolean z;
        ArrayList<t01> tabs = getTabs();
        ArrayList<r01> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                t01Var = null;
            } else {
                t01Var = tabs.get(0);
            }
            r01 c = c(t01Var);
            if (c != null) {
                k3a k3aVar = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.H && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(t01Var, new zo0((byte) 2));
                        }
                        this.y = false;
                        this.H = false;
                        k3aVar.setState(new int[0]);
                    }
                } else {
                    boolean contains = k3aVar.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.H = z;
                    k3aVar.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final t01 k(qh7 qh7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (qh7Var == null || (message = qh7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final t01 l(amd amdVar) {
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
            t01 t01Var = (t01) arrayList.get(i);
            if (amdVar.equals(t01Var.a)) {
                e(t01Var);
                return t01Var;
            }
        }
        return null;
    }

    public final t01 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<t01> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            t01 t01Var = tabs.get(i);
            o oVar = t01Var.J;
            if (oVar != null && !oVar.h0.isEmpty()) {
                Object g = y50.g(1, t01Var.J.h0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(t01Var);
                    return t01Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<t01> tabs = getTabs();
        ArrayList<r01> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            r01 r01Var = tabDrawables.get(i);
            if (tabs.size() > 1 && r01Var.c == 0) {
                m = s24.m(uo6.G(tabs.size() - 1, "BotMoreTabs", r01Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    r01Var.v = null;
                } else {
                    r01Var.v = new t3c(m, 17.0f, cn.o());
                }
            } else {
                m = s24.m(r01Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                r01Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(uo6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(uo6.a0(null, null, 2131754744, charSequence));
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
                this.J.addListener(new p01(this, (byte) 0));
                this.J.setDuration(250L);
                this.J.setInterpolator(kb.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = b3d.a;
                r2d.c((View) parent);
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

    public void setupTab(r01 r01Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float e = this.w.e(this.s);
        r01Var.w = 0.0f;
        if (e > 0.5f) {
            z = true;
        }
        r01Var.m = a;
        r01Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
