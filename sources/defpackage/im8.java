package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class im8 implements m36 {
    public final fn8 a;

    public im8(fn8 fn8Var) {
        this.a = fn8Var;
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
    public final void K(t17 t17Var, sje sjeVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        fn8 fn8Var = this.a;
        TL_stories.StoryItem storyItem = fn8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = fn8Var.f1;
            if (t17Var.b) {
                accountInstance3 = fn8Var.getAccountInstance();
                String str = t17Var.I;
                long j2 = fn8Var.f1;
                ArrayList arrayList = t17Var.n;
                wpa.a0(t17Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, sjeVar, t17Var.a, str, null, arrayList, null, storyItem, z, false, t17Var.M);
            } else if (t17Var.h != null) {
                accountInstance2 = fn8Var.getAccountInstance();
                wpa.Y(accountInstance2, t17Var.h, t17Var.c, null, fn8Var.f1, null, null, null, t17Var.n, t17Var.r, null, t17Var.x, null, sjeVar, z, i, false, t17Var.a, null, 0L, j, 0L, null);
            } else if (t17Var.I != null) {
                accountInstance = fn8Var.getAccountInstance();
                wpa.Y(accountInstance, t17Var.I, t17Var.c, null, fn8Var.f1, null, null, null, t17Var.n, t17Var.r, null, t17Var.x, null, sjeVar, z, i, false, t17Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            fn8Var.U(z3);
        }
    }

    @Override
    public final boolean N() {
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
    public final float f() {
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
        return an.X(this.a.getContext());
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void u(Bitmap bitmap) {
    }
}
