package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class odb extends TL_stories.StoryItem {
    public final qdb a;

    public odb(qdb qdbVar, long j, mrb mrbVar) {
        this.a = qdbVar;
        this.dialogId = j;
        TLRPC.MessageMedia messageMedia = mrbVar.media;
        this.media = messageMedia;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            document.date = mrbVar.date;
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null) {
            photo.date = mrbVar.date;
        }
    }
}
