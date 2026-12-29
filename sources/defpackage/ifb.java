package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ifb extends TL_stories.StoryItem {
    public final jfb a;

    public ifb(jfb jfbVar, long j, utb utbVar) {
        this.a = jfbVar;
        this.dialogId = j;
        TLRPC.MessageMedia messageMedia = utbVar.media;
        this.media = messageMedia;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            document.date = utbVar.date;
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null) {
            photo.date = utbVar.date;
        }
    }
}
