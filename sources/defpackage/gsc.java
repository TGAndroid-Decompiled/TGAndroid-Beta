package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class gsc extends TLObject {
    public boolean accepted;
    public int flags;
    public TL_stars.StarsAmount price;
    public boolean rejected;
    public int schedule_date;

    public static gsc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (244201445 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (gsc) TLObject.TLdeserialize("suggestedPost", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "suggestedPost";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.accepted = TLObject.hasFlag(readInt32, 2);
        this.rejected = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.price = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.schedule_date = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(244201445);
        int flag = TLObject.setFlag(this.flags, 2, this.accepted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.rejected);
        this.flags = flag2;
        if (this.price != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 8, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.price.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
    }
}
