package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class lpd extends TLMethod {
    public b9c bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        wid widVar;
        if (i != 828000628) {
            if (i != 1658259128) {
                widVar = null;
            } else {
                widVar = new wid();
            }
        } else {
            widVar = new wid();
        }
        return (wid) TLObject.TLdeserialize("users.Users", widVar, inputSerializedData, i, z);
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
