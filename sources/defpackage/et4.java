package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class et4 extends at2 {
    public boolean M;
    public boolean N;
    public final t64 K = new t64(new dt4(this));
    public final x96 L = new x96(this);
    public boolean O = true;

    public et4() {
        ((op) this.e.d).f("android:support:lifecycle", new ss2(this, (byte) 1));
        o(new fw2(this) {
            public final et4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                et4 et4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        et4Var.K.m0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        et4Var.K.m0();
                        return;
                }
            }
        });
        this.F.add(new fw2(this) {
            public final et4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                et4 et4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        et4Var.K.m0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        et4Var.K.m0();
                        return;
                }
            }
        });
        ts2 ts2Var = new ts2(this, (byte) 1);
        jz2 jz2Var = this.b;
        jz2Var.getClass();
        if (((at2) jz2Var.c) != null) {
            ts2Var.a();
        }
        ((CopyOnWriteArraySet) jz2Var.b).add(ts2Var);
    }

    public static boolean v(fu4 fu4Var) {
        et4 et4Var;
        boolean z = false;
        for (bt4 bt4Var : fu4Var.c.D()) {
            if (bt4Var != null) {
                dt4 dt4Var = bt4Var.L;
                if (dt4Var == null) {
                    et4Var = null;
                } else {
                    et4Var = dt4Var.e;
                }
                if (et4Var != null) {
                    z |= v(bt4Var.l());
                }
                if (bt4Var.e0.b.compareTo(m96.d) >= 0) {
                    x96 x96Var = bt4Var.e0;
                    x96Var.d("setCurrentState");
                    x96Var.f(m96.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.et4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.m0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(l96.ON_CREATE);
        gu4 gu4Var = ((dt4) this.K.a).d;
        gu4Var.H = false;
        gu4Var.I = false;
        gu4Var.O.g = false;
        gu4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ft4 ft4Var = (ft4) ((dt4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        if (ft4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return ft4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((dt4) this.K.a).d.l();
        this.L.e(l96.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((dt4) this.K.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((dt4) this.K.a).d.u(5);
        this.L.e(l96.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(l96.ON_RESUME);
        gu4 gu4Var = ((dt4) this.K.a).d;
        gu4Var.H = false;
        gu4Var.I = false;
        gu4Var.O.g = false;
        gu4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.m0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        t64 t64Var = this.K;
        t64Var.m0();
        super.onResume();
        this.N = true;
        ((dt4) t64Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        t64 t64Var = this.K;
        t64Var.m0();
        dt4 dt4Var = (dt4) t64Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            gu4 gu4Var = dt4Var.d;
            gu4Var.H = false;
            gu4Var.I = false;
            gu4Var.O.g = false;
            gu4Var.u(4);
        }
        dt4Var.d.A(true);
        this.L.e(l96.ON_START);
        gu4 gu4Var2 = dt4Var.d;
        gu4Var2.H = false;
        gu4Var2.I = false;
        gu4Var2.O.g = false;
        gu4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.m0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(t()));
        gu4 gu4Var = ((dt4) this.K.a).d;
        gu4Var.I = true;
        gu4Var.O.g = true;
        gu4Var.u(4);
        this.L.e(l96.ON_STOP);
    }

    public final gu4 t() {
        return ((dt4) this.K.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ft4 ft4Var = (ft4) ((dt4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return ft4Var == null ? super.onCreateView(view, str, context, attributeSet) : ft4Var;
    }
}
