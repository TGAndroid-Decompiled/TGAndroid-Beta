package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ic7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final gl6 h;
    public final TLRPC.TL_messages_dialogs n;

    public ic7(fg7 fg7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, gl6 gl6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = gl6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic7.run():void");
    }
}
