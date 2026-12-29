package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class nbd extends TLObject {
    public static final int a = 0;
    public ArrayList<obd> country_codes;
    public String default_name;
    private int flags;
    public boolean hidden;
    public String iso2;
    public String name;

    @Override
    public final String getName() {
        return "help.country";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.hidden = TLObject.hasFlag(readInt32, 1);
        this.iso2 = inputSerializedData.readString(z);
        this.default_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.name = inputSerializedData.readString(z);
        }
        this.country_codes = Vector.deserialize(inputSerializedData, new u9d((byte) 12), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1014526429);
        int flag = TLObject.setFlag(this.flags, 1, this.hidden);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.iso2);
        outputSerializedData.writeString(this.default_name);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.name);
        }
        Vector.serialize(outputSerializedData, this.country_codes);
    }
}
