package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class scd extends TLObject {
    public String domain;
    public long favicon;
    private int flags;
    public String title;
    public String url;

    public static scd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1824741993 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (scd) TLObject.TLdeserialize("webDomainException", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "webDomainException";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.domain = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.favicon = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1824741993);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.domain);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.favicon);
        }
    }
}
