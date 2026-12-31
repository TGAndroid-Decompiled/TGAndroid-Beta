package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class elc extends wjc {
    public lyb geo;
    public int h;
    public int w;
    public int zoom;

    @Override
    public final String getName() {
        return "pageBlockMap";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.zoom = inputSerializedData.readInt32(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1538310410);
        this.geo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.zoom);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        this.caption.serializeToStream(outputSerializedData);
    }
}
