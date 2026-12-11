package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class rs4 extends os2 {
    public boolean M;
    public boolean N;
    public final no6 K = new no6(new qs4(this));
    public final b96 L = new b96(this);
    public boolean O = true;

    public rs4() {
        ((np) this.e.d).f("android:support:lifecycle", new gs2(this, (byte) 1));
        o(new tv2(this) {
            public final rs4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                rs4 rs4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        rs4Var.K.Q0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        rs4Var.K.Q0();
                        return;
                }
            }
        });
        this.F.add(new tv2(this) {
            public final rs4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                rs4 rs4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        rs4Var.K.Q0();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        rs4Var.K.Q0();
                        return;
                }
            }
        });
        hs2 hs2Var = new hs2(this, (byte) 1);
        wy2 wy2Var = this.b;
        wy2Var.getClass();
        if (((os2) wy2Var.c) != null) {
            hs2Var.a();
        }
        ((CopyOnWriteArraySet) wy2Var.b).add(hs2Var);
    }

    public static boolean v(st4 st4Var) {
        rs4 rs4Var;
        boolean z = false;
        for (os4 os4Var : st4Var.c.D()) {
            if (os4Var != null) {
                qs4 qs4Var = os4Var.L;
                if (qs4Var == null) {
                    rs4Var = null;
                } else {
                    rs4Var = qs4Var.e;
                }
                if (rs4Var != null) {
                    z |= v(os4Var.l());
                }
                if (os4Var.e0.b.compareTo(q86.d) >= 0) {
                    b96 b96Var = os4Var.e0;
                    b96Var.d("setCurrentState");
                    b96Var.f(q86.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.Q0();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(p86.ON_CREATE);
        tt4 tt4Var = ((qs4) this.K.a).d;
        tt4Var.H = false;
        tt4Var.I = false;
        tt4Var.O.g = false;
        tt4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ss4 ss4Var = (ss4) ((qs4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        if (ss4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return ss4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((qs4) this.K.a).d.l();
        this.L.e(p86.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((qs4) this.K.a).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((qs4) this.K.a).d.u(5);
        this.L.e(p86.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(p86.ON_RESUME);
        tt4 tt4Var = ((qs4) this.K.a).d;
        tt4Var.H = false;
        tt4Var.I = false;
        tt4Var.O.g = false;
        tt4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.Q0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        no6 no6Var = this.K;
        no6Var.Q0();
        super.onResume();
        this.N = true;
        ((qs4) no6Var.a).d.A(true);
    }

    @Override
    public void onStart() {
        no6 no6Var = this.K;
        no6Var.Q0();
        qs4 qs4Var = (qs4) no6Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            tt4 tt4Var = qs4Var.d;
            tt4Var.H = false;
            tt4Var.I = false;
            tt4Var.O.g = false;
            tt4Var.u(4);
        }
        qs4Var.d.A(true);
        this.L.e(p86.ON_START);
        tt4 tt4Var2 = qs4Var.d;
        tt4Var2.H = false;
        tt4Var2.I = false;
        tt4Var2.O.g = false;
        tt4Var2.u(5);
    }

    @Override
    public final void onStateNotSaved() {
        this.K.Q0();
    }

    @Override
    public void onStop() {
        super.onStop();
        this.O = true;
        do {
        } while (v(s()));
        tt4 tt4Var = ((qs4) this.K.a).d;
        tt4Var.I = true;
        tt4Var.O.g = true;
        tt4Var.u(4);
        this.L.e(p86.ON_STOP);
    }

    public final tt4 s() {
        return ((qs4) this.K.a).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ss4 ss4Var = (ss4) ((qs4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return ss4Var == null ? super.onCreateView(view, str, context, attributeSet) : ss4Var;
    }
}
