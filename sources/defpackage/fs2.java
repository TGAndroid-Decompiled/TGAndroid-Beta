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
public abstract class fs2 extends es2 implements tnc, ii5, ez9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final py2 b;
    public final no3 c;
    public final g76 d;
    public final dy e;
    public snc f;
    public fz9 h;
    public sw7 n;
    public final ds2 r;
    public final dy s;
    public final AtomicInteger w;
    public final zr2 x;
    public final CopyOnWriteArrayList y;

    public fs2() {
        py2 py2Var = new py2();
        this.b = py2Var;
        this.c = new no3(new be2(this, (byte) 11));
        g76 g76Var = new g76(this);
        this.d = g76Var;
        dy dyVar = new dy(this);
        this.e = dyVar;
        this.n = null;
        ds2 ds2Var = new ds2(this);
        this.r = ds2Var;
        this.s = new dy(ds2Var, new wr2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new zr2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        g76Var.a(new as2(this, (byte) 0));
        g76Var.a(new as2(this, (byte) 1));
        g76Var.a(new as2(this, (byte) 2));
        dyVar.f();
        eod.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            as2 as2Var = new as2();
            as2Var.b = this;
            g76Var.a(as2Var);
        }
        ((ap) dyVar.d).f("android:support:activity-result", new xr2(this, (byte) 0));
        yr2 yr2Var = new yr2(this, (byte) 0);
        if (((fs2) py2Var.c) != null) {
            yr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(yr2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final rnc c() {
        Bundle bundle;
        fz9 fz9Var = this.h;
        if (fz9Var == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            fz9Var = new fz9(application, this, bundle);
            this.h = fz9Var;
        }
        return fz9Var;
    }

    @Override
    public final pn7 d() {
        pn7 pn7Var = new pn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) pn7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(qnc.I, getApplication());
        }
        linkedHashMap.put(eod.a, this);
        linkedHashMap.put(eod.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(eod.c, getIntent().getExtras());
        }
        return pn7Var;
    }

    @Override
    public final snc f() {
        if (getApplication() != null) {
            snc sncVar = this.f;
            if (sncVar == null) {
                cs2 cs2Var = (cs2) getLastNonConfigurationInstance();
                if (cs2Var != null) {
                    this.f = cs2Var.a;
                }
                snc sncVar2 = this.f;
                if (sncVar2 == null) {
                    snc sncVar3 = new snc();
                    this.f = sncVar3;
                    return sncVar3;
                }
                return sncVar2;
            }
            return sncVar;
        }
        jnb.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final ap g() {
        return (ap) this.e.d;
    }

    @Override
    public final g76 m() {
        return this.d;
    }

    public final void o(lv2 lv2Var) {
        this.y.add(lv2Var);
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
            ((lv2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        py2 py2Var = this.b;
        py2Var.getClass();
        py2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) py2Var.b).iterator();
        while (it.hasNext()) {
            ((yr2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = ah9.b;
        yg9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((us4) it.next()).a.k();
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
                if (((us4) it.next()).a.p()) {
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
                ((lv2) it.next()).accept(new cn7(z));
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
            ((lv2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((us4) it.next()).a.q();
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
                ((lv2) it.next()).accept(new ui8(z));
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
                ((us4) it.next()).a.t();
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
        cs2 cs2Var;
        snc sncVar = this.f;
        if (sncVar == null && (cs2Var = (cs2) getLastNonConfigurationInstance()) != null) {
            sncVar = cs2Var.a;
        }
        if (sncVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = sncVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        g76 g76Var = this.d;
        if (g76Var != null) {
            g76Var.d("setCurrentState");
            g76Var.f(v66.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((lv2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final sw7 p() {
        if (this.n == null) {
            this.n = new sw7(new p1(this, (byte) 20));
            this.d.a(new as2(this, (byte) 3));
        }
        return this.n;
    }

    public final void q() {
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
            if (c8f.b()) {
                c8f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            dy dyVar = this.s;
            synchronized (dyVar.c) {
                dyVar.b = true;
                ArrayList arrayList = (ArrayList) dyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ju4) obj).invoke();
                }
                ((ArrayList) dyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final v9 s(r9 r9Var, t9 t9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        zr2 zr2Var = this.x;
        HashMap hashMap = zr2Var.c;
        g76 g76Var = this.d;
        if (g76Var.b.compareTo(v66.d) < 0) {
            zr2Var.d(str);
            x9 x9Var = (x9) hashMap.get(str);
            if (x9Var == null) {
                x9Var = new x9(g76Var);
            }
            u9 u9Var = new u9(zr2Var, str, r9Var, t9Var);
            x9Var.a.a(u9Var);
            x9Var.b.add(u9Var);
            hashMap.put(str, x9Var);
            return new v9(zr2Var, str, t9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        v66 v66Var = g76Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(v66Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void setContentView(int i) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override
    public void setContentView(View view) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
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
            ((lv2) it.next()).accept(new cn7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((lv2) it.next()).accept(new ui8(z));
        }
    }
}
