package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i7c extends cg9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public h7c e;
    public int f;
    public final j7c h;

    public i7c(j7c j7cVar) {
        this.h = j7cVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        jj5 jj5Var = (jj5) eh9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        jj5Var.e(chat, str2, str, z);
        jj5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new eh9(new jj5(viewGroup.getContext(), 1, 0, false));
    }
}
