package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class lpd extends TLMethod {
    public x8c key;
    public ArrayList<y8c> rules = new ArrayList<>();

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
        return "account.setPrivacy";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-906486552);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
