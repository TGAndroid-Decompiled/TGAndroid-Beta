package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ezc extends rvc {
    public zkc notify_settings;
    public mjc peer;

    @Override
    public final String getName() {
        return "updateNotifySettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1613493288:
                tLObject = new TLObject();
                break;
            case -1261946036:
                tLObject = new TLObject();
                break;
            case -1103664743:
                tLObject = new TLObject();
                break;
            case -1073230141:
                tLObject = new TLObject();
                break;
            case -703403793:
                tLObject = new TLObject();
                break;
            case 577659656:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        this.peer = (mjc) TLObject.TLdeserialize("NotifyPeer", tLObject, inputSerializedData, readInt32, z);
        this.notify_settings = zkc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1094555409);
        this.peer.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
