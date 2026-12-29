package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class tnd extends TLMethod {
    public x8c key;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        o6d o6dVar;
        if (1352683077 != i) {
            o6dVar = null;
        } else {
            o6dVar = new o6d();
        }
        return (o6d) TLObject.TLdeserialize("account.privacyRules", o6dVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getPrivacy";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-623130288);
        this.key.serializeToStream(outputSerializedData);
    }
}
