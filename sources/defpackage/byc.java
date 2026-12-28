package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class byc extends zsc {
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public int inbox_date;
    public boolean invert_media;
    public TLRPC.MessageMedia media;
    public String message;
    public boolean popup;
    public String type;

    @Override
    public final String getName() {
        return "updateServiceNotification";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.popup = TLObject.hasFlag(readInt32, 1);
        this.invert_media = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.inbox_date = inputSerializedData.readInt32(z);
        }
        this.type = inputSerializedData.readString(z);
        this.message = inputSerializedData.readString(z);
        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-337352679);
        int flag = TLObject.setFlag(this.flags, 1, this.popup);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.invert_media);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.inbox_date);
        }
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeString(this.message);
        this.media.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.entities);
    }
}
