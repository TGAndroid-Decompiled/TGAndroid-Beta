package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class c0c extends TLObject {
    public String html;
    public String link;

    @Override
    public final String getName() {
        return "exportedMessageLink";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.link = inputSerializedData.readString(z);
        this.html = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1571494644);
        outputSerializedData.writeString(this.link);
        outputSerializedData.writeString(this.html);
    }
}
