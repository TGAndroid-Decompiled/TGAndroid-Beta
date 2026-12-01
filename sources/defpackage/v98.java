package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class v98 implements yt5 {
    public final ua8 a;

    public v98(ua8 ua8Var) {
        this.a = ua8Var;
    }

    @Override
    public final void G(rr6 rr6Var, pjc pjcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ua8 ua8Var = this.a;
        TL_stories.StoryItem storyItem = ua8Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ua8Var.r1;
            if (rr6Var.b) {
                accountInstance3 = ua8Var.getAccountInstance();
                String str = rr6Var.I;
                long j2 = ua8Var.r1;
                ArrayList arrayList = rr6Var.n;
                kca.a0(rr6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, pjcVar, rr6Var.a, str, null, arrayList, null, storyItem, z, false, rr6Var.M);
            } else if (rr6Var.h != null) {
                accountInstance2 = ua8Var.getAccountInstance();
                kca.Y(accountInstance2, rr6Var.h, rr6Var.c, null, ua8Var.r1, null, null, null, rr6Var.n, rr6Var.r, null, rr6Var.x, null, pjcVar, z, i, false, rr6Var.a, null, 0L, j, 0L, null);
            } else if (rr6Var.I != null) {
                accountInstance = ua8Var.getAccountInstance();
                kca.Y(accountInstance, rr6Var.I, rr6Var.c, null, ua8Var.r1, null, null, null, rr6Var.n, rr6Var.r, null, rr6Var.x, null, pjcVar, z, i, false, rr6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ua8Var.a0(z3);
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
        return gl.X(this.a.getContext());
    }

    @Override
    public final boolean y() {
        return false;
    }
}
