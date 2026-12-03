package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class pa8 implements uu5 {
    public final ob8 a;

    public pa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override
    public final void I(ms6 ms6Var, pkc pkcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = ob8Var.v1;
            if (ms6Var.b) {
                accountInstance3 = ob8Var.getAccountInstance();
                String str = ms6Var.I;
                long j2 = ob8Var.v1;
                ArrayList arrayList = ms6Var.n;
                dda.a0(ms6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, pkcVar, ms6Var.a, str, null, arrayList, null, storyItem, z, false, ms6Var.M);
            } else if (ms6Var.h != null) {
                accountInstance2 = ob8Var.getAccountInstance();
                dda.Y(accountInstance2, ms6Var.h, ms6Var.c, null, ob8Var.v1, null, null, null, ms6Var.n, ms6Var.r, null, ms6Var.x, null, pkcVar, z, i, false, ms6Var.a, null, 0L, j, 0L, null);
            } else if (ms6Var.I != null) {
                accountInstance = ob8Var.getAccountInstance();
                dda.Y(accountInstance, ms6Var.I, ms6Var.c, null, ob8Var.v1, null, null, null, ms6Var.n, ms6Var.r, null, ms6Var.x, null, pkcVar, z, i, false, ms6Var.a, null, 0L, j, 0L, null);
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
        return pl.X(this.a.getContext());
    }

    @Override
    public final boolean y() {
        return false;
    }
}
