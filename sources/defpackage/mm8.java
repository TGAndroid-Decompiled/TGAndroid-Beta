package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class mm8 implements u36 {
    public final jn8 a;

    public mm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D(int[] iArr) {
        return false;
    }

    @Override
    public final void L(a27 a27Var, n0d n0dVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        jn8 jn8Var = this.a;
        TL_stories.StoryItem storyItem = jn8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = jn8Var.f1;
            if (a27Var.b) {
                accountInstance3 = jn8Var.getAccountInstance();
                String str = a27Var.I;
                long j2 = jn8Var.f1;
                ArrayList arrayList = a27Var.n;
                eqa.a0(a27Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, n0dVar, a27Var.a, str, null, arrayList, null, storyItem, z, false, a27Var.M);
            } else if (a27Var.h != null) {
                accountInstance2 = jn8Var.getAccountInstance();
                eqa.Y(accountInstance2, a27Var.h, a27Var.c, null, jn8Var.f1, null, null, null, a27Var.n, a27Var.r, null, a27Var.x, null, n0dVar, z, i, false, a27Var.a, null, 0L, j, 0L, null);
            } else if (a27Var.I != null) {
                accountInstance = jn8Var.getAccountInstance();
                eqa.Y(accountInstance, a27Var.I, a27Var.c, null, jn8Var.f1, null, null, null, a27Var.n, a27Var.r, null, a27Var.x, null, n0dVar, z, i, false, a27Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            jn8Var.U(z3);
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
        return cn.X(this.a.getContext());
    }

    @Override
    public final void u(Bitmap bitmap) {
    }
}
