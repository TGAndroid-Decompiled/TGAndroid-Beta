package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class kid extends TLObject {
    public int date;
    public int pts;
    public int qts;
    public int seq;
    public int unread_count;

    public static kid a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1519637954 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (kid) TLObject.TLdeserialize("updates.state", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "updates.state";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pts = inputSerializedData.readInt32(z);
        this.qts = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.seq = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1519637954);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.qts);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.seq);
        outputSerializedData.writeInt32(this.unread_count);
    }
}
