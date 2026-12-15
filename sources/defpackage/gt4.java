package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class gt4 extends at2 {
    public boolean M;
    public boolean N;
    public final v64 K = new v64(new ft4(this));
    public final z96 L = new z96(this);
    public boolean O = true;

    public gt4() {
        ((op) this.e.d).f("android:support:lifecycle", new ss2(this, (byte) 1));
        o(new fw2(this) {
            public final gt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                gt4 gt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        gt4Var.K.m0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        gt4Var.K.m0();
                        return;
                }
            }
        });
        this.F.add(new fw2(this) {
            public final gt4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                gt4 gt4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        gt4Var.K.m0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        gt4Var.K.m0();
                        return;
                }
            }
        });
        ts2 ts2Var = new ts2(this, (byte) 1);
        jz2 jz2Var = this.b;
        jz2Var.getClass();
        if (((at2) jz2Var.c) != null) {
            ts2Var.a();
        }
        ((CopyOnWriteArraySet) jz2Var.b).add(ts2Var);
    }

    public static boolean u(hu4 hu4Var) {
        gt4 gt4Var;
        boolean z = false;
        for (dt4 dt4Var : hu4Var.c.D()) {
            if (dt4Var != null) {
                ft4 ft4Var = dt4Var.L;
                if (ft4Var == null) {
                    gt4Var = null;
                } else {
                    gt4Var = ft4Var.e;
                }
                if (gt4Var != null) {
                    z |= u(dt4Var.l());
                }
                if (dt4Var.e0.b.compareTo(o96.d) >= 0) {
                    z96 z96Var = dt4Var.e0;
                    z96Var.d("setCurrentState");
                    z96Var.f(o96.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.m0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(n96.ON_CREATE);
        iu4 iu4Var = ((ft4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ht4 ht4Var = (ht4) ((ft4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        if (ht4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return ht4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ft4) this.K.a).d.l();
        this.L.e(n96.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ft4) this.K.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ft4) this.K.a).d.u(5);
        this.L.e(n96.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(n96.ON_RESUME);
        iu4 iu4Var = ((ft4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.m0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        v64 v64Var = this.K;
        v64Var.m0();
        super.onResume();
        this.N = true;
        ((ft4) v64Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        v64 v64Var = this.K;
        v64Var.m0();
        ft4 ft4Var = (ft4) v64Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            iu4 iu4Var = ft4Var.d;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(4);
        }
        ft4Var.d.A(true);
        this.L.e(n96.ON_START);
        iu4 iu4Var2 = ft4Var.d;
        iu4Var2.H = false;
        iu4Var2.I = false;
        iu4Var2.O.g = false;
        iu4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.m0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (u(t()));
        iu4 iu4Var = ((ft4) this.K.a).d;
        iu4Var.I = true;
        iu4Var.O.g = true;
        iu4Var.u(4);
        this.L.e(n96.ON_STOP);
    }

    public final iu4 t() {
        return ((ft4) this.K.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ht4 ht4Var = (ht4) ((ft4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return ht4Var == null ? super.onCreateView(view, str, context, attributeSet) : ht4Var;
    }
}
