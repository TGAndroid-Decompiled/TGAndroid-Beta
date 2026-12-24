package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class hy4 extends iv2 {
    public boolean P;
    public boolean Q;
    public final ei3 N = new ei3(new gy4(this));
    public final pg6 O = new pg6(this);
    public boolean R = true;

    public hy4() {
        ((pq) this.e.d).f("android:support:lifecycle", new av2(this, (byte) 1));
        o(new oy2(this) {
            public final hy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hy4 hy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        hy4Var.N.L0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        hy4Var.N.L0();
                        return;
                }
            }
        });
        this.I.add(new oy2(this) {
            public final hy4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hy4 hy4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        hy4Var.N.L0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        hy4Var.N.L0();
                        return;
                }
            }
        });
        bv2 bv2Var = new bv2(this, (byte) 1);
        q13 q13Var = this.b;
        q13Var.getClass();
        if (((iv2) q13Var.c) != null) {
            bv2Var.a();
        }
        ((CopyOnWriteArraySet) q13Var.b).add(bv2Var);
    }

    public static boolean u(hz4 hz4Var) {
        hy4 hy4Var;
        boolean z = false;
        for (ey4 ey4Var : hz4Var.c.A()) {
            if (ey4Var != null) {
                gy4 gy4Var = ey4Var.O;
                if (gy4Var == null) {
                    hy4Var = null;
                } else {
                    hy4Var = gy4Var.e;
                }
                if (hy4Var != null) {
                    z |= u(ey4Var.l());
                }
                if (ey4Var.h0.b.compareTo(eg6.d) >= 0) {
                    pg6 pg6Var = ey4Var.h0;
                    pg6Var.d("setCurrentState");
                    pg6Var.f(eg6.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.L0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(dg6.ON_CREATE);
        iz4 iz4Var = ((gy4) this.N.a).d;
        iz4Var.H = false;
        iz4Var.I = false;
        iz4Var.O.g = false;
        iz4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        iy4 iy4Var = (iy4) ((gy4) this.N.a).d.f.onCreateView(null, str, context, attributeSet);
        if (iy4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return iy4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((gy4) this.N.a).d.l();
        this.O.e(dg6.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gy4) this.N.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((gy4) this.N.a).d.u(5);
        this.O.e(dg6.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(dg6.ON_RESUME);
        iz4 iz4Var = ((gy4) this.N.a).d;
        iz4Var.H = false;
        iz4Var.I = false;
        iz4Var.O.g = false;
        iz4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.L0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        ei3 ei3Var = this.N;
        ei3Var.L0();
        super.onResume();
        this.Q = true;
        ((gy4) ei3Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        ei3 ei3Var = this.N;
        ei3Var.L0();
        gy4 gy4Var = (gy4) ei3Var.a;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            iz4 iz4Var = gy4Var.d;
            iz4Var.H = false;
            iz4Var.I = false;
            iz4Var.O.g = false;
            iz4Var.u(4);
        }
        gy4Var.d.A(true);
        this.O.e(dg6.ON_START);
        iz4 iz4Var2 = gy4Var.d;
        iz4Var2.H = false;
        iz4Var2.I = false;
        iz4Var2.O.g = false;
        iz4Var2.u(5);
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
        iz4 iz4Var = ((gy4) this.N.a).d;
        iz4Var.I = true;
        iz4Var.O.g = true;
        iz4Var.u(4);
        this.O.e(dg6.ON_STOP);
    }

    public final iz4 s() {
        return ((gy4) this.N.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        iy4 iy4Var = (iy4) ((gy4) this.N.a).d.f.onCreateView(view, str, context, attributeSet);
        return iy4Var == null ? super.onCreateView(view, str, context, attributeSet) : iy4Var;
    }
}
