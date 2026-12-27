package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class s6c extends TLObject {
    public static final int a = 0;
    public String id;
    public String title;

    @Override
    public final String getName() {
        return "paymentSavedCredentialsCard";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-842892769);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.title);
    }
}
