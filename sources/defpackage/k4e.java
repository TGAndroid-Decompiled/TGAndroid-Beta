package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class k4e extends TLMethod {
    public ArrayList<h4c> peers;
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "chatlists.joinChatlistInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1498291302);
        outputSerializedData.writeString(this.slug);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
