package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class jr4 extends sr2 {
    public boolean M;
    public boolean N;
    public final mi4 K = new mi4(new ir4(this), (byte) 2);
    public final n66 L = new n66(this);
    public boolean O = true;

    public jr4() {
        ((no) this.e.d).f("android:support:lifecycle", new kr2(this, (byte) 1));
        o(new su2(this) {
            public final jr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                jr4 jr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        jr4Var.K.I();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        jr4Var.K.I();
                        return;
                }
            }
        });
        this.F.add(new su2(this) {
            public final jr4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                jr4 jr4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        jr4Var.K.I();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        jr4Var.K.I();
                        return;
                }
            }
        });
        lr2 lr2Var = new lr2(this, (byte) 1);
        wx2 wx2Var = this.b;
        wx2Var.getClass();
        if (((sr2) wx2Var.c) != null) {
            lr2Var.a();
        }
        ((CopyOnWriteArraySet) wx2Var.b).add(lr2Var);
    }

    public static boolean v(js4 js4Var) {
        jr4 jr4Var;
        boolean z = false;
        for (gr4 gr4Var : js4Var.c.r()) {
            if (gr4Var != null) {
                ir4 ir4Var = gr4Var.L;
                if (ir4Var == null) {
                    jr4Var = null;
                } else {
                    jr4Var = ir4Var.e;
                }
                if (jr4Var != null) {
                    z |= v(gr4Var.l());
                }
                if (gr4Var.e0.b.compareTo(c66.d) >= 0) {
                    n66 n66Var = gr4Var.e0;
                    n66Var.d("setCurrentState");
                    n66Var.f(c66.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.I();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(b66.ON_CREATE);
        ks4 ks4Var = ((ir4) this.K.b).d;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        kr4 kr4Var = (kr4) ((ir4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (kr4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return kr4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ir4) this.K.b).d.l();
        this.L.e(b66.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ir4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ir4) this.K.b).d.u(5);
        this.L.e(b66.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(b66.ON_RESUME);
        ks4 ks4Var = ((ir4) this.K.b).d;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.I();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        mi4 mi4Var = this.K;
        mi4Var.I();
        super.onResume();
        this.N = true;
        ((ir4) mi4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        mi4 mi4Var = this.K;
        mi4Var.I();
        ir4 ir4Var = (ir4) mi4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ks4 ks4Var = ir4Var.d;
            ks4Var.H = false;
            ks4Var.I = false;
            ks4Var.O.g = false;
            ks4Var.u(4);
        }
        ir4Var.d.A(true);
        this.L.e(b66.ON_START);
        ks4 ks4Var2 = ir4Var.d;
        ks4Var2.H = false;
        ks4Var2.I = false;
        ks4Var2.O.g = false;
        ks4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.I();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(u()));
        ks4 ks4Var = ((ir4) this.K.b).d;
        ks4Var.I = true;
        ks4Var.O.g = true;
        ks4Var.u(4);
        this.L.e(b66.ON_STOP);
    }

    public final ks4 u() {
        return ((ir4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        kr4 kr4Var = (kr4) ((ir4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return kr4Var == null ? super.onCreateView(view, str, context, attributeSet) : kr4Var;
    }
}
