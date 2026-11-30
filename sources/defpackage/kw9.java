package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kw9 extends lw9 {
    public final TLRPC.Chat b;

    public kw9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return sc6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(cv1.ga(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        rb0 rb0Var = new rb0((kqb) null);
        TLRPC.Chat chat = this.b;
        rb0Var.p(chat);
        imageReceiver.U(chat, rb0Var, null);
    }
}
