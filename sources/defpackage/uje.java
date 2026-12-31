package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class uje extends TLMethod {
    public c2c call;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.editGroupCallTitle";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(480685066);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
    }
}
