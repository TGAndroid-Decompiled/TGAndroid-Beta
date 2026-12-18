package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tfc extends an9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public sfc e;
    public int f;
    public final ufc h;

    public tfc(ufc ufcVar) {
        this.h = ufcVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        fo5 fo5Var = (fo5) co9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        fo5Var.e(chat, str2, str, z);
        fo5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new fo5(viewGroup.getContext(), 1, 0, false));
    }
}
