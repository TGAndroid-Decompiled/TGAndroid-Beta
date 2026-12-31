package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class pxd extends TLMethod {
    public dub settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ngd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.requestSimBind";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1882636409);
        this.settings.serializeToStream(outputSerializedData);
    }
}
