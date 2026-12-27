package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class r1c extends TLObject {
    private int flags;
    public boolean offline_only;
    public TL_account.TL_businessRecipients recipients;
    public s1c schedule;
    public int shortcut_id;

    public static r1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-283809188 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (r1c) TLObject.TLdeserialize("businessAwayMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessAwayMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.offline_only = TLObject.hasFlag(readInt32, 1);
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.schedule = s1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.recipients = TL_account.TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-283809188);
        int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.schedule.serializeToStream(outputSerializedData);
        this.recipients.serializeToStream(outputSerializedData);
    }
}
