package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class k69 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final gn f;
    public final gn g;
    public final gn h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public k69(ProfileStoriesView profileStoriesView, TL_stories.StoryItem storyItem) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        ad0 ad0Var = new ad0((k0c) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        a73 a73Var = a73.h;
        this.f = new gn(420L, profileStoriesView, a73Var);
        this.g = new gn(420L, profileStoriesView, a73Var);
        this.h = new gn(420L, profileStoriesView, a73Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = storyItem.id;
        imageReceiver.o0(bm.M(200.0f));
        imageReceiver.n0(profileStoriesView);
        this.l = storyItem.media instanceof TLRPC.TL_messageMediaVideoStream;
        if (profileStoriesView.y) {
            imageReceiver.H();
        }
        u75[] u75VarArr = oib.a;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
            TLObject d2 = pk7.u1(imageReceiver.d).d2(storyItem.dialogId);
            ad0Var.k(d2);
            imageReceiver.S(d2, ad0Var, null);
            return;
        }
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.X(gu5.c(uf4.y(document.thumbs, bm.M(25.0f), false, null, true), storyItem.media.document), "25_25", null, null, fu5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                return;
            }
            photo = messageMedia.photo;
        } else {
            photo = null;
        }
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.W(null, null, gu5.i(uf4.y(arrayList, bm.M(25.0f), false, null, true), photo), "25_25", null, null, fu5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
