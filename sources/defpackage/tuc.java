package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class tuc extends TLMethod {
    public TL_account.TL_birthday birthday;
    private int flags;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.updateBirthday";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-865203183);
        int i = this.flags;
        if (this.birthday != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.birthday.serializeToStream(outputSerializedData);
        }
    }
}
