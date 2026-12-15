package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ff7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final uo6 h;
    public final TLRPC.TL_messages_dialogs n;

    public ff7(mj7 mj7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, uo6 uo6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = uo6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff7.run():void");
    }
}
