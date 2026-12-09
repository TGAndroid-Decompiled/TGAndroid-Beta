package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class ts4 extends ps2 {
    public boolean M;
    public boolean N;
    public final a55 K = new a55(new ss4(this), (byte) 29);
    public final d96 L = new d96(this);
    public boolean O = true;

    public ts4() {
        ((np) this.e.d).f("android:support:lifecycle", new hs2(this, (byte) 1));
        o(new vv2(this) {
            public final ts4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ts4 ts4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ts4Var.K.O0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ts4Var.K.O0();
                        return;
                }
            }
        });
        this.F.add(new vv2(this) {
            public final ts4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                ts4 ts4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        ts4Var.K.O0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        ts4Var.K.O0();
                        return;
                }
            }
        });
        is2 is2Var = new is2(this, (byte) 1);
        zy2 zy2Var = this.b;
        zy2Var.getClass();
        if (((ps2) zy2Var.c) != null) {
            is2Var.a();
        }
        ((CopyOnWriteArraySet) zy2Var.b).add(is2Var);
    }

    public static boolean v(ut4 ut4Var) {
        ts4 ts4Var;
        boolean z = false;
        for (qs4 qs4Var : ut4Var.c.D()) {
            if (qs4Var != null) {
                ss4 ss4Var = qs4Var.L;
                if (ss4Var == null) {
                    ts4Var = null;
                } else {
                    ts4Var = ss4Var.e;
                }
                if (ts4Var != null) {
                    z |= v(qs4Var.l());
                }
                if (qs4Var.e0.b.compareTo(s86.d) >= 0) {
                    d96 d96Var = qs4Var.e0;
                    d96Var.d("setCurrentState");
                    d96Var.f(s86.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.O0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(r86.ON_CREATE);
        vt4 vt4Var = ((ss4) this.K.b).d;
        vt4Var.H = false;
        vt4Var.I = false;
        vt4Var.O.g = false;
        vt4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        us4 us4Var = (us4) ((ss4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (us4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return us4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((ss4) this.K.b).d.l();
        this.L.e(r86.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ss4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ss4) this.K.b).d.u(5);
        this.L.e(r86.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(r86.ON_RESUME);
        vt4 vt4Var = ((ss4) this.K.b).d;
        vt4Var.H = false;
        vt4Var.I = false;
        vt4Var.O.g = false;
        vt4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.O0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        a55 a55Var = this.K;
        a55Var.O0();
        super.onResume();
        this.N = true;
        ((ss4) a55Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        a55 a55Var = this.K;
        a55Var.O0();
        ss4 ss4Var = (ss4) a55Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            vt4 vt4Var = ss4Var.d;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(4);
        }
        ss4Var.d.A(true);
        this.L.e(r86.ON_START);
        vt4 vt4Var2 = ss4Var.d;
        vt4Var2.H = false;
        vt4Var2.I = false;
        vt4Var2.O.g = false;
        vt4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.O0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(t()));
        vt4 vt4Var = ((ss4) this.K.b).d;
        vt4Var.I = true;
        vt4Var.O.g = true;
        vt4Var.u(4);
        this.L.e(r86.ON_STOP);
    }

    public final vt4 t() {
        return ((ss4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        us4 us4Var = (us4) ((ss4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return us4Var == null ? super.onCreateView(view, str, context, attributeSet) : us4Var;
    }
}
