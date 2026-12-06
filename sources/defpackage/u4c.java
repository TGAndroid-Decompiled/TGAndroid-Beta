package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u4c extends be9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public t4c e;
    public int f;
    public final v4c h;

    public u4c(v4c v4cVar) {
        this.h = v4cVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        jh5 jh5Var = (jh5) ef9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        jh5Var.e(chat, str2, str, z);
        jh5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new jh5(viewGroup.getContext(), 1, 0, false));
    }
}
