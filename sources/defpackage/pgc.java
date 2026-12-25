package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pgc extends tn9 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public ogc e;
    public int f;
    public final qgc h;

    public pgc(qgc qgcVar) {
        this.h = qgcVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ip5 ip5Var = (ip5) vo9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ip5Var.e(chat, str2, str, z);
        ip5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new ip5(viewGroup.getContext(), 1, 0, false));
    }
}
