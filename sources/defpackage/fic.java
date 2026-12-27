package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_agent;
public final class fic extends eic {
    public long hash;
    public ArrayList<TL_agent.agentProvider> providers;

    @Override
    public final String getName() {
        return "agent.providers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.providers = Vector.deserialize(inputSerializedData, new b1c((byte) 21), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2027776014);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.providers);
    }
}
