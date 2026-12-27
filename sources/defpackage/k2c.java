package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class k2c extends TLObject {
    public static final int a = 0;
    public TL_account.TL_birthday birthday;
    public long contact_id;

    @Override
    public final String getName() {
        return "contactBirthday";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contact_id = inputSerializedData.readInt64(z);
        this.birthday = TL_account.TL_birthday.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(496600883);
        outputSerializedData.writeInt64(this.contact_id);
        this.birthday.serializeToStream(outputSerializedData);
    }
}
