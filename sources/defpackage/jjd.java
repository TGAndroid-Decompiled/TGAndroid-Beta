package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
public final class jjd extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<TL_phone.groupCallDonor> top_donors;
    public long total_stars;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "phone.groupCallStars";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.total_stars = inputSerializedData.readInt64(z);
        this.top_donors = Vector.deserialize(inputSerializedData, new bgd((byte) 21), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1658995418);
        outputSerializedData.writeInt64(this.total_stars);
        Vector.serialize(outputSerializedData, this.top_donors);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
