package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class vkb extends cu5 {
    public final ArrayList a;
    public float b;
    public float c;
    public float d;
    public float e;

    public vkb(TL_stories.StoryItem storyItem) {
        for (int i = 0; i < storyItem.media_areas.size(); i++) {
            if (storyItem.media_areas.get(i) instanceof ebc) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new skb(this, (ebc) storyItem.media_areas.get(i)));
            } else if (storyItem.media_areas.get(i) instanceof hbc) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new ukb(this, (hbc) storyItem.media_areas.get(i)));
            }
        }
    }

    @Override
    public final void a(ImageReceiver imageReceiver) {
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((rkb) arrayList.get(i)).c(imageReceiver.e);
                ((rkb) arrayList.get(i)).b(true);
            }
        }
    }
}
