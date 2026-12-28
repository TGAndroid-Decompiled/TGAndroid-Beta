package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class h4e extends TLMethod {
    public p5c peer;
    public boolean pinned;
    public int topic_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.updatePinnedForumTopic";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(392032849);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.topic_id);
        outputSerializedData.writeBool(this.pinned);
    }
}
