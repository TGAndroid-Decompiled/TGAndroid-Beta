package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class pr4 extends wq2 {
    public boolean P;
    public boolean Q;
    public final ej4 N = new ej4(new or4(this), (byte) 2);
    public final y66 O = new y66(this);
    public boolean R = true;

    public pr4() {
        ((cq) this.e.d).f("android:support:lifecycle", new oq2(this, (byte) 1));
        o(new au2(this) {
            public final pr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                pr4 pr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        pr4Var.N.V1();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        pr4Var.N.V1();
                        return;
                }
            }
        });
        this.I.add(new au2(this) {
            public final pr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                pr4 pr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        pr4Var.N.V1();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        pr4Var.N.V1();
                        return;
                }
            }
        });
        pq2 pq2Var = new pq2(this, (byte) 1);
        ax2 ax2Var = this.b;
        ax2Var.getClass();
        if (((wq2) ax2Var.c) != null) {
            pq2Var.a();
        }
        ((CopyOnWriteArraySet) ax2Var.b).add(pq2Var);
    }

    public static boolean u(os4 os4Var) {
        pr4 pr4Var;
        boolean z = false;
        for (mr4 mr4Var : os4Var.c.y()) {
            if (mr4Var != null) {
                or4 or4Var = mr4Var.O;
                if (or4Var == null) {
                    pr4Var = null;
                } else {
                    pr4Var = or4Var.e;
                }
                if (pr4Var != null) {
                    z |= u(mr4Var.l());
                }
                if (mr4Var.h0.b.compareTo(n66.d) >= 0) {
                    y66 y66Var = mr4Var.h0;
                    y66Var.d("setCurrentState");
                    y66Var.f(n66.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pr4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.V1();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(m66.ON_CREATE);
        ps4 ps4Var = ((or4) this.N.b).d;
        ps4Var.H = false;
        ps4Var.I = false;
        ps4Var.O.g = false;
        ps4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        qr4 qr4Var = (qr4) ((or4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        if (qr4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return qr4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((or4) this.N.b).d.l();
        this.O.e(m66.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((or4) this.N.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((or4) this.N.b).d.u(5);
        this.O.e(m66.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(m66.ON_RESUME);
        ps4 ps4Var = ((or4) this.N.b).d;
        ps4Var.H = false;
        ps4Var.I = false;
        ps4Var.O.g = false;
        ps4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.V1();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        ej4 ej4Var = this.N;
        ej4Var.V1();
        super.onResume();
        this.Q = true;
        ((or4) ej4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        ej4 ej4Var = this.N;
        ej4Var.V1();
        or4 or4Var = (or4) ej4Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            ps4 ps4Var = or4Var.d;
            ps4Var.H = false;
            ps4Var.I = false;
            ps4Var.O.g = false;
            ps4Var.u(4);
        }
        or4Var.d.A(true);
        this.O.e(m66.ON_START);
        ps4 ps4Var2 = or4Var.d;
        ps4Var2.H = false;
        ps4Var2.I = false;
        ps4Var2.O.g = false;
        ps4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.N.V1();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.R = true;
        do {
        } while (u(s()));
        ps4 ps4Var = ((or4) this.N.b).d;
        ps4Var.I = true;
        ps4Var.O.g = true;
        ps4Var.u(4);
        this.O.e(m66.ON_STOP);
    }

    public final ps4 s() {
        return ((or4) this.N.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        qr4 qr4Var = (qr4) ((or4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return qr4Var == null ? super.onCreateView(view, str, context, attributeSet) : qr4Var;
    }
}
