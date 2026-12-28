package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dfc extends ibc {
    public String data;
    public String text;

    @Override
    public final String getName() {
        return "messageActionWebViewDataSentMe";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.data = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1205698681);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeString(this.data);
    }
}
