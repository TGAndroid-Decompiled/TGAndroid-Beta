package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class dsb extends TLObject {
    public wrb bot;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "attachMenuBotsBot";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot = wrb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1816172929);
        this.bot.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
