package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class je8 implements kx5 {
    public final hf8 a;

    public je8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override
    public final void I(wu6 wu6Var, bpc bpcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        hf8 hf8Var = this.a;
        TL_stories.StoryItem storyItem = hf8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = hf8Var.c1;
            if (wu6Var.b) {
                accountInstance3 = hf8Var.getAccountInstance();
                String str = wu6Var.I;
                long j2 = hf8Var.c1;
                ArrayList arrayList = wu6Var.n;
                tga.a0(wu6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, bpcVar, wu6Var.a, str, null, arrayList, null, storyItem, z, false, wu6Var.M);
            } else if (wu6Var.h != null) {
                accountInstance2 = hf8Var.getAccountInstance();
                tga.Y(accountInstance2, wu6Var.h, wu6Var.c, null, hf8Var.c1, null, null, null, wu6Var.n, wu6Var.r, null, wu6Var.x, null, bpcVar, z, i, false, wu6Var.a, null, 0L, j, 0L, null);
            } else if (wu6Var.I != null) {
                accountInstance = hf8Var.getAccountInstance();
                tga.Y(accountInstance, wu6Var.I, wu6Var.c, null, hf8Var.c1, null, null, null, wu6Var.n, wu6Var.r, null, wu6Var.x, null, bpcVar, z, i, false, wu6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            hf8Var.U(z3);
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
