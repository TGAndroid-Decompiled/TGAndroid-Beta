package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gdc extends gac {
    @Override
    public final String getName() {
        return "messageActionSetSameChatWallPaper";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallpaper = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1065845395);
        this.wallpaper.serializeToStream(outputSerializedData);
    }
}
