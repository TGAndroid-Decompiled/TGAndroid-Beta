package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class vba {
    public final byte a;
    public final zrc b;
    public final TL_stories.StoryReaction c;

    public vba(zrc zrcVar) {
        this.a = (byte) 1;
        this.b = zrcVar;
        this.c = null;
    }

    public vba(int i) {
        this.a = i;
        this.b = null;
        this.c = null;
    }

    public vba(TL_stories.StoryReaction storyReaction) {
        this.a = (byte) 1;
        this.b = null;
        this.c = storyReaction;
    }
}
