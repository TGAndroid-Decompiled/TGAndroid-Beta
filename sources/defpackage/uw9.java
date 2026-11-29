package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uw9 extends vw9 {
    public final TLRPC.Chat b;

    public uw9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return nd6.M0(2131754814, null);
    }

    @Override
    public final String b() {
        return this.b.title;
    }

    @Override
    public final void c(e eVar) {
        eVar.presentFragment(zv1.ha(-this.b.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        rc0 rc0Var = new rc0((wqb) null);
        TLRPC.Chat chat = this.b;
        rc0Var.p(chat);
        imageReceiver.U(chat, rc0Var, null);
    }
}
