package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public class ch3 extends jq4 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler l0;
    public boolean u0;
    public Dialog w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public final p1 m0 = new p1(this, (byte) 20);
    public final zg3 n0 = new zg3(this);
    public final ah3 o0 = new ah3(this, (byte) 0);
    public int p0 = 0;
    public int q0 = 0;
    public boolean r0 = true;
    public boolean s0 = true;
    public int t0 = -1;
    public final rk6 v0 = new rk6(this, (byte) 25);
    public boolean A0 = false;

    @Override
    public final void B() {
        this.V = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            this.x0 = true;
            dialog.setOnDismissListener(null);
            this.w0.dismiss();
            if (!this.y0) {
                onDismiss(this.w0);
            }
            this.w0 = null;
            this.A0 = false;
        }
    }

    @Override
    public final void C() {
        this.V = true;
        if (!this.z0 && !this.y0) {
            this.y0 = true;
        }
        this.f0.h(this.v0);
    }

    @Override
    public final android.view.LayoutInflater D(android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch3.D(android.os.Bundle):android.view.LayoutInflater");
    }

    @Override
    public final void G(Bundle bundle) {
        Dialog dialog = this.w0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.p0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.q0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.r0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.s0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.t0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override
    public final void H() {
        this.V = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            this.x0 = false;
            dialog.show();
            View decorView = this.w0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(2131296731, this);
            decorView.setTag(2131296734, this);
            decorView.setTag(2131296733, this);
        }
    }

    @Override
    public void I() {
        this.V = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override
    public final void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.J(layoutInflater, viewGroup, bundle);
        if (this.w0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.w0.onRestoreInstanceState(bundle2);
        }
    }

    public final void O(boolean z) {
        if (this.y0) {
            return;
        }
        this.y0 = true;
        this.z0 = false;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.w0.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.l0.getLooper()) {
                    onDismiss(this.w0);
                } else {
                    this.l0.post(this.m0);
                }
            }
        }
        this.x0 = true;
        if (this.t0 >= 0) {
            mr4 p = p();
            int i = this.t0;
            if (i >= 0) {
                p.y(new kr4(p, i), true);
                this.t0 = -1;
                return;
            }
            no5.i(mk9.k(i, "Bad id: "));
            return;
        }
        ke0 ke0Var = new ke0(p());
        ke0Var.o = true;
        ke0Var.h(this);
        ke0Var.e(true, true);
    }

    public Dialog P() {
        if (mr4.K(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new xr2(K(), this.q0);
    }

    @Override
    public final oqe h() {
        return new bh3(this, new bh3(this));
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.x0) {
            if (mr4.K(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            O(true);
        }
    }

    @Override
    public final void w() {
        this.V = true;
    }

    @Override
    public final void y(Context context) {
        Object obj;
        super.y(context);
        vl7 vl7Var = this.f0;
        vl7Var.getClass();
        vl7.a("observeForever");
        rk6 rk6Var = this.v0;
        rb6 rb6Var = new rb6(vl7Var, rk6Var);
        hv9 hv9Var = vl7Var.b;
        ev9 h = hv9Var.h(rk6Var);
        if (h != null) {
            obj = h.b;
        } else {
            ev9 ev9Var = new ev9(rk6Var, rb6Var);
            hv9Var.d++;
            ev9 ev9Var2 = hv9Var.b;
            if (ev9Var2 == null) {
                hv9Var.a = ev9Var;
                hv9Var.b = ev9Var;
            } else {
                ev9Var2.c = ev9Var;
                ev9Var.d = ev9Var2;
                hv9Var.b = ev9Var;
            }
            obj = null;
        }
        rb6 rb6Var2 = (rb6) obj;
        if (!(rb6Var2 instanceof qb6)) {
            if (rb6Var2 == null) {
                rb6Var.a(true);
            }
            if (!this.z0) {
                this.y0 = false;
                return;
            }
            return;
        }
        no5.i("Cannot add the same observer with different lifecycles");
    }

    @Override
    public void z(Bundle bundle) {
        boolean z;
        super.z(bundle);
        this.l0 = new Handler();
        if (this.P == 0) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = z;
        if (bundle != null) {
            this.p0 = bundle.getInt("android:style", 0);
            this.q0 = bundle.getInt("android:theme", 0);
            this.r0 = bundle.getBoolean("android:cancelable", true);
            this.s0 = bundle.getBoolean("android:showsDialog", this.s0);
            this.t0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override
    public void onCancel(DialogInterface dialogInterface) {
    }
}
