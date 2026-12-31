package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
public final class sec extends fec {
    public int date;
    public boolean day_of_week;
    public boolean long_date;
    public boolean long_time;
    public boolean relative;
    public boolean short_date;
    public boolean short_time;

    @Override
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
        this.relative = tLJsonParser.readBoolean("relative", false);
        this.short_time = tLJsonParser.readBoolean("short_time", false);
        this.long_time = tLJsonParser.readBoolean("long_time", false);
        this.short_date = tLJsonParser.readBoolean("short_date", false);
        this.long_date = tLJsonParser.readBoolean("long_date", false);
    }

    @Override
    public final String getName() {
        return "messageEntityFormattedDate";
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
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityFormattedDate");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
        tLJsonBuilder.writeBoolean("relative", this.relative);
        tLJsonBuilder.writeBoolean("short_time", this.short_time);
        tLJsonBuilder.writeBoolean("long_time", this.long_time);
        tLJsonBuilder.writeBoolean("short_date", this.short_date);
        tLJsonBuilder.writeBoolean("long_date", this.long_date);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1874147385);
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
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        outputSerializedData.writeInt32(this.date);
    }
}
