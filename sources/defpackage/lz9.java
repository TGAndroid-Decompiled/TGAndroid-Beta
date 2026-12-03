package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lz9 extends mz9 {
    public final TLRPC.Chat b;

    public lz9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return qf6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(cw1.ga(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        pc0 pc0Var = new pc0((stb) null);
        TLRPC.Chat chat = this.b;
        pc0Var.p(chat);
        imageReceiver.U(chat, pc0Var, null);
    }
}
