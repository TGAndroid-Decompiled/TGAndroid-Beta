package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class pxd extends TLMethod {
    public int hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ebd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "help.getAppConfig";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1642330196);
        outputSerializedData.writeInt32(this.hash);
    }
}
