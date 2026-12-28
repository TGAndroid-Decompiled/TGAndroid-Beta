package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class k5d extends i5d {
    private int flags;
    public boolean sim_check_required;
    public o9d terms_of_service;

    @Override
    public final String getName() {
        return "auth.authorizationSignUpRequired";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.sim_check_required = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.terms_of_service = o9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1148485274);
        int flag = TLObject.setFlag(this.flags, 2, this.sim_check_required);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.terms_of_service.serializeToStream(outputSerializedData);
        }
    }
}
