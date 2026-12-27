package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;
public enum e7c implements TLEnum {
    profileTabFiles(-1422681088),
    profileTabGifs(-1564412267),
    profileTabGifts(1296815210),
    profileTabLinks(-748329831),
    profileTabMedia(1925597525),
    profileTabMusic(-1624780178),
    profileTabPosts(-1181952362),
    profileTabVoice(-461960914);
    
    private final int constructor;

    e7c(int i) {
        this.constructor = i;
    }

    public static e7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        e7c e7cVar;
        switch (i) {
            case -1624780178:
                e7cVar = profileTabMusic;
                break;
            case -1564412267:
                e7cVar = profileTabGifs;
                break;
            case -1422681088:
                e7cVar = profileTabFiles;
                break;
            case -1181952362:
                e7cVar = profileTabPosts;
                break;
            case -748329831:
                e7cVar = profileTabLinks;
                break;
            case -461960914:
                e7cVar = profileTabVoice;
                break;
            case 1296815210:
                e7cVar = profileTabGifts;
                break;
            case 1925597525:
                e7cVar = profileTabMedia;
                break;
            default:
                e7cVar = null;
                break;
        }
        if (e7cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return e7cVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
