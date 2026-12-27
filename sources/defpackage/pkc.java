package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pkc extends TLObject {
    public String phone_number;
    public TLRPC.User user;

    @Override
    public final String getName() {
        return "help.support";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_number = inputSerializedData.readString(z);
        this.user = TLRPC.User.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(398898678);
        outputSerializedData.writeString(this.phone_number);
        this.user.serializeToStream(outputSerializedData);
    }
}
