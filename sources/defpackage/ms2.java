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
public abstract class ms2 extends ls2 implements oif, fl5, v3a {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final py2 b;
    public final cl2 c;
    public final ja6 d;
    public final cz e;
    public nif f;
    public w3a h;
    public b28 n;
    public final ks2 r;
    public final cz s;
    public final AtomicInteger w;
    public final gs2 x;
    public final CopyOnWriteArrayList y;

    public ms2() {
        py2 py2Var = new py2();
        this.b = py2Var;
        this.c = new cl2(new wa2(this, (byte) 13));
        ja6 ja6Var = new ja6(this);
        this.d = ja6Var;
        cz czVar = new cz(this);
        this.e = czVar;
        this.n = null;
        ks2 ks2Var = new ks2(this);
        this.r = ks2Var;
        this.s = new cz(ks2Var, new ds2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new gs2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        ja6Var.a(new hs2(this, (byte) 0));
        ja6Var.a(new hs2(this, (byte) 1));
        ja6Var.a(new hs2(this, (byte) 2));
        czVar.f();
        xig.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            hs2 hs2Var = new hs2();
            hs2Var.b = this;
            ja6Var.a(hs2Var);
        }
        ((aq) czVar.d).f("android:support:activity-result", new es2(this, (byte) 0));
        fs2 fs2Var = new fs2(this, (byte) 0);
        if (((ms2) py2Var.c) != null) {
            fs2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(fs2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final lif c() {
        Bundle bundle;
        w3a w3aVar = this.h;
        if (w3aVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            w3aVar = new w3a(application, this, bundle);
            this.h = w3aVar;
        }
        return w3aVar;
    }

    @Override
    public final kr7 d() {
        kr7 kr7Var = new kr7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) kr7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(kif.e, getApplication());
        }
        linkedHashMap.put(xig.a, this);
        linkedHashMap.put(xig.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(xig.c, getIntent().getExtras());
        }
        return kr7Var;
    }

    @Override
    public final nif f() {
        if (getApplication() != null) {
            nif nifVar = this.f;
            if (nifVar == null) {
                js2 js2Var = (js2) getLastNonConfigurationInstance();
                if (js2Var != null) {
                    this.f = js2Var.a;
                }
                nif nifVar2 = this.f;
                if (nifVar2 == null) {
                    nif nifVar3 = new nif();
                    this.f = nifVar3;
                    return nifVar3;
                }
                return nifVar2;
            }
            return nifVar;
        }
        rfe.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final aq g() {
        return (aq) this.e.d;
    }

    @Override
    public final ja6 m() {
        return this.d;
    }

    public final void o(pv2 pv2Var) {
        this.y.add(pv2Var);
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
            ((pv2) it.next()).accept(configuration);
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
            ((fs2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = pl9.b;
        nl9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((vu4) it.next()).a.k();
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
                if (((vu4) it.next()).a.p()) {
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
                ((pv2) it.next()).accept(new tq7(z));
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
            ((pv2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((vu4) it.next()).a.q();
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
                ((pv2) it.next()).accept(new un8(z));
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
                ((vu4) it.next()).a.t();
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
        js2 js2Var;
        nif nifVar = this.f;
        if (nifVar == null && (js2Var = (js2) getLastNonConfigurationInstance()) != null) {
            nifVar = js2Var.a;
        }
        if (nifVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = nifVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        ja6 ja6Var = this.d;
        if (ja6Var != null) {
            ja6Var.d("setCurrentState");
            ja6Var.f(y96.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final b28 p() {
        if (this.n == null) {
            this.n = new b28(new o1(this, (byte) 22));
            this.d.a(new hs2(this, (byte) 3));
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

    public final w9 r(s9 s9Var, u9 u9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        gs2 gs2Var = this.x;
        HashMap hashMap = gs2Var.c;
        ja6 ja6Var = this.d;
        if (ja6Var.b.compareTo(y96.d) < 0) {
            gs2Var.d(str);
            y9 y9Var = (y9) hashMap.get(str);
            if (y9Var == null) {
                y9Var = new y9(ja6Var);
            }
            v9 v9Var = new v9(gs2Var, str, s9Var, u9Var);
            y9Var.a.a(v9Var);
            y9Var.b.add(v9Var);
            hashMap.put(str, y9Var);
            return new w9(gs2Var, str, u9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        y96 y96Var = ja6Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(y96Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (j4i.b()) {
                j4i.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            cz czVar = this.s;
            synchronized (czVar.c) {
                czVar.b = true;
                ArrayList arrayList = (ArrayList) czVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vw4) obj).invoke();
                }
                ((ArrayList) czVar.d).clear();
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
            ((pv2) it.next()).accept(new tq7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(new un8(z));
        }
    }
}
