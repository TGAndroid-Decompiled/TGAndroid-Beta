package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class fy4 extends gv2 {
    public boolean P;
    public boolean Q;
    public final ci3 N = new ci3(new ey4(this));
    public final mg6 O = new mg6(this);
    public boolean R = true;

    public fy4() {
        ((pq) this.e.d).f("android:support:lifecycle", new yu2(this, (byte) 1));
        o(new my2(this) {
            public final fy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                fy4 fy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        fy4Var.N.L0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        fy4Var.N.L0();
                        return;
                }
            }
        });
        this.I.add(new my2(this) {
            public final fy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                fy4 fy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        fy4Var.N.L0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        fy4Var.N.L0();
                        return;
                }
            }
        });
        zu2 zu2Var = new zu2(this, (byte) 1);
        o13 o13Var = this.b;
        o13Var.getClass();
        if (((gv2) o13Var.c) != null) {
            zu2Var.a();
        }
        ((CopyOnWriteArraySet) o13Var.b).add(zu2Var);
    }

    public static boolean u(fz4 fz4Var) {
        fy4 fy4Var;
        boolean z = false;
        for (cy4 cy4Var : fz4Var.c.A()) {
            if (cy4Var != null) {
                ey4 ey4Var = cy4Var.O;
                if (ey4Var == null) {
                    fy4Var = null;
                } else {
                    fy4Var = ey4Var.e;
                }
                if (fy4Var != null) {
                    z |= u(cy4Var.l());
                }
                if (cy4Var.h0.b.compareTo(bg6.d) >= 0) {
                    mg6 mg6Var = cy4Var.h0;
                    mg6Var.d("setCurrentState");
                    mg6Var.f(bg6.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.L0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(ag6.ON_CREATE);
        gz4 gz4Var = ((ey4) this.N.a).d;
        gz4Var.H = false;
        gz4Var.I = false;
        gz4Var.O.g = false;
        gz4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        gy4 gy4Var = (gy4) ((ey4) this.N.a).d.f.onCreateView(null, str, context, attributeSet);
        if (gy4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return gy4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ey4) this.N.a).d.l();
        this.O.e(ag6.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ey4) this.N.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((ey4) this.N.a).d.u(5);
        this.O.e(ag6.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(ag6.ON_RESUME);
        gz4 gz4Var = ((ey4) this.N.a).d;
        gz4Var.H = false;
        gz4Var.I = false;
        gz4Var.O.g = false;
        gz4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.L0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        ci3 ci3Var = this.N;
        ci3Var.L0();
        super.onResume();
        this.Q = true;
        ((ey4) ci3Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        ci3 ci3Var = this.N;
        ci3Var.L0();
        ey4 ey4Var = (ey4) ci3Var.a;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            gz4 gz4Var = ey4Var.d;
            gz4Var.H = false;
            gz4Var.I = false;
            gz4Var.O.g = false;
            gz4Var.u(4);
        }
        ey4Var.d.A(true);
        this.O.e(ag6.ON_START);
        gz4 gz4Var2 = ey4Var.d;
        gz4Var2.H = false;
        gz4Var2.I = false;
        gz4Var2.O.g = false;
        gz4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.N.L0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.R = true;
        do {
        } while (u(s()));
        gz4 gz4Var = ((ey4) this.N.a).d;
        gz4Var.I = true;
        gz4Var.O.g = true;
        gz4Var.u(4);
        this.O.e(ag6.ON_STOP);
    }

    public final gz4 s() {
        return ((ey4) this.N.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        gy4 gy4Var = (gy4) ((ey4) this.N.a).d.f.onCreateView(view, str, context, attributeSet);
        return gy4Var == null ? super.onCreateView(view, str, context, attributeSet) : gy4Var;
    }
}
