package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class de8 implements fx5 {
    public final bf8 a;

    public de8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final void I(qu6 qu6Var, qoc qocVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        bf8 bf8Var = this.a;
        TL_stories.StoryItem storyItem = bf8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = bf8Var.c1;
            if (qu6Var.b) {
                accountInstance3 = bf8Var.getAccountInstance();
                String str = qu6Var.I;
                long j2 = bf8Var.c1;
                ArrayList arrayList = qu6Var.n;
                nga.a0(qu6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, qocVar, qu6Var.a, str, null, arrayList, null, storyItem, z, false, qu6Var.M);
            } else if (qu6Var.h != null) {
                accountInstance2 = bf8Var.getAccountInstance();
                nga.Y(accountInstance2, qu6Var.h, qu6Var.c, null, bf8Var.c1, null, null, null, qu6Var.n, qu6Var.r, null, qu6Var.x, null, qocVar, z, i, false, qu6Var.a, null, 0L, j, 0L, null);
            } else if (qu6Var.I != null) {
                accountInstance = bf8Var.getAccountInstance();
                nga.Y(accountInstance, qu6Var.I, qu6Var.c, null, bf8Var.c1, null, null, null, qu6Var.n, qu6Var.r, null, qu6Var.x, null, qocVar, z, i, false, qu6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            bf8Var.U(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.a2;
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
