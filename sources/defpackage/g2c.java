package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class g2c extends tb9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public f2c e;
    public int f;
    public final h2c h;

    public g2c(h2c h2cVar) {
        this.h = h2cVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ag5 ag5Var = (ag5) zc9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ag5Var.e(chat, str2, str, z);
        ag5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new zc9(new ag5(viewGroup.getContext(), 1, 0, false));
    }
}
