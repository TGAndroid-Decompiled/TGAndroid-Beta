package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mpb extends TLObject {
    public TLRPC.TL_textWithEntities from;
    public TLRPC.TL_textWithEntities to;

    @Override
    public final String getName() {
        return "aiComposeToneExample";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.from = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-237623060);
        this.from.serializeToStream(outputSerializedData);
        this.to.serializeToStream(outputSerializedData);
    }
}
