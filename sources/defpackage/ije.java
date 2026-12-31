package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ije extends TLMethod {
    public byte[] g_b;
    public v4c peer;
    public foc protocol;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return isd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.acceptCall";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1003664544);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.g_b);
        this.protocol.serializeToStream(outputSerializedData);
    }
}
