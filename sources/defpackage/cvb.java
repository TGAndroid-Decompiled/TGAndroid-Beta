package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class cvb extends mub {
    public ArrayList<String> new_value;
    public ArrayList<String> prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeUsernames";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = Vector.deserializeString(inputSerializedData, z);
        this.new_value = Vector.deserializeString(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-263212119);
        Vector.serializeString(outputSerializedData, this.prev_value);
        Vector.serializeString(outputSerializedData, this.new_value);
    }
}
