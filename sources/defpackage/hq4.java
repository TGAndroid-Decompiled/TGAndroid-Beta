package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class hq4 extends yq2 {
    public boolean M;
    public boolean N;
    public final e44 K = new e44(new gq4(this), (byte) 3);
    public final m46 L = new m46(this);
    public boolean O = true;

    public hq4() {
        ((oo) this.e.d).f("android:support:lifecycle", new qq2(this, (byte) 1));
        o(new yt2(this) {
            public final hq4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hq4 hq4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        hq4Var.K.M();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        hq4Var.K.M();
                        return;
                }
            }
        });
        this.F.add(new yt2(this) {
            public final hq4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                hq4 hq4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        hq4Var.K.M();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        hq4Var.K.M();
                        return;
                }
            }
        });
        rq2 rq2Var = new rq2(this, (byte) 1);
        bx2 bx2Var = this.b;
        bx2Var.getClass();
        if (((yq2) bx2Var.c) != null) {
            rq2Var.a();
        }
        ((CopyOnWriteArraySet) bx2Var.b).add(rq2Var);
    }

    public static boolean v(hr4 hr4Var) {
        hq4 hq4Var;
        boolean z = false;
        for (eq4 eq4Var : hr4Var.c.u()) {
            if (eq4Var != null) {
                gq4 gq4Var = eq4Var.L;
                if (gq4Var == null) {
                    hq4Var = null;
                } else {
                    hq4Var = gq4Var.e;
                }
                if (hq4Var != null) {
                    z |= v(eq4Var.l());
                }
                if (eq4Var.e0.b.compareTo(b46.d) >= 0) {
                    m46 m46Var = eq4Var.e0;
                    m46Var.d("setCurrentState");
                    m46Var.f(b46.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.M();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(a46.ON_CREATE);
        ir4 ir4Var = ((gq4) this.K.b).d;
        ir4Var.H = false;
        ir4Var.I = false;
        ir4Var.O.g = false;
        ir4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        iq4 iq4Var = (iq4) ((gq4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (iq4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return iq4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((gq4) this.K.b).d.l();
        this.L.e(a46.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gq4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((gq4) this.K.b).d.u(5);
        this.L.e(a46.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(a46.ON_RESUME);
        ir4 ir4Var = ((gq4) this.K.b).d;
        ir4Var.H = false;
        ir4Var.I = false;
        ir4Var.O.g = false;
        ir4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.M();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        e44 e44Var = this.K;
        e44Var.M();
        super.onResume();
        this.N = true;
        ((gq4) e44Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        e44 e44Var = this.K;
        e44Var.M();
        gq4 gq4Var = (gq4) e44Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ir4 ir4Var = gq4Var.d;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(4);
        }
        gq4Var.d.A(true);
        this.L.e(a46.ON_START);
        ir4 ir4Var2 = gq4Var.d;
        ir4Var2.H = false;
        ir4Var2.I = false;
        ir4Var2.O.g = false;
        ir4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.M();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(u()));
        ir4 ir4Var = ((gq4) this.K.b).d;
        ir4Var.I = true;
        ir4Var.O.g = true;
        ir4Var.u(4);
        this.L.e(a46.ON_STOP);
    }

    public final ir4 u() {
        return ((gq4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        iq4 iq4Var = (iq4) ((gq4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return iq4Var == null ? super.onCreateView(view, str, context, attributeSet) : iq4Var;
    }
}
