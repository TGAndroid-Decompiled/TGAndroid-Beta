package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i6c extends TLObject {
    public int expires_date;
    public String provider;
    public String session_id;
    public String url;

    @Override
    public final String getName() {
        return "onrampSession";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.provider = inputSerializedData.readString(z);
        this.session_id = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.expires_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-773575132);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.session_id);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.expires_date);
    }
}
