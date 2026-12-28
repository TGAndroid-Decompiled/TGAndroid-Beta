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
public class cj3 extends zt4 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public Handler o0;
    public boolean x0;
    public Dialog z0;
    public final o1 p0 = new o1(this, (byte) 24);
    public final zi3 q0 = new zi3(this);
    public final aj3 r0 = new aj3(this, (byte) 0);
    public int s0 = 0;
    public int t0 = 0;
    public boolean u0 = true;
    public boolean v0 = true;
    public int w0 = -1;
    public final yd3 y0 = new yd3(this, (byte) 2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj3.D(android.os.Bundle):android.view.LayoutInflater");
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
            bv4 p = p();
            int i = this.w0;
            if (i >= 0) {
                p.y(new zu4(p, i), true);
                this.w0 = -1;
                return;
            }
            ji6.l(emb.j(i, "Bad id: "));
            return;
        }
        jf0 jf0Var = new jf0(p());
        jf0Var.o = true;
        jf0Var.h(this);
        jf0Var.e(true, true);
    }

    public Dialog P() {
        if (bv4.K(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new ns2(K(), this.t0);
    }

    @Override
    public final amh h() {
        return new bj3(this, new bj3(this));
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.A0) {
            if (bv4.K(3)) {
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
        hq7 hq7Var = this.i0;
        hq7Var.getClass();
        hq7.a("observeForever");
        yd3 yd3Var = this.y0;
        ng6 ng6Var = new ng6(hq7Var, yd3Var);
        r0a r0aVar = hq7Var.b;
        o0a c = r0aVar.c(yd3Var);
        if (c != null) {
            obj = c.b;
        } else {
            o0a o0aVar = new o0a(yd3Var, ng6Var);
            r0aVar.d++;
            o0a o0aVar2 = r0aVar.b;
            if (o0aVar2 == null) {
                r0aVar.a = o0aVar;
                r0aVar.b = o0aVar;
            } else {
                o0aVar2.c = o0aVar;
                o0aVar.d = o0aVar2;
                r0aVar.b = o0aVar;
            }
            obj = null;
        }
        ng6 ng6Var2 = (ng6) obj;
        if (!(ng6Var2 instanceof mg6)) {
            if (ng6Var2 == null) {
                ng6Var.a(true);
            }
            if (!this.C0) {
                this.B0 = false;
                return;
            }
            return;
        }
        ji6.l("Cannot add the same observer with different lifecycles");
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

    @Override
    public void onCancel(DialogInterface dialogInterface) {
    }
}
