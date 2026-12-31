package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class knc extends TLObject {
    public fjc android_sound;
    public int flags;
    public fjc ios_sound;
    public int mute_until;
    public fjc other_sound;
    public boolean show_previews;
    public boolean silent;
    public fjc stories_android_sound;
    public boolean stories_hide_sender;
    public fjc stories_ios_sound;
    public boolean stories_muted;
    public fjc stories_other_sound;

    public static knc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mncVar;
        switch (i) {
            case -1923214866:
                mncVar = new mnc((byte) 2);
                break;
            case -1721619444:
                mncVar = new TLObject();
                break;
            case -1697798976:
                mncVar = new TLRPC.TL_peerNotifySettings_layer77();
                break;
            case -1472527322:
                mncVar = new mnc((byte) 1);
                break;
            case -1353671392:
                mncVar = new mnc((byte) 0);
                break;
            case 1889961234:
                mncVar = new TLRPC.TL_peerNotifySettingsEmpty_layer77();
                break;
            default:
                mncVar = null;
                break;
        }
        return (knc) TLObject.TLdeserialize("PeerNotifySettings", mncVar, inputSerializedData, i, z);
    }
}
