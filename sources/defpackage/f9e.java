package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class f9e extends TLMethod {
    public int flags;
    public p5c peer;
    public ArrayList<Integer> slots;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        bhd bhdVar;
        if (-1696454430 != i) {
            bhdVar = null;
        } else {
            bhdVar = new bhd();
        }
        return (bhd) TLObject.TLdeserialize("premium.myBoosts", bhdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "premium.applyBoost";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1803396934);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.slots);
        }
        this.peer.serializeToStream(outputSerializedData);
    }
}
