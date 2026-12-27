package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stats;
public final class qpc extends TLObject {
    public TL_stats.StatsGraph actions_graph;
    public TL_stats.StatsGraph growth_graph;
    public TL_stats.StatsGraph languages_graph;
    public j9c members;
    public TL_stats.StatsGraph members_graph;
    public j9c messages;
    public TL_stats.StatsGraph messages_graph;
    public TL_stats.StatsGraph new_members_by_source_graph;
    public k9c period;
    public j9c posters;
    public ArrayList<TL_stats.TL_statsGroupTopAdmin> top_admins;
    public TL_stats.StatsGraph top_hours_graph;
    public ArrayList<TL_stats.TL_statsGroupTopInviter> top_inviters;
    public ArrayList<TL_stats.TL_statsGroupTopPoster> top_posters;
    public ArrayList<TLRPC.User> users;
    public j9c viewers;
    public TL_stats.StatsGraph weekdays_graph;

    @Override
    public final String getName() {
        return "stats.megagroupStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (-1237848657 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.period = (k9c) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.members = j9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = j9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.viewers = j9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.posters = j9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.growth_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.members_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_members_by_source_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.actions_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.weekdays_graph = TL_stats.StatsGraph.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_posters = Vector.deserialize(inputSerializedData, new npc((byte) 2), z);
        this.top_admins = Vector.deserialize(inputSerializedData, new npc((byte) 3), z);
        this.top_inviters = Vector.deserialize(inputSerializedData, new npc((byte) 4), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-276825834);
        this.period.serializeToStream(outputSerializedData);
        this.members.serializeToStream(outputSerializedData);
        this.messages.serializeToStream(outputSerializedData);
        this.viewers.serializeToStream(outputSerializedData);
        this.posters.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.members_graph.serializeToStream(outputSerializedData);
        this.new_members_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.messages_graph.serializeToStream(outputSerializedData);
        this.actions_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.weekdays_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.top_posters);
        Vector.serialize(outputSerializedData, this.top_admins);
        Vector.serialize(outputSerializedData, this.top_inviters);
        Vector.serialize(outputSerializedData, this.users);
    }
}
