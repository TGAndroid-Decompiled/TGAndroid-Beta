package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class i1e extends TLMethod {
    public w7c bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        lud ludVar;
        if (i != 828000628) {
            if (i != 1658259128) {
                ludVar = null;
            } else {
                ludVar = new lud();
            }
        } else {
            ludVar = new lud();
        }
        return (lud) TLObject.TLdeserialize("users.Users", ludVar, inputSerializedData, i, z);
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
