package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d1a extends e1a {
    public final TLRPC.Chat b;

    public d1a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return fg6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(gw1.ga(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        uc0 uc0Var = new uc0((nvb) null);
        TLRPC.Chat chat = this.b;
        uc0Var.p(chat);
        imageReceiver.U(chat, uc0Var, null);
    }
}
