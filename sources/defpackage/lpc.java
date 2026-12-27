package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class lpc extends TLObject {
    public TLRPC.Photo photo;
    public ArrayList<TLRPC.User> users;

    public static lpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (539045032 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (lpc) TLObject.TLdeserialize("photos.photo", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "photos.photo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(539045032);
        this.photo.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
