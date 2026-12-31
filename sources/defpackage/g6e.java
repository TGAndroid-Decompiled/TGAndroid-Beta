package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class g6e extends TLMethod {
    public int filter_id;
    public zxb max_position;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feed.readFeed";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1271479809);
        outputSerializedData.writeInt32(this.filter_id);
        this.max_position.serializeToStream(outputSerializedData);
    }
}
