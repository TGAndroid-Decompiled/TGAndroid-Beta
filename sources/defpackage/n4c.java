package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n4c extends sd9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public m4c e;
    public int f;
    public final o4c h;

    public n4c(o4c o4cVar) {
        this.h = o4cVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        dh5 dh5Var = (dh5) ue9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        dh5Var.e(chat, str2, str, z);
        dh5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new dh5(viewGroup.getContext(), 1, 0, false));
    }
}
