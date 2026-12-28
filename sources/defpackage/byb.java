package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class byb extends zxb {
    public static final int constructor = -1438177711;
    public String emoticon;

    @Override
    public String getName() {
        return "dialogFilter";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.contacts = TLObject.hasFlag(readInt32, 1);
        this.non_contacts = TLObject.hasFlag(this.flags, 2);
        this.groups = TLObject.hasFlag(this.flags, 4);
        this.broadcasts = TLObject.hasFlag(this.flags, 8);
        this.bots = TLObject.hasFlag(this.flags, 16);
        this.exclude_muted = TLObject.hasFlag(this.flags, 2048);
        this.exclude_read = TLObject.hasFlag(this.flags, 4096);
        this.exclude_archived = TLObject.hasFlag(this.flags, 8192);
        this.title_noanimate = TLObject.hasFlag(this.flags, 268435456);
        this.id = inputSerializedData.readInt32(z);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 134217728)) {
            this.color = inputSerializedData.readInt32(z);
        }
        this.pinned_peers = Vector.deserialize(inputSerializedData, new wbe((byte) 9), z);
        this.include_peers = Vector.deserialize(inputSerializedData, new wbe((byte) 9), z);
        this.exclude_peers = Vector.deserialize(inputSerializedData, new wbe((byte) 9), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1438177711);
        int flag = TLObject.setFlag(this.flags, 1, this.contacts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.non_contacts);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.groups);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.broadcasts);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.bots);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 2048, this.exclude_muted);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 4096, this.exclude_read);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 8192, this.exclude_archived);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 268435456, this.title_noanimate);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        outputSerializedData.writeInt32(this.id);
        this.title.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeString(this.emoticon);
        }
        if (TLObject.hasFlag(this.flags, 134217728)) {
            outputSerializedData.writeInt32(this.color);
        }
        Vector.serialize(outputSerializedData, this.pinned_peers);
        Vector.serialize(outputSerializedData, this.include_peers);
        Vector.serialize(outputSerializedData, this.exclude_peers);
    }
}
