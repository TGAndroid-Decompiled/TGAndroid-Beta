package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p1a extends q1a {
    public final TLRPC.Chat b;

    public p1a(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return jh6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(hw1.ha(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        zc0 zc0Var = new zc0((ewb) null);
        TLRPC.Chat chat = this.b;
        zc0Var.p(chat);
        imageReceiver.U(chat, zc0Var, null);
    }
}
