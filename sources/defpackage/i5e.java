package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class i5e extends TLMethod {
    public y5c id;
    public boolean unsave;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "messages.saveGif";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(846868683);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.unsave);
    }
}
