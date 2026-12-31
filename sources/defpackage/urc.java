package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public abstract class urc extends TLObject {
    public String email;
    public urc parentRichText;
    public urc text;
    public ArrayList<urc> texts = new ArrayList<>();
    public String url;
    public long webpage_id;

    public static urc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject urcVar;
        switch (i) {
            case -1769551024:
                urcVar = new urc();
                break;
            case -1678197867:
                urcVar = new urc();
                break;
            case -1657885545:
                urcVar = new urc();
                break;
            case -1570679104:
                urcVar = new urc();
                break;
            case -1514906069:
                urcVar = new urc();
                break;
            case -1402305622:
                urcVar = new urc();
                break;
            case -1345872682:
                urcVar = new TL_iv.textButton();
                break;
            case -1185513171:
                urcVar = new urc();
                break;
            case -1054465340:
                urcVar = new urc();
                break;
            case -984177571:
                urcVar = new urc();
                break;
            case -939827711:
                urcVar = new urc();
                break;
            case -853225660:
                urcVar = new urc();
                break;
            case -653089380:
                urcVar = new urc();
                break;
            case -599948721:
                urcVar = new urc();
                break;
            case -564523562:
                urcVar = new urc();
                break;
            case -311786236:
                urcVar = new urc();
                break;
            case 27917308:
                urcVar = new urc();
                break;
            case 50276819:
                urcVar = new urc();
                break;
            case 55281185:
                urcVar = new urc();
                break;
            case 136105807:
                urcVar = new urc();
                break;
            case 483104362:
                urcVar = new urc();
                break;
            case 616720265:
                urcVar = new urc();
                break;
            case 894777186:
                urcVar = new urc();
                break;
            case 1009288385:
                urcVar = new urc();
                break;
            case 1020437354:
                urcVar = new urc();
                break;
            case 1277844834:
                urcVar = new urc();
                break;
            case 1368728810:
                urcVar = new urc();
                break;
            case 1730456516:
                urcVar = new urc();
                break;
            case 1816074681:
                urcVar = new urc();
                break;
            case 1950782688:
                urcVar = new urc();
                break;
            case 2073958401:
                urcVar = new urc();
                break;
            case 2120376535:
                urcVar = new urc();
                break;
            default:
                urcVar = null;
                break;
        }
        return (urc) TLObject.TLdeserialize("RichText", urcVar, inputSerializedData, i, z);
    }
}
