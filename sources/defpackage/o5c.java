package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o5c extends gf9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public n5c e;
    public int f;
    public final p5c h;

    public o5c(p5c p5cVar) {
        this.h = p5cVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ni5 ni5Var = (ni5) ig9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ni5Var.e(chat, str2, str, z);
        ni5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new ig9(new ni5(viewGroup.getContext(), 1, 0, false));
    }
}
