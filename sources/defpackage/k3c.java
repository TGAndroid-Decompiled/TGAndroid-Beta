package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k3c extends TLObject {
    public int date;
    private int flags;
    public boolean from_admin;
    public TLRPC.Peer from_id;
    public int id;
    public TLRPC.TL_textWithEntities message;
    public long paid_message_stars;

    @Override
    public final String getName() {
        return "groupCallMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.from_admin = TLObject.hasFlag(readInt32, 2);
        this.id = inputSerializedData.readInt32(z);
        this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.paid_message_stars = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(445316222);
        int flag = TLObject.setFlag(this.flags, 2, this.from_admin);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.id);
        this.from_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        this.message.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.paid_message_stars);
        }
    }
}
