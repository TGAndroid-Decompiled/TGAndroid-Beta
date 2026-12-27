package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class j2c extends TLObject {
    public static final int a = 0;
    public long bot_id;
    public int commission_permille;
    public int date;
    public int duration_months;
    private int flags;
    public long participants;
    public long revenue;
    public boolean revoked;
    public String url;

    @Override
    public final String getName() {
        return "connectedBotStarRef";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.revoked = TLObject.hasFlag(readInt32, 2);
        this.url = inputSerializedData.readString(z);
        this.date = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.commission_permille = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.duration_months = inputSerializedData.readInt32(z);
        }
        this.participants = inputSerializedData.readInt64(z);
        this.revenue = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(429997937);
        int flag = TLObject.setFlag(this.flags, 2, this.revoked);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt32(this.commission_permille);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.duration_months);
        }
        outputSerializedData.writeInt64(this.participants);
        outputSerializedData.writeInt64(this.revenue);
    }
}
