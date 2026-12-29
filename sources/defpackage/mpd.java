package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class mpd extends TLMethod {
    public vnc settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1910827608 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (vnc) TLObject.TLdeserialize("reactionsNotifySettings", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.setReactionsNotifySettings";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(829220168);
        this.settings.serializeToStream(outputSerializedData);
    }
}
