package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum pnc implements TLEnum {
    profileTabFiles(-1422681088),
    profileTabGifs(-1564412267),
    profileTabGifts(1296815210),
    profileTabLinks(-748329831),
    profileTabMedia(1925597525),
    profileTabMusic(-1624780178),
    profileTabPosts(-1181952362),
    profileTabVoice(-461960914);
    
    private final int constructor;

    pnc(int i) {
        this.constructor = i;
    }

    public static pnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        pnc pncVar;
        switch (i) {
            case -1624780178:
                pncVar = profileTabMusic;
                break;
            case -1564412267:
                pncVar = profileTabGifs;
                break;
            case -1422681088:
                pncVar = profileTabFiles;
                break;
            case -1181952362:
                pncVar = profileTabPosts;
                break;
            case -748329831:
                pncVar = profileTabLinks;
                break;
            case -461960914:
                pncVar = profileTabVoice;
                break;
            case 1296815210:
                pncVar = profileTabGifts;
                break;
            case 1925597525:
                pncVar = profileTabMedia;
                break;
            default:
                pncVar = null;
                break;
        }
        if (pncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return pncVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
