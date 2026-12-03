package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ka8 implements s42 {
    public final nb8 a;

    public ka8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        boolean z3;
        nb8 nb8Var = this.a;
        TL_stories.StoryItem storyItem = nb8Var.I1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = nb8Var.getAccountInstance();
            cda.U(i, nb8Var.v1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            nb8Var.c0(z3);
        }
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.D0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
