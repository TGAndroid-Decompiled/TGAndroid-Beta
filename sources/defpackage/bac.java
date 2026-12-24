package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bac extends ai9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public aac e;
    public int f;
    public final cac h;

    public bac(cac cacVar) {
        this.h = cacVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        xj5 xj5Var = (xj5) cj9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        xj5Var.e(chat, str2, str, z);
        xj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new xj5(viewGroup.getContext(), 1, 0, false));
    }
}
