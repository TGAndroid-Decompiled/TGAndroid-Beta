package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class kd8 implements lw5 {
    public final ie8 a;

    public kd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override
    public final void I(hu6 hu6Var, gnc gncVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ie8 ie8Var = this.a;
        TL_stories.StoryItem storyItem = ie8Var.o1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ie8Var.b1;
            if (hu6Var.b) {
                accountInstance3 = ie8Var.getAccountInstance();
                String str = hu6Var.I;
                long j2 = ie8Var.b1;
                ArrayList arrayList = hu6Var.n;
                qfa.a0(hu6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, gncVar, hu6Var.a, str, null, arrayList, null, storyItem, z, false, hu6Var.M);
            } else if (hu6Var.h != null) {
                accountInstance2 = ie8Var.getAccountInstance();
                qfa.Y(accountInstance2, hu6Var.h, hu6Var.c, null, ie8Var.b1, null, null, null, hu6Var.n, hu6Var.r, null, hu6Var.x, null, gncVar, z, i, false, hu6Var.a, null, 0L, j, 0L, null);
            } else if (hu6Var.I != null) {
                accountInstance = ie8Var.getAccountInstance();
                qfa.Y(accountInstance, hu6Var.I, hu6Var.c, null, ie8Var.b1, null, null, null, hu6Var.n, hu6Var.r, null, hu6Var.x, null, gncVar, z, i, false, hu6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ie8Var.U(z3);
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
        return bm.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }
}
