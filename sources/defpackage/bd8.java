package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class bd8 implements jw5 {
    public final zd8 a;

    public bd8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final void H(vt6 vt6Var, wmc wmcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        zd8 zd8Var = this.a;
        TL_stories.StoryItem storyItem = zd8Var.o1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = zd8Var.b1;
            if (vt6Var.b) {
                accountInstance3 = zd8Var.getAccountInstance();
                String str = vt6Var.I;
                long j2 = zd8Var.b1;
                ArrayList arrayList = vt6Var.n;
                ifa.a0(vt6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, wmcVar, vt6Var.a, str, null, arrayList, null, storyItem, z, false, vt6Var.M);
            } else if (vt6Var.h != null) {
                accountInstance2 = zd8Var.getAccountInstance();
                ifa.Y(accountInstance2, vt6Var.h, vt6Var.c, null, zd8Var.b1, null, null, null, vt6Var.n, vt6Var.r, null, vt6Var.x, null, wmcVar, z, i, false, vt6Var.a, null, 0L, j, 0L, null);
            } else if (vt6Var.I != null) {
                accountInstance = zd8Var.getAccountInstance();
                ifa.Y(accountInstance, vt6Var.I, vt6Var.c, null, zd8Var.b1, null, null, null, vt6Var.n, vt6Var.r, null, vt6Var.x, null, wmcVar, z, i, false, vt6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            zd8Var.U(z3);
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
        return am.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }
}
