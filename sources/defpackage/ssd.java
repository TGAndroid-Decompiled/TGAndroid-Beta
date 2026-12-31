package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ssd extends TLObject {
    public gzc reactions_by_emotion_graph;
    public gzc views_graph;

    @Override
    public final String getName() {
        return "stats.messageStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.views_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_by_emotion_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2145983508);
        this.views_graph.serializeToStream(outputSerializedData);
        this.reactions_by_emotion_graph.serializeToStream(outputSerializedData);
    }
}
