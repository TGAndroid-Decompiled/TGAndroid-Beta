package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kz9 extends lz9 {
    public final TLRPC.Chat b;

    public kz9(String str, TLRPC.Chat chat) {
        super(str);
        this.b = chat;
    }

    @Override
    public final String a() {
        return of6.M0(2131754814, null);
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
        oc0 oc0Var = new oc0((rtb) null);
        TLRPC.Chat chat = this.b;
        oc0Var.p(chat);
        imageReceiver.U(chat, oc0Var, null);
    }
}
