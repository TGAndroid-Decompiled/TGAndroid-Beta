package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b2c extends pb9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public a2c e;
    public int f;
    public final c2c h;

    public b2c(c2c c2cVar) {
        this.h = c2cVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ag5 ag5Var = (ag5) vc9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ag5Var.e(chat, str2, str, z);
        ag5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        return new vc9(new ag5(viewGroup.getContext(), 1, 0, false));
    }
}
