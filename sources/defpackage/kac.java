package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class kac extends TLObject {
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public TLRPC.InputMedia media;
    public String message;
    public long random_id;

    @Override
    public final String getName() {
        return "inputSingleMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.media = TLRPC.InputMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.random_id = inputSerializedData.readInt64(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(482797855);
        outputSerializedData.writeInt32(this.flags);
        this.media.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }
}
