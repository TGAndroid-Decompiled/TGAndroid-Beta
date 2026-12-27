package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class uhc extends thc {
    public long hash;
    public ArrayList<TLRPC.TL_theme> themes;

    @Override
    public final String getName() {
        return "account.themes";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.themes = Vector.deserialize(inputSerializedData, new b1c((byte) 17), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1707242387);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.themes);
    }
}
