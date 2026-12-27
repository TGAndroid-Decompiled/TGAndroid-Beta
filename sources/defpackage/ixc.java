package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ixc extends TLMethod {
    public TLRPC.InputUser bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        nqc nqcVar;
        if (i != 828000628) {
            if (i != 1658259128) {
                nqcVar = null;
            } else {
                nqcVar = new nqc();
            }
        } else {
            nqcVar = new nqc();
        }
        return (nqc) TLObject.TLdeserialize("users.Users", nqcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.getBotRecommendations";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1581840363);
        this.bot.serializeToStream(outputSerializedData);
    }
}
