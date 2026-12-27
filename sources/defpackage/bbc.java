package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class bbc extends x9c {
    @Override
    public final String getName() {
        return "updateConfig";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1574314746);
    }
}
