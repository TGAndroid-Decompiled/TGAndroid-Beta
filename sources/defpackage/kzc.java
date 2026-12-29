package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class kzc extends rvc {
    private int flags;
    public ukc peer;
    public m4d wallpaper;
    public boolean wallpaper_overridden;

    @Override
    public final String getName() {
        return "updatePeerWallpaper";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.wallpaper_overridden = TLObject.hasFlag(readInt32, 2);
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.wallpaper = m4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1371598819);
        int flag = TLObject.setFlag(this.flags, 2, this.wallpaper_overridden);
        this.flags = flag;
        if (this.wallpaper != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
    }
}
