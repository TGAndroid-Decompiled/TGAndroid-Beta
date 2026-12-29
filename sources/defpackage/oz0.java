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
import org.telegram.ui.l;
public final class oz0 extends FrameLayout {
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
    public final mz0 e;
    public int f;
    public final rm h;
    public int n;
    public final rm r;
    public boolean s;
    public final sn w;
    public int x;
    public boolean y;

    public oz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        i63 i63Var = i63.h;
        this.h = new rm(this, 200L, i63Var, 0);
        this.r = new rm(this, 200L, i63Var, 0);
        this.w = new sn(this, 0L, 200L, i63Var);
        this.x = t9f.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(yle.v0(null, yle.U6, false));
        mz0 mz0Var = new mz0(this, this);
        this.e = mz0Var;
        cif.l(this, mz0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (Q == null) {
            TextPaint textPaint = new TextPaint(1);
            Q = textPaint;
            textPaint.setTypeface(nm.o());
            Q.setTextSize(nm.M(17.0f));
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
        xz0 xz0Var;
        ValueAnimator valueAnimator;
        ArrayList<nz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        nz0 nz0Var = (nz0) h50.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            xz0Var = null;
        } else {
            xz0Var = launchActivity.A0;
        }
        if (xz0Var != null && (valueAnimator = xz0Var.d) != null) {
            valueAnimator.cancel();
            xz0Var.d = null;
        }
        if (size != 1 && xz0Var != null) {
            xz0Var.f();
        } else {
            e(nz0Var);
        }
    }

