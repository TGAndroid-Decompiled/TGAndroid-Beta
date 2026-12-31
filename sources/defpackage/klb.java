package defpackage;

import android.graphics.Path;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class klb extends TLObject {
    public int background_color;
    public int background_dark_color;
    public int flags;
    public int header_color;
    public int header_dark_color;
    public byte[] placeholder_path;
    public Path placeholder_svg_path;

    @Override
    public final String getName() {
        return "botAppSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.placeholder_path = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.background_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.background_dark_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.header_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.header_dark_color = inputSerializedData.readInt32(z);
        }
        byte[] bArr = this.placeholder_path;
        if (bArr != null) {
            this.placeholder_svg_path = jjb.b(jjb.a(bArr));
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-912582320);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.placeholder_path);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.background_color);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.background_dark_color);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.header_color);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.header_dark_color);
        }
    }
}
