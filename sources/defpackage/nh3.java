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
public class nh3 extends mr4 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public Handler o0;
    public boolean x0;
    public Dialog z0;
    public final o1 p0 = new o1(this, (byte) 24);
    public final jh3 q0 = new jh3(this);
    public final kh3 r0 = new kh3(this, (byte) 0);
    public int s0 = 0;
    public int t0 = 0;
    public boolean u0 = true;
    public boolean v0 = true;
    public int w0 = -1;
    public final lh3 y0 = new lh3(this, (byte) 0);
    public boolean D0 = false;

    @Override
    public final void B() {
        this.Y = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = true;
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!this.B0) {
                onDismiss(this.z0);
            }
            this.z0 = null;
            this.D0 = false;
        }
    }

    @Override
    public final void C() {
        this.Y = true;
        if (!this.C0 && !this.B0) {
            this.B0 = true;
        }
        this.i0.h(this.y0);
    }

    @Override
    public final android.view.LayoutInflater D(android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh3.D(android.os.Bundle):android.view.LayoutInflater");
    }

    @Override
    public final void G(Bundle bundle) {
        Dialog dialog = this.z0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.s0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.t0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.u0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.v0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.w0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override
    public final void H() {
        this.Y = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = false;
            dialog.show();
            View decorView = this.z0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(2131296731, this);
            decorView.setTag(2131296734, this);
            decorView.setTag(2131296733, this);
        }
    }

    @Override
    public void I() {
        this.Y = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override
    public final void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.J(layoutInflater, viewGroup, bundle);
        if (this.z0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.z0.onRestoreInstanceState(bundle2);
        }
    }

    public final void O(boolean z) {
        if (this.B0) {
            return;
        }
        this.B0 = true;
        this.C0 = false;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.o0.getLooper()) {
                    onDismiss(this.z0);
                } else {
                    this.o0.post(this.p0);
                }
            }
        }
        this.A0 = true;
        if (this.w0 >= 0) {
            os4 p = p();
            int i = this.w0;
            if (i >= 0) {
                p.y(new ms4(p, i), true);
                this.w0 = -1;
                return;
            }
            qf6.j(loa.k(i, "Bad id: "));
            return;
        }
        df0 df0Var = new df0(p());
        df0Var.o = true;
        df0Var.h(this);
        df0Var.e(true, true);
    }

    public Dialog P() {
        if (os4.K(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new yq2(K(), this.t0);
    }

    @Override
    public final cyh h() {
        return new mh3(this, new mh3(this));
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.A0) {
            if (os4.K(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            O(true);
        }
    }

    @Override
    public final void w() {
        this.Y = true;
    }

    @Override
    public final void y(Context context) {
        Object obj;
        super.y(context);
        hn7 hn7Var = this.i0;
        hn7Var.getClass();
        hn7.a("observeForever");
        lh3 lh3Var = this.y0;
        dd6 dd6Var = new dd6(hn7Var, lh3Var);
        mw9 mw9Var = hn7Var.b;
        jw9 c = mw9Var.c(lh3Var);
        if (c != null) {
            obj = c.b;
        } else {
            jw9 jw9Var = new jw9(lh3Var, dd6Var);
            mw9Var.d++;
            jw9 jw9Var2 = mw9Var.b;
            if (jw9Var2 == null) {
                mw9Var.a = jw9Var;
                mw9Var.b = jw9Var;
            } else {
                jw9Var2.c = jw9Var;
                jw9Var.d = jw9Var2;
                mw9Var.b = jw9Var;
            }
            obj = null;
        }
        dd6 dd6Var2 = (dd6) obj;
        if (!(dd6Var2 instanceof cd6)) {
            if (dd6Var2 == null) {
                dd6Var.a(true);
            }
            if (!this.C0) {
                this.B0 = false;
                return;
            }
            return;
        }
        qf6.j("Cannot add the same observer with different lifecycles");
    }

    @Override
    public void z(Bundle bundle) {
        boolean z;
        super.z(bundle);
        this.o0 = new Handler();
        if (this.S == 0) {
            z = true;
        } else {
            z = false;
        }
        this.v0 = z;
        if (bundle != null) {
            this.s0 = bundle.getInt("android:style", 0);
            this.t0 = bundle.getInt("android:theme", 0);
            this.u0 = bundle.getBoolean("android:cancelable", true);
            this.v0 = bundle.getBoolean("android:showsDialog", this.v0);
            this.w0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
