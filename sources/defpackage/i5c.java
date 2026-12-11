package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i5c extends xe9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public h5c e;
    public int f;
    public final j5c h;

    public i5c(j5c j5cVar) {
        this.h = j5cVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        mi5 mi5Var = (mi5) zf9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        mi5Var.e(chat, str2, str, z);
        mi5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new zf9(new mi5(viewGroup.getContext(), 1, 0, false));
    }
}
