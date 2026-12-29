package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class sqd extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2027776014) {
            if (i != 1140283053) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.providers = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (v7d) TLObject.TLdeserialize("agent.Providers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.getProviders";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-837913581);
        outputSerializedData.writeInt64(this.hash);
    }
}
