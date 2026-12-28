package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class k1d extends TLObject {
    public static final int a = 0;
    public l1d data;
    private int flags;
    public boolean instant;
    public long pts;

    @Override
    public final String getName() {
        return "videoMessageTrackEvent";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.instant = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt64(z);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -789430660:
                tLObject = new TLObject();
                break;
            case -324598041:
                tLObject = new TLObject();
                break;
            case 395493234:
                tLObject = new TLObject();
                break;
            case 606318265:
                tLObject = new TLObject();
                break;
            case 1444392330:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        this.data = (l1d) TLObject.TLdeserialize("VideoMessageTrackEventData", tLObject, inputSerializedData, readInt322, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1083010565);
        int flag = TLObject.setFlag(this.flags, 1, this.instant);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.pts);
        this.data.serializeToStream(outputSerializedData);
    }
}
