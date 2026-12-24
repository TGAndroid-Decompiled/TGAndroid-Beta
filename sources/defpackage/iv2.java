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
public abstract class iv2 extends hv2 implements x4d, ar5, yba {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final q13 b;
    public final b73 c;
    public final pg6 d;
    public final tz e;
    public w4d f;
    public zba h;
    public f88 n;
    public final gv2 r;
    public final tz s;
    public final AtomicInteger w;
    public final cv2 x;
    public final CopyOnWriteArrayList y;

    public iv2() {
        q13 q13Var = new q13();
        this.b = q13Var;
        this.c = new b73(new mg2(this, (byte) 12));
        pg6 pg6Var = new pg6(this);
        this.d = pg6Var;
        tz tzVar = new tz(this);
        this.e = tzVar;
        this.n = null;
        gv2 gv2Var = new gv2(this);
        this.r = gv2Var;
        this.s = new tz(gv2Var, new zu2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new cv2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        pg6Var.a(new dv2(this, (byte) 0));
        pg6Var.a(new dv2(this, (byte) 1));
        pg6Var.a(new dv2(this, (byte) 2));
        tzVar.f();
        p5e.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            dv2 dv2Var = new dv2();
            dv2Var.b = this;
            pg6Var.a(dv2Var);
        }
        ((pq) tzVar.d).f("android:support:activity-result", new av2(this, (byte) 0));
        bv2 bv2Var = new bv2(this, (byte) 0);
        if (((iv2) q13Var.c) != null) {
            bv2Var.a();
        }
        ((CopyOnWriteArraySet) q13Var.b).add(bv2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final u4d c() {
        Bundle bundle;
        zba zbaVar = this.h;
        if (zbaVar == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            zbaVar = new zba(application, this, bundle);
            this.h = zbaVar;
        }
        return zbaVar;
    }

    @Override
    public final nx7 d() {
        nx7 nx7Var = new nx7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) nx7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(t4d.e, getApplication());
        }
        linkedHashMap.put(p5e.a, this);
        linkedHashMap.put(p5e.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(p5e.c, getIntent().getExtras());
        }
        return nx7Var;
    }

    @Override
    public final w4d f() {
        if (getApplication() != null) {
            w4d w4dVar = this.f;
            if (w4dVar == null) {
                fv2 fv2Var = (fv2) getLastNonConfigurationInstance();
                if (fv2Var != null) {
                    this.f = fv2Var.a;
                }
                w4d w4dVar2 = this.f;
                if (w4dVar2 == null) {
                    w4d w4dVar3 = new w4d();
                    this.f = w4dVar3;
                    return w4dVar3;
                }
                return w4dVar2;
            }
            return w4dVar;
        }
        w5c.h("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final pq g() {
        return (pq) this.e.d;
    }

    @Override
    public final pg6 m() {
        return this.d;
    }

    public final void o(oy2 oy2Var) {
        this.y.add(oy2Var);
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
            ((oy2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        q13 q13Var = this.b;
        q13Var.getClass();
        q13Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) q13Var.b).iterator();
        while (it.hasNext()) {
            ((bv2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = jt9.b;
        ht9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((az4) it.next()).a.k();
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
                if (((az4) it.next()).a.p()) {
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
                ((oy2) it.next()).accept(new ww7(z));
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
            ((oy2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((az4) it.next()).a.q();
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
                ((oy2) it.next()).accept(new qu8(z));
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
                ((az4) it.next()).a.t();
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
        fv2 fv2Var;
        w4d w4dVar = this.f;
        if (w4dVar == null && (fv2Var = (fv2) getLastNonConfigurationInstance()) != null) {
            w4dVar = fv2Var.a;
        }
        if (w4dVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = w4dVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        pg6 pg6Var = this.d;
        if (pg6Var != null) {
            pg6Var.d("setCurrentState");
            pg6Var.f(eg6.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((oy2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final f88 p() {
        if (this.n == null) {
            this.n = new f88(new o1(this, (byte) 20));
            this.d.a(new dv2(this, (byte) 3));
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
        cv2 cv2Var = this.x;
        HashMap hashMap = cv2Var.c;
        pg6 pg6Var = this.d;
        if (pg6Var.b.compareTo(eg6.d) < 0) {
            cv2Var.d(str);
            aa aaVar = (aa) hashMap.get(str);
            if (aaVar == null) {
                aaVar = new aa(pg6Var);
            }
            x9 x9Var = new x9(cv2Var, str, u9Var, w9Var);
            aaVar.a.a(x9Var);
            aaVar.b.add(x9Var);
            hashMap.put(str, aaVar);
            return new y9(cv2Var, str, w9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        eg6 eg6Var = pg6Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(eg6Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (iqf.b()) {
                iqf.a("reportFullyDrawn() for ComponentActivity");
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
                    ((a15) obj).invoke();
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
            ((oy2) it.next()).accept(new ww7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((oy2) it.next()).accept(new qu8(z));
        }
    }
}
