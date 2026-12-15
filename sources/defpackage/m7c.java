package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class m7c extends fg9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public l7c e;
    public int f;
    public final n7c h;

    public m7c(n7c n7cVar) {
        this.h = n7cVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        mj5 mj5Var = (mj5) hh9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        mj5Var.e(chat, str2, str, z);
        mj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new hh9(new mj5(viewGroup.getContext(), 1, 0, false));
    }
}
