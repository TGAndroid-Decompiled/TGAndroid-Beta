package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stats;
public final class tpc extends TLObject {
    public TL_stats.StatsGraph reactions_by_emotion_graph;
    public TL_stats.StatsGraph views_graph;

    @Override
    public final String getName() {
        return "stats.storyStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.views_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_by_emotion_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1355613820);
        this.views_graph.serializeToStream(outputSerializedData);
        this.reactions_by_emotion_graph.serializeToStream(outputSerializedData);
    }
}
