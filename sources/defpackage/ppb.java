package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ppb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<ypb> peer_types = new ArrayList<>();
    public ArrayList<qpb> icons = new ArrayList<>();

    public static ppb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_attachMenuBot_layer162;
        if (i != -928371502) {
            if (i != -653423106) {
                if (i != -381896846) {
                    tL_attachMenuBot_layer162 = null;
                } else {
                    tL_attachMenuBot_layer162 = new ppb();
                }
            } else {
                tL_attachMenuBot_layer162 = new ppb();
            }
        } else {
            tL_attachMenuBot_layer162 = new TLRPC.TL_attachMenuBot_layer162();
        }
        return (ppb) TLObject.TLdeserialize("AttachMenuBot", tL_attachMenuBot_layer162, inputSerializedData, i, z);
    }
}
