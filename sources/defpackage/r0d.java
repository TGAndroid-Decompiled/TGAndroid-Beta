package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class r0d extends o0d {
    @Override
    public final String getName() {
        return "storyReactionPublicRepost";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        e0d a = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = a;
        if (a != null) {
            a.dialogId = nth.n(this.peer_id);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-808644845);
        this.peer_id.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
