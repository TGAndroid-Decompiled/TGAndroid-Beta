package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mlc extends TLObject {
    public int h;
    public int w;
    public int x;
    public int y;

    @Override
    public final String getName() {
        return "rect";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.x = inputSerializedData.readInt32(z);
        this.y = inputSerializedData.readInt32(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(767576119);
        outputSerializedData.writeInt32(this.x);
        outputSerializedData.writeInt32(this.y);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
    }
}
