package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class m2e extends TLMethod {
    public c0c channel;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.editTitle";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1450044624);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
    }
}
