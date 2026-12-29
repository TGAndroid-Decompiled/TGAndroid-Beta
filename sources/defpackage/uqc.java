package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class uqc extends lqc {
    @Override
    public final String getName() {
        return "sendMessageRecordAudioAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-718310409);
    }
}
