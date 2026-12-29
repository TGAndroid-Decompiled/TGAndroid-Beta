package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class utd extends TLMethod {
    public y4c channel;
    public vwb filter;
    public long hash;
    public int limit;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        f9d f9dVar;
        if (i != -1699676497) {
            if (i != -266911767) {
                f9dVar = null;
            } else {
                f9dVar = new f9d();
            }
        } else {
            f9dVar = new f9d();
        }
        return (f9d) TLObject.TLdeserialize("channels.ChannelParticipants", f9dVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getParticipants";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2010044880);
        this.channel.serializeToStream(outputSerializedData);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
