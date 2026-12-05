package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ls4 extends gs2 {
    public boolean M;
    public boolean N;
    public final qj4 K = new qj4(new ks4(this), (byte) 2);
    public final r76 L = new r76(this);
    public boolean O = true;

    public ls4() {
        ((bp) this.e.d).f("android:support:lifecycle", new yr2(this, (byte) 1));
        o(new lv2(this) {
            public final ls4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ls4 ls4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ls4Var.K.Q();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ls4Var.K.Q();
                        return;
                }
            }
        });
        this.F.add(new lv2(this) {
            public final ls4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ls4 ls4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ls4Var.K.Q();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ls4Var.K.Q();
                        return;
                }
            }
        });
        zr2 zr2Var = new zr2(this, (byte) 1);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((gs2) py2Var.c) != null) {
            zr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(zr2Var);
    }

    public static boolean v(lt4 lt4Var) {
        ls4 ls4Var;
        boolean z = false;
        for (is4 is4Var : lt4Var.c.u()) {
            if (is4Var != null) {
                ks4 ks4Var = is4Var.L;
                if (ks4Var == null) {
                    ls4Var = null;
                } else {
                    ls4Var = ks4Var.e;
                }
                if (ls4Var != null) {
                    z |= v(is4Var.l());
                }
                if (is4Var.e0.b.compareTo(g76.d) >= 0) {
                    r76 r76Var = is4Var.e0;
                    r76Var.d("setCurrentState");
                    r76Var.f(g76.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.Q();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(f76.ON_CREATE);
        mt4 mt4Var = ((ks4) this.K.b).d;
        mt4Var.H = false;
        mt4Var.I = false;
        mt4Var.O.g = false;
        mt4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ms4 ms4Var = (ms4) ((ks4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (ms4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return ms4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ks4) this.K.b).d.l();
        this.L.e(f76.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ks4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ks4) this.K.b).d.u(5);
        this.L.e(f76.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(f76.ON_RESUME);
        mt4 mt4Var = ((ks4) this.K.b).d;
        mt4Var.H = false;
        mt4Var.I = false;
        mt4Var.O.g = false;
        mt4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.Q();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        qj4 qj4Var = this.K;
        qj4Var.Q();
        super.onResume();
        this.N = true;
        ((ks4) qj4Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        qj4 qj4Var = this.K;
        qj4Var.Q();
        ks4 ks4Var = (ks4) qj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            mt4 mt4Var = ks4Var.d;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(4);
        }
        ks4Var.d.A(true);
        this.L.e(f76.ON_START);
        mt4 mt4Var2 = ks4Var.d;
        mt4Var2.H = false;
        mt4Var2.I = false;
        mt4Var2.O.g = false;
        mt4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.Q();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(u()));
        mt4 mt4Var = ((ks4) this.K.b).d;
        mt4Var.I = true;
        mt4Var.O.g = true;
        mt4Var.u(4);
        this.L.e(f76.ON_STOP);
    }

    public final mt4 u() {
        return ((ks4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ms4 ms4Var = (ms4) ((ks4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return ms4Var == null ? super.onCreateView(view, str, context, attributeSet) : ms4Var;
    }
}
