package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class v2d extends a2d {
    public long channel_id;
    public int pts;
    public int pts_count;
    public tcd webpage;

    @Override
    public final String getName() {
        return "updateChannelWebPage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.webpage = tcd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(791390623);
        outputSerializedData.writeInt64(this.channel_id);
        this.webpage.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
