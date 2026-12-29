package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class u7d extends TLObject {
    public static final int a = 0;
    public int date_connected;
    public String key_last4;
    public String provider;

    @Override
    public final String getName() {
        return "agent.providerKey";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.provider = inputSerializedData.readString(z);
        this.key_last4 = inputSerializedData.readString(z);
        this.date_connected = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2018344464);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.key_last4);
        outputSerializedData.writeInt32(this.date_connected);
    }
}
