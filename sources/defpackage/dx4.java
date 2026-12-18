package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class dx4 extends fu2 {
    public boolean P;
    public boolean Q;
    public final ah3 N = new ah3(new cx4(this));
    public final gf6 O = new gf6(this);
    public boolean R = true;

    public dx4() {
        ((pp) this.e.d).f("android:support:lifecycle", new xt2(this, (byte) 1));
        o(new lx2(this) {
            public final dx4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                dx4 dx4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        dx4Var.N.F0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        dx4Var.N.F0();
                        return;
                }
            }
        });
        this.I.add(new lx2(this) {
            public final dx4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                dx4 dx4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        dx4Var.N.F0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        dx4Var.N.F0();
                        return;
                }
            }
        });
        yt2 yt2Var = new yt2(this, (byte) 1);
        o03 o03Var = this.b;
        o03Var.getClass();
        if (((fu2) o03Var.c) != null) {
            yt2Var.a();
        }
        ((CopyOnWriteArraySet) o03Var.b).add(yt2Var);
    }

    public static boolean u(dy4 dy4Var) {
        dx4 dx4Var;
        boolean z = false;
        for (ax4 ax4Var : dy4Var.c.A()) {
            if (ax4Var != null) {
                cx4 cx4Var = ax4Var.O;
                if (cx4Var == null) {
                    dx4Var = null;
                } else {
                    dx4Var = cx4Var.e;
                }
                if (dx4Var != null) {
                    z |= u(ax4Var.l());
                }
                if (ax4Var.h0.b.compareTo(ve6.d) >= 0) {
                    gf6 gf6Var = ax4Var.h0;
                    gf6Var.d("setCurrentState");
                    gf6Var.f(ve6.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.F0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(ue6.ON_CREATE);
        ey4 ey4Var = ((cx4) this.N.a).d;
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ex4 ex4Var = (ex4) ((cx4) this.N.a).d.f.onCreateView(null, str, context, attributeSet);
        if (ex4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return ex4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((cx4) this.N.a).d.l();
        this.O.e(ue6.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((cx4) this.N.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((cx4) this.N.a).d.u(5);
        this.O.e(ue6.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(ue6.ON_RESUME);
        ey4 ey4Var = ((cx4) this.N.a).d;
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.F0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        ah3 ah3Var = this.N;
        ah3Var.F0();
        super.onResume();
        this.Q = true;
        ((cx4) ah3Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        ah3 ah3Var = this.N;
        ah3Var.F0();
        cx4 cx4Var = (cx4) ah3Var.a;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            ey4 ey4Var = cx4Var.d;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(4);
        }
        cx4Var.d.A(true);
        this.O.e(ue6.ON_START);
        ey4 ey4Var2 = cx4Var.d;
        ey4Var2.H = false;
        ey4Var2.I = false;
        ey4Var2.O.g = false;
        ey4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.N.F0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.R = true;
        do {
        } while (u(s()));
        ey4 ey4Var = ((cx4) this.N.a).d;
        ey4Var.I = true;
        ey4Var.O.g = true;
        ey4Var.u(4);
        this.O.e(ue6.ON_STOP);
    }

    public final ey4 s() {
        return ((cx4) this.N.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ex4 ex4Var = (ex4) ((cx4) this.N.a).d.f.onCreateView(view, str, context, attributeSet);
        return ex4Var == null ? super.onCreateView(view, str, context, attributeSet) : ex4Var;
    }
}
