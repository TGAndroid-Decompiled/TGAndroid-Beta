package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qzb extends k99 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public pzb e;
    public int f;
    public final rzb h;

    public qzb(rzb rzbVar) {
        this.h = rzbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        zd5 zd5Var = (zd5) na9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        zd5Var.e(chat, str2, str, z);
        zd5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        return new na9(new zd5(viewGroup.getContext(), 1, 0, false));
    }
}
