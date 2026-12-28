package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class cu4 extends ls2 {
    public boolean P;
    public boolean Q;
    public final ae3 N = new ae3(new bu4(this), (byte) 7);
    public final fa6 O = new fa6(this);
    public boolean R = true;

    public cu4() {
        ((aq) this.e.d).f("android:support:lifecycle", new ds2(this, (byte) 1));
        o(new ov2(this) {
            public final cu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cu4 cu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        cu4Var.N.A();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        cu4Var.N.A();
                        return;
                }
            }
        });
        this.I.add(new ov2(this) {
            public final cu4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                cu4 cu4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        cu4Var.N.A();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        cu4Var.N.A();
                        return;
                }
            }
        });
        es2 es2Var = new es2(this, (byte) 1);
        ny2 ny2Var = this.b;
        ny2Var.getClass();
        if (((ls2) ny2Var.c) != null) {
            es2Var.a();
        }
        ((CopyOnWriteArraySet) ny2Var.b).add(es2Var);
    }

    public static boolean u(bv4 bv4Var) {
        cu4 cu4Var;
        boolean z = false;
        for (zt4 zt4Var : bv4Var.c.s()) {
            if (zt4Var != null) {
                bu4 bu4Var = zt4Var.O;
                if (bu4Var == null) {
                    cu4Var = null;
                } else {
                    cu4Var = bu4Var.e;
                }
                if (cu4Var != null) {
                    z |= u(zt4Var.l());
                }
                if (zt4Var.h0.b.compareTo(u96.d) >= 0) {
                    fa6 fa6Var = zt4Var.h0;
                    fa6Var.d("setCurrentState");
                    fa6Var.f(u96.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.A();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(t96.ON_CREATE);
        cv4 cv4Var = ((bu4) this.N.b).d;
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        du4 du4Var = (du4) ((bu4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        if (du4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return du4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((bu4) this.N.b).d.l();
        this.O.e(t96.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((bu4) this.N.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((bu4) this.N.b).d.u(5);
        this.O.e(t96.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(t96.ON_RESUME);
        cv4 cv4Var = ((bu4) this.N.b).d;
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.A();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        ae3 ae3Var = this.N;
        ae3Var.A();
        super.onResume();
        this.Q = true;
        ((bu4) ae3Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        ae3 ae3Var = this.N;
        ae3Var.A();
        bu4 bu4Var = (bu4) ae3Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            cv4 cv4Var = bu4Var.d;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(4);
        }
        bu4Var.d.A(true);
        this.O.e(t96.ON_START);
        cv4 cv4Var2 = bu4Var.d;
        cv4Var2.H = false;
        cv4Var2.I = false;
        cv4Var2.O.g = false;
        cv4Var2.u(5);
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
        cv4 cv4Var = ((bu4) this.N.b).d;
        cv4Var.I = true;
        cv4Var.O.g = true;
        cv4Var.u(4);
        this.O.e(t96.ON_STOP);
    }

    public final cv4 s() {
        return ((bu4) this.N.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        du4 du4Var = (du4) ((bu4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return du4Var == null ? super.onCreateView(view, str, context, attributeSet) : du4Var;
    }
}
