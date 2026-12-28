package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class d3e extends TLMethod {
    public p5c peer;
    public long random_id;
    public t6c reply_to;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.sendScreenshotNotification";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1589618665);
        this.peer.serializeToStream(outputSerializedData);
        this.reply_to.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
    }
}
