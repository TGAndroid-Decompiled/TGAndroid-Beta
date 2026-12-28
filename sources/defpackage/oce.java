package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class oce extends TLMethod {
    public byte[] body;
    public byte[] challenge_answer;
    public boolean error;
    private int flags;
    public long session_id;
    public String trace_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "wallet.tonConnectSubmitConnectResult";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1027602567);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.error);
        this.flags = flag;
        if (this.trace_id == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeByteArray(this.challenge_answer);
        outputSerializedData.writeByteArray(this.body);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.trace_id);
        }
    }
}
