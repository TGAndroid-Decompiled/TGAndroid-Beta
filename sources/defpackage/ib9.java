package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class ib9 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final hn f;
    public final hn g;
    public final hn h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public ib9(ProfileStoriesView profileStoriesView, TL_stories.StoryItem storyItem) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        ld0 ld0Var = new ld0((f6c) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        i83 i83Var = i83.h;
        this.f = new hn(420L, profileStoriesView, i83Var);
        this.g = new hn(420L, profileStoriesView, i83Var);
        this.h = new hn(420L, profileStoriesView, i83Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = storyItem.id;
        imageReceiver.p0(cm.M(200.0f));
        imageReceiver.o0(profileStoriesView);
        this.l = storyItem.media instanceof TLRPC.TL_messageMediaVideoStream;
        if (profileStoriesView.y) {
            imageReceiver.H();
        }
        ac5[] ac5VarArr = mob.a;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
            TLObject b2 = ep7.s1(imageReceiver.d).b2(storyItem.dialogId);
            ld0Var.k(b2);
            imageReceiver.T(b2, ld0Var, null);
            return;
        }
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.Y(qy5.c(kj4.x(document.thumbs, cm.M(25.0f), false, null, true), storyItem.media.document), "25_25", null, null, py5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                return;
            }
            photo = messageMedia.photo;
        } else {
            photo = null;
        }
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.X(null, null, qy5.i(kj4.x(arrayList, cm.M(25.0f), false, null, true), photo), "25_25", null, null, py5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
