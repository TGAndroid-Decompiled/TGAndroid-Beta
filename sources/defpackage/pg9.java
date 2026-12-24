package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;
public final class pg9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final j69 e;
    public final cqc f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public pg9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, j69 j69Var, cqc cqcVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = j69Var;
        this.f = cqcVar;
    }

    public final void a() {
        int i;
        if (!this.h && !this.i) {
            this.i = true;
            TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
            String str = this.g;
            if (str != null) {
                i = 10;
            } else {
                i = 15;
            }
            tLMethod_messages_getPollVotes.limit = i;
            tLMethod_messages_getPollVotes.peer = this.b;
            tLMethod_messages_getPollVotes.id = this.c;
            tLMethod_messages_getPollVotes.option = this.d;
            tLMethod_messages_getPollVotes.offset = str;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getPollVotes, new tc((byte) 0), new kg9(this, (byte) 1));
        }
    }
}
