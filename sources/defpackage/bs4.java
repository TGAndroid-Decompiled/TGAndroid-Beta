package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class bs4 extends fs2 {
    public boolean M;
    public boolean N;
    public final fj4 K = new fj4(new as4(this), (byte) 2);
    public final g76 L = new g76(this);
    public boolean O = true;

    public bs4() {
        ((ap) this.e.d).f("android:support:lifecycle", new xr2(this, (byte) 1));
        o(new lv2(this) {
            public final bs4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bs4 bs4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        bs4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        bs4Var.K.P();
                        return;
                }
            }
        });
        this.F.add(new lv2(this) {
            public final bs4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                bs4 bs4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        bs4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        bs4Var.K.P();
                        return;
                }
            }
        });
        yr2 yr2Var = new yr2(this, (byte) 1);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((fs2) py2Var.c) != null) {
            yr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(yr2Var);
    }

    public static boolean v(bt4 bt4Var) {
        bs4 bs4Var;
        boolean z = false;
        for (yr4 yr4Var : bt4Var.c.r()) {
            if (yr4Var != null) {
                as4 as4Var = yr4Var.L;
                if (as4Var == null) {
                    bs4Var = null;
                } else {
                    bs4Var = as4Var.e;
                }
                if (bs4Var != null) {
                    z |= v(yr4Var.l());
                }
                if (yr4Var.e0.b.compareTo(v66.d) >= 0) {
                    g76 g76Var = yr4Var.e0;
                    g76Var.d("setCurrentState");
                    g76Var.f(v66.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(u66.ON_CREATE);
        ct4 ct4Var = ((as4) this.K.b).d;
        ct4Var.H = false;
        ct4Var.I = false;
        ct4Var.O.g = false;
        ct4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        cs4 cs4Var = (cs4) ((as4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (cs4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return cs4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((as4) this.K.b).d.l();
        this.L.e(u66.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((as4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((as4) this.K.b).d.u(5);
        this.L.e(u66.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(u66.ON_RESUME);
        ct4 ct4Var = ((as4) this.K.b).d;
        ct4Var.H = false;
        ct4Var.I = false;
        ct4Var.O.g = false;
        ct4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.P();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        fj4 fj4Var = this.K;
        fj4Var.P();
        super.onResume();
        this.N = true;
        ((as4) fj4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        fj4 fj4Var = this.K;
        fj4Var.P();
        as4 as4Var = (as4) fj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ct4 ct4Var = as4Var.d;
            ct4Var.H = false;
            ct4Var.I = false;
            ct4Var.O.g = false;
            ct4Var.u(4);
        }
        as4Var.d.A(true);
        this.L.e(u66.ON_START);
        ct4 ct4Var2 = as4Var.d;
        ct4Var2.H = false;
        ct4Var2.I = false;
        ct4Var2.O.g = false;
        ct4Var2.u(5);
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
        ct4 ct4Var = ((as4) this.K.b).d;
        ct4Var.I = true;
        ct4Var.O.g = true;
        ct4Var.u(4);
        this.L.e(u66.ON_STOP);
    }

    public final ct4 u() {
        return ((as4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        cs4 cs4Var = (cs4) ((as4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return cs4Var == null ? super.onCreateView(view, str, context, attributeSet) : cs4Var;
    }
}
