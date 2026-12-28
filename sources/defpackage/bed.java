package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class bed extends aed {
    public ArrayList<rrc> sets;

    @Override
    public final String getName() {
        return "messages.stickerSetInstallResultArchive";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sets = Vector.deserialize(inputSerializedData, new y6d((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(904138920);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
