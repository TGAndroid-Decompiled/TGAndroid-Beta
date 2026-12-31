package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
public final class ab8 implements pu5 {
    public final xb8 a;

    public ab8(xb8 xb8Var) {
        this.a = xb8Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override
    public final void L(ds6 ds6Var, bmf bmfVar, boolean z, int i, boolean z2, long j) {
        l5 accountInstance;
        l5 accountInstance2;
        boolean z3;
        l5 accountInstance3;
        xb8 xb8Var = this.a;
        e0d e0dVar = xb8Var.s1.a;
        if (e0dVar != null && !(e0dVar instanceof h0d)) {
            e0dVar.dialogId = xb8Var.f1;
            if (ds6Var.b) {
                accountInstance3 = xb8Var.getAccountInstance();
                String str = ds6Var.I;
                long j2 = xb8Var.f1;
                ArrayList arrayList = ds6Var.n;
                hba.a0(ds6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, e0dVar, bmfVar, ds6Var.a, str, null, arrayList, null, z, false, ds6Var.M);
            } else if (ds6Var.h != null) {
                accountInstance2 = xb8Var.getAccountInstance();
                hba.Y(accountInstance2, ds6Var.h, ds6Var.c, null, xb8Var.f1, null, null, null, ds6Var.n, ds6Var.r, null, ds6Var.x, null, bmfVar, z, i, false, ds6Var.a, null, 0L, j, 0L, null);
            } else if (ds6Var.I != null) {
                accountInstance = xb8Var.getAccountInstance();
                hba.Y(accountInstance, ds6Var.I, ds6Var.c, null, xb8Var.f1, null, null, null, ds6Var.n, ds6Var.r, null, ds6Var.x, null, bmfVar, z, i, false, ds6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            xb8Var.U(z3);
        }
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final boolean U(int[] iArr) {
        return false;
    }

    @Override
    public final void a0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override
    public final float d() {
        return 0.0f;
    }

    @Override
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return pm.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void u(Bitmap bitmap) {
    }
}
