package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ozb extends mzb {
    @Override
    public final String getName() {
        return "encryptedFileEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1038136962);
    }
}
