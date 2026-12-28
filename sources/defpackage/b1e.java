package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class b1e extends TLMethod {
    public b9c bot;
    private int flags;
    public p5c peer;
    public long query_id;
    public t6c reply_to;
    public p5c send_as;
    public boolean silent;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "messages.prolongWebView";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1328014717);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        boolean z2 = false;
        if (this.reply_to != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.send_as != null) {
            z2 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 8192, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }
}
