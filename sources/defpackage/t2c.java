package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class t2c extends r2c {
    @Override
    public final String getName() {
        return "inputChatThemeEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2094627709);
    }
}
