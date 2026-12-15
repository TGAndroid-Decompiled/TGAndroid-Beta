package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ef7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final to6 h;
    public final TLRPC.TL_messages_dialogs n;

    public ef7(lj7 lj7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, to6 to6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = to6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.run():void");
    }
}
