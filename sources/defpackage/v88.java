package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class v88 implements bt5 {
    public final t98 a;

    public v88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override
    public final void F(uq6 uq6Var, nic nicVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        t98 t98Var = this.a;
        TL_stories.StoryItem storyItem = t98Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = t98Var.r1;
            if (uq6Var.b) {
                accountInstance3 = t98Var.getAccountInstance();
                String str = uq6Var.I;
                long j2 = t98Var.r1;
                ArrayList arrayList = uq6Var.n;
                kba.a0(uq6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, nicVar, uq6Var.a, str, null, arrayList, null, storyItem, z, false, uq6Var.M);
            } else if (uq6Var.h != null) {
                accountInstance2 = t98Var.getAccountInstance();
                kba.Y(accountInstance2, uq6Var.h, uq6Var.c, null, t98Var.r1, null, null, null, uq6Var.n, uq6Var.r, null, uq6Var.x, null, nicVar, z, i, false, uq6Var.a, null, 0L, j, 0L, null);
            } else if (uq6Var.I != null) {
                accountInstance = t98Var.getAccountInstance();
                kba.Y(accountInstance, uq6Var.I, uq6Var.c, null, t98Var.r1, null, null, null, uq6Var.n, uq6Var.r, null, uq6Var.x, null, nicVar, z, i, false, uq6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            t98Var.a0(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.p2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return hl.X(this.a.getContext());
    }

    @Override
    public final boolean x() {
        return false;
    }
}
