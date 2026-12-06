package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ns4 extends ks2 {
    public boolean M;
    public boolean N;
    public final v35 K = new v35(new ms4(this), (byte) 29);
    public final w76 L = new w76(this);
    public boolean O = true;

    public ns4() {
        ((gp) this.e.d).f("android:support:lifecycle", new cs2(this, (byte) 1));
        o(new pv2(this) {
            public final ns4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ns4 ns4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ns4Var.K.O0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ns4Var.K.O0();
                        return;
                }
            }
        });
        this.F.add(new pv2(this) {
            public final ns4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ns4 ns4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ns4Var.K.O0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ns4Var.K.O0();
                        return;
                }
            }
        });
        ds2 ds2Var = new ds2(this, (byte) 1);
        uy2 uy2Var = this.b;
        uy2Var.getClass();
        if (((ks2) uy2Var.c) != null) {
            ds2Var.a();
        }
        ((CopyOnWriteArraySet) uy2Var.b).add(ds2Var);
    }

    public static boolean v(pt4 pt4Var) {
        ns4 ns4Var;
        boolean z = false;
        for (ks4 ks4Var : pt4Var.c.t()) {
            if (ks4Var != null) {
                ms4 ms4Var = ks4Var.L;
                if (ms4Var == null) {
                    ns4Var = null;
                } else {
                    ns4Var = ms4Var.e;
                }
                if (ns4Var != null) {
                    z |= v(ks4Var.l());
                }
                if (ks4Var.e0.b.compareTo(l76.d) >= 0) {
                    w76 w76Var = ks4Var.e0;
                    w76Var.d("setCurrentState");
                    w76Var.f(l76.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.O0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(k76.ON_CREATE);
        qt4 qt4Var = ((ms4) this.K.b).d;
        qt4Var.H = false;
        qt4Var.I = false;
        qt4Var.O.g = false;
        qt4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        os4 os4Var = (os4) ((ms4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (os4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return os4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ms4) this.K.b).d.l();
        this.L.e(k76.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ms4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ms4) this.K.b).d.u(5);
        this.L.e(k76.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(k76.ON_RESUME);
        qt4 qt4Var = ((ms4) this.K.b).d;
        qt4Var.H = false;
        qt4Var.I = false;
        qt4Var.O.g = false;
        qt4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.O0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        v35 v35Var = this.K;
        v35Var.O0();
        super.onResume();
        this.N = true;
        ((ms4) v35Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        v35 v35Var = this.K;
        v35Var.O0();
        ms4 ms4Var = (ms4) v35Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            qt4 qt4Var = ms4Var.d;
            qt4Var.H = false;
            qt4Var.I = false;
            qt4Var.O.g = false;
            qt4Var.u(4);
        }
        ms4Var.d.A(true);
        this.L.e(k76.ON_START);
        qt4 qt4Var2 = ms4Var.d;
        qt4Var2.H = false;
        qt4Var2.I = false;
        qt4Var2.O.g = false;
        qt4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.O0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(t()));
        qt4 qt4Var = ((ms4) this.K.b).d;
        qt4Var.I = true;
        qt4Var.O.g = true;
        qt4Var.u(4);
        this.L.e(k76.ON_STOP);
    }

    public final qt4 t() {
        return ((ms4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        os4 os4Var = (os4) ((ms4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return os4Var == null ? super.onCreateView(view, str, context, attributeSet) : os4Var;
    }
}
