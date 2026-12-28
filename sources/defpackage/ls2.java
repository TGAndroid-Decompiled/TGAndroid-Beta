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
public abstract class ls2 extends ks2 implements ref, dl5, a2a {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final ny2 b;
    public final bl2 c;
    public final fa6 d;
    public final cz e;
    public qef f;
    public b2a h;
    public k08 n;
    public final js2 r;
    public final cz s;
    public final AtomicInteger w;
    public final fs2 x;
    public final CopyOnWriteArrayList y;

    public ls2() {
        ny2 ny2Var = new ny2();
        this.b = ny2Var;
        this.c = new bl2(new va2(this, (byte) 13));
        fa6 fa6Var = new fa6(this);
        this.d = fa6Var;
        cz czVar = new cz(this);
        this.e = czVar;
        this.n = null;
        js2 js2Var = new js2(this);
        this.r = js2Var;
        this.s = new cz(js2Var, new cs2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new fs2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        fa6Var.a(new gs2(this, (byte) 0));
        fa6Var.a(new gs2(this, (byte) 1));
        fa6Var.a(new gs2(this, (byte) 2));
        czVar.f();
        efg.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            gs2 gs2Var = new gs2();
            gs2Var.b = this;
            fa6Var.a(gs2Var);
        }
        ((aq) czVar.d).f("android:support:activity-result", new ds2(this, (byte) 0));
        es2 es2Var = new es2(this, (byte) 0);
        if (((ls2) ny2Var.c) != null) {
            es2Var.a();
        }
        ((CopyOnWriteArraySet) ny2Var.b).add(es2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final oef c() {
        Bundle bundle;
        b2a b2aVar = this.h;
        if (b2aVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            b2aVar = new b2a(application, this, bundle);
            this.h = b2aVar;
        }
        return b2aVar;
    }

    @Override
    public final fq7 d() {
        fq7 fq7Var = new fq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fq7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(nef.e, getApplication());
        }
        linkedHashMap.put(efg.a, this);
        linkedHashMap.put(efg.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(efg.c, getIntent().getExtras());
        }
        return fq7Var;
    }

    @Override
    public final qef f() {
        if (getApplication() != null) {
            qef qefVar = this.f;
            if (qefVar == null) {
                is2 is2Var = (is2) getLastNonConfigurationInstance();
                if (is2Var != null) {
                    this.f = is2Var.a;
                }
                qef qefVar2 = this.f;
                if (qefVar2 == null) {
                    qef qefVar3 = new qef();
                    this.f = qefVar3;
                    return qefVar3;
                }
                return qefVar2;
            }
            return qefVar;
        }
        vce.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final aq g() {
        return (aq) this.e.d;
    }

    @Override
    public final fa6 m() {
        return this.d;
    }

    public final void o(ov2 ov2Var) {
        this.y.add(ov2Var);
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
            ((ov2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        ny2 ny2Var = this.b;
        ny2Var.getClass();
        ny2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) ny2Var.b).iterator();
        while (it.hasNext()) {
            ((es2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = xj9.b;
        vj9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((uu4) it.next()).a.k();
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
                if (((uu4) it.next()).a.p()) {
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
                ((ov2) it.next()).accept(new op7(z));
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
            ((ov2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((uu4) it.next()).a.q();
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
                ((ov2) it.next()).accept(new cm8(z));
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
                ((uu4) it.next()).a.t();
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
        is2 is2Var;
        qef qefVar = this.f;
        if (qefVar == null && (is2Var = (is2) getLastNonConfigurationInstance()) != null) {
            qefVar = is2Var.a;
        }
        if (qefVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = qefVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        fa6 fa6Var = this.d;
        if (fa6Var != null) {
            fa6Var.d("setCurrentState");
            fa6Var.f(u96.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((ov2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final k08 p() {
        if (this.n == null) {
            this.n = new k08(new o1(this, (byte) 22));
            this.d.a(new gs2(this, (byte) 3));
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
        fs2 fs2Var = this.x;
        HashMap hashMap = fs2Var.c;
        fa6 fa6Var = this.d;
        if (fa6Var.b.compareTo(u96.d) < 0) {
            fs2Var.d(str);
            y9 y9Var = (y9) hashMap.get(str);
            if (y9Var == null) {
                y9Var = new y9(fa6Var);
            }
            v9 v9Var = new v9(fs2Var, str, s9Var, u9Var);
            y9Var.a.a(v9Var);
            y9Var.b.add(v9Var);
            hashMap.put(str, y9Var);
            return new w9(fs2Var, str, u9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        u96 u96Var = fa6Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(u96Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (s0i.b()) {
                s0i.a("reportFullyDrawn() for ComponentActivity");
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
                    ((uw4) obj).invoke();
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
            ((ov2) it.next()).accept(new op7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((ov2) it.next()).accept(new cm8(z));
        }
    }
}
