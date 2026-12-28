package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class hmd extends TLMethod {
    public String hash;
    public lxb settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return r5d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.sendConfirmPhoneCode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(457157256);
        outputSerializedData.writeString(this.hash);
        this.settings.serializeToStream(outputSerializedData);
    }
}
