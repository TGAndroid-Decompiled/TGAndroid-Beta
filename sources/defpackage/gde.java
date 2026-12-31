package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gde extends TLMethod {
    public ArrayList<Integer> id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return xkd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.readMessageContents";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(916930423);
        Vector.serializeInt(outputSerializedData, this.id);
    }
}
