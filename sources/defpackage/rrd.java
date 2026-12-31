package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rrd extends TLObject {
    private int flags;
    public gzc revenue_graph;
    public eyc status;
    public gzc top_hours_graph;
    public double usd_rate;

    @Override
    public final String getName() {
        return "payments.starsRevenueStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        eyc eycVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.top_hours_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.revenue_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (-21080943 != readInt322) {
            eycVar = null;
        } else {
            eycVar = new eyc();
        }
        this.status = (eyc) TLObject.TLdeserialize("starsRevenueStatus", eycVar, inputSerializedData, readInt322, z);
        this.usd_rate = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1814066038);
        int i = this.flags;
        if (this.top_hours_graph != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.top_hours_graph.serializeToStream(outputSerializedData);
        }
        this.revenue_graph.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
        outputSerializedData.writeDouble(this.usd_rate);
    }
}
