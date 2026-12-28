package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class tsc extends TLObject {
    public static final int a = 0;
    public cic peer;
    public double rating;

    @Override
    public final String getName() {
        return "topPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rating = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-305282981);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeDouble(this.rating);
    }
}
