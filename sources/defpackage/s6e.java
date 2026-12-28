package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class s6e extends TLMethod {
    public long giveaway_id;
    public p5c peer;
    public m8c purpose;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.launchPrepaidGiveaway";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1609928480);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.giveaway_id);
        this.purpose.serializeToStream(outputSerializedData);
    }
}
