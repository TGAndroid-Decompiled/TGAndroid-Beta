package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class a5c extends y4c {
    @Override
    public final String getName() {
        return "inputChannelEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-292807034);
    }
}