    public final lz0 c(nz0 nz0Var) {
        ArrayList<lz0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == nz0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(nm.M(4.0f), (getHeight() - nm.M(4.0f)) - nm.M(50.0f), getWidth() - nm.M(4.0f), getHeight() - nm.M(4.0f));
        rectF.offset(0.0f, (-nm.M(8.0f)) * f);
        float V1 = nm.V1(1.0f, 0.95f, Math.abs(f));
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
        ArrayList<lz0> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float e = this.w.e(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    lz0 lz0Var = tabDrawables.get(i);
                    float c = lz0Var.c();
                    float b = lz0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        lz0Var.w = 0.0f;
                        if (e > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lz0Var.m = a;
                        lz0Var.o = z;
                        canvas2 = canvas;
                        lz0Var.a(nm.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        mz0 mz0Var;
        if (this.b && !getTabs().isEmpty() && (mz0Var = this.e) != null && mz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(nz0 nz0Var) {
        yv1 yv1Var;
        ts1 ts1Var;
        e R = LaunchActivity.R();
        if (R != null && R.getParentActivity() != null) {
            boolean z = R instanceof yv1;
            if (z && (ts1Var = (yv1Var = (yv1) R).e0) != null) {
                ts1Var.X();
                yv1Var.e0.R0(true, false, true);
            }
            if (nz0Var.J != null) {
                y54 sheetFragment = this.d.getSheetFragment();
                l lVar = nz0Var.J;
                ay ayVar = lVar.O;
                iz0.a(ayVar);
                sheetFragment.addSheet(ayVar);
                zx zxVar = ayVar.c;
                ayVar.h = false;
                ayVar.n = false;
                ValueAnimator valueAnimator = ayVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = ayVar.I;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ayVar.y = 0.0f;
                ayVar.x = 0.0f;
                ayVar.r();
                ayVar.A();
                zxVar.invalidate();
                zxVar.requestLayout();
                lVar.W(sheetFragment.getParentActivity(), sheetFragment);
                ayVar.q(sheetFragment);
                ayVar.o();
                h(this.x, nz0Var, false);
                return;
            }
            new x0(this, nz0Var, (byte) 10).a(R);
            if (nz0Var.C) {
                if (!z || ((yv1) R).a() != nz0Var.a.c) {
                    this.c = true;
                    nm.i3(new kw0(this, R, yv1.ra(nz0Var.a.c), (byte) 3), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<nz0> tabs = getTabs();
        ArrayList<lz0> tabDrawables = getTabDrawables();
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

    public final void g(nz0 nz0Var, ubf ubfVar) {
        String str;
        if (nz0Var == null) {
            ubfVar.a(Boolean.TRUE);
        } else if (!nz0Var.y) {
            h(this.x, nz0Var, true);
            ubfVar.a(Boolean.TRUE);
        } else {
            k2d b2 = mk7.w1(nz0Var.a.a).b2(Long.valueOf(nz0Var.a.c));
            if (b2 != null) {
                str = jx2.m(0, b2.first_name, b2.last_name);
            } else {
                t0g t0gVar = nz0Var.a;
                if (t0gVar.g == 6) {
                    str = t0gVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = str;
            zeVar.X = fj6.M0(2131752860, null);
            alertDialog$Builder.j(fj6.M0(2131752859, null), new qi(this, zArr, nz0Var, ubfVar, r9));
            alertDialog$Builder.g(fj6.M0(2131752532, null), new ag(zArr, (Object) ubfVar, (Object) r9, (byte) 8));
            ze[] zeVarArr = {zeVar};
            zeVar.setOnDismissListener(new jz0(zArr, ubfVar));
            zeVarArr[0].show();
            ane.X((TextView) zeVarArr[0].d(-1), yle.k7, null);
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
            return nm.M(60.0f);
        }
        return nm.M(68.0f);
    }

    public ArrayList<lz0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<lz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<lz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<nz0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<nz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<nz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, nz0 nz0Var, boolean z) {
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
        arrayList.remove(nz0Var);
        if (z) {
            nz0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            lz0 lz0Var = (lz0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(lz0Var.a);
            lz0Var.d = indexOf;
            if (indexOf >= 0) {
                lz0Var.c = indexOf;
            }
        }
        n();
        nm.i3(new kw0(this, arrayList3, nz0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        mz0 mz0Var = this.e;
        if (mz0Var != null) {
            mz0Var.i();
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
            if (nm.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int s = yle.s(i, yle.q1(f, -1));
            this.n = s;
            if (nm.B(s) < 0.721f) {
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
        nz0 nz0Var;
        boolean z;
        ArrayList<nz0> tabs = getTabs();
        ArrayList<lz0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                nz0Var = null;
            } else {
                nz0Var = tabs.get(0);
            }
            lz0 c = c(nz0Var);
            if (c != null) {
                qw9 qw9Var = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.H && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(nz0Var, new ao0((byte) 2));
                        }
                        this.y = false;
                        this.H = false;
                        qw9Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = qw9Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.H = z;
                    qw9Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final nz0 k(dc7 dc7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        if (dc7Var == null || (message = dc7Var.k) == null || (messageMedia = message.media) == null || (d5dVar = messageMedia.webpage) == null) {
            return null;
        }
        return l(d5dVar);
    }

    public final nz0 l(d5d d5dVar) {
        if (d5dVar == null) {
            return null;
        }
        ArrayList<nz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            nz0 nz0Var = tabs.get(i);
            l lVar = nz0Var.J;
            if (lVar != null && !lVar.h0.isEmpty()) {
                Object g = h50.g(1, nz0Var.J.h0);
                if ((g instanceof d5d) && ((d5d) g).id == d5dVar.id) {
                    e(nz0Var);
                    return nz0Var;
                }
            }
        }
        return null;
    }

    public final nz0 m(t0g t0gVar) {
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
            nz0 nz0Var = (nz0) arrayList.get(i);
            if (t0gVar.equals(nz0Var.a)) {
                e(nz0Var);
                return nz0Var;
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<nz0> tabs = getTabs();
        ArrayList<lz0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            lz0 lz0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && lz0Var.c == 0) {
                m = oz3.m(fj6.G(tabs.size() - 1, "BotMoreTabs", lz0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    lz0Var.v = null;
                } else {
                    lz0Var.v = new mie(m, 17.0f, nm.o());
                }
            } else {
                m = oz3.m(lz0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                lz0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(fj6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(fj6.a0(null, null, 2131754744, charSequence));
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
                this.J.setInterpolator(ib.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = cif.a;
                shf.c((View) parent);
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

    public void setupTab(lz0 lz0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float e = this.w.e(this.s);
        lz0Var.w = 0.0f;
        if (e > 0.5f) {
            z = true;
        }
        lz0Var.m = a;
        lz0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
