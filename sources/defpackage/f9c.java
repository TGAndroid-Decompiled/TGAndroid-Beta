package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class f9c extends y8c {
    public ArrayList<Long> chats = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputPrivacyValueDisallowChatParticipants";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chats = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-380694650);
        Vector.serializeLong(outputSerializedData, this.chats);
    }
}
