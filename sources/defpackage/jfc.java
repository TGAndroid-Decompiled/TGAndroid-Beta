package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class jfc extends TLObject {
    public int channel_post;
    public int date;
    public int flags;
    public bnc from_id;
    public String from_name;
    public boolean imported;
    public String post_author;
    public String psa_type;
    public int saved_date;
    public bnc saved_from_id;
    public int saved_from_msg_id;
    public String saved_from_name;
    public bnc saved_from_peer;
    public boolean saved_out;

    public static jfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_messageFwdHeader_layer68;
        switch (i) {
            case -947462709:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer68();
                break;
            case -332168592:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer112();
                break;
            case -85986132:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer72();
                break;
            case 893020267:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer118();
                break;
            case 1313731771:
                tL_messageFwdHeader_layer68 = new TLObject();
                break;
            case 1436466797:
                tL_messageFwdHeader_layer68 = new TLRPC.TL_messageFwdHeader_layer96();
                break;
            case 1601666510:
                tL_messageFwdHeader_layer68 = new TLObject();
                break;
            default:
                tL_messageFwdHeader_layer68 = null;
                break;
        }
        return (jfc) TLObject.TLdeserialize("MessageFwdHeader", tL_messageFwdHeader_layer68, inputSerializedData, i, z);
    }
}
