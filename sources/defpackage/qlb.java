package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class qlb extends TLObject {
    public klb app_settings;
    public ArrayList<nlb> commands = new ArrayList<>();
    public String description;
    public TLRPC.Document description_document;
    public TLRPC.Photo description_photo;
    public int flags;
    public boolean has_preview_medias;
    public tmb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public bnb verifier_settings;

    public static qlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        qlb qlbVar;
        switch (i) {
            case -2109505932:
                qlbVar = new qlb();
                break;
            case -1892676777:
                qlbVar = new qlb();
                break;
            case -1729618630:
                qlbVar = new qlb();
                break;
            case -1154598962:
                qlbVar = new qlb();
                break;
            case -468280483:
                qlbVar = new qlb();
                break;
            case 164583517:
                qlbVar = new qlb();
                break;
            case 460632885:
                qlbVar = new qlb();
                break;
            case 912290611:
                qlbVar = new qlb();
                break;
            case 1300890265:
                qlbVar = new qlb();
                break;
            default:
                qlbVar = null;
                break;
        }
        return (qlb) TLObject.TLdeserialize("BotInfo", qlbVar, inputSerializedData, i, z);
    }
}
