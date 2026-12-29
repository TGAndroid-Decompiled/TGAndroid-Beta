package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class jpd extends TLMethod {
    public o3c settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return o3c.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.setGlobalPrivacySettings";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(517647042);
        this.settings.serializeToStream(outputSerializedData);
    }
}
