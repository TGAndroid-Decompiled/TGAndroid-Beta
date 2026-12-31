package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mnb extends TLObject {
    public int no_activity_days;
    public pnb recipients;
    public int shortcut_id;

    public static mnb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-451302485 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (mnb) TLObject.TLdeserialize("businessGreetingMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessGreetingMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        pnb pnbVar;
        this.shortcut_id = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (554733559 != readInt32) {
            pnbVar = null;
        } else {
            pnbVar = new pnb();
        }
        this.recipients = (pnb) TLObject.TLdeserialize("businessRecipients", pnbVar, inputSerializedData, readInt32, z);
        this.no_activity_days = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451302485);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.recipients.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.no_activity_days);
    }
}
