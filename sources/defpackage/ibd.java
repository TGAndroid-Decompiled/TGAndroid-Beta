package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ibd extends TLObject {
    public long access_hash;
    public boolean creator;
    public boolean dark;
    public TLRPC.Document document;
    public int flags;
    public long id;
    public boolean isDefault;
    public boolean pattern;
    public jbd settings;
    public String slug;
    public Bitmap stripedThumb;
    public Drawable thumbDrawable;
    public String uploadingImage;

    public static ibd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.TL_wallPaper_layer94 tL_wallPaper_layer94;
        switch (i) {
            case -1963717851:
                ?? tLObject = new TLObject();
                tLObject.id = 0L;
                tL_wallPaper_layer94 = tLObject;
                break;
            case -1539849235:
                tL_wallPaper_layer94 = new TLObject();
                break;
            case -528465642:
                tL_wallPaper_layer94 = new TLObject();
                break;
            case -263220756:
                tL_wallPaper_layer94 = new TLRPC.TL_wallPaper_layer94();
                break;
            default:
                tL_wallPaper_layer94 = null;
                break;
        }
        return (ibd) TLObject.TLdeserialize("WallPaper", tL_wallPaper_layer94, inputSerializedData, i, z);
    }
}
