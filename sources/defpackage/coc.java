package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class coc extends tnc {
    @Override
    public final String getName() {
        return "sendMessageRecordAudioAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-718310409);
    }
}
