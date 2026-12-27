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
public final class p01 extends FrameLayout {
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
    public final n01 e;
    public int f;
    public final en h;
    public int n;
    public final en r;
    public boolean s;
    public final go w;
    public int x;
    public boolean y;

    public p01(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        d93 d93Var = d93.h;
        this.h = new en(this, 200L, d93Var, 0);
        this.r = new en(this, 200L, d93Var, 0);
        this.w = new go(this, 0L, 200L, d93Var);
        this.x = mfe.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(ord.v0(null, ord.U6, false));
        n01 n01Var = new n01(this, this);
        this.e = n01Var;
        sne.l(this, n01Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (Q == null) {
            TextPaint textPaint = new TextPaint(1);
            Q = textPaint;
            textPaint.setTypeface(an.o());
            Q.setTextSize(an.M(17.0f));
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
        x01 x01Var;
        ValueAnimator valueAnimator;
        ArrayList<o01> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        o01 o01Var = (o01) w50.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            x01Var = null;
        } else {
            x01Var = launchActivity.A0;
        }
        if (x01Var != null && (valueAnimator = x01Var.d) != null) {
            valueAnimator.cancel();
            x01Var.d = null;
        }
        if (size != 1 && x01Var != null) {
            x01Var.f();
        } else {
            e(o01Var);
        }
    }

    public final m01 c(o01 o01Var) {
        ArrayList<m01> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == o01Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(an.M(4.0f), (getHeight() - an.M(4.0f)) - an.M(50.0f), getWidth() - an.M(4.0f), getHeight() - an.M(4.0f));
        rectF.offset(0.0f, (-an.M(8.0f)) * f);
        float V1 = an.V1(1.0f, 0.95f, Math.abs(f));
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
        ArrayList<m01> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float e = this.w.e(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    m01 m01Var = tabDrawables.get(i);
                    float c = m01Var.c();
                    float b = m01Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        m01Var.w = 0.0f;
                        if (e > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        m01Var.m = a;
                        m01Var.o = z;
                        canvas2 = canvas;
                        m01Var.a(an.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        n01 n01Var;
        if (this.b && !getTabs().isEmpty() && (n01Var = this.e) != null && n01Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(o01 o01Var) {
        rx1 rx1Var;
        eu1 eu1Var;
        e R = LaunchActivity.R();
        if (R != null && R.getParentActivity() != null) {
            boolean z = R instanceof rx1;
            if (z && (eu1Var = (rx1Var = (rx1) R).e0) != null) {
                eu1Var.W();
                rx1Var.e0.R0(true, false, true);
            }
            if (o01Var.J != null) {
                n94 sheetFragment = this.d.getSheetFragment();
                o oVar = o01Var.J;
                qy qyVar = oVar.O;
                i01.a(qyVar);
                sheetFragment.addSheet(qyVar);
                py pyVar = qyVar.c;
                qyVar.h = false;
                qyVar.n = false;
                ValueAnimator valueAnimator = qyVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = qyVar.I;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                qyVar.y = 0.0f;
                qyVar.x = 0.0f;
                qyVar.r();
                qyVar.A();
                pyVar.invalidate();
                pyVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                qyVar.q(sheetFragment);
                qyVar.o();
                h(this.x, o01Var, false);
                return;
            }
            new x0(this, o01Var, (byte) 10).a(R);
            if (o01Var.C) {
                if (!z || ((rx1) R).a() != o01Var.a.c) {
                    this.c = true;
                    an.i3(new fy0(this, R, rx1.ra(o01Var.a.c), (byte) 2), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<o01> tabs = getTabs();
        ArrayList<m01> tabDrawables = getTabDrawables();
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

    public final void g(o01 o01Var, qhe qheVar) {
        String str;
        if (o01Var == null) {
            qheVar.a(Boolean.TRUE);
        } else if (!o01Var.y) {
            h(this.x, o01Var, true);
            qheVar.a(Boolean.TRUE);
        } else {
            TLRPC.User b2 = kq7.w1(o01Var.a.a).b2(Long.valueOf(o01Var.a.c));
            if (b2 != null) {
                str = b03.m(0, b2.first_name, b2.last_name);
            } else {
                o6f o6fVar = o01Var.a;
                if (o6fVar.g == 6) {
                    str = o6fVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            df dfVar = alertDialog$Builder.a;
            dfVar.V = str;
            dfVar.X = qo6.M0(2131752860, null);
            alertDialog$Builder.j(qo6.M0(2131752859, null), new ri(this, zArr, o01Var, qheVar, r9));
            alertDialog$Builder.g(qo6.M0(2131752532, null), new dg(zArr, (Object) qheVar, (Object) r9, (byte) 8));
            df[] dfVarArr = {dfVar};
            dfVar.setOnDismissListener(new j01(zArr, qheVar));
            dfVarArr[0].show();
            qsd.X((TextView) dfVarArr[0].d(-1), ord.k7, null);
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
            return an.M(60.0f);
        }
        return an.M(68.0f);
    }

    public ArrayList<m01> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<m01> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<m01> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<o01> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<o01> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<o01> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, o01 o01Var, boolean z) {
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
        arrayList.remove(o01Var);
        if (z) {
            o01Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            m01 m01Var = (m01) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(m01Var.a);
            m01Var.d = indexOf;
            if (indexOf >= 0) {
                m01Var.c = indexOf;
            }
        }
        n();
        an.i3(new fy0(this, arrayList3, o01Var, (byte) 3), 320L);
        o(true);
        invalidate();
        n01 n01Var = this.e;
        if (n01Var != null) {
            n01Var.i();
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
            if (an.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int s = ord.s(i, ord.q1(f, -1));
            this.n = s;
            if (an.B(s) < 0.721f) {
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
        o01 o01Var;
        boolean z;
        ArrayList<o01> tabs = getTabs();
        ArrayList<m01> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                o01Var = null;
            } else {
                o01Var = tabs.get(0);
            }
            m01 c = c(o01Var);
            if (c != null) {
                e4a e4aVar = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.H && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(o01Var, new wo0((byte) 2));
                        }
                        this.y = false;
                        this.H = false;
                        e4aVar.setState(new int[0]);
                    }
                } else {
                    boolean contains = e4aVar.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.H = z;
                    e4aVar.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final o01 k(vh7 vh7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (vh7Var == null || (message = vh7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final o01 l(o6f o6fVar) {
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
            o01 o01Var = (o01) arrayList.get(i);
            if (o6fVar.equals(o01Var.a)) {
                e(o01Var);
                return o01Var;
            }
        }
        return null;
    }

    public final o01 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<o01> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            o01 o01Var = tabs.get(i);
            o oVar = o01Var.J;
            if (oVar != null && !oVar.h0.isEmpty()) {
                Object g = w50.g(1, o01Var.J.h0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(o01Var);
                    return o01Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<o01> tabs = getTabs();
        ArrayList<m01> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            m01 m01Var = tabDrawables.get(i);
            if (tabs.size() > 1 && m01Var.c == 0) {
                m = p24.m(qo6.G(tabs.size() - 1, "BotMoreTabs", m01Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    m01Var.v = null;
                } else {
                    m01Var.v = new eod(m, 17.0f, an.o());
                }
            } else {
                m = p24.m(m01Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                m01Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(qo6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(qo6.a0(null, null, 2131754744, charSequence));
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
                this.J.addListener(new k01(this, (byte) 0));
                this.J.setDuration(250L);
                this.J.setInterpolator(kb.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = sne.a;
                ine.c((View) parent);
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

    public void setupTab(m01 m01Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float e = this.w.e(this.s);
        m01Var.w = 0.0f;
        if (e > 0.5f) {
            z = true;
        }
        m01Var.m = a;
        m01Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
