package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k7c extends dg9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public j7c e;
    public int f;
    public final l7c h;

    public k7c(l7c l7cVar) {
        this.h = l7cVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        kj5 kj5Var = (kj5) fh9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        kj5Var.e(chat, str2, str, z);
        kj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new fh9(new kj5(viewGroup.getContext(), 1, 0, false));
    }
}
