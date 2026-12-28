package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hqd extends TLMethod {
    public h2c channel;
    public ArrayList<Integer> id = new ArrayList<>();

    public static hqd a(int i, NativeByteBuffer nativeByteBuffer) {
        hqd hqdVar;
        if (-2067661490 != i) {
            hqdVar = null;
        } else {
            hqdVar = new hqd();
        }
        return (hqd) TLObject.TLdeserialize("channels.deleteMessages", hqdVar, (InputSerializedData) nativeByteBuffer, i, false);
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return x9d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.deleteMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel = h2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2067661490);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }
}
