package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class fc8 implements hv5 {
    public final dd8 a;

    public fc8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override
    public final void H(ct6 ct6Var, lmc lmcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        dd8 dd8Var = this.a;
        TL_stories.StoryItem storyItem = dd8Var.o1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = dd8Var.b1;
            if (ct6Var.b) {
                accountInstance3 = dd8Var.getAccountInstance();
                String str = ct6Var.I;
                long j2 = dd8Var.b1;
                ArrayList arrayList = ct6Var.n;
                vea.a0(ct6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, lmcVar, ct6Var.a, str, null, arrayList, null, storyItem, z, false, ct6Var.M);
            } else if (ct6Var.h != null) {
                accountInstance2 = dd8Var.getAccountInstance();
                vea.Y(accountInstance2, ct6Var.h, ct6Var.c, null, dd8Var.b1, null, null, null, ct6Var.n, ct6Var.r, null, ct6Var.x, null, lmcVar, z, i, false, ct6Var.a, null, 0L, j, 0L, null);
            } else if (ct6Var.I != null) {
                accountInstance = dd8Var.getAccountInstance();
                vea.Y(accountInstance, ct6Var.I, ct6Var.c, null, dd8Var.b1, null, null, null, ct6Var.n, ct6Var.r, null, ct6Var.x, null, lmcVar, z, i, false, ct6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            dd8Var.U(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.Z1;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return ul.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }
}
