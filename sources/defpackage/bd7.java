package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bd7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final TLRPC.TL_messages_peerDialogs f;
    public final am6 h;
    public final TLRPC.TL_messages_dialogs n;

    public bd7(zg7 zg7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, am6 am6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = am6Var;
        this.n = tL_messages_dialogs;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd7.run():void");
    }
}
