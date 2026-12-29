package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class enc extends cnc {
    @Override
    public final String getName() {
        return "privacyValueAllowBots";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(558242653);
    }
}
