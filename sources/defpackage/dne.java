package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class dne extends TLMethod {
    public int date;
    public int flags;
    public int pts;
    public int pts_limit;
    public int pts_total_limit;
    public int qts;
    public int qts_limit;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        utd utdVar;
        switch (i) {
            case -1215313344:
                utdVar = new utd();
                break;
            case 130363219:
                utdVar = new utd();
                break;
            case 1258196845:
                utdVar = new utd();
                break;
            case 1567990072:
                utdVar = new utd();
                break;
            default:
                utdVar = null;
                break;
        }
        return (utd) TLObject.TLdeserialize("updates.Difference", utdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "updates.getDifference";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(432207715);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.pts);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.pts_limit);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.pts_total_limit);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.qts);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.qts_limit);
        }
    }
}
