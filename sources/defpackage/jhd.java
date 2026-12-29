package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class jhd extends TLObject {
    public ArrayList<msb> open_urls;
    public String title;

    @Override
    public final String getName() {
        return "payments.bankCardData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.open_urls = Vector.deserialize(inputSerializedData, new bgd((byte) 8), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1042605427);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.open_urls);
    }
}
