package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class uic extends sic {
    @Override
    public final String getName() {
        return "inputMessagesFilterDocument";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1629621880);
    }
}
