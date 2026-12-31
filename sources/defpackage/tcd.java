package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class tcd extends TLObject {
    public ArrayList<ucd> attributes = new ArrayList<>();
    public String author;
    public vjc cached_page;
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

    public static tcd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        tcd tcdVar;
        switch (i) {
            case -2054908813:
                tcdVar = new tcd();
                break;
            case -1558273867:
                tcdVar = new tcd();
                tcdVar.hash = 0;
                break;
            case -1328464313:
                tcdVar = new tcd();
                break;
            case -981018084:
                tcdVar = new tcd();
                break;
            case -897446185:
                tcdVar = new tcd();
                tcdVar.hash = 0;
                break;
            case -736472729:
                tcdVar = new TLRPC.TL_webPageUrlPending();
                break;
            case -392411726:
                tcdVar = new tcd();
                break;
            case -350980120:
                tcdVar = new tcd();
                break;
            case -94051982:
                tcdVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                tcdVar = new tcd();
                break;
            case 1594340540:
                tcdVar = new tcd();
                break;
            case 1930545681:
                tcdVar = new tcd();
                break;
            default:
                tcdVar = null;
                break;
        }
        return (tcd) TLObject.TLdeserialize("WebPage", tcdVar, inputSerializedData, i, z);
    }
}
