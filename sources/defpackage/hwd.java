package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hwd extends TLMethod {
    private int flags;
    public ArrayList<Integer> id = new ArrayList<>();
    public boolean revoke;

    public static hwd a(int i, NativeByteBuffer nativeByteBuffer) {
        hwd hwdVar;
        if (-443640366 != i) {
            hwdVar = null;
        } else {
            hwdVar = new hwd();
        }
        return (hwd) TLObject.TLdeserialize("messages.deleteMessages", hwdVar, (InputSerializedData) nativeByteBuffer, i, false);
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return x9d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.deleteMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.revoke = TLObject.hasFlag(readInt32, 1);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-443640366);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serializeInt(outputSerializedData, this.id);
    }
}
