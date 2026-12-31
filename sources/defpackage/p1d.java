package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p1d extends TLObject {
    public static final int a = 0;
    public int id;
    public TLRPC.TL_textWithEntities title;

    @Override
    public final String getName() {
        return "todoItem";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-878074577);
        outputSerializedData.writeInt32(this.id);
        this.title.serializeToStream(outputSerializedData);
    }
}
