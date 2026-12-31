package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gvb extends qub {
    public dyb folder;
    public int unread_muted_messages_count;
    public int unread_muted_peers_count;
    public int unread_unmuted_messages_count;
    public int unread_unmuted_peers_count;

    public gvb() {
        this.isFolder = true;
    }

    @Override
    public final String getName() {
        return "dialogFolder";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pinned = TLObject.hasFlag(readInt32, 4);
        this.folder = dyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_message = inputSerializedData.readInt32(z);
        this.unread_muted_peers_count = inputSerializedData.readInt32(z);
        this.unread_unmuted_peers_count = inputSerializedData.readInt32(z);
        this.unread_muted_messages_count = inputSerializedData.readInt32(z);
        this.unread_unmuted_messages_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1908216652);
        int flag = TLObject.setFlag(this.flags, 4, this.pinned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.folder.serializeToStream(outputSerializedData);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.top_message);
        outputSerializedData.writeInt32(this.unread_muted_peers_count);
        outputSerializedData.writeInt32(this.unread_unmuted_peers_count);
        outputSerializedData.writeInt32(this.unread_muted_messages_count);
        outputSerializedData.writeInt32(this.unread_unmuted_messages_count);
    }
}
