package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class toc extends TLObject {
    public bnc added_by;
    public int date;
    public v2c input_media;
    public mfc media;
    public byte[] option;
    public long shuffle_hash;
    public TLRPC.TL_textWithEntities text = new TLRPC.TL_textWithEntities();
    public int unshuffled_index;

    public static toc a(InputSerializedData inputSerializedData, int i, boolean z) {
        toc tocVar;
        switch (i) {
            case -15277366:
                tocVar = new toc();
                break;
            case 429911446:
                tocVar = new toc();
                break;
            case 1266514026:
                tocVar = new toc();
                break;
            case 1823064809:
                tocVar = new toc();
                break;
            default:
                tocVar = null;
                break;
        }
        return (toc) TLObject.TLdeserialize("PollAnswer", tocVar, inputSerializedData, i, z);
    }
}
