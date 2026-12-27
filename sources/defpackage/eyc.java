package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class eyc extends TLMethod {
    public TLRPC.InputChannel channel;
    public ArrayList<Integer> id = new ArrayList<>();

    public static eyc a(int i, NativeByteBuffer nativeByteBuffer) {
        eyc eycVar;
        if (-2067661490 != i) {
            eycVar = null;
        } else {
            eycVar = new eyc();
        }
        return (eyc) TLObject.TLdeserialize("channels.deleteMessages", eycVar, (InputSerializedData) nativeByteBuffer, i, false);
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ukc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.deleteMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel = TLRPC.InputChannel.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2067661490);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }
}
