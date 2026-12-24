package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ht4 extends ys2 {
    public boolean M;
    public boolean N;
    public final zd3 K = new zd3(new gt4(this));
    public final oa6 L = new oa6(this);
    public boolean O = true;

    public ht4() {
        ((op) this.e.d).f("android:support:lifecycle", new qs2(this, (byte) 1));
        o(new dw2(this) {
            public final ht4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ht4 ht4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ht4Var.K.C0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ht4Var.K.C0();
                        return;
                }
            }
        });
        this.F.add(new dw2(this) {
            public final ht4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ht4 ht4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ht4Var.K.C0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ht4Var.K.C0();
                        return;
                }
            }
        });
        rs2 rs2Var = new rs2(this, (byte) 1);
        gz2 gz2Var = this.b;
        gz2Var.getClass();
        if (((ys2) gz2Var.c) != null) {
            rs2Var.a();
        }
        ((CopyOnWriteArraySet) gz2Var.b).add(rs2Var);
    }

    public static boolean v(hu4 hu4Var) {
        ht4 ht4Var;
        boolean z = false;
        for (et4 et4Var : hu4Var.c.D()) {
            if (et4Var != null) {
                gt4 gt4Var = et4Var.L;
                if (gt4Var == null) {
                    ht4Var = null;
                } else {
                    ht4Var = gt4Var.e;
                }
                if (ht4Var != null) {
                    z |= v(et4Var.l());
                }
                if (et4Var.e0.b.compareTo(da6.d) >= 0) {
                    oa6 oa6Var = et4Var.e0;
                    oa6Var.d("setCurrentState");
                    oa6Var.f(da6.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.C0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(ca6.ON_CREATE);
        iu4 iu4Var = ((gt4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        it4 it4Var = (it4) ((gt4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        if (it4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return it4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((gt4) this.K.a).d.l();
        this.L.e(ca6.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gt4) this.K.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((gt4) this.K.a).d.u(5);
        this.L.e(ca6.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(ca6.ON_RESUME);
        iu4 iu4Var = ((gt4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.C0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        zd3 zd3Var = this.K;
        zd3Var.C0();
        super.onResume();
        this.N = true;
        ((gt4) zd3Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        zd3 zd3Var = this.K;
        zd3Var.C0();
        gt4 gt4Var = (gt4) zd3Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            iu4 iu4Var = gt4Var.d;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(4);
        }
        gt4Var.d.A(true);
        this.L.e(ca6.ON_START);
        iu4 iu4Var2 = gt4Var.d;
        iu4Var2.H = false;
        iu4Var2.I = false;
        iu4Var2.O.g = false;
        iu4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.C0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(u()));
        iu4 iu4Var = ((gt4) this.K.a).d;
        iu4Var.I = true;
        iu4Var.O.g = true;
        iu4Var.u(4);
        this.L.e(ca6.ON_STOP);
    }

    public final iu4 u() {
        return ((gt4) this.K.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        it4 it4Var = (it4) ((gt4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return it4Var == null ? super.onCreateView(view, str, context, attributeSet) : it4Var;
    }
}
