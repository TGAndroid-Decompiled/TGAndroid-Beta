package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class oqc extends lqc {
    @Override
    public final String getName() {
        return "sendMessageChooseStickerAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1336228175);
    }
}
