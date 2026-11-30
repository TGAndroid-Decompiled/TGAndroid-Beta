package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fa7 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final ej6 h;
    public final TLRPC.TL_messages_dialogs n;

    public fa7(ce7 ce7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, ej6 ej6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = ej6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa7.run():void");
    }
}
