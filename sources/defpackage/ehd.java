package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ehd extends TLObject {
    public grc actions_graph;
    public grc growth_graph;
    public grc languages_graph;
    public erc members;
    public grc members_graph;
    public erc messages;
    public grc messages_graph;
    public grc new_members_by_source_graph;
    public frc period;
    public erc posters;
    public ArrayList<krc> top_admins;
    public grc top_hours_graph;
    public ArrayList<lrc> top_inviters;
    public ArrayList<mrc> top_posters;
    public ArrayList<qzc> users;
    public erc viewers;
    public grc weekdays_graph;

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
        this.period = (frc) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.members = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.viewers = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.posters = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.growth_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.members_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_members_by_source_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.actions_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.weekdays_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_posters = Vector.deserialize(inputSerializedData, new ncd((byte) 28), z);
        this.top_admins = Vector.deserialize(inputSerializedData, new ncd((byte) 29), z);
        this.top_inviters = Vector.deserialize(inputSerializedData, new dhd((byte) 0), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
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
