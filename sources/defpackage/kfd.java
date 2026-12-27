package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kfd extends TLMethod {
    private int flags;
    public boolean keep_on_profile;
    public t4c stargift;
    public byte[] tmp_password;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.withdrawStarGift";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-333434706);
        int flag = TLObject.setFlag(this.flags, 1, this.keep_on_profile);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.stargift.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.tmp_password);
    }
}
