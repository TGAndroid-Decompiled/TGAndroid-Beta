package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class grc extends lqc {
    @Override
    public final String getName() {
        return "speakingInGroupCallAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-651419003);
    }
}
