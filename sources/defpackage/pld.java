package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class pld extends TLMethod {
    public String message;
    public p5c peer;
    public e6c photo_id;
    public nlc reason;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "account.reportProfilePhoto";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-91437323);
        this.peer.serializeToStream(outputSerializedData);
        this.photo_id.serializeToStream(outputSerializedData);
        this.reason.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.message);
    }
}
