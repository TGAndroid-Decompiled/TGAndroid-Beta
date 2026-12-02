package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class pa8 implements tu5 {
    public final ob8 a;

    public pa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override
    public final void I(ls6 ls6Var, pkc pkcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ob8Var.v1;
            if (ls6Var.b) {
                accountInstance3 = ob8Var.getAccountInstance();
                String str = ls6Var.I;
                long j2 = ob8Var.v1;
                ArrayList arrayList = ls6Var.n;
                dda.a0(ls6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, pkcVar, ls6Var.a, str, null, arrayList, null, storyItem, z, false, ls6Var.M);
            } else if (ls6Var.h != null) {
                accountInstance2 = ob8Var.getAccountInstance();
                dda.Y(accountInstance2, ls6Var.h, ls6Var.c, null, ob8Var.v1, null, null, null, ls6Var.n, ls6Var.r, null, ls6Var.x, null, pkcVar, z, i, false, ls6Var.a, null, 0L, j, 0L, null);
            } else if (ls6Var.I != null) {
                accountInstance = ob8Var.getAccountInstance();
                dda.Y(accountInstance, ls6Var.I, ls6Var.c, null, ob8Var.v1, null, null, null, ls6Var.n, ls6Var.r, null, ls6Var.x, null, pkcVar, z, i, false, ls6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ob8Var.c0(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.t2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return ol.X(this.a.getContext());
    }

    @Override
    public final boolean y() {
        return false;
    }
}
