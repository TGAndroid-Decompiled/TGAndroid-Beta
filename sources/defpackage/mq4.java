package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.util.concurrent.CopyOnWriteArraySet;
public abstract class mq4 extends zq2 {
    public boolean M;
    public boolean N;
    public final h44 K = new h44(new lq4(this), (byte) 4);
    public final p56 L = new p56(this);
    public boolean O = true;

    public mq4() {
        ((oo) this.e.d).f("android:support:lifecycle", new rq2(this, (byte) 1));
        o(new yt2(this) {
            public final mq4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                mq4 mq4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        mq4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        mq4Var.K.P();
                        return;
                }
            }
        });
        this.F.add(new yt2(this) {
            public final mq4 b;

            {
                this.b = this;
            }

            @Override
            public final void accept(Object obj) {
                byte b = r2;
                mq4 mq4Var = this.b;
                switch (b) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        mq4Var.K.P();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        mq4Var.K.P();
                        return;
                }
            }
        });
        sq2 sq2Var = new sq2(this, (byte) 1);
        dx2 dx2Var = this.b;
        dx2Var.getClass();
        if (((zq2) dx2Var.c) != null) {
            sq2Var.a();
        }
        ((CopyOnWriteArraySet) dx2Var.b).add(sq2Var);
    }

    public static boolean v(mr4 mr4Var) {
        mq4 mq4Var;
        boolean z = false;
        for (jq4 jq4Var : mr4Var.c.u()) {
            if (jq4Var != null) {
                lq4 lq4Var = jq4Var.L;
                if (lq4Var == null) {
                    mq4Var = null;
                } else {
                    mq4Var = lq4Var.e;
                }
                if (mq4Var != null) {
                    z |= v(jq4Var.l());
                }
                if (jq4Var.e0.b.compareTo(e56.d) >= 0) {
                    p56 p56Var = jq4Var.e0;
                    p56Var.d("setCurrentState");
                    p56Var.f(e56.c);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq4.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(d56.ON_CREATE);
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(1);
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        nq4 nq4Var = (nq4) ((lq4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        if (nq4Var == null) {
            return super.onCreateView(str, context, attributeSet);
        }
        return nq4Var;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((lq4) this.K.b).d.l();
        this.L.e(d56.ON_DESTROY);
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((lq4) this.K.b).d.j();
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        this.N = false;
        ((lq4) this.K.b).d.u(5);
        this.L.e(d56.ON_PAUSE);
    }

    @Override
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(d56.ON_RESUME);
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(7);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.P();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override
    public void onResume() {
        h44 h44Var = this.K;
        h44Var.P();
        super.onResume();
        this.N = true;
        ((lq4) h44Var.b).d.A(true);
    }

    @Override
    public void onStart() {
        h44 h44Var = this.K;
        h44Var.P();
        lq4 lq4Var = (lq4) h44Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            nr4 nr4Var = lq4Var.d;
            nr4Var.H = false;
            nr4Var.I = false;
            nr4Var.O.g = false;
            nr4Var.u(4);
        }
        lq4Var.d.A(true);
        this.L.e(d56.ON_START);
        nr4 nr4Var2 = lq4Var.d;
        nr4Var2.H = false;
        nr4Var2.I = false;
        nr4Var2.O.g = false;
        nr4Var2.u(5);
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
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.I = true;
        nr4Var.O.g = true;
        nr4Var.u(4);
        this.L.e(d56.ON_STOP);
    }

    public final nr4 u() {
        return ((lq4) this.K.b).d;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        nq4 nq4Var = (nq4) ((lq4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return nq4Var == null ? super.onCreateView(view, str, context, attributeSet) : nq4Var;
    }
}
