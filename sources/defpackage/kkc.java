package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class kkc extends TLObject {
    public static kkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        wkc wkcVar;
        switch (i) {
            case -1955338397:
                wkcVar = new TLObject();
                break;
            case -1198497870:
                wkcVar = new rkc();
                break;
            case -463335103:
                wkcVar = new wkc();
                break;
            case -320241333:
                wkcVar = new TLObject();
                break;
            case -156895185:
                wkcVar = new TLObject();
                break;
            case -135735141:
                wkcVar = new TLObject();
                break;
            case -125240806:
                wkcVar = new TLObject();
                break;
            case -123988:
                wkcVar = new TLObject();
                break;
            case 558242653:
                wkcVar = new TLObject();
                break;
            case 1103656293:
                ?? tLObject = new TLObject();
                tLObject.chats = new ArrayList<>();
                wkcVar = tLObject;
                break;
            case 1698855810:
                wkcVar = new TLObject();
                break;
            case 1796427406:
                ?? tLObject2 = new TLObject();
                tLObject2.chats = new ArrayList<>();
                wkcVar = tLObject2;
                break;
            default:
                wkcVar = null;
                break;
        }
        return (kkc) TLObject.TLdeserialize("PrivacyRule", wkcVar, inputSerializedData, i, z);
    }
}
