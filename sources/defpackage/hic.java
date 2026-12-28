package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class hic extends TLObject {
    public pgc android_sound;
    public int flags;
    public pgc ios_sound;
    public int mute_until;
    public pgc other_sound;
    public boolean show_previews;
    public boolean silent;
    public pgc stories_android_sound;
    public boolean stories_hide_sender;
    public pgc stories_ios_sound;
    public boolean stories_muted;
    public pgc stories_other_sound;

    public static hic TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_peerNotifySettings_layer47;
        switch (i) {
            case -1923214866:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettings_layer47();
                break;
            case -1721619444:
                tL_peerNotifySettings_layer47 = new TLObject();
                break;
            case -1697798976:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettings_layer77();
                break;
            case -1472527322:
                tL_peerNotifySettings_layer47 = new TLObject();
                break;
            case -1353671392:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettings_layer139();
                break;
            case 1889961234:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettingsEmpty_layer77();
                break;
            default:
                tL_peerNotifySettings_layer47 = null;
                break;
        }
        return (hic) TLObject.TLdeserialize("PeerNotifySettings", tL_peerNotifySettings_layer47, inputSerializedData, i, z);
    }
}
