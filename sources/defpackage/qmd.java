package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class qmd extends TLMethod {
    public g6c key;
    public ArrayList<h6c> rules = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        u3d u3dVar;
        if (1352683077 != i) {
            u3dVar = null;
        } else {
            u3dVar = new u3d();
        }
        return (u3d) TLObject.TLdeserialize("account.privacyRules", u3dVar, inputSerializedData, i, z);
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
