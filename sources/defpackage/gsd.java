package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gsd extends TLMethod {
    public sbc bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qld qldVar;
        if (i != 828000628) {
            if (i != 1658259128) {
                qldVar = null;
            } else {
                qldVar = new qld();
            }
        } else {
            qldVar = new qld();
        }
        return (qld) TLObject.TLdeserialize("users.Users", qldVar, inputSerializedData, i, z);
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
