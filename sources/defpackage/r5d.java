package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r5d extends TLMethod {
    private int flags;
    public int limit;
    public String link;
    public int offset_date;
    public TLRPC.InputUser offset_user;
    public TLRPC.InputPeer peer;
    public String q;
    public boolean requested;
    public boolean subscription_expired;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2118733814 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.importers = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (clc) TLObject.TLdeserialize("messages.chatInviteImporters", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getChatInviteImporters";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-553329330);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.requested);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.subscription_expired);
        this.flags = flag2;
        if (this.link != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        if (this.q == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.link);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.offset_date);
        this.offset_user.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
    }
}
