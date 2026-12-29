package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class qcd extends TLObject {
    public int offset;
    public int pts;
    public int pts_count;

    public static qcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1269012015 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (qcd) TLObject.TLdeserialize("messages.affectedHistory", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.affectedHistory";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
        this.offset = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1269012015);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
        outputSerializedData.writeInt32(this.offset);
    }
}
