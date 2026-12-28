package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public abstract class oqb extends TLObject {
    public TL_bots.botAppSettings app_settings;
    public ArrayList<lqb> commands = new ArrayList<>();
    public String description;
    public TLRPC.Document description_document;
    public TLRPC.Photo description_photo;
    public int flags;
    public boolean has_preview_medias;
    public jrb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public TL_bots.BotVerifierSettings verifier_settings;

    public static oqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject oqbVar;
        switch (i) {
            case -2109505932:
                oqbVar = new oqb();
                break;
            case -1892676777:
                oqbVar = new oqb();
                break;
            case -1729618630:
                oqbVar = new TL_bots.TL_botInfo_layer131();
                break;
            case -1154598962:
                oqbVar = new TL_bots.TL_botInfoEmpty_layer48();
                break;
            case -468280483:
                oqbVar = new TL_bots.TL_botInfo_layer140();
                break;
            case 164583517:
                oqbVar = new TL_bots.TL_botInfo_layer48();
                break;
            case 460632885:
                oqbVar = new TL_bots.TL_botInfo_layer139();
                break;
            case 912290611:
                oqbVar = new oqb();
                break;
            case 1300890265:
                oqbVar = new oqb();
                break;
            default:
                oqbVar = null;
                break;
        }
        return (oqb) TLObject.TLdeserialize("BotInfo", oqbVar, inputSerializedData, i, z);
    }
}
