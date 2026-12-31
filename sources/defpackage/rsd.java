package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class rsd extends TLObject {
    public gzc actions_graph;
    public gzc growth_graph;
    public gzc languages_graph;
    public ezc members;
    public gzc members_graph;
    public ezc messages;
    public gzc messages_graph;
    public gzc new_members_by_source_graph;
    public fzc period;
    public ezc posters;
    public ArrayList<kzc> top_admins;
    public gzc top_hours_graph;
    public ArrayList<lzc> top_inviters;
    public ArrayList<mzc> top_posters;
    public ArrayList<s8d> users;
    public ezc viewers;
    public gzc weekdays_graph;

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
        this.period = (fzc) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.members = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.viewers = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.posters = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.growth_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.members_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_members_by_source_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.actions_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.weekdays_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_posters = Vector.deserialize(inputSerializedData, new ppd((byte) 25), z);
        this.top_admins = Vector.deserialize(inputSerializedData, new ppd((byte) 26), z);
        this.top_inviters = Vector.deserialize(inputSerializedData, new ppd((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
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
