package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class ml8 implements r36 {
    public final jm8 a;

    public ml8(jm8 jm8Var) {
        this.a = jm8Var;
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
    public final void L(l17 l17Var, bzc bzcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        boolean z3;
        k5 accountInstance3;
        jm8 jm8Var = this.a;
        TL_stories.StoryItem storyItem = jm8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            storyItem.dialogId = jm8Var.f1;
            if (l17Var.b) {
                accountInstance3 = jm8Var.getAccountInstance();
                String str = l17Var.I;
                long j2 = jm8Var.f1;
                ArrayList arrayList = l17Var.n;
                epa.a0(l17Var.x, i, j2, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, bzcVar, l17Var.a, str, null, arrayList, null, storyItem, z, false, l17Var.M);
            } else if (l17Var.h != null) {
                accountInstance2 = jm8Var.getAccountInstance();
                epa.Y(accountInstance2, l17Var.h, l17Var.c, null, jm8Var.f1, null, null, null, l17Var.n, l17Var.r, null, l17Var.x, null, bzcVar, z, i, false, l17Var.a, null, 0L, j, 0L, null);
            } else if (l17Var.I != null) {
                accountInstance = jm8Var.getAccountInstance();
                epa.Y(accountInstance, l17Var.I, l17Var.c, null, jm8Var.f1, null, null, null, l17Var.n, l17Var.r, null, l17Var.x, null, bzcVar, z, i, false, l17Var.a, null, 0L, j, 0L, null);
            }
            if (j <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            jm8Var.U(z3);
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
