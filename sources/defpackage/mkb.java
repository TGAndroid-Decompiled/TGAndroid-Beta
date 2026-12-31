package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class mkb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<wkb> peer_types = new ArrayList<>();
    public ArrayList<okb> icons = new ArrayList<>();

    public static mkb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_attachMenuBot_layer162;
        if (i != -928371502) {
            if (i != -653423106) {
                if (i != -381896846) {
                    tL_attachMenuBot_layer162 = null;
                } else {
                    tL_attachMenuBot_layer162 = new mkb();
                }
            } else {
                tL_attachMenuBot_layer162 = new mkb();
            }
        } else {
            tL_attachMenuBot_layer162 = new TLRPC.TL_attachMenuBot_layer162();
        }
        return (mkb) TLObject.TLdeserialize("AttachMenuBot", tL_attachMenuBot_layer162, inputSerializedData, i, z);
    }
}
