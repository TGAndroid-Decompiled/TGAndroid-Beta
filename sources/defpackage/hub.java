package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hub extends TLObject {
    public static final int a = 0;
    public long bot_id;
    public int date;
    public String device;
    public int flags;
    public String location;
    public jnb recipients;
    public knb rights;

    @Override
    public final String getName() {
        return "connectedBot";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        jnb jnbVar;
        this.flags = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        TLObject tLObject = null;
        if (-1198722189 != readInt32) {
            jnbVar = null;
        } else {
            jnbVar = new jnb();
        }
        this.recipients = (jnb) TLObject.TLdeserialize("businessBotRecipients", jnbVar, inputSerializedData, readInt32, z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (-1604170505 == readInt322) {
            tLObject = new TLObject();
        }
        this.rights = (knb) TLObject.TLdeserialize("businessBotRights", tLObject, inputSerializedData, readInt322, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.device = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.location = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(54448129);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.bot_id);
        this.recipients.serializeToStream(outputSerializedData);
        this.rights.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.device);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.location);
        }
    }
}
