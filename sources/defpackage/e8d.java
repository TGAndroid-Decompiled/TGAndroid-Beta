package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class e8d extends a2d {
    public int pts;
    public int pts_count;
    public tcd webpage;

    @Override
    public final String getName() {
        return "updateWebPage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.webpage = tcd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2139689491);
        this.webpage.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
