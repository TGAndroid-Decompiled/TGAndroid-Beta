package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class txd extends TLMethod {
    public ArrayList<Long> id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return uad.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getChats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1240027791);
        Vector.serializeLong(outputSerializedData, this.id);
    }
}
