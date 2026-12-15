package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class he8 implements ix5 {
    public final ff8 a;

    public he8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override
    public final void I(uu6 uu6Var, zoc zocVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ff8 ff8Var = this.a;
        TL_stories.StoryItem storyItem = ff8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ff8Var.c1;
            if (uu6Var.b) {
                accountInstance3 = ff8Var.getAccountInstance();
                String str = uu6Var.I;
                long j2 = ff8Var.c1;
                ArrayList arrayList = uu6Var.n;
                rga.a0(uu6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, zocVar, uu6Var.a, str, null, arrayList, null, storyItem, z, false, uu6Var.M);
            } else if (uu6Var.h != null) {
                accountInstance2 = ff8Var.getAccountInstance();
                rga.Y(accountInstance2, uu6Var.h, uu6Var.c, null, ff8Var.c1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, zocVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
            } else if (uu6Var.I != null) {
                accountInstance = ff8Var.getAccountInstance();
                rga.Y(accountInstance, uu6Var.I, uu6Var.c, null, ff8Var.c1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, zocVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ff8Var.U(z3);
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
