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
public final class v01 extends FrameLayout {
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
    public final t01 e;
    public int f;
    public final gn h;
    public int n;
    public final gn r;
    public boolean s;
    public final io w;
    public int x;
    public boolean y;

    public v01(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        m93 m93Var = m93.h;
        this.h = new gn(this, 200L, m93Var, 0);
        this.r = new gn(this, 200L, m93Var, 0);
        this.w = new io(this, 0L, 200L, m93Var);
        this.x = hwc.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(l8c.v0(null, l8c.U6, false));
        t01 t01Var = new t01(this, this);
        this.e = t01Var;
        m4d.l(this, t01Var);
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
        d11 d11Var;
        ValueAnimator valueAnimator;
        ArrayList<u01> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        u01 u01Var = (u01) y50.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity == null) {
            d11Var = null;
        } else {
            d11Var = launchActivity.A0;
        }
        if (d11Var != null && (valueAnimator = d11Var.d) != null) {
            valueAnimator.cancel();
            d11Var.d = null;
        }
        if (size != 1 && d11Var != null) {
            d11Var.f();
        } else {
            e(u01Var);
        }
    }

    public final s01 c(u01 u01Var) {
        ArrayList<s01> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == u01Var) {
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
        ArrayList<s01> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float e = this.w.e(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    s01 s01Var = tabDrawables.get(i);
                    float c = s01Var.c();
                    float b = s01Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        s01Var.w = 0.0f;
                        if (e > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        s01Var.m = a;
                        s01Var.o = z;
                        canvas2 = canvas;
                        s01Var.a(cn.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        t01 t01Var;
        if (this.b && !getTabs().isEmpty() && (t01Var = this.e) != null && t01Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(u01 u01Var) {
        yx1 yx1Var;
        lu1 lu1Var;
        e R = LaunchActivity.R();
        if (R != null && R.getParentActivity() != null) {
            boolean z = R instanceof yx1;
            if (z && (lu1Var = (yx1Var = (yx1) R).e0) != null) {
                lu1Var.W();
                yx1Var.e0.R0(true, false, true);
            }
            if (u01Var.J != null) {
                t94 sheetFragment = this.d.getSheetFragment();
                o oVar = u01Var.J;
                sy syVar = oVar.O;
                o01.a(syVar);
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
                h(this.x, u01Var, false);
                return;
            }
            new x0(this, u01Var, (byte) 10).a(R);
            if (u01Var.C) {
                if (!z || ((yx1) R).a() != u01Var.a.c) {
                    this.c = true;
                    cn.h3(new ky0(this, R, yx1.na(u01Var.a.c), (byte) 2), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<u01> tabs = getTabs();
        ArrayList<s01> tabDrawables = getTabDrawables();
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

    public final void g(u01 u01Var, kyc kycVar) {
        String str;
        if (u01Var == null) {
            kycVar.a(Boolean.TRUE);
        } else if (!u01Var.y) {
            h(this.x, u01Var, true);
            kycVar.a(Boolean.TRUE);
        } else {
            TLRPC.User a2 = pq7.v1(u01Var.a.a).a2(Long.valueOf(u01Var.a.c));
            if (a2 != null) {
                str = j03.m(0, a2.first_name, a2.last_name);
            } else {
                ind indVar = u01Var.a;
                if (indVar.g == 6) {
                    str = indVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = xo6.M0(2131752860, null);
            alertDialog$Builder.j(xo6.M0(2131752859, null), new si(this, zArr, u01Var, kycVar, r9));
            alertDialog$Builder.g(xo6.M0(2131752532, null), new eg(zArr, (Object) kycVar, (Object) r9, (byte) 8));
            ef[] efVarArr = {efVar};
            efVar.setOnDismissListener(new p01(zArr, kycVar));
            efVarArr[0].show();
            n9c.X((TextView) efVarArr[0].d(-1), l8c.k7, null);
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

    public ArrayList<s01> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<s01> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<s01> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<u01> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<u01> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<u01> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, u01 u01Var, boolean z) {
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
        arrayList.remove(u01Var);
        if (z) {
            u01Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            s01 s01Var = (s01) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(s01Var.a);
            s01Var.d = indexOf;
            if (indexOf >= 0) {
                s01Var.c = indexOf;
            }
        }
        n();
        cn.h3(new ky0(this, arrayList3, u01Var, (byte) 3), 320L);
        o(true);
        invalidate();
        t01 t01Var = this.e;
        if (t01Var != null) {
            t01Var.i();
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
            int s = l8c.s(i, l8c.q1(f, -1));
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
        u01 u01Var;
        boolean z;
        ArrayList<u01> tabs = getTabs();
        ArrayList<s01> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                u01Var = null;
            } else {
                u01Var = tabs.get(0);
            }
            s01 c = c(u01Var);
            if (c != null) {
                l4a l4aVar = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.H && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(u01Var, new ap0((byte) 2));
                        }
                        this.y = false;
                        this.H = false;
                        l4aVar.setState(new int[0]);
                    }
                } else {
                    boolean contains = l4aVar.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.H = z;
                    l4aVar.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final u01 k(fi7 fi7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (fi7Var == null || (message = fi7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final u01 l(ind indVar) {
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
            u01 u01Var = (u01) arrayList.get(i);
            if (indVar.equals(u01Var.a)) {
                e(u01Var);
                return u01Var;
            }
        }
        return null;
    }

    public final u01 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<u01> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            u01 u01Var = tabs.get(i);
            o oVar = u01Var.J;
            if (oVar != null && !oVar.h0.isEmpty()) {
                Object g = y50.g(1, u01Var.J.h0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(u01Var);
                    return u01Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<u01> tabs = getTabs();
        ArrayList<s01> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            s01 s01Var = tabDrawables.get(i);
            if (tabs.size() > 1 && s01Var.c == 0) {
                m = u24.m(xo6.G(tabs.size() - 1, "BotMoreTabs", s01Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    s01Var.v = null;
                } else {
                    s01Var.v = new z4c(m, 17.0f, cn.o());
                }
            } else {
                m = u24.m(s01Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                s01Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(xo6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(xo6.a0(null, null, 2131754744, charSequence));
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
                this.J.addListener(new q01(this, (byte) 0));
                this.J.setDuration(250L);
                this.J.setInterpolator(kb.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = m4d.a;
                c4d.c((View) parent);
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

    public void setupTab(s01 s01Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float e = this.w.e(this.s);
        s01Var.w = 0.0f;
        if (e > 0.5f) {
            z = true;
        }
        s01Var.m = a;
        s01Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
