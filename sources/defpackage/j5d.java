package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j5d extends TLMethod {
    public TLRPC.InputUser bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1816172929 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (l1c) TLObject.TLdeserialize("attachMenuBotsBot", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getAttachMenuBot";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1998676370);
        this.bot.serializeToStream(outputSerializedData);
    }
}
