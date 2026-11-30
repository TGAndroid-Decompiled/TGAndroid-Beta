package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class k78 implements p32 {
    public final m88 a;

    public k78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        boolean z3;
        m88 m88Var = this.a;
        TL_stories.StoryItem storyItem = m88Var.y1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = m88Var.getAccountInstance();
            eaa.U(i, m88Var.l1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            m88Var.a0(z3);
        }
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.t0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
