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
public abstract class at2 extends zs2 implements fsc, bl5, v2a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final jz2 b;
    public final lp3 c;
    public final ca6 d;
    public final oy e;
    public esc f;
    public w2a h;
    public g08 n;
    public final ys2 r;
    public final oy s;
    public final AtomicInteger w;
    public final us2 x;
    public final CopyOnWriteArrayList y;

    public at2() {
        jz2 jz2Var = new jz2();
        this.b = jz2Var;
        this.c = new lp3(new pe2(this, (byte) 11));
        ca6 ca6Var = new ca6(this);
        this.d = ca6Var;
        oy oyVar = new oy(this);
        this.e = oyVar;
        this.n = null;
        ys2 ys2Var = new ys2(this);
        this.r = ys2Var;
        this.s = new oy(ys2Var, new rs2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new us2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        ca6Var.a(new vs2(this, (byte) 0));
        ca6Var.a(new vs2(this, (byte) 1));
        ca6Var.a(new vs2(this, (byte) 2));
        oyVar.f();
        qsd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            vs2 vs2Var = new vs2();
            vs2Var.b = this;
            ca6Var.a(vs2Var);
        }
        ((op) oyVar.d).f("android:support:activity-result", new ss2(this, (byte) 0));
        ts2 ts2Var = new ts2(this, (byte) 0);
        if (((at2) jz2Var.c) != null) {
            ts2Var.a();
        }
        ((CopyOnWriteArraySet) jz2Var.b).add(ts2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final dsc c() {
        Bundle bundle;
        w2a w2aVar = this.h;
        if (w2aVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            w2aVar = new w2a(application, this, bundle);
            this.h = w2aVar;
        }
        return w2aVar;
    }

    @Override
    public final dq7 d() {
        dq7 dq7Var = new dq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) dq7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(csc.I, getApplication());
        }
        linkedHashMap.put(qsd.a, this);
        linkedHashMap.put(qsd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(qsd.c, getIntent().getExtras());
        }
        return dq7Var;
    }

    @Override
    public final esc f() {
        if (getApplication() != null) {
            esc escVar = this.f;
            if (escVar == null) {
                xs2 xs2Var = (xs2) getLastNonConfigurationInstance();
                if (xs2Var != null) {
                    this.f = xs2Var.a;
                }
                esc escVar2 = this.f;
                if (escVar2 == null) {
                    esc escVar3 = new esc();
                    this.f = escVar3;
                    return escVar3;
                }
                return escVar2;
            }
            return escVar;
        }
        vrb.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final op g() {
        return (op) this.e.d;
    }

    @Override
    public final ca6 m() {
        return this.d;
    }

    public final void o(fw2 fw2Var) {
        this.y.add(fw2Var);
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
            ((fw2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        jz2 jz2Var = this.b;
        jz2Var.getClass();
        jz2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) jz2Var.b).iterator();
        while (it.hasNext()) {
            ((ts2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = uk9.b;
        sk9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((bu4) it.next()).a.k();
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
                if (((bu4) it.next()).a.p()) {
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
                ((fw2) it.next()).accept(new qp7(z));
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
            ((fw2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((bu4) it.next()).a.q();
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
                ((fw2) it.next()).accept(new om8(z));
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
                ((bu4) it.next()).a.t();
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
        xs2 xs2Var;
        esc escVar = this.f;
        if (escVar == null && (xs2Var = (xs2) getLastNonConfigurationInstance()) != null) {
            escVar = xs2Var.a;
        }
        if (escVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = escVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        ca6 ca6Var = this.d;
        if (ca6Var != null) {
            ca6Var.d("setCurrentState");
            ca6Var.f(r96.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((fw2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final g08 p() {
        if (this.n == null) {
            this.n = new g08(new p1(this, (byte) 20));
            this.d.a(new vs2(this, (byte) 3));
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
            if (adf.b()) {
                adf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            oy oyVar = this.s;
            synchronized (oyVar.c) {
                oyVar.b = true;
                ArrayList arrayList = (ArrayList) oyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((tv4) obj).invoke();
                }
                ((ArrayList) oyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final y9 s(u9 u9Var, w9 w9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        us2 us2Var = this.x;
        HashMap hashMap = us2Var.c;
        ca6 ca6Var = this.d;
        if (ca6Var.b.compareTo(r96.d) < 0) {
            us2Var.d(str);
            aa aaVar = (aa) hashMap.get(str);
            if (aaVar == null) {
                aaVar = new aa(ca6Var);
            }
            x9 x9Var = new x9(us2Var, str, u9Var, w9Var);
            aaVar.a.a(x9Var);
            aaVar.b.add(x9Var);
            hashMap.put(str, aaVar);
            return new y9(us2Var, str, w9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        r96 r96Var = ca6Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(r96Var);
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
            ((fw2) it.next()).accept(new qp7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((fw2) it.next()).accept(new om8(z));
        }
    }
}
