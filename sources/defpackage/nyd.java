package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class nyd extends TLMethod {
    public y4c key;
    public ArrayList<z4c> rules = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qed qedVar;
        if (1352683077 != i) {
            qedVar = null;
        } else {
            qedVar = new qed();
        }
        return (qed) TLObject.TLdeserialize("account.privacyRules", qedVar, inputSerializedData, i, z);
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
