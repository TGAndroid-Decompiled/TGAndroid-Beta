package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class o78 implements yr5 {
    public final m88 a;

    public o78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void F(rp6 rp6Var, fhc fhcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        m88 m88Var = this.a;
        TL_stories.StoryItem storyItem = m88Var.y1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = m88Var.l1;
            if (rp6Var.b) {
                accountInstance3 = m88Var.getAccountInstance();
                String str = rp6Var.I;
                long j2 = m88Var.l1;
                ArrayList arrayList = rp6Var.n;
                eaa.a0(rp6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, fhcVar, rp6Var.a, str, null, arrayList, null, storyItem, z, false, rp6Var.M);
            } else if (rp6Var.h != null) {
                accountInstance2 = m88Var.getAccountInstance();
                eaa.Y(accountInstance2, rp6Var.h, rp6Var.c, null, m88Var.l1, null, null, null, rp6Var.n, rp6Var.r, null, rp6Var.x, null, fhcVar, z, i, false, rp6Var.a, null, 0L, j, 0L, null);
            } else if (rp6Var.I != null) {
                accountInstance = m88Var.getAccountInstance();
                eaa.Y(accountInstance, rp6Var.I, rp6Var.c, null, m88Var.l1, null, null, null, rp6Var.n, rp6Var.r, null, rp6Var.x, null, fhcVar, z, i, false, rp6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            m88Var.a0(z3);
        }
    }

    @Override
    public final int getClassGuid() {
        return this.a.j2;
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
