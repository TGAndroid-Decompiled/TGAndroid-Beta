package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rcd extends TLObject {
    public int pts;
    public int pts_count;

    public static rcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2066640507 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (rcd) TLObject.TLdeserialize("messages.affectedMessages", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.affectedMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2066640507);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
