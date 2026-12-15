package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b7c extends zf9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public a7c e;
    public int f;
    public final c7c h;

    public b7c(c7c c7cVar) {
        this.h = c7cVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        hj5 hj5Var = (hj5) bh9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        hj5Var.e(chat, str2, str, z);
        hj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new bh9(new hj5(viewGroup.getContext(), 1, 0, false));
    }
}
