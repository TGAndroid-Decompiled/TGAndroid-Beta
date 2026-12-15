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
public abstract class at2 extends zs2 implements dsc, zk5, t2a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final jz2 b;
    public final lp3 c;
    public final aa6 d;
    public final oy e;
    public csc f;
    public u2a h;
    public e08 n;
    public final ys2 r;
    public final oy s;
    public final AtomicInteger w;
    public final us2 x;
    public final CopyOnWriteArrayList y;

    public at2() {
        jz2 jz2Var = new jz2();
        this.b = jz2Var;
        this.c = new lp3(new pe2(this, (byte) 11));
        aa6 aa6Var = new aa6(this);
        this.d = aa6Var;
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
        aa6Var.a(new vs2(this, (byte) 0));
        aa6Var.a(new vs2(this, (byte) 1));
        aa6Var.a(new vs2(this, (byte) 2));
        oyVar.f();
        osd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            vs2 vs2Var = new vs2();
            vs2Var.b = this;
            aa6Var.a(vs2Var);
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
    public final bsc c() {
        Bundle bundle;
        u2a u2aVar = this.h;
        if (u2aVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            u2aVar = new u2a(application, this, bundle);
            this.h = u2aVar;
        }
        return u2aVar;
    }

    @Override
    public final bq7 d() {
        bq7 bq7Var = new bq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bq7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(asc.I, getApplication());
        }
        linkedHashMap.put(osd.a, this);
        linkedHashMap.put(osd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(osd.c, getIntent().getExtras());
        }
        return bq7Var;
    }

    @Override
    public final csc f() {
        if (getApplication() != null) {
            csc cscVar = this.f;
            if (cscVar == null) {
                xs2 xs2Var = (xs2) getLastNonConfigurationInstance();
                if (xs2Var != null) {
                    this.f = xs2Var.a;
                }
                csc cscVar2 = this.f;
                if (cscVar2 == null) {
                    csc cscVar3 = new csc();
                    this.f = cscVar3;
                    return cscVar3;
                }
                return cscVar2;
            }
            return cscVar;
        }
        trb.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final op g() {
        return (op) this.e.d;
    }

    @Override
    public final aa6 m() {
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
        int i = sk9.b;
        qk9.b(this);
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
                ((fw2) it.next()).accept(new op7(z));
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
                ((fw2) it.next()).accept(new mm8(z));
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
        csc cscVar = this.f;
        if (cscVar == null && (xs2Var = (xs2) getLastNonConfigurationInstance()) != null) {
            cscVar = xs2Var.a;
        }
        if (cscVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = cscVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        aa6 aa6Var = this.d;
        if (aa6Var != null) {
            aa6Var.d("setCurrentState");
            aa6Var.f(p96.c);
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

    public final e08 p() {
        if (this.n == null) {
            this.n = new e08(new p1(this, (byte) 20));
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
            if (ycf.b()) {
                ycf.a("reportFullyDrawn() for ComponentActivity");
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
                    ((rv4) obj).invoke();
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
        aa6 aa6Var = this.d;
        if (aa6Var.b.compareTo(p96.d) < 0) {
            us2Var.d(str);
            aa aaVar = (aa) hashMap.get(str);
            if (aaVar == null) {
                aaVar = new aa(aa6Var);
            }
            x9 x9Var = new x9(us2Var, str, u9Var, w9Var);
            aaVar.a.a(x9Var);
            aaVar.b.add(x9Var);
            hashMap.put(str, aaVar);
            return new y9(us2Var, str, w9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        p96 p96Var = aa6Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(p96Var);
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
            ((fw2) it.next()).accept(new op7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((fw2) it.next()).accept(new mm8(z));
        }
    }
}
