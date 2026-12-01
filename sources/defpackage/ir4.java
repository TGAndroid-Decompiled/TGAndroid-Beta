package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ir4 extends sr2 {
    public boolean M;
    public boolean N;
    public final li4 K = new li4(new hr4(this), (byte) 2);
    public final m66 L = new m66(this);
    public boolean O = true;

    public ir4() {
        ((no) this.e.d).f("android:support:lifecycle", new kr2(this, (byte) 1));
        o(new su2(this) {
            public final ir4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ir4 ir4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ir4Var.K.I();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ir4Var.K.I();
                        return;
                }
            }
        });
        this.F.add(new su2(this) {
            public final ir4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ir4 ir4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ir4Var.K.I();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ir4Var.K.I();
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

    public static boolean v(is4 is4Var) {
        ir4 ir4Var;
        boolean z = false;
        for (fr4 fr4Var : is4Var.c.r()) {
            if (fr4Var != null) {
                hr4 hr4Var = fr4Var.L;
                if (hr4Var == null) {
                    ir4Var = null;
                } else {
                    ir4Var = hr4Var.e;
                }
                if (ir4Var != null) {
                    z |= v(fr4Var.l());
                }
                if (fr4Var.e0.b.compareTo(b66.d) >= 0) {
                    m66 m66Var = fr4Var.e0;
                    m66Var.d("setCurrentState");
                    m66Var.f(b66.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.I();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(a66.ON_CREATE);
        js4 js4Var = ((hr4) this.K.b).d;
        js4Var.H = false;
        js4Var.I = false;
        js4Var.O.g = false;
        js4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        jr4 jr4Var = (jr4) ((hr4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (jr4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return jr4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((hr4) this.K.b).d.l();
        this.L.e(a66.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((hr4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((hr4) this.K.b).d.u(5);
        this.L.e(a66.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(a66.ON_RESUME);
        js4 js4Var = ((hr4) this.K.b).d;
        js4Var.H = false;
        js4Var.I = false;
        js4Var.O.g = false;
        js4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.I();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        li4 li4Var = this.K;
        li4Var.I();
        super.onResume();
        this.N = true;
        ((hr4) li4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        li4 li4Var = this.K;
        li4Var.I();
        hr4 hr4Var = (hr4) li4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            js4 js4Var = hr4Var.d;
            js4Var.H = false;
            js4Var.I = false;
            js4Var.O.g = false;
            js4Var.u(4);
        }
        hr4Var.d.A(true);
        this.L.e(a66.ON_START);
        js4 js4Var2 = hr4Var.d;
        js4Var2.H = false;
        js4Var2.I = false;
        js4Var2.O.g = false;
        js4Var2.u(5);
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
        js4 js4Var = ((hr4) this.K.b).d;
        js4Var.I = true;
        js4Var.O.g = true;
        js4Var.u(4);
        this.L.e(a66.ON_STOP);
    }

    public final js4 u() {
        return ((hr4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        jr4 jr4Var = (jr4) ((hr4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return jr4Var == null ? super.onCreateView(view, str, context, attributeSet) : jr4Var;
    }
}
