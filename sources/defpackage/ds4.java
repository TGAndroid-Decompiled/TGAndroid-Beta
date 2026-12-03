package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ds4 extends gs2 {
    public boolean M;
    public boolean N;
    public final gj4 K = new gj4(new cs4(this), (byte) 2);
    public final i76 L = new i76(this);
    public boolean O = true;

    public ds4() {
        ((bp) this.e.d).f("android:support:lifecycle", new yr2(this, (byte) 1));
        o(new mv2(this) {
            public final ds4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ds4 ds4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ds4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ds4Var.K.P();
                        return;
                }
            }
        });
        this.F.add(new mv2(this) {
            public final ds4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ds4 ds4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ds4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ds4Var.K.P();
                        return;
                }
            }
        });
        zr2 zr2Var = new zr2(this, (byte) 1);
        qy2 qy2Var = this.b;
        qy2Var.getClass();
        if (((gs2) qy2Var.c) != null) {
            zr2Var.a();
        }
        ((CopyOnWriteArraySet) qy2Var.b).add(zr2Var);
    }

    public static boolean v(dt4 dt4Var) {
        ds4 ds4Var;
        boolean z = false;
        for (as4 as4Var : dt4Var.c.r()) {
            if (as4Var != null) {
                cs4 cs4Var = as4Var.L;
                if (cs4Var == null) {
                    ds4Var = null;
                } else {
                    ds4Var = cs4Var.e;
                }
                if (ds4Var != null) {
                    z |= v(as4Var.l());
                }
                if (as4Var.e0.b.compareTo(x66.d) >= 0) {
                    i76 i76Var = as4Var.e0;
                    i76Var.d("setCurrentState");
                    i76Var.f(x66.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(w66.ON_CREATE);
        et4 et4Var = ((cs4) this.K.b).d;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        es4 es4Var = (es4) ((cs4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (es4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return es4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((cs4) this.K.b).d.l();
        this.L.e(w66.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((cs4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((cs4) this.K.b).d.u(5);
        this.L.e(w66.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(w66.ON_RESUME);
        et4 et4Var = ((cs4) this.K.b).d;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(7);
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
        ((cs4) gj4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        gj4 gj4Var = this.K;
        gj4Var.P();
        cs4 cs4Var = (cs4) gj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            et4 et4Var = cs4Var.d;
            et4Var.H = false;
            et4Var.I = false;
            et4Var.O.g = false;
            et4Var.u(4);
        }
        cs4Var.d.A(true);
        this.L.e(w66.ON_START);
        et4 et4Var2 = cs4Var.d;
        et4Var2.H = false;
        et4Var2.I = false;
        et4Var2.O.g = false;
        et4Var2.u(5);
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
        et4 et4Var = ((cs4) this.K.b).d;
        et4Var.I = true;
        et4Var.O.g = true;
        et4Var.u(4);
        this.L.e(w66.ON_STOP);
    }

    public final et4 u() {
        return ((cs4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        es4 es4Var = (es4) ((cs4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return es4Var == null ? super.onCreateView(view, str, context, attributeSet) : es4Var;
    }
}
