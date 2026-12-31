package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class j9c extends TLObject {
    public int from_version;
    public String lang_code;
    public ArrayList<l9c> strings;
    public int version;

    public static j9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-209337866 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.strings = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (j9c) TLObject.TLdeserialize("langPackDifference", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "langPackDifference";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.lang_code = inputSerializedData.readString(z);
        this.from_version = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
        this.strings = Vector.deserialize(inputSerializedData, new nkb((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-209337866);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
        outputSerializedData.writeInt32(this.version);
        Vector.serialize(outputSerializedData, this.strings);
    }
}
