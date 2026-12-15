package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class ge8 implements hx5 {
    public final ef8 a;

    public ge8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override
    public final void I(tu6 tu6Var, xoc xocVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ef8 ef8Var = this.a;
        TL_stories.StoryItem storyItem = ef8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ef8Var.c1;
            if (tu6Var.b) {
                accountInstance3 = ef8Var.getAccountInstance();
                String str = tu6Var.I;
                long j2 = ef8Var.c1;
                ArrayList arrayList = tu6Var.n;
                qga.a0(tu6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, xocVar, tu6Var.a, str, null, arrayList, null, storyItem, z, false, tu6Var.M);
            } else if (tu6Var.h != null) {
                accountInstance2 = ef8Var.getAccountInstance();
                qga.Y(accountInstance2, tu6Var.h, tu6Var.c, null, ef8Var.c1, null, null, null, tu6Var.n, tu6Var.r, null, tu6Var.x, null, xocVar, z, i, false, tu6Var.a, null, 0L, j, 0L, null);
            } else if (tu6Var.I != null) {
                accountInstance = ef8Var.getAccountInstance();
                qga.Y(accountInstance, tu6Var.I, tu6Var.c, null, ef8Var.c1, null, null, null, tu6Var.n, tu6Var.r, null, tu6Var.x, null, xocVar, z, i, false, tu6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ef8Var.U(z3);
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
