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
public abstract class at2 extends zs2 implements bsc, yk5, s2a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final jz2 b;
    public final lp3 c;
    public final z96 d;
    public final oy e;
    public asc f;
    public t2a h;
    public d08 n;
    public final ys2 r;
    public final oy s;
    public final AtomicInteger w;
    public final us2 x;
    public final CopyOnWriteArrayList y;

    public at2() {
        jz2 jz2Var = new jz2();
        this.b = jz2Var;
        this.c = new lp3(new pe2(this, (byte) 11));
        z96 z96Var = new z96(this);
        this.d = z96Var;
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
        z96Var.a(new vs2(this, (byte) 0));
        z96Var.a(new vs2(this, (byte) 1));
        z96Var.a(new vs2(this, (byte) 2));
        oyVar.f();
        msd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            vs2 vs2Var = new vs2();
            vs2Var.b = this;
            z96Var.a(vs2Var);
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
    public final zrc c() {
        Bundle bundle;
        t2a t2aVar = this.h;
        if (t2aVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            t2aVar = new t2a(application, this, bundle);
            this.h = t2aVar;
        }
        return t2aVar;
    }

    @Override
    public final aq7 d() {
        aq7 aq7Var = new aq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) aq7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(yrc.I, getApplication());
        }
        linkedHashMap.put(msd.a, this);
        linkedHashMap.put(msd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(msd.c, getIntent().getExtras());
        }
        return aq7Var;
    }

    @Override
    public final asc f() {
        if (getApplication() != null) {
            asc ascVar = this.f;
            if (ascVar == null) {
                xs2 xs2Var = (xs2) getLastNonConfigurationInstance();
                if (xs2Var != null) {
                    this.f = xs2Var.a;
                }
                asc ascVar2 = this.f;
                if (ascVar2 == null) {
                    asc ascVar3 = new asc();
                    this.f = ascVar3;
                    return ascVar3;
                }
                return ascVar2;
            }
            return ascVar;
        }
        prb.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final op g() {
        return (op) this.e.d;
    }

    @Override
    public final z96 m() {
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
        int i = rk9.b;
        pk9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((au4) it.next()).a.k();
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
                if (((au4) it.next()).a.p()) {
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
                ((fw2) it.next()).accept(new np7(z));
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
            ((au4) it.next()).a.q();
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
                ((fw2) it.next()).accept(new lm8(z));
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
                ((au4) it.next()).a.t();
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
        asc ascVar = this.f;
        if (ascVar == null && (xs2Var = (xs2) getLastNonConfigurationInstance()) != null) {
            ascVar = xs2Var.a;
        }
        if (ascVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = ascVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        z96 z96Var = this.d;
        if (z96Var != null) {
            z96Var.d("setCurrentState");
            z96Var.f(o96.c);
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

    public final d08 p() {
        if (this.n == null) {
            this.n = new d08(new p1(this, (byte) 20));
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
            if (wcf.b()) {
                wcf.a("reportFullyDrawn() for ComponentActivity");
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
                    ((qv4) obj).invoke();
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
        z96 z96Var = this.d;
        if (z96Var.b.compareTo(o96.d) < 0) {
            us2Var.d(str);
            aa aaVar = (aa) hashMap.get(str);
            if (aaVar == null) {
                aaVar = new aa(z96Var);
            }
            x9 x9Var = new x9(us2Var, str, u9Var, w9Var);
            aaVar.a.a(x9Var);
            aaVar.b.add(x9Var);
            hashMap.put(str, aaVar);
            return new y9(us2Var, str, w9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        o96 o96Var = z96Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(o96Var);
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
            ((fw2) it.next()).accept(new np7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((fw2) it.next()).accept(new lm8(z));
        }
    }
}
