package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class n3c extends TLObject {
    public String start_param;
    public String text;

    public static n3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1008755359 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (n3c) TLObject.TLdeserialize("inlineBotSwitchPM", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "inlineBotSwitchPM";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.start_param = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1008755359);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeString(this.start_param);
    }
}
