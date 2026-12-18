package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class al8 implements n26 {
    public final xl8 a;

    public al8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override
    public final void K(p07 p07Var, byc bycVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        xl8 xl8Var = this.a;
        TL_stories.StoryItem storyItem = xl8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = xl8Var.f1;
            if (p07Var.b) {
                accountInstance3 = xl8Var.getAccountInstance();
                String str = p07Var.I;
                long j2 = xl8Var.f1;
                ArrayList arrayList = p07Var.n;
                noa.a0(p07Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, bycVar, p07Var.a, str, null, arrayList, null, storyItem, z, false, p07Var.M);
            } else if (p07Var.h != null) {
                accountInstance2 = xl8Var.getAccountInstance();
                noa.Y(accountInstance2, p07Var.h, p07Var.c, null, xl8Var.f1, null, null, null, p07Var.n, p07Var.r, null, p07Var.x, null, bycVar, z, i, false, p07Var.a, null, 0L, j, 0L, null);
            } else if (p07Var.I != null) {
                accountInstance = xl8Var.getAccountInstance();
                noa.Y(accountInstance, p07Var.I, p07Var.c, null, xl8Var.f1, null, null, null, p07Var.n, p07Var.r, null, p07Var.x, null, bycVar, z, i, false, p07Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            xl8Var.U(z3);
        }
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean T(int[] iArr) {
        return false;
    }

    @Override
    public final void Z(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override
    public final float g() {
        return 0.0f;
    }

    @Override
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override
    public final View getFragmentView() {
        return this.a;
    }

    @Override
    public final Activity getParentActivity() {
        return cm.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void u(Bitmap bitmap) {
    }
}
