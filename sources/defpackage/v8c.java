package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
public enum v8c implements TLEnum {
    simBindPromptBind(1815256967),
    simBindPromptPermission(585150448),
    simBindPromptWarning(-583290743);
    
    private final int constructor;

    v8c(int i) {
        this.constructor = i;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
