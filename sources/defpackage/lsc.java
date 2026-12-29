package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class lsc extends xrc {
    public boolean crafted;
    public TLRPC.Document document;
    int flags;

    @Override
    public final String getName() {
        return "starGiftAttributeModel";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.crafted = TLObject.hasFlag(readInt32, 1);
        this.name = inputSerializedData.readString(z);
        this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rarity = dsc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1448235490);
        int flag = TLObject.setFlag(this.flags, 1, this.crafted);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.name);
        this.document.serializeToStream(outputSerializedData);
        this.rarity.serializeToStream(outputSerializedData);
    }
}
