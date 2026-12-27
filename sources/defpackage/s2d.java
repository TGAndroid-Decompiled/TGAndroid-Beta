package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s2d extends TLMethod {
    public String source;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_AppUpdate.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "help.getAppUpdate";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1378703997);
        outputSerializedData.writeString(this.source);
    }
}
