package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class u0c extends TLObject {
    public String alt;
    public double duration;
    public String file_name;
    public int flags;
    public int h;
    public boolean mask;
    public ldc mask_coords;
    public boolean nosound;
    public String performer;
    public int preload_prefix_size;
    public boolean round_message;
    public oac stickerset;
    public boolean supports_streaming;
    public String title;
    public String video_codec;
    public double video_start_ts;
    public boolean voice;
    public int w;
    public byte[] waveform;

    public static u0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1744710921:
                tLObject = new TLObject();
                break;
            case -1739392570:
                tLObject = new TLRPC.TL_documentAttributeAudio();
                break;
            case -1723033470:
                tLObject = new TLRPC.TL_documentAttributeSticker_old2();
                break;
            case -745541182:
                tLObject = new c1c((byte) 0);
                break;
            case -556656416:
                tLObject = new TLRPC.TL_documentAttributeAudio_layer45();
                break;
            case -83208409:
                tLObject = new TLRPC.TL_documentAttributeSticker_old();
                break;
            case -48981863:
                tLObject = new TLObject();
                break;
            case 85215461:
                tLObject = new TLRPC.TL_documentAttributeAudio_old();
                break;
            case 250621158:
                tLObject = new TLRPC.TL_documentAttributeVideo_layer159();
                break;
            case 297109817:
                tLObject = new TLObject();
                break;
            case 358154344:
                tLObject = new TLObject();
                break;
            case 389652397:
                tLObject = new c1c((byte) 1);
                break;
            case 884090137:
                tLObject = new TLObject();
                break;
            case 978674434:
                tLObject = new TLRPC.TL_documentAttributeSticker_layer55();
                break;
            case 1137015880:
                tLObject = new c1c((byte) 2);
                break;
            case 1494273227:
                tLObject = new TLRPC.TL_documentAttributeVideo_layer65();
                break;
            case 1662637586:
                tLObject = new TLObject();
                break;
            case 1815593308:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (u0c) TLObject.TLdeserialize("DocumentAttribute", tLObject, inputSerializedData, i, z);
    }
}
