package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class brd extends TLMethod {
    public h2c channel;
    public ArrayList<b9c> users = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kcd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.inviteToChannel";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-907854508);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
