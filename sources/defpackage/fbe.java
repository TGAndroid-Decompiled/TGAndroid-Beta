package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fbe extends TLMethod {
    public int date;
    public int flags;
    public int pts;
    public int pts_limit;
    public int pts_total_limit;
    public int qts;
    public int qts_limit;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        fid fidVar;
        switch (i) {
            case -1215313344:
                fidVar = new fid();
                break;
            case 130363219:
                fidVar = new fid();
                break;
            case 1258196845:
                fidVar = new fid();
                break;
            case 1567990072:
                fidVar = new fid();
                break;
            default:
                fidVar = null;
                break;
        }
        return (fid) TLObject.TLdeserialize("updates.Difference", fidVar, inputSerializedData, i, z);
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
