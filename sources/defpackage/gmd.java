package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gmd extends TLMethod {
    public String phone_number;
    public lxb settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return r5d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.sendChangePhoneCode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2108208411);
        outputSerializedData.writeString(this.phone_number);
        this.settings.serializeToStream(outputSerializedData);
    }
}
