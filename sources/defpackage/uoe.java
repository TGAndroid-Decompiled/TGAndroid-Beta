package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class uoe {
    public static dbd a(long j, long j2, InputSerializedData inputSerializedData, int i, boolean z) {
        int i2;
        dbd TLdeserialize = dbd.TLdeserialize(inputSerializedData, i, z);
        if (!(TLdeserialize instanceof TLRPC.TL_videoSize_layer127) && !(TLdeserialize instanceof TLRPC.TL_videoSize_layer115) && TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.type) && (j != 0 || j2 != 0)) {
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            TLdeserialize.location = tL_fileLocationToBeDeprecated;
            if (i2 != 0) {
                tL_fileLocationToBeDeprecated.volume_id = -j;
                tL_fileLocationToBeDeprecated.local_id = TLdeserialize.type.charAt(0);
                return TLdeserialize;
            }
            tL_fileLocationToBeDeprecated.volume_id = -j2;
            tL_fileLocationToBeDeprecated.local_id = TLdeserialize.type.charAt(0) + 1000;
        }
        return TLdeserialize;
    }
}
