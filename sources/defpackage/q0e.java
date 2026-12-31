package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q0e extends TLMethod {
    public String code;
    private int flags;
    public med new_settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return egd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.recoverPassword";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(923364464);
        int i = this.flags;
        if (this.new_settings != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.code);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.new_settings.serializeToStream(outputSerializedData);
        }
    }
}
