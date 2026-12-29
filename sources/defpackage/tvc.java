package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class tvc extends rvc {
    @Override
    public final String getName() {
        return "updateAiComposeTones";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1945136645);
    }
}
