package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uad extends TLObject {
    public static final int a = 0;
    public int hidden_at;
    public ukc peer;

    @Override
    public final String getName() {
        return "feed.hiddenChannel";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hidden_at = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1310347068);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.hidden_at);
    }
}
