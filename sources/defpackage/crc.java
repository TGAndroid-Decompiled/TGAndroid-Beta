package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class crc extends arc {
    @Override
    public final String getName() {
        return "recentMeUrlChatInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.chat_invite = bsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-347535331);
        outputSerializedData.writeString(this.url);
        this.chat_invite.serializeToStream(outputSerializedData);
    }
}
