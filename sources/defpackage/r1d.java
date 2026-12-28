package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r1d extends TLObject {
    public static final int a = 0;
    public TLRPC.Document document;
    public int version;

    @Override
    public final String getName() {
        return "voipModel";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(389459662);
        this.document.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.version);
    }
}
