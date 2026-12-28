package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class b2d extends a2d {
    public String address;
    public boolean backup_enabled;
    public long balance;
    public boolean can_enable_backup;
    public boolean can_export_phrase;
    private int flags;
    public byte[] public_key;

    @Override
    public final String getName() {
        return "walletState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.backup_enabled = TLObject.hasFlag(readInt32, 1);
        this.can_export_phrase = TLObject.hasFlag(this.flags, 2);
        this.can_enable_backup = TLObject.hasFlag(this.flags, 4);
        this.address = inputSerializedData.readString(z);
        this.public_key = inputSerializedData.readByteArray(z);
        this.balance = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1782238101);
        int flag = TLObject.setFlag(this.flags, 1, this.backup_enabled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.can_export_phrase);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.can_enable_backup);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeByteArray(this.public_key);
        outputSerializedData.writeInt64(this.balance);
    }
}
