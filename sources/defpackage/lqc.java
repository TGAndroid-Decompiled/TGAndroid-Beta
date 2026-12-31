package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum lqc implements TLEnum {
    profileTabFiles(-1422681088),
    profileTabGifs(-1564412267),
    profileTabGifts(1296815210),
    profileTabLinks(-748329831),
    profileTabMedia(1925597525),
    profileTabMusic(-1624780178),
    profileTabPosts(-1181952362),
    profileTabVoice(-461960914);
    
    private final int constructor;

    lqc(int i) {
        this.constructor = i;
    }

    public static lqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        lqc lqcVar;
        switch (i) {
            case -1624780178:
                lqcVar = profileTabMusic;
                break;
            case -1564412267:
                lqcVar = profileTabGifs;
                break;
            case -1422681088:
                lqcVar = profileTabFiles;
                break;
            case -1181952362:
                lqcVar = profileTabPosts;
                break;
            case -748329831:
                lqcVar = profileTabLinks;
                break;
            case -461960914:
                lqcVar = profileTabVoice;
                break;
            case 1296815210:
                lqcVar = profileTabGifts;
                break;
            case 1925597525:
                lqcVar = profileTabMedia;
                break;
            default:
                lqcVar = null;
                break;
        }
        if (lqcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return lqcVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
