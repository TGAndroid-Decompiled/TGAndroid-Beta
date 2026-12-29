package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class f4c extends TLObject {
    public String text;
    public String url;

    @Override
    public final String getName() {
        return "inlineBotWebView";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1250781739);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeString(this.url);
    }
}
