package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class okb extends TLObject {
    public ArrayList<pkb> colors;
    private int flags;
    public TLRPC.Document icon;
    public String name;

    public static okb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1297663893 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.colors = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (okb) TLObject.TLdeserialize("attachMenuBotIcon", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "attachMenuBotIcon";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.name = inputSerializedData.readString(z);
        this.icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.colors = Vector.deserialize(inputSerializedData, new nkb((byte) 0), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1297663893);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.name);
        this.icon.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.colors);
        }
    }
}
