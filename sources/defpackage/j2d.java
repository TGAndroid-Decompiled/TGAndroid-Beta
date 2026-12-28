package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class j2d extends TLObject {
    public ArrayList<TLRPC.WebPageAttribute> attributes = new ArrayList<>();
    public String author;
    public fhc cached_page;
    public int date;
    public String description;
    public String display_url;
    public String displayedText;
    public TLRPC.Document document;
    public int embed_height;
    public String embed_url;
    public int embed_width;
    public int flags;
    public int hash;
    public long id;
    public TLRPC.Photo photo;
    public String site_name;
    public String title;
    public String type;
    public String url;
    public boolean video_cover_photo;

    public static j2d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject j2dVar;
        switch (i) {
            case -2054908813:
                j2dVar = new j2d();
                break;
            case -1558273867:
                j2dVar = new TLRPC.TL_webPage_old();
                break;
            case -1328464313:
                j2dVar = new j2d();
                break;
            case -981018084:
                j2dVar = new j2d();
                break;
            case -897446185:
                j2dVar = new TLRPC.TL_webPage_layer58();
                break;
            case -736472729:
                j2dVar = new TLRPC.TL_webPageUrlPending();
                break;
            case -392411726:
                j2dVar = new j2d();
                break;
            case -350980120:
                j2dVar = new j2d();
                break;
            case -94051982:
                j2dVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                j2dVar = new j2d();
                break;
            case 1594340540:
                j2dVar = new j2d();
                break;
            case 1930545681:
                j2dVar = new j2d();
                break;
            default:
                j2dVar = null;
                break;
        }
        return (j2d) TLObject.TLdeserialize("WebPage", j2dVar, inputSerializedData, i, z);
    }
}
