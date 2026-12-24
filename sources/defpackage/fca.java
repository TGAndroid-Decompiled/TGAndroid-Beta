package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fca extends gca {
    public final TLRPC.Chat b;

    public fca(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return xo6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(yx1.na(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        le0 le0Var = new le0((h8c) null);
        TLRPC.Chat chat = this.b;
        le0Var.p(chat);
        imageReceiver.T(chat, le0Var, null);
    }
}
