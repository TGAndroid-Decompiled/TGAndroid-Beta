package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class k0c extends h0c {
    public static final int constructor = -1772913705;
    public String emoticon;

    @Override
    public String getName() {
        return "dialogFilterChatlist";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_my_invites = TLObject.hasFlag(readInt32, 67108864);
        this.title_noanimate = TLObject.hasFlag(this.flags, 268435456);
        this.id = inputSerializedData.readInt32(z);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 134217728)) {
            this.color = inputSerializedData.readInt32(z);
        }
        this.pinned_peers = Vector.deserialize(inputSerializedData, new nfe((byte) 8), z);
        this.include_peers = Vector.deserialize(inputSerializedData, new nfe((byte) 8), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1772913705);
        int flag = TLObject.setFlag(this.flags, 67108864, this.has_my_invites);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 268435456, this.title_noanimate);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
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
    }
}
