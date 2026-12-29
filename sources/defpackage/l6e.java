package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class l6e extends TLMethod {
    public sbc bot;
    public g8c peer;
    public long random_id;
    public String start_param;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.startBot";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-421563528);
        this.bot.serializeToStream(outputSerializedData);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeString(this.start_param);
    }
}
