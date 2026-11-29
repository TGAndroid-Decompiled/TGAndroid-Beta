package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a0c extends t99 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public zzb e;
    public int f;
    public final b0c h;

    public a0c(b0c b0cVar) {
        this.h = b0cVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        ArrayList arrayList = this.c;
        TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i);
        String str = (String) this.d.get(i);
        ue5 ue5Var = (ue5) xa9Var.a;
        String str2 = chat.title;
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ue5Var.e(chat, str2, str, z);
        ue5Var.c(this.h.x.contains(Long.valueOf(chat.id)), false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new xa9(new ue5(viewGroup.getContext(), 1, 0, false));
    }
}
