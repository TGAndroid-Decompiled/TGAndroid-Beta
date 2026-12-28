package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class chd extends TLObject {
    public nrc enabled_notifications;
    public erc followers;
    public grc followers_graph;
    public grc growth_graph;
    public grc interactions_graph;
    public grc iv_interactions_graph;
    public grc languages_graph;
    public grc mute_graph;
    public grc new_followers_by_source_graph;
    public frc period;
    public grc reactions_by_emotion_graph;
    public erc reactions_per_post;
    public erc reactions_per_story;
    public ArrayList<zjc> recent_posts_interactions;
    public erc shares_per_post;
    public erc shares_per_story;
    public grc story_interactions_graph;
    public grc story_reactions_by_emotion_graph;
    public grc top_hours_graph;
    public grc views_by_source_graph;
    public erc views_per_post;
    public erc views_per_story;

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
        this.period = (frc) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.followers = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_post = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_post = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_post = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_story = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_story = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_story = erc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (-875679776 == readInt322) {
            tLObject2 = new TLObject();
        }
        this.enabled_notifications = (nrc) TLObject.TLdeserialize("statsPercentValue", tLObject2, inputSerializedData, readInt322, z);
        this.growth_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.followers_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mute_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.interactions_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.iv_interactions_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_by_source_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_followers_by_source_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_by_emotion_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_interactions_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_reactions_by_emotion_graph = grc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.recent_posts_interactions = Vector.deserialize(inputSerializedData, new ncd((byte) 27), z);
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
