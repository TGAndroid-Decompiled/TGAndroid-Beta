package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ht4 extends at2 {
    public boolean M;
    public boolean N;
    public final w64 K = new w64(new gt4(this));
    public final aa6 L = new aa6(this);
    public boolean O = true;

    public ht4() {
        ((op) this.e.d).f("android:support:lifecycle", new ss2(this, (byte) 1));
        o(new fw2(this) {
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
                        ht4Var.K.m0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ht4Var.K.m0();
                        return;
                }
            }
        });
        this.F.add(new fw2(this) {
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
                        ht4Var.K.m0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ht4Var.K.m0();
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

    public static boolean u(iu4 iu4Var) {
        ht4 ht4Var;
        boolean z = false;
        for (et4 et4Var : iu4Var.c.D()) {
            if (et4Var != null) {
                gt4 gt4Var = et4Var.L;
                if (gt4Var == null) {
                    ht4Var = null;
                } else {
                    ht4Var = gt4Var.e;
                }
                if (ht4Var != null) {
                    z |= u(et4Var.l());
                }
                if (et4Var.e0.b.compareTo(p96.d) >= 0) {
                    aa6 aa6Var = et4Var.e0;
                    aa6Var.d("setCurrentState");
                    aa6Var.f(p96.c);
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
        this.K.m0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(o96.ON_CREATE);
        ju4 ju4Var = ((gt4) this.K.a).d;
        ju4Var.H = false;
        ju4Var.I = false;
        ju4Var.O.g = false;
        ju4Var.u(1);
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
        this.L.e(o96.ON_DESTROY);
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
        this.L.e(o96.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(o96.ON_RESUME);
        ju4 ju4Var = ((gt4) this.K.a).d;
        ju4Var.H = false;
        ju4Var.I = false;
        ju4Var.O.g = false;
        ju4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.m0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        w64 w64Var = this.K;
        w64Var.m0();
        super.onResume();
        this.N = true;
        ((gt4) w64Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        w64 w64Var = this.K;
        w64Var.m0();
        gt4 gt4Var = (gt4) w64Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ju4 ju4Var = gt4Var.d;
            ju4Var.H = false;
            ju4Var.I = false;
            ju4Var.O.g = false;
            ju4Var.u(4);
        }
        gt4Var.d.A(true);
        this.L.e(o96.ON_START);
        ju4 ju4Var2 = gt4Var.d;
        ju4Var2.H = false;
        ju4Var2.I = false;
        ju4Var2.O.g = false;
        ju4Var2.u(5);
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
        ju4 ju4Var = ((gt4) this.K.a).d;
        ju4Var.I = true;
        ju4Var.O.g = true;
        ju4Var.u(4);
        this.L.e(o96.ON_STOP);
    }

    public final ju4 t() {
        return ((gt4) this.K.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        it4 it4Var = (it4) ((gt4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return it4Var == null ? super.onCreateView(view, str, context, attributeSet) : it4Var;
    }
}
