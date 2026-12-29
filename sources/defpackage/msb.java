package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class msb extends TLObject {
    public static final int a = 0;
    public String name;
    public String url;

    @Override
    public final String getName() {
        return "bankCardOpenUrl";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.name = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-177732982);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.name);
    }
}
