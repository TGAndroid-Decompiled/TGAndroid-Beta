package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public abstract class soe {
    public static void a(yzc yzcVar) {
        if (yzcVar.id != 0) {
            int size = yzcVar.thumbs.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = yzcVar.thumbs.get(i);
                if ((photoSize.location instanceof TLRPC.TL_fileLocationUnavailable) && !TextUtils.isEmpty(photoSize.type)) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
                    photoSize.location = tL_fileLocationToBeDeprecated;
                    tL_fileLocationToBeDeprecated.volume_id = -yzcVar.id;
                    tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0) + 2000;
                }
            }
        }
    }
}
