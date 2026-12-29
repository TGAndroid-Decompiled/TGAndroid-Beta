package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class o3e extends TLMethod {
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    private int flags;
    public String message;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1936029524 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (fhd) TLObject.TLdeserialize("messages.webPagePreview", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getWebPagePreview";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1460498287);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }
}
