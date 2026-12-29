package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class cce extends TLMethod {
    public int flags;
    public g8c peer;
    public ArrayList<Integer> slots;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        vjd vjdVar;
        if (-1696454430 != i) {
            vjdVar = null;
        } else {
            vjdVar = new vjd();
        }
        return (vjd) TLObject.TLdeserialize("premium.myBoosts", vjdVar, inputSerializedData, i, z);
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
