package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class ee8 implements yx5 {
    public final bf8 a;

    public ee8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final boolean D(int[] iArr) {
        return false;
    }

    @Override
    public final void M(uu6 uu6Var, daf dafVar, boolean z, int i, boolean z2, long j) {
        j5 accountInstance;
        j5 accountInstance2;
        boolean z3;
        j5 accountInstance3;
        bf8 bf8Var = this.a;
        TL_stories.StoryItem storyItem = bf8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = bf8Var.f1;
            if (uu6Var.b) {
                accountInstance3 = bf8Var.getAccountInstance();
                String str = uu6Var.I;
                long j2 = bf8Var.f1;
                ArrayList arrayList = uu6Var.n;
                vfa.a0(uu6Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, dafVar, uu6Var.a, str, null, arrayList, null, storyItem, z, false, uu6Var.M);
            } else if (uu6Var.h != null) {
                accountInstance2 = bf8Var.getAccountInstance();
                vfa.Y(accountInstance2, uu6Var.h, uu6Var.c, null, bf8Var.f1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, dafVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
            } else if (uu6Var.I != null) {
                accountInstance = bf8Var.getAccountInstance();
                vfa.Y(accountInstance, uu6Var.I, uu6Var.c, null, bf8Var.f1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, dafVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            bf8Var.U(z3);
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean U(int[] iArr) {
        return false;
    }

    @Override
    public final void b0(ArrayList arrayList) {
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
        return nm.X(this.a.getContext());
    }

    @Override
    public final void v(Bitmap bitmap) {
    }
}
