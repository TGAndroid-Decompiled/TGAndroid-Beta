package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class slb extends qlb {
    @Override
    public final String getName() {
        return "botInfoEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1154598962);
    }
}
