package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class agc extends x9c {
    public int pts;
    public int pts_count;
    public TLRPC.WebPage webpage;

    @Override
    public final String getName() {
        return "updateWebPage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.webpage = TLRPC.WebPage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
