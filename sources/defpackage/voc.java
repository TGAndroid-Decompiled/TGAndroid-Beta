package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class voc extends uoc {
    private int flags;
    public ArrayList<toc> gasless_messages;
    public ArrayList<toc> messages;
    public String sale_address;

    @Override
    public final String getName() {
        return "payments.starGiftOnchainFixedSalePayload";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.sale_address = inputSerializedData.readString(z);
        this.messages = Vector.deserialize(inputSerializedData, new fjc((byte) 25), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.gasless_messages = Vector.deserialize(inputSerializedData, new fjc((byte) 25), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-2097560905);
        int i = this.flags;
        if (this.gasless_messages != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.sale_address);
        Vector.serialize(outputSerializedData, this.messages);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.gasless_messages);
        }
    }
}
