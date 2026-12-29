package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class n1e extends TLMethod {
    public g8c peer;
    public ArrayList<Integer> topics = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ued uedVar;
        if (-1446089067 != i) {
            uedVar = null;
        } else {
            uedVar = new ued();
        }
        return (ued) TLObject.TLdeserialize("messages.forumTopics", uedVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getForumTopicsByID";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1358280184);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.topics);
    }
}
