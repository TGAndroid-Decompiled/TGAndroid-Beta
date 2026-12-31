package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum awc implements TLEnum {
    simBindPromptBind(1815256967),
    simBindPromptPermission(585150448),
    simBindPromptWarning(-583290743);
    
    private final int constructor;

    awc(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
