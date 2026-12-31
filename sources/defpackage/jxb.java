package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jxb extends TLObject {
    public static final int a = 0;
    public int code;
    public String text;

    @Override
    public final String getName() {
        return "error";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.code = inputSerializedData.readInt32(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-994444869);
        outputSerializedData.writeInt32(this.code);
        outputSerializedData.writeString(this.text);
    }
}
