package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class q1d extends l1d {
    private int flags;
    public i1d primary;
    public i1d secondary;

    @Override
    public final String getName() {
        return "videoMessageTrackEventDataTrackMap";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        TLObject tLObject2 = null;
        if (-973837270 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.primary = (i1d) TLObject.TLdeserialize("videoMessageMappedTrack", tLObject, inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-973837270 == readInt322) {
                tLObject2 = new TLObject();
            }
            this.secondary = (i1d) TLObject.TLdeserialize("videoMessageMappedTrack", tLObject2, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-324598041);
        int i = this.flags;
        if (this.secondary != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.primary.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.secondary.serializeToStream(outputSerializedData);
        }
    }
}
