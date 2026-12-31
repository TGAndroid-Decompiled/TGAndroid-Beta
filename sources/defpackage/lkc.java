package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class lkc extends wjc {
    public wjc cover;

    @Override
    public final String getName() {
        return "pageBlockCover";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.cover = wjc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(972174080);
        this.cover.serializeToStream(outputSerializedData);
    }
}
