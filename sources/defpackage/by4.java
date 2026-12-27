package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class by4 extends av2 {
    public boolean P;
    public boolean Q;
    public final zo4 N = new zo4(new ay4(this), (byte) 2);
    public final hg6 O = new hg6(this);
    public boolean R = true;

    public by4() {
        ((nq) this.e.d).f("android:support:lifecycle", new su2(this, (byte) 1));
        o(new gy2(this) {
            public final by4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                by4 by4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        by4Var.N.K();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        by4Var.N.K();
                        return;
                }
            }
        });
        this.I.add(new gy2(this) {
            public final by4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                by4 by4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        by4Var.N.K();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        by4Var.N.K();
                        return;
                }
            }
        });
        tu2 tu2Var = new tu2(this, (byte) 1);
        i13 i13Var = this.b;
        i13Var.getClass();
        if (((av2) i13Var.c) != null) {
            tu2Var.a();
        }
        ((CopyOnWriteArraySet) i13Var.b).add(tu2Var);
    }

    public static boolean u(bz4 bz4Var) {
        by4 by4Var;
        boolean z = false;
        for (yx4 yx4Var : bz4Var.c.t()) {
            if (yx4Var != null) {
                ay4 ay4Var = yx4Var.O;
                if (ay4Var == null) {
                    by4Var = null;
                } else {
                    by4Var = ay4Var.e;
                }
                if (by4Var != null) {
                    z |= u(yx4Var.l());
                }
                if (yx4Var.h0.b.compareTo(wf6.d) >= 0) {
                    hg6 hg6Var = yx4Var.h0;
                    hg6Var.d("setCurrentState");
                    hg6Var.f(wf6.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.by4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.K();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(vf6.ON_CREATE);
        cz4 cz4Var = ((ay4) this.N.b).d;
        cz4Var.H = false;
        cz4Var.I = false;
        cz4Var.O.g = false;
        cz4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        cy4 cy4Var = (cy4) ((ay4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        if (cy4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return cy4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ay4) this.N.b).d.l();
        this.O.e(vf6.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ay4) this.N.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((ay4) this.N.b).d.u(5);
        this.O.e(vf6.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(vf6.ON_RESUME);
        cz4 cz4Var = ((ay4) this.N.b).d;
        cz4Var.H = false;
        cz4Var.I = false;
        cz4Var.O.g = false;
        cz4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.K();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        zo4 zo4Var = this.N;
        zo4Var.K();
        super.onResume();
        this.Q = true;
        ((ay4) zo4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        zo4 zo4Var = this.N;
        zo4Var.K();
        ay4 ay4Var = (ay4) zo4Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            cz4 cz4Var = ay4Var.d;
            cz4Var.H = false;
            cz4Var.I = false;
            cz4Var.O.g = false;
            cz4Var.u(4);
        }
        ay4Var.d.A(true);
        this.O.e(vf6.ON_START);
        cz4 cz4Var2 = ay4Var.d;
        cz4Var2.H = false;
        cz4Var2.I = false;
        cz4Var2.O.g = false;
        cz4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.N.K();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.R = true;
        do {
        } while (u(t()));
        cz4 cz4Var = ((ay4) this.N.b).d;
        cz4Var.I = true;
        cz4Var.O.g = true;
        cz4Var.u(4);
        this.O.e(vf6.ON_STOP);
    }

    public final cz4 t() {
        return ((ay4) this.N.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        cy4 cy4Var = (cy4) ((ay4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return cy4Var == null ? super.onCreateView(view, str, context, attributeSet) : cy4Var;
    }
}
