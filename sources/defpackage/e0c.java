package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class e0c extends c0c {
    @Override
    public final String getName() {
        return "inputChannelEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-292807034);
    }
}
