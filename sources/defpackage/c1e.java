package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c1e extends no9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public b1e e;
    public int f;
    public final d1e h;

    public c1e(d1e d1eVar) {
        this.h = d1eVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        dp5 dp5Var = (dp5) pp9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dp5Var.e(chat, str2, str, z);
        dp5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new dp5(viewGroup.getContext(), 1, 0, false));
    }
}
