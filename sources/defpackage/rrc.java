package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rrc extends TLObject {
    public String platform;
    public String reason;
    public String text;

    public static rrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-797791052 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (rrc) TLObject.TLdeserialize("restrictionReason", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "restrictionReason";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.platform = inputSerializedData.readString(z);
        this.reason = inputSerializedData.readString(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-797791052);
        outputSerializedData.writeString(this.platform);
        outputSerializedData.writeString(this.reason);
        outputSerializedData.writeString(this.text);
    }
}
