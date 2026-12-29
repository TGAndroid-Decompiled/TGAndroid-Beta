package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class pda {
    public final byte a;
    public final ruc b;
    public final TL_stories.StoryReaction c;

    public pda(ruc rucVar) {
        this.a = (byte) 1;
        this.b = rucVar;
        this.c = null;
    }

    public pda(int i) {
        this.a = i;
        this.b = null;
        this.c = null;
    }

    public pda(TL_stories.StoryReaction storyReaction) {
        this.a = (byte) 1;
        this.b = null;
        this.c = storyReaction;
    }
}
