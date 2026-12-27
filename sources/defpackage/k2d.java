package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class k2d extends TLMethod {
    public boolean open_added;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return i3c.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feed.setSelectedTab";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-64824360);
        outputSerializedData.writeBool(this.open_added);
    }
}
