package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class du4 extends ms2 {
    public boolean P;
    public boolean Q;
    public final be3 N = new be3(new cu4(this), (byte) 7);
    public final ja6 O = new ja6(this);
    public boolean R = true;

    public du4() {
        ((aq) this.e.d).f("android:support:lifecycle", new es2(this, (byte) 1));
        o(new pv2(this) {
            public final du4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                du4 du4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        du4Var.N.A();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        du4Var.N.A();
                        return;
                }
            }
        });
        this.I.add(new pv2(this) {
            public final du4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                du4 du4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        du4Var.N.A();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        du4Var.N.A();
                        return;
                }
            }
        });
        fs2 fs2Var = new fs2(this, (byte) 1);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((ms2) py2Var.c) != null) {
            fs2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(fs2Var);
    }

    public static boolean u(cv4 cv4Var) {
        du4 du4Var;
        boolean z = false;
        for (au4 au4Var : cv4Var.c.s()) {
            if (au4Var != null) {
                cu4 cu4Var = au4Var.O;
                if (cu4Var == null) {
                    du4Var = null;
                } else {
                    du4Var = cu4Var.e;
                }
                if (du4Var != null) {
                    z |= u(au4Var.l());
                }
                if (au4Var.h0.b.compareTo(y96.d) >= 0) {
                    ja6 ja6Var = au4Var.h0;
                    ja6Var.d("setCurrentState");
                    ja6Var.f(y96.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.A();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(x96.ON_CREATE);
        dv4 dv4Var = ((cu4) this.N.b).d;
        dv4Var.H = false;
        dv4Var.I = false;
        dv4Var.O.g = false;
        dv4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        eu4 eu4Var = (eu4) ((cu4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        if (eu4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return eu4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((cu4) this.N.b).d.l();
        this.O.e(x96.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((cu4) this.N.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((cu4) this.N.b).d.u(5);
        this.O.e(x96.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(x96.ON_RESUME);
        dv4 dv4Var = ((cu4) this.N.b).d;
        dv4Var.H = false;
        dv4Var.I = false;
        dv4Var.O.g = false;
        dv4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.A();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        be3 be3Var = this.N;
        be3Var.A();
        super.onResume();
        this.Q = true;
        ((cu4) be3Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        be3 be3Var = this.N;
        be3Var.A();
        cu4 cu4Var = (cu4) be3Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            dv4 dv4Var = cu4Var.d;
            dv4Var.H = false;
            dv4Var.I = false;
            dv4Var.O.g = false;
            dv4Var.u(4);
        }
        cu4Var.d.A(true);
        this.O.e(x96.ON_START);
        dv4 dv4Var2 = cu4Var.d;
        dv4Var2.H = false;
        dv4Var2.I = false;
        dv4Var2.O.g = false;
        dv4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.N.A();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.R = true;
        do {
        } while (u(s()));
        dv4 dv4Var = ((cu4) this.N.b).d;
        dv4Var.I = true;
        dv4Var.O.g = true;
        dv4Var.u(4);
        this.O.e(x96.ON_STOP);
    }

    public final dv4 s() {
        return ((cu4) this.N.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        eu4 eu4Var = (eu4) ((cu4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return eu4Var == null ? super.onCreateView(view, str, context, attributeSet) : eu4Var;
    }
}
