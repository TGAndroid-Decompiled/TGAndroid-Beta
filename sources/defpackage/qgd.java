package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class qgd extends TLObject {
    public ArrayList<i1c> channels;

    @Override
    public final String getName() {
        return "phone.groupCallStreamChannels";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channels = Vector.deserialize(inputSerializedData, new ncd((byte) 23), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-790330702);
        Vector.serialize(outputSerializedData, this.channels);
    }
}
