package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class cs4 extends fs2 {
    public boolean M;
    public boolean N;
    public final gj4 K = new gj4(new bs4(this), (byte) 2);
    public final h76 L = new h76(this);
    public boolean O = true;

    public cs4() {
        ((ap) this.e.d).f("android:support:lifecycle", new xr2(this, (byte) 1));
        o(new lv2(this) {
            public final cs4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cs4 cs4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        cs4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        cs4Var.K.P();
                        return;
                }
            }
        });
        this.F.add(new lv2(this) {
            public final cs4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cs4 cs4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        cs4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        cs4Var.K.P();
                        return;
                }
            }
        });
        yr2 yr2Var = new yr2(this, (byte) 1);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((fs2) py2Var.c) != null) {
            yr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(yr2Var);
    }

    public static boolean v(ct4 ct4Var) {
        cs4 cs4Var;
        boolean z = false;
        for (zr4 zr4Var : ct4Var.c.r()) {
            if (zr4Var != null) {
                bs4 bs4Var = zr4Var.L;
                if (bs4Var == null) {
                    cs4Var = null;
                } else {
                    cs4Var = bs4Var.e;
                }
                if (cs4Var != null) {
                    z |= v(zr4Var.l());
                }
                if (zr4Var.e0.b.compareTo(w66.d) >= 0) {
                    h76 h76Var = zr4Var.e0;
                    h76Var.d("setCurrentState");
                    h76Var.f(w66.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(v66.ON_CREATE);
        dt4 dt4Var = ((bs4) this.K.b).d;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ds4 ds4Var = (ds4) ((bs4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (ds4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return ds4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((bs4) this.K.b).d.l();
        this.L.e(v66.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((bs4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((bs4) this.K.b).d.u(5);
        this.L.e(v66.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(v66.ON_RESUME);
        dt4 dt4Var = ((bs4) this.K.b).d;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.P();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        gj4 gj4Var = this.K;
        gj4Var.P();
        super.onResume();
        this.N = true;
        ((bs4) gj4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        gj4 gj4Var = this.K;
        gj4Var.P();
        bs4 bs4Var = (bs4) gj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            dt4 dt4Var = bs4Var.d;
            dt4Var.H = false;
            dt4Var.I = false;
            dt4Var.O.g = false;
            dt4Var.u(4);
        }
        bs4Var.d.A(true);
        this.L.e(v66.ON_START);
        dt4 dt4Var2 = bs4Var.d;
        dt4Var2.H = false;
        dt4Var2.I = false;
        dt4Var2.O.g = false;
        dt4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.P();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(u()));
        dt4 dt4Var = ((bs4) this.K.b).d;
        dt4Var.I = true;
        dt4Var.O.g = true;
        dt4Var.u(4);
        this.L.e(v66.ON_STOP);
    }

    public final dt4 u() {
        return ((bs4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ds4 ds4Var = (ds4) ((bs4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return ds4Var == null ? super.onCreateView(view, str, context, attributeSet) : ds4Var;
    }
}
