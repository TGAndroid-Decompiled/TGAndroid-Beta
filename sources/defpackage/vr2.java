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
public abstract class vr2 extends ur2 implements vkc, ig5, ow9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final yx2 b;
    public final wn3 c;
    public final h56 d;
    public final ry e;
    public ukc f;
    public pw9 h;
    public au7 n;
    public final tr2 r;
    public final ry s;
    public final AtomicInteger w;
    public final pr2 x;
    public final CopyOnWriteArrayList y;

    public vr2() {
        yx2 yx2Var = new yx2();
        this.b = yx2Var;
        this.c = new wn3(new rd2(this, (byte) 11));
        h56 h56Var = new h56(this);
        this.d = h56Var;
        ry ryVar = new ry(this);
        this.e = ryVar;
        this.n = null;
        tr2 tr2Var = new tr2(this);
        this.r = tr2Var;
        this.s = new ry(tr2Var, new mr2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new pr2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        h56Var.a(new qr2(this, (byte) 0));
        h56Var.a(new qr2(this, (byte) 1));
        h56Var.a(new qr2(this, (byte) 2));
        ryVar.f();
        tkd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            qr2 qr2Var = new qr2();
            qr2Var.b = this;
            h56Var.a(qr2Var);
        }
        ((op) ryVar.d).f("android:support:activity-result", new nr2(this, (byte) 0));
        or2 or2Var = new or2(this, (byte) 0);
        if (((vr2) yx2Var.c) != null) {
            or2Var.a();
        }
        ((CopyOnWriteArraySet) yx2Var.b).add(or2Var);
    }

    public static void n(vr2 vr2Var) {
        super.onBackPressed();
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final tkc c() {
        Bundle bundle;
        pw9 pw9Var = this.h;
        if (pw9Var == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            pw9Var = new pw9(application, this, bundle);
            this.h = pw9Var;
        }
        return pw9Var;
    }

    @Override
    public final tl7 d() {
        tl7 tl7Var = new tl7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) tl7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(skc.I, getApplication());
        }
        linkedHashMap.put(tkd.a, this);
        linkedHashMap.put(tkd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(tkd.c, getIntent().getExtras());
        }
        return tl7Var;
    }

    @Override
    public final ukc f() {
        if (getApplication() != null) {
            ukc ukcVar = this.f;
            if (ukcVar == null) {
                sr2 sr2Var = (sr2) getLastNonConfigurationInstance();
                if (sr2Var != null) {
                    this.f = sr2Var.a;
                }
                ukc ukcVar2 = this.f;
                if (ukcVar2 == null) {
                    ukc ukcVar3 = new ukc();
                    this.f = ukcVar3;
                    return ukcVar3;
                }
                return ukcVar2;
            }
            return ukcVar;
        }
        okb.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final op g() {
        return (op) this.e.d;
    }

    @Override
    public final h56 m() {
        return this.d;
    }

    public final void o(uu2 uu2Var) {
        this.y.add(uu2Var);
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
            ((uu2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        yx2 yx2Var = this.b;
        yx2Var.getClass();
        yx2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) yx2Var.b).iterator();
        while (it.hasNext()) {
            ((or2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = ke9.b;
        ie9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((fr4) it.next()).a.k();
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
                if (((fr4) it.next()).a.p()) {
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
                ((uu2) it.next()).accept(new gl7(z));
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
            ((uu2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((fr4) it.next()).a.q();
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
                ((uu2) it.next()).accept(new cg8(z));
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
                ((fr4) it.next()).a.t();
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
        sr2 sr2Var;
        ukc ukcVar = this.f;
        if (ukcVar == null && (sr2Var = (sr2) getLastNonConfigurationInstance()) != null) {
            ukcVar = sr2Var.a;
        }
        if (ukcVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = ukcVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        h56 h56Var = this.d;
        if (h56Var != null) {
            h56Var.d("setCurrentState");
            h56Var.f(w46.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((uu2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final au7 p() {
        if (this.n == null) {
            this.n = new au7(new p1(this, (byte) 18));
            this.d.a(new qr2(this, (byte) 3));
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
            if (a4f.b()) {
                a4f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ry ryVar = this.s;
            synchronized (ryVar.c) {
                ryVar.b = true;
                ArrayList arrayList = (ArrayList) ryVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((us4) obj).invoke();
                }
                ((ArrayList) ryVar.d).clear();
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

    public final v9 t(r9 r9Var, t9 t9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        pr2 pr2Var = this.x;
        HashMap hashMap = pr2Var.c;
        h56 h56Var = this.d;
        if (h56Var.b.compareTo(w46.d) < 0) {
            pr2Var.d(str);
            x9 x9Var = (x9) hashMap.get(str);
            if (x9Var == null) {
                x9Var = new x9(h56Var);
            }
            u9 u9Var = new u9(pr2Var, str, r9Var, t9Var);
            x9Var.a.a(u9Var);
            x9Var.b.add(u9Var);
            hashMap.put(str, x9Var);
            return new v9(pr2Var, str, t9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        w46 w46Var = h56Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(w46Var);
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
            ((uu2) it.next()).accept(new gl7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((uu2) it.next()).accept(new cg8(z));
        }
    }
}
