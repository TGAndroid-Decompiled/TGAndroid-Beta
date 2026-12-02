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
        return pf6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(bw1.ga(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        oc0 oc0Var = new oc0((stb) null);
        TLRPC.Chat chat = this.b;
        oc0Var.p(chat);
        imageReceiver.U(chat, oc0Var, null);
    }
}
