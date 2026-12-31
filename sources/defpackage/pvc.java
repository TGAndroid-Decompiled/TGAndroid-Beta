package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class pvc extends uuc {
    @Override
    public final String getName() {
        return "speakingInGroupCallAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-651419003);
    }
}
