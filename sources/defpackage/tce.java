package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class tce extends TLMethod {
    public String hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return sld.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.importChatInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-560905362);
        outputSerializedData.writeString(this.hash);
    }
}
