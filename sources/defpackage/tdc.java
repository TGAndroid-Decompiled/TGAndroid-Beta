package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class tdc extends ibc {
    public static final int constructor = 827428507;
    public int button_id;
    public ArrayList<cic> peers = new ArrayList<>();

    @Override
    public String getName() {
        return "messageActionRequestedPeer";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.button_id = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(827428507);
        outputSerializedData.writeInt32(this.button_id);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
