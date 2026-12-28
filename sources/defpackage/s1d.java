package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class s1d extends TLObject {
    public long access_hash;
    public boolean creator;
    public boolean dark;
    public TLRPC.Document document;
    public int flags;
    public long id;
    public boolean isDefault;
    public boolean pattern;
    public t1d settings;
    public String slug;
    public Bitmap stripedThumb;
    public Drawable thumbDrawable;
    public String uploadingImage;

    public static s1d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_wallPaperNoFile_layer128;
        switch (i) {
            case -1963717851:
                tL_wallPaperNoFile_layer128 = new TLRPC.TL_wallPaperNoFile_layer128();
                break;
            case -1539849235:
                tL_wallPaperNoFile_layer128 = new TLObject();
                break;
            case -528465642:
                tL_wallPaperNoFile_layer128 = new TLObject();
                break;
            case -263220756:
                tL_wallPaperNoFile_layer128 = new TLRPC.TL_wallPaper_layer94();
                break;
            default:
                tL_wallPaperNoFile_layer128 = null;
                break;
        }
        return (s1d) TLObject.TLdeserialize("WallPaper", tL_wallPaperNoFile_layer128, inputSerializedData, i, z);
    }
}
