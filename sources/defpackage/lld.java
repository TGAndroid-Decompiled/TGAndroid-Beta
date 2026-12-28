package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class lld extends TLMethod {
    public boolean app_sandbox;
    private int flags;
    public boolean no_muted;
    public ArrayList<Long> other_uids;
    public byte[] secret;
    public String token;
    public int token_type;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "account.registerDevice";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326762118);
        int flag = TLObject.setFlag(this.flags, 1, this.no_muted);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.token_type);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeBool(this.app_sandbox);
        outputSerializedData.writeByteArray(this.secret);
        Vector.serializeLong(outputSerializedData, this.other_uids);
    }
}
