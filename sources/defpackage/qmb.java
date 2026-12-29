package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class qmb extends eu5 {
    public final ArrayList a;
    public float b;
    public float c;
    public float d;
    public float e;

    public qmb(TL_stories.StoryItem storyItem) {
        for (int i = 0; i < storyItem.media_areas.size(); i++) {
            if (storyItem.media_areas.get(i) instanceof wdc) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new nmb(this, (wdc) storyItem.media_areas.get(i)));
            } else if (storyItem.media_areas.get(i) instanceof zdc) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new pmb(this, (zdc) storyItem.media_areas.get(i)));
            }
        }
    }

    @Override
    public final void a(ImageReceiver imageReceiver) {
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((mmb) arrayList.get(i)).c(imageReceiver.e);
                ((mmb) arrayList.get(i)).b(true);
            }
        }
    }
}
