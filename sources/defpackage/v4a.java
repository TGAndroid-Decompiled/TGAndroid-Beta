package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v4a extends w4a {
    public final TLRPC.Chat b;

    public v4a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return wi6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(zv1.fa(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((k0c) null);
        TLRPC.Chat chat = this.b;
        ad0Var.p(chat);
        imageReceiver.S(chat, ad0Var, null);
    }
}
