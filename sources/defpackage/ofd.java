package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_phone;
public final class ofd extends TLMethod {
    public byte[] g_a;
    public long key_fingerprint;
    public o4c peer;
    public TL_phone.PhoneCallProtocol protocol;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kpc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.confirmCall";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(788404002);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.g_a);
        outputSerializedData.writeInt64(this.key_fingerprint);
        this.protocol.serializeToStream(outputSerializedData);
    }
}
