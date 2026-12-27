package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ryc extends TLMethod {
    public ArrayList<TLRPC.InputChannel> id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return glc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getChannels";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(176122811);
        Vector.serialize(outputSerializedData, this.id);
    }
}
