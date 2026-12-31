package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class e0d extends TLObject {
    public ArrayList<Integer> albums;
    public String attachPath;
    public String caption;
    public boolean close_friends;
    public boolean contacts;
    public int date;
    public String detectedLng;
    public long dialogId;
    public boolean edited;
    public int expire_date;
    public int fileReference;
    public String firstFramePath;
    public int flags;
    public bnc from_id;
    public d0d fwd_from;
    public int id;
    public boolean isPublic;
    public boolean justUploaded;
    public long lastUpdateTime;
    public mfc media;
    public int messageId;
    public int messageType;
    public boolean min;
    public TLRPC.Document music;
    public boolean noforwards;
    public boolean out;
    public rcb parsedPrivacy;
    public boolean pinned;
    public boolean selected_contacts;
    public int sent_paid_reaction_count;
    public pmc sent_paid_reaction_privacy;
    public qqc sent_reaction;
    public boolean translated;
    public String translatedLng;
    public TLRPC.TL_textWithEntities translatedText;
    public x0d views;
    public ArrayList<fec> entities = new ArrayList<>();
    public ArrayList<r9c> media_areas = new ArrayList<>();
    public ArrayList<ypc> privacy = new ArrayList<>();

    public static e0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        e0d e0dVar;
        switch (i) {
            case -1352440415:
                e0dVar = new e0d();
                break;
            case -487799091:
                e0dVar = new e0d();
                break;
            case -302947087:
                e0dVar = new e0d();
                break;
            case -5388013:
                e0dVar = new e0d();
                break;
            case 379894076:
                e0dVar = new e0d();
                break;
            case 1153718222:
                e0dVar = new e0d();
                break;
            case 1374088783:
                e0dVar = new e0d();
                break;
            case 1445635639:
                e0dVar = new e0d();
                break;
            case 2041735716:
                e0dVar = new e0d();
                break;
            default:
                e0dVar = null;
                break;
        }
        return (e0d) TLObject.TLdeserialize("StoryItem", e0dVar, inputSerializedData, i, z);
    }
}
