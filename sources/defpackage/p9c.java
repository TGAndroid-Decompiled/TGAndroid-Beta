package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p9c extends TLObject {
    public static final int a = 0;
    public TLRPC.Document glyphs;
    public TLRPC.Document index;
    public TLRPC.Document style;

    @Override
    public final String getName() {
        return "mapIndex";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.index = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.style = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.glyphs = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1567563288);
        this.index.serializeToStream(outputSerializedData);
        this.style.serializeToStream(outputSerializedData);
        this.glyphs.serializeToStream(outputSerializedData);
    }
}
