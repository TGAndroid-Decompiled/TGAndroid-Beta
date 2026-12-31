package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class u2e extends TLMethod {
    public c0c channel;
    public ArrayList<t3c> id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return pnd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getMessages";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1383294429);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.id);
    }
}
