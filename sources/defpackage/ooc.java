package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ooc extends tnc {
    @Override
    public final String getName() {
        return "speakingInGroupCallAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-651419003);
    }
}
