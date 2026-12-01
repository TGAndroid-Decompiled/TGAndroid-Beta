package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e2c extends sb9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public d2c e;
    public int f;
    public final f2c h;

    public e2c(f2c f2cVar) {
        this.h = f2cVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        bg5 bg5Var = (bg5) yc9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        bg5Var.e(chat, str2, str, z);
        bg5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new yc9(new bg5(viewGroup.getContext(), 1, 0, false));
    }
}
