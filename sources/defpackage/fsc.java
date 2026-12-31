package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class fsc extends urc {
    public int date;
    public boolean day_of_week;
    public int flags;
    public boolean long_date;
    public boolean long_time;
    public boolean relative;
    public boolean short_date;
    public boolean short_time;

    @Override
    public final String getName() {
        return "textDate";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.relative = TLObject.hasFlag(readInt32, 1);
        this.short_time = TLObject.hasFlag(this.flags, 2);
        this.long_time = TLObject.hasFlag(this.flags, 4);
        this.short_date = TLObject.hasFlag(this.flags, 8);
        this.long_date = TLObject.hasFlag(this.flags, 16);
        this.day_of_week = TLObject.hasFlag(this.flags, 32);
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1514906069);
        int flag = TLObject.setFlag(this.flags, 1, this.relative);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.short_time);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.long_time);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.short_date);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.long_date);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.day_of_week);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
