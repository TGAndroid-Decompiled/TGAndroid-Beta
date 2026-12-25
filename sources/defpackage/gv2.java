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
public abstract class gv2 extends fv2 implements m3d, wq5, yaa {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final o13 b;
    public final z63 c;
    public final mg6 d;
    public final tz e;
    public l3d f;
    public zaa h;
    public i78 n;
    public final ev2 r;
    public final tz s;
    public final AtomicInteger w;
    public final av2 x;
    public final CopyOnWriteArrayList y;

    public gv2() {
        o13 o13Var = new o13();
        this.b = o13Var;
        this.c = new z63(new dd2(this, (byte) 13));
        mg6 mg6Var = new mg6(this);
        this.d = mg6Var;
        tz tzVar = new tz(this);
        this.e = tzVar;
        this.n = null;
        ev2 ev2Var = new ev2(this);
        this.r = ev2Var;
        this.s = new tz(ev2Var, new xu2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new av2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        mg6Var.a(new bv2(this, (byte) 0));
        mg6Var.a(new bv2(this, (byte) 1));
        mg6Var.a(new bv2(this, (byte) 2));
        tzVar.f();
        h4e.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            bv2 bv2Var = new bv2();
            bv2Var.b = this;
            mg6Var.a(bv2Var);
        }
        ((pq) tzVar.d).f("android:support:activity-result", new yu2(this, (byte) 0));
        zu2 zu2Var = new zu2(this, (byte) 0);
        if (((gv2) o13Var.c) != null) {
            zu2Var.a();
        }
        ((CopyOnWriteArraySet) o13Var.b).add(zu2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final j3d c() {
        Bundle bundle;
        zaa zaaVar = this.h;
        if (zaaVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            zaaVar = new zaa(application, this, bundle);
            this.h = zaaVar;
        }
        return zaaVar;
    }

    @Override
    public final zw7 d() {
        zw7 zw7Var = new zw7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) zw7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(i3d.e, getApplication());
        }
        linkedHashMap.put(h4e.a, this);
        linkedHashMap.put(h4e.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(h4e.c, getIntent().getExtras());
        }
        return zw7Var;
    }

    @Override
    public final l3d f() {
        if (getApplication() != null) {
            l3d l3dVar = this.f;
            if (l3dVar == null) {
                dv2 dv2Var = (dv2) getLastNonConfigurationInstance();
                if (dv2Var != null) {
                    this.f = dv2Var.a;
                }
                l3d l3dVar2 = this.f;
                if (l3dVar2 == null) {
                    l3d l3dVar3 = new l3d();
                    this.f = l3dVar3;
                    return l3dVar3;
                }
                return l3dVar2;
            }
            return l3dVar;
        }
        qac.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final pq g() {
        return (pq) this.e.d;
    }

    @Override
    public final mg6 m() {
        return this.d;
    }

    public final void o(my2 my2Var) {
        this.y.add(my2Var);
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
            ((my2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        o13 o13Var = this.b;
        o13Var.getClass();
        o13Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) o13Var.b).iterator();
        while (it.hasNext()) {
            ((zu2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = js9.b;
        hs9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((yy4) it.next()).a.k();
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
                if (((yy4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.L = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.L = false;
            Iterator it = this.J.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((my2) it.next()).accept(new iw7(z));
            }
        } catch (Throwable th) {
            this.L = false;
            throw th;
        }
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            ((my2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((yy4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.M = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.M = false;
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((my2) it.next()).accept(new qt8(z));
            }
        } catch (Throwable th) {
            this.M = false;
            throw th;
        }
    }

    @Override
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            super.onPreparePanel(i, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((yy4) it.next()).a.t();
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
        dv2 dv2Var;
        l3d l3dVar = this.f;
        if (l3dVar == null && (dv2Var = (dv2) getLastNonConfigurationInstance()) != null) {
            l3dVar = dv2Var.a;
        }
        if (l3dVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = l3dVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        mg6 mg6Var = this.d;
        if (mg6Var != null) {
            mg6Var.d("setCurrentState");
            mg6Var.f(bg6.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((my2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final i78 p() {
        if (this.n == null) {
            this.n = new i78(new o1(this, (byte) 20));
            this.d.a(new bv2(this, (byte) 3));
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

    public final y9 r(u9 u9Var, w9 w9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        av2 av2Var = this.x;
        HashMap hashMap = av2Var.c;
        mg6 mg6Var = this.d;
        if (mg6Var.b.compareTo(bg6.d) < 0) {
            av2Var.d(str);
            aa aaVar = (aa) hashMap.get(str);
            if (aaVar == null) {
                aaVar = new aa(mg6Var);
            }
            x9 x9Var = new x9(av2Var, str, u9Var, w9Var);
            aaVar.a.a(x9Var);
            aaVar.b.add(x9Var);
            hashMap.put(str, aaVar);
            return new y9(av2Var, str, w9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        bg6 bg6Var = mg6Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(bg6Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (bpf.b()) {
                bpf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            tz tzVar = this.s;
            synchronized (tzVar.c) {
                tzVar.b = true;
                ArrayList arrayList = (ArrayList) tzVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y05) obj).invoke();
                }
                ((ArrayList) tzVar.d).clear();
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
        if (this.L) {
            return;
        }
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            ((my2) it.next()).accept(new iw7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((my2) it.next()).accept(new qt8(z));
        }
    }
}
