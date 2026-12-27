package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ogd extends TLMethod {
    private int flags;
    public byte[] g_a_hash;
    public TL_phone.PhoneCallProtocol protocol;
    public int random_id;
    public TLRPC.InputUser user_id;
    public boolean video;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kpc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.requestCall";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1124046573);
        int flag = TLObject.setFlag(this.flags, 1, this.video);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.random_id);
        outputSerializedData.writeByteArray(this.g_a_hash);
        this.protocol.serializeToStream(outputSerializedData);
    }
}
