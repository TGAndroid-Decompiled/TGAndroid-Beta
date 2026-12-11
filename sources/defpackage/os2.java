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
public abstract class os2 extends ns2 implements aqc, bk5, j1a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final wy2 b;
    public final wo3 c;
    public final b96 d;
    public final ny e;
    public zpc f;
    public k1a h;
    public bz7 n;
    public final ms2 r;
    public final ny s;
    public final AtomicInteger w;
    public final is2 x;
    public final CopyOnWriteArrayList y;

    public os2() {
        wy2 wy2Var = new wy2();
        this.b = wy2Var;
        this.c = new wo3(new je2(this, (byte) 11));
        b96 b96Var = new b96(this);
        this.d = b96Var;
        ny nyVar = new ny(this);
        this.e = nyVar;
        this.n = null;
        ms2 ms2Var = new ms2(this);
        this.r = ms2Var;
        this.s = new ny(ms2Var, new fs2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new is2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        b96Var.a(new js2(this, (byte) 0));
        b96Var.a(new js2(this, (byte) 1));
        b96Var.a(new js2(this, (byte) 2));
        nyVar.f();
        kqd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            js2 js2Var = new js2();
            js2Var.b = this;
            b96Var.a(js2Var);
        }
        ((np) nyVar.d).f("android:support:activity-result", new gs2(this, (byte) 0));
        hs2 hs2Var = new hs2(this, (byte) 0);
        if (((os2) wy2Var.c) != null) {
            hs2Var.a();
        }
        ((CopyOnWriteArraySet) wy2Var.b).add(hs2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final ypc c() {
        Bundle bundle;
        k1a k1aVar = this.h;
        if (k1aVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            k1aVar = new k1a(application, this, bundle);
            this.h = k1aVar;
        }
        return k1aVar;
    }

    @Override
    public final bp7 d() {
        bp7 bp7Var = new bp7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bp7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(xpc.I, getApplication());
        }
        linkedHashMap.put(kqd.a, this);
        linkedHashMap.put(kqd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(kqd.c, getIntent().getExtras());
        }
        return bp7Var;
    }

    @Override
    public final zpc f() {
        if (getApplication() != null) {
            zpc zpcVar = this.f;
            if (zpcVar == null) {
                ls2 ls2Var = (ls2) getLastNonConfigurationInstance();
                if (ls2Var != null) {
                    this.f = ls2Var.a;
                }
                zpc zpcVar2 = this.f;
                if (zpcVar2 == null) {
                    zpc zpcVar3 = new zpc();
                    this.f = zpcVar3;
                    return zpcVar3;
                }
                return zpcVar2;
            }
            return zpcVar;
        }
        xpb.d("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final np g() {
        return (np) this.e.d;
    }

    @Override
    public final b96 m() {
        return this.d;
    }

    public final void o(tv2 tv2Var) {
        this.y.add(tv2Var);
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
            ((tv2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        wy2 wy2Var = this.b;
        wy2Var.getClass();
        wy2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) wy2Var.b).iterator();
        while (it.hasNext()) {
            ((hs2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = nj9.b;
        lj9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((lt4) it.next()).a.k();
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
                if (((lt4) it.next()).a.p()) {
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
                ((tv2) it.next()).accept(new oo7(z));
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
            ((tv2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((lt4) it.next()).a.q();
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
                ((tv2) it.next()).accept(new il8(z));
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
                ((lt4) it.next()).a.t();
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
        ls2 ls2Var;
        zpc zpcVar = this.f;
        if (zpcVar == null && (ls2Var = (ls2) getLastNonConfigurationInstance()) != null) {
            zpcVar = ls2Var.a;
        }
        if (zpcVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = zpcVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        b96 b96Var = this.d;
        if (b96Var != null) {
            b96Var.d("setCurrentState");
            b96Var.f(q86.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((tv2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final bz7 p() {
        if (this.n == null) {
            this.n = new bz7(new p1(this, (byte) 20));
            this.d.a(new js2(this, (byte) 3));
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

    public final x9 r(t9 t9Var, v9 v9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        is2 is2Var = this.x;
        HashMap hashMap = is2Var.c;
        b96 b96Var = this.d;
        if (b96Var.b.compareTo(q86.d) < 0) {
            is2Var.d(str);
            z9 z9Var = (z9) hashMap.get(str);
            if (z9Var == null) {
                z9Var = new z9(b96Var);
            }
            w9 w9Var = new w9(is2Var, str, t9Var, v9Var);
            z9Var.a.a(w9Var);
            z9Var.b.add(w9Var);
            hashMap.put(str, z9Var);
            return new x9(is2Var, str, v9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        q86 q86Var = b96Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(q86Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (qaf.b()) {
                qaf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ny nyVar = this.s;
            synchronized (nyVar.c) {
                nyVar.b = true;
                ArrayList arrayList = (ArrayList) nyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bv4) obj).invoke();
                }
                ((ArrayList) nyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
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
            ((tv2) it.next()).accept(new oo7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((tv2) it.next()).accept(new il8(z));
        }
    }
}
