package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class qsd extends TLObject {
    public nzc enabled_notifications;
    public ezc followers;
    public gzc followers_graph;
    public gzc growth_graph;
    public gzc interactions_graph;
    public gzc iv_interactions_graph;
    public gzc languages_graph;
    public gzc mute_graph;
    public gzc new_followers_by_source_graph;
    public fzc period;
    public gzc reactions_by_emotion_graph;
    public ezc reactions_per_post;
    public ezc reactions_per_story;
    public ArrayList<npc> recent_posts_interactions;
    public ezc shares_per_post;
    public ezc shares_per_story;
    public gzc story_interactions_graph;
    public gzc story_reactions_by_emotion_graph;
    public gzc top_hours_graph;
    public gzc views_by_source_graph;
    public ezc views_per_post;
    public ezc views_per_story;

    @Override
    public final String getName() {
        return "stats.broadcastStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        TLObject tLObject2 = null;
        if (-1237848657 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.period = (fzc) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.followers = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_post = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_post = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_post = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_story = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_story = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_story = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (-875679776 == readInt322) {
            tLObject2 = new TLObject();
        }
        this.enabled_notifications = (nzc) TLObject.TLdeserialize("statsPercentValue", tLObject2, inputSerializedData, readInt322, z);
        this.growth_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.followers_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mute_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.interactions_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.iv_interactions_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_by_source_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_followers_by_source_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_by_emotion_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_interactions_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_reactions_by_emotion_graph = gzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.recent_posts_interactions = Vector.deserialize(inputSerializedData, new ppd((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(963421692);
        this.period.serializeToStream(outputSerializedData);
        this.followers.serializeToStream(outputSerializedData);
        this.views_per_post.serializeToStream(outputSerializedData);
        this.shares_per_post.serializeToStream(outputSerializedData);
        this.reactions_per_post.serializeToStream(outputSerializedData);
        this.views_per_story.serializeToStream(outputSerializedData);
        this.shares_per_story.serializeToStream(outputSerializedData);
        this.reactions_per_story.serializeToStream(outputSerializedData);
        this.enabled_notifications.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.followers_graph.serializeToStream(outputSerializedData);
        this.mute_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.interactions_graph.serializeToStream(outputSerializedData);
        this.iv_interactions_graph.serializeToStream(outputSerializedData);
        this.views_by_source_graph.serializeToStream(outputSerializedData);
        this.new_followers_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.reactions_by_emotion_graph.serializeToStream(outputSerializedData);
        this.story_interactions_graph.serializeToStream(outputSerializedData);
        this.story_reactions_by_emotion_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.recent_posts_interactions);
    }
}
