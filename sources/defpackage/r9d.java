package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class r9d extends q9d {
    public static final int constructor = -2100168954;

    @Override
    public String getName() {
        return "userProfilePhoto";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_video = TLObject.hasFlag(readInt32, 1);
        this.personal = TLObject.hasFlag(this.flags, 4);
        this.photo_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stripped_thumb = inputSerializedData.readByteArray(z);
        }
        this.dc_id = inputSerializedData.readInt32(z);
        long j = this.photo_id;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -j;
        tL_fileLocationToBeDeprecated.local_id = 97;
        this.photo_small = tL_fileLocationToBeDeprecated;
        long j2 = this.photo_id;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated2.volume_id = -j2;
        tL_fileLocationToBeDeprecated2.local_id = 99;
        this.photo_big = tL_fileLocationToBeDeprecated2;
        byte[] bArr = this.stripped_thumb;
        BitmapDrawable bitmapDrawable = null;
        if (bArr != null) {
            try {
                bitmapDrawable = new BitmapDrawable(sq5.B("b", bArr));
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        this.strippedBitmap = bitmapDrawable;
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2100168954);
        int flag = TLObject.setFlag(this.flags, 1, this.has_video);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.personal);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.photo_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeByteArray(this.stripped_thumb);
        }
        outputSerializedData.writeInt32(this.dc_id);
    }
}
