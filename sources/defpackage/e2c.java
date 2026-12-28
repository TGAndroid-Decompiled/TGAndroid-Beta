package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class e2c extends TLObject {
    public int no_activity_days;
    public g2c recipients;
    public int shortcut_id;

    @Override
    public final String getName() {
        return "inputBusinessGreetingMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        g2c g2cVar;
        this.shortcut_id = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (1871393450 != readInt32) {
            g2cVar = null;
        } else {
            g2cVar = new g2c();
        }
        this.recipients = (g2c) TLObject.TLdeserialize("inputBusinessRecipients", g2cVar, inputSerializedData, readInt32, z);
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
