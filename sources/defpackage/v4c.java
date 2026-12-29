package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class v4c extends TLObject {
    public int no_activity_days;
    public x4c recipients;
    public int shortcut_id;

    @Override
    public final String getName() {
        return "inputBusinessGreetingMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        x4c x4cVar;
        this.shortcut_id = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (1871393450 != readInt32) {
            x4cVar = null;
        } else {
            x4cVar = new x4c();
        }
        this.recipients = (x4c) TLObject.TLdeserialize("inputBusinessRecipients", x4cVar, inputSerializedData, readInt32, z);
        this.no_activity_days = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(26528571);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.recipients.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.no_activity_days);
    }
}
