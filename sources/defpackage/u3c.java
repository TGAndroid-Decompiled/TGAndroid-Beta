package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class u3c extends s3c {
    public TLRPC.InputUser bot_id;
    public String short_name;

    @Override
    public final String getName() {
        return "inputBotAppShortName";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = TLRPC.InputUser.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.short_name = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1869872121);
        this.bot_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.short_name);
    }
}
