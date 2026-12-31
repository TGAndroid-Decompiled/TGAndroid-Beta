package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class bne extends TLMethod {
    public String endpoint;
    private int flags;
    public String payload;
    public boolean post;
    public String query;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1399980519 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (otd) TLObject.TLdeserialize("toncenter.apiResponse", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "toncenter.performApiRequest";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1921262239);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.post);
        this.flags = flag;
        if (this.query != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        if (this.payload == null) {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.endpoint);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.query);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.payload);
        }
    }
}
