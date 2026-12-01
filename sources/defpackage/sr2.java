package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class sr2 extends rr2 implements zmc, oh5, py9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final wx2 b;
    public final un3 c;
    public final m66 d;
    public final px e;
    public ymc f;
    public qy9 h;
    public dw7 n;
    public final qr2 r;
    public final px s;
    public final AtomicInteger w;
    public final mr2 x;
    public final CopyOnWriteArrayList y;

    public sr2() {
        wx2 wx2Var = new wx2();
        this.b = wx2Var;
        this.c = new un3(new od2(this, (byte) 11));
        m66 m66Var = new m66(this);
        this.d = m66Var;
        px pxVar = new px(this);
        this.e = pxVar;
        this.n = null;
        qr2 qr2Var = new qr2(this);
        this.r = qr2Var;
        this.s = new px(qr2Var, new jr2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new mr2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        m66Var.a(new nr2(this, (byte) 0));
        m66Var.a(new nr2(this, (byte) 1));
        m66Var.a(new nr2(this, (byte) 2));
        pxVar.f();
        fnd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            nr2 nr2Var = new nr2();
            nr2Var.b = this;
            m66Var.a(nr2Var);
        }
        ((no) pxVar.d).f("android:support:activity-result", new kr2(this, (byte) 0));
        lr2 lr2Var = new lr2(this, (byte) 0);
        if (((sr2) wx2Var.c) != null) {
            lr2Var.a();
        }
        ((CopyOnWriteArraySet) wx2Var.b).add(lr2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final xmc c() {
        Bundle bundle;
        qy9 qy9Var = this.h;
        if (qy9Var == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            qy9Var = new qy9(application, this, bundle);
            this.h = qy9Var;
        }
        return qy9Var;
    }

    @Override
    public final an7 d() {
        an7 an7Var = new an7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) an7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(wmc.I, getApplication());
        }
        linkedHashMap.put(fnd.a, this);
        linkedHashMap.put(fnd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(fnd.c, getIntent().getExtras());
        }
        return an7Var;
    }

    @Override
    public final ymc f() {
        if (getApplication() != null) {
            ymc ymcVar = this.f;
            if (ymcVar == null) {
                pr2 pr2Var = (pr2) getLastNonConfigurationInstance();
                if (pr2Var != null) {
                    this.f = pr2Var.a;
                }
                ymc ymcVar2 = this.f;
                if (ymcVar2 == null) {
                    ymc ymcVar3 = new ymc();
                    this.f = ymcVar3;
                    return ymcVar3;
                }
                return ymcVar2;
            }
            return ymcVar;
        }
        rmb.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final no g() {
        return (no) this.e.d;
    }

    @Override
    public final m66 m() {
        return this.d;
    }

    public final void o(su2 su2Var) {
        this.y.add(su2Var);
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.x.a(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public void onBackPressed() {
        p().a();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        wx2 wx2Var = this.b;
        wx2Var.getClass();
        wx2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) wx2Var.b).iterator();
        while (it.hasNext()) {
            ((lr2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = lg9.b;
        jg9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((bs4) it.next()).a.k();
            }
            return true;
        }
        return true;
    }

    @Override
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                if (((bs4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.I = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.I = false;
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((su2) it.next()).accept(new nm7(z));
            }
        } catch (Throwable th) {
            this.I = false;
            throw th;
        }
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((bs4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.J = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.J = false;
            Iterator it = this.H.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((su2) it.next()).accept(new fi8(z));
            }
        } catch (Throwable th) {
            this.J = false;
            throw th;
        }
    }

    @Override
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            super.onPreparePanel(i, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((bs4) it.next()).a.t();
            }
            return true;
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (!this.x.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @Override
    public final Object onRetainNonConfigurationInstance() {
        pr2 pr2Var;
        ymc ymcVar = this.f;
        if (ymcVar == null && (pr2Var = (pr2) getLastNonConfigurationInstance()) != null) {
            ymcVar = pr2Var.a;
        }
        if (ymcVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = ymcVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        m66 m66Var = this.d;
        if (m66Var != null) {
            m66Var.d("setCurrentState");
            m66Var.f(b66.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final dw7 p() {
        if (this.n == null) {
            this.n = new dw7(new p1(this, (byte) 20));
            this.d.a(new nr2(this, (byte) 3));
        }
        return this.n;
    }

    public final void r() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(2131296731, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296734, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(2131296733, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(2131296732, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(2131296624, this);
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (e7f.b()) {
                e7f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            px pxVar = this.s;
            synchronized (pxVar.c) {
                pxVar.b = true;
                ArrayList arrayList = (ArrayList) pxVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qt4) obj).invoke();
                }
                ((ArrayList) pxVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void setContentView(int i) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    public final u9 t(r9 r9Var, s9 s9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        mr2 mr2Var = this.x;
        HashMap hashMap = mr2Var.c;
        m66 m66Var = this.d;
        if (m66Var.b.compareTo(b66.d) < 0) {
            mr2Var.d(str);
            w9 w9Var = (w9) hashMap.get(str);
            if (w9Var == null) {
                w9Var = new w9(m66Var);
            }
            t9 t9Var = new t9(mr2Var, str, r9Var, s9Var);
            w9Var.a.a(t9Var);
            w9Var.b.add(t9Var);
            hashMap.put(str, w9Var);
            return new u9(mr2Var, str, s9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        b66 b66Var = m66Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(b66Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public void setContentView(View view) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @Override
    public void onMultiWindowModeChanged(boolean z) {
        if (this.I) {
            return;
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(new nm7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(new fi8(z));
        }
    }
}
