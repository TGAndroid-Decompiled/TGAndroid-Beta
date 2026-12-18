package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class raa extends saa {
    public final TLRPC.Chat b;

    public raa(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return on6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(zw1.ka(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        ld0 ld0Var = new ld0((f6c) null);
        TLRPC.Chat chat = this.b;
        ld0Var.p(chat);
        imageReceiver.T(chat, ld0Var, null);
    }
}
