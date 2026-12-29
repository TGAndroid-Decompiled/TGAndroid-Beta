package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class u4c extends TLObject {
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public String message;
    public String title;

    @Override
    public final String getName() {
        return "inputBusinessChatLink";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.title = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(292003751);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
    }
}
