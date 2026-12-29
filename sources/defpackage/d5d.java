package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class d5d extends TLObject {
    public ArrayList<TLRPC.WebPageAttribute> attributes = new ArrayList<>();
    public String author;
    public xjc cached_page;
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

    public static d5d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject d5dVar;
        switch (i) {
            case -2054908813:
                d5dVar = new d5d();
                break;
            case -1558273867:
                d5dVar = new TLRPC.TL_webPage_old();
                break;
            case -1328464313:
                d5dVar = new d5d();
                break;
            case -981018084:
                d5dVar = new d5d();
                break;
            case -897446185:
                d5dVar = new TLRPC.TL_webPage_layer58();
                break;
            case -736472729:
                d5dVar = new TLRPC.TL_webPageUrlPending();
                break;
            case -392411726:
                d5dVar = new d5d();
                break;
            case -350980120:
                d5dVar = new d5d();
                break;
            case -94051982:
                d5dVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                d5dVar = new d5d();
                break;
            case 1594340540:
                d5dVar = new d5d();
                break;
            case 1930545681:
                d5dVar = new d5d();
                break;
            default:
                d5dVar = null;
                break;
        }
        return (d5d) TLObject.TLdeserialize("WebPage", d5dVar, inputSerializedData, i, z);
    }
}
