package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class cnc extends TLObject {
    public static cnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        onc oncVar;
        switch (i) {
            case -1955338397:
                oncVar = new TLObject();
                break;
            case -1198497870:
                oncVar = new jnc();
                break;
            case -463335103:
                oncVar = new onc();
                break;
            case -320241333:
                oncVar = new TLObject();
                break;
            case -156895185:
                oncVar = new TLObject();
                break;
            case -135735141:
                oncVar = new TLObject();
                break;
            case -125240806:
                oncVar = new TLObject();
                break;
            case -123988:
                oncVar = new TLObject();
                break;
            case 558242653:
                oncVar = new TLObject();
                break;
            case 1103656293:
                ?? tLObject = new TLObject();
                tLObject.chats = new ArrayList<>();
                oncVar = tLObject;
                break;
            case 1698855810:
                oncVar = new TLObject();
                break;
            case 1796427406:
                ?? tLObject2 = new TLObject();
                tLObject2.chats = new ArrayList<>();
                oncVar = tLObject2;
                break;
            default:
                oncVar = null;
                break;
        }
        return (cnc) TLObject.TLdeserialize("PrivacyRule", oncVar, inputSerializedData, i, z);
    }
}
