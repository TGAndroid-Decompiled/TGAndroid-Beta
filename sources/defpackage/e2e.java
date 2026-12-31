package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class e2e extends TLMethod {
    public c0c channel;
    public ArrayList<Integer> id = new ArrayList<>();

    public static e2e a(int i, NativeByteBuffer nativeByteBuffer) {
        e2e e2eVar;
        if (-2067661490 != i) {
            e2eVar = null;
        } else {
            e2eVar = new e2e();
        }
        return (e2e) TLObject.TLdeserialize("channels.deleteMessages", e2eVar, (InputSerializedData) nativeByteBuffer, i, false);
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return xkd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.deleteMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel = c0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2067661490);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }
}
