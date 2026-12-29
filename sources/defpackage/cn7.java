package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class cn7 extends ph0 {
    public static volatile cn7[] s0 = new cn7[4];
    public static final Object[] t0 = new Object[4];
    public static final String[] u0;
    public static final String[][] v0;
    public static final AtomicBoolean w0;
    public int H;
    public int I;
    public int J;
    public int K;
    public final ArrayList L;
    public final SparseArray M;
    public final sp6 N;
    public int O;
    public int P;
    public volatile int Q;
    public volatile int R;
    public boolean S;
    public final CountDownLatch T;
    public boolean U;
    public final LongSparseIntArray V;
    public volatile String W;
    public volatile String X;
    public final Object Y;
    public SQLiteDatabase Z;
    public final js3 a;
    public rk7 a0;
    public SQLiteDatabase b;
    public int b0;
    public File c;
    public boolean c0;
    public File d;
    public boolean d0;
    public File e;
    public long e0;
    public final AtomicLong f;
    public int f0;
    public boolean g0;
    public final SparseArray h;
    public final int[][] h0;
    public final int[][] i0;
    public final int[][] j0;
    public final int[][] k0;
    public final int[][] l0;
    public final int[][] m0;
    public int n;
    public final int[] n0;
    public final int[] o0;
    public final sp6 p0;
    public final sp6 q0;
    public int r;
    public final be3 r0;
    public int s;
    public int w;
    public int x;
    public byte[] y;

    static {
        for (int i = 0; i < 4; i++) {
            t0[i] = new Object();
        }
        u0 = new String[]{"messages_holes", "media_holes_v2", "scheduled_messages_v2", "quick_replies", "messages_v2", "download_queue", "user_contacts_v7", "user_phones_v7", "dialogs", "dialog_filter", "dialog_filter_ep", "dialog_filter_pin_v2", "dialog_filter_cache", "randoms_v2", "enc_tasks_v4", "messages_seq", "params", "media_v4", "bot_keyboard", "bot_keyboard_topics", "chat_settings_v2", "user_settings", "chat_pinned_v2", "chat_pinned_count", "chat_hints", "botcache", "users_data", "users", "chats", "enc_chats", "channel_users_v2", "channel_admins_v3", "contacts", "dialog_photos", "dialog_settings", "web_recent_v3", "stickers_v2", "stickers_featured", "stickers_dice", "stickersets", "hashtag_recent_v2", "webpage_pending_v2", "sent_files_v2", "search_recent", "media_counts_v2", "keyvalue", "bot_info_v2", "pending_tasks", "requested_holes", "sharing_locations", "shortcut_widget", "emoji_keywords_v2", "emoji_keywords_info_v2", "wallpapers2", "unread_push_messages", "polls_v2", "reactions", "reaction_mentions", "downloading_documents", "animated_emoji", "attach_menu_bots", "premium_promo", "emoji_statuses", "messages_holes_topics", "messages_topics", "saved_dialogs", "media_topics", "media_holes_topics", "topics", "media_counts_topics", "reaction_mentions_topics", "emoji_groups", "poll_votes_mentions", "poll_votes_mentions_topics", "ephemeral_messages", "widget_state", "widget_heights"};
        v0 = new String[][]{new String[]{"unread_idx_messages_v2", "CREATE INDEX IF NOT EXISTS unread_idx_messages_v2 ON messages_v2(uid, mid, date) WHERE out = 0 AND read_state IN(0,2);"}, new String[]{"unread_idx_messages_topics", "CREATE INDEX IF NOT EXISTS unread_idx_messages_topics ON messages_topics(uid, topic_id, mid, date) WHERE out = 0 AND read_state IN(0,2);"}, new String[]{"unsent_idx_messages_v2", "CREATE INDEX IF NOT EXISTS unsent_idx_messages_v2 ON messages_v2(send_state, mid) WHERE send_state IN (1,3);"}, new String[]{"uid_type_date_mid_idx_media_topics_v2", "DROP INDEX IF EXISTS uid_type_date_mid_idx_media_topics;", "CREATE INDEX IF NOT EXISTS uid_type_date_mid_idx_media_topics_v2 ON media_topics(uid, topic_id, type, date DESC, mid DESC) WHERE type IS NOT NULL;"}};
        w0 = new AtomicBoolean();
    }

    public cn7(int i) {
        super(i);
        this.f = new AtomicLong(System.currentTimeMillis());
        this.h = new SparseArray();
        this.n = 0;
        this.r = 0;
        this.s = 0;
        this.w = 0;
        this.x = 0;
        this.y = null;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = new ArrayList();
        this.M = new SparseArray();
        this.N = new sp6();
        this.T = new CountDownLatch(1);
        this.V = new LongSparseIntArray();
        this.W = "";
        this.X = "";
        this.Y = new Object();
        this.h0 = new int[][]{new int[2], new int[2]};
        this.i0 = new int[][]{new int[2], new int[2]};
        this.j0 = new int[][]{new int[2], new int[2]};
        this.k0 = new int[][]{new int[2], new int[2]};
        this.l0 = new int[][]{new int[2], new int[2]};
        this.m0 = new int[][]{new int[2], new int[2]};
        this.n0 = new int[2];
        this.o0 = new int[2];
        this.p0 = new sp6();
        this.q0 = new sp6();
        this.r0 = new be3((byte) 4);
        js3 js3Var = new js3(mob.j(i, "storageQueue_"));
        this.a = js3Var;
        js3Var.setPriority(8);
        js3Var.b(new rk7(this, (byte) 13));
    }

    public static boolean A0(TLRPC.Message message) {
        TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
        if (replyMarkup != null && !(replyMarkup instanceof TLRPC.TL_replyInlineMarkup)) {
            if (!replyMarkup.selective || message.mentioned) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void C(SQLiteDatabase sQLiteDatabase) {
        eu2.A(sQLiteDatabase, "CREATE TABLE messages_holes(uid INTEGER, start INTEGER, end INTEGER, PRIMARY KEY(uid, start));", "CREATE INDEX IF NOT EXISTS uid_end_messages_holes_4_dialogs ON messages_holes(uid, end);", "CREATE TABLE media_holes_v2(uid INTEGER, type INTEGER, start INTEGER, end INTEGER, PRIMARY KEY(uid, type, start));", "CREATE INDEX IF NOT EXISTS uid_end_media_holes_v2 ON media_holes_v2(uid, type, end);");
        eu2.A(sQLiteDatabase, "CREATE TABLE scheduled_messages_v2(mid INTEGER, uid INTEGER, send_state INTEGER, date INTEGER, data BLOB, ttl INTEGER, replydata BLOB, reply_to_message_id INTEGER, PRIMARY KEY(mid, uid))", "CREATE INDEX IF NOT EXISTS send_state_idx_scheduled_messages_v2 ON scheduled_messages_v2(mid, send_state, date);", "CREATE INDEX IF NOT EXISTS uid_date_idx_scheduled_messages_v2 ON scheduled_messages_v2(uid, date);", "CREATE INDEX IF NOT EXISTS reply_to_idx_scheduled_messages_v2 ON scheduled_messages_v2(mid, reply_to_message_id);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS idx_to_reply_scheduled_messages_v2 ON scheduled_messages_v2(reply_to_message_id, mid);", "CREATE TABLE messages_v2(mid INTEGER, uid INTEGER, read_state INTEGER, send_state INTEGER, date INTEGER, data BLOB, out INTEGER, ttl INTEGER, media INTEGER, replydata BLOB, imp INTEGER, mention INTEGER, forwards INTEGER, replies_data BLOB, thread_reply_id INTEGER, is_channel INTEGER, reply_to_message_id INTEGER, custom_params BLOB, group_id INTEGER, reply_to_story_id INTEGER, PRIMARY KEY(mid, uid))", "CREATE INDEX IF NOT EXISTS uid_mid_read_out_idx_messages_v2 ON messages_v2(uid, mid, read_state, out);", "CREATE INDEX IF NOT EXISTS uid_date_mid_idx_messages_v2 ON messages_v2(uid, date, mid);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS mid_out_idx_messages_v2 ON messages_v2(mid, out);", "CREATE INDEX IF NOT EXISTS task_idx_messages_v2 ON messages_v2(uid, out, read_state, ttl, date, send_state);", "CREATE INDEX IF NOT EXISTS send_state_idx_messages_v2 ON messages_v2(mid, send_state, date);", "CREATE INDEX IF NOT EXISTS uid_mention_idx_messages_v2 ON messages_v2(uid, mention, read_state);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS is_channel_idx_messages_v2 ON messages_v2(mid, is_channel);", "CREATE INDEX IF NOT EXISTS reply_to_idx_messages_v2 ON messages_v2(mid, reply_to_message_id);", "CREATE INDEX IF NOT EXISTS idx_to_reply_messages_v2 ON messages_v2(reply_to_message_id, mid);", "CREATE INDEX IF NOT EXISTS uid_mid_groupid_messages_v2 ON messages_v2(uid, mid, group_id);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS unread_idx_messages_v2 ON messages_v2(uid, mid, date) WHERE out = 0 AND read_state IN(0,2);", "CREATE INDEX IF NOT EXISTS unsent_idx_messages_v2 ON messages_v2(send_state, mid) WHERE send_state IN (1,3);", "CREATE TABLE saved_dialogs(did INTEGER, date INTEGER, last_mid INTEGER, pinned INTEGER, flags INTEGER, folder_id INTEGER, last_mid_group INTEGER, count INTEGER, forumChatId INTEGER, unread_count INTEGER, max_read_id INTEGER, read_outbox INTEGER, PRIMARY KEY (did, forumChatId))", "CREATE INDEX IF NOT EXISTS date_idx_4_saved_dialogs ON saved_dialogs(date);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS last_mid_idx_4_saved_dialogs ON saved_dialogs(last_mid);", "CREATE INDEX IF NOT EXISTS folder_id_idx_4_saved_dialogs ON saved_dialogs(folder_id);", "CREATE INDEX IF NOT EXISTS flags_idx_4_saved_dialogs ON saved_dialogs(flags);", "CREATE INDEX IF NOT EXISTS forum_idx_dialogs ON saved_dialogs(forumChatId);");
        eu2.A(sQLiteDatabase, "CREATE TABLE download_queue(uid INTEGER, type INTEGER, date INTEGER, data BLOB, parent TEXT, PRIMARY KEY (uid, type));", "CREATE INDEX IF NOT EXISTS type_date_idx_download_queue ON download_queue(type, date);", "CREATE TABLE user_contacts_v7(key TEXT PRIMARY KEY, uid INTEGER, fname TEXT, sname TEXT, imported INTEGER)", "CREATE TABLE user_phones_v7(key TEXT, phone TEXT, sphone TEXT, deleted INTEGER, PRIMARY KEY (key, phone))");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS sphone_deleted_idx_user_phones ON user_phones_v7(sphone, deleted);", "CREATE TABLE dialogs(did INTEGER PRIMARY KEY, date INTEGER, unread_count INTEGER, last_mid INTEGER, inbox_max INTEGER, outbox_max INTEGER, last_mid_i INTEGER, unread_count_i INTEGER, pts INTEGER, date_i INTEGER, pinned INTEGER, flags INTEGER, folder_id INTEGER, data BLOB, unread_reactions INTEGER, last_mid_group INTEGER, ttl_period INTEGER, unread_poll_votes INTEGER)", "CREATE INDEX IF NOT EXISTS date_idx_4_dialogs ON dialogs(date);", "CREATE INDEX IF NOT EXISTS last_mid_idx_4_dialogs ON dialogs(last_mid);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS unread_count_idx_dialogs ON dialogs(unread_count);", "CREATE INDEX IF NOT EXISTS last_mid_i_idx_dialogs ON dialogs(last_mid_i);", "CREATE INDEX IF NOT EXISTS unread_count_i_idx_dialogs ON dialogs(unread_count_i);", "CREATE INDEX IF NOT EXISTS folder_id_idx_4_dialogs ON dialogs(folder_id);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS flags_idx_4_dialogs ON dialogs(flags);", "CREATE INDEX IF NOT EXISTS folder_pinned_date_idx_dialogs ON dialogs(folder_id, pinned, date);", "CREATE INDEX IF NOT EXISTS folder_users_date_idx_dialogs ON dialogs(folder_id, date DESC) WHERE did > 0;", "CREATE TABLE dialog_filter(id INTEGER PRIMARY KEY, ord INTEGER, unread_count INTEGER, flags INTEGER, title TEXT, color INTEGER DEFAULT -1, entities BLOB, noanimate INTEGER)");
        eu2.A(sQLiteDatabase, "CREATE TABLE dialog_filter_ep(id INTEGER, peer INTEGER, PRIMARY KEY (id, peer))", "CREATE TABLE dialog_filter_pin_v2(id INTEGER, peer INTEGER, pin INTEGER, PRIMARY KEY (id, peer))", "CREATE TABLE dialog_filter_cache(filter_id INTEGER, did INTEGER, date INTEGER, PRIMARY KEY (filter_id, did))", "CREATE INDEX IF NOT EXISTS dialog_filter_cache_idx ON dialog_filter_cache(filter_id, date DESC);");
        eu2.A(sQLiteDatabase, "CREATE TABLE randoms_v2(random_id INTEGER, mid INTEGER, uid INTEGER, PRIMARY KEY (random_id, mid, uid))", "CREATE INDEX IF NOT EXISTS mid_idx_randoms_v2 ON randoms_v2(mid, uid);", "CREATE TABLE enc_tasks_v4(mid INTEGER, uid INTEGER, date INTEGER, media INTEGER, PRIMARY KEY(mid, uid, media))", "CREATE INDEX IF NOT EXISTS date_idx_enc_tasks_v4 ON enc_tasks_v4(date);");
        eu2.A(sQLiteDatabase, "CREATE TABLE messages_seq(mid INTEGER PRIMARY KEY, seq_in INTEGER, seq_out INTEGER);", "CREATE INDEX IF NOT EXISTS seq_idx_messages_seq ON messages_seq(seq_in, seq_out);", "CREATE TABLE params(id INTEGER PRIMARY KEY, seq INTEGER, pts INTEGER, date INTEGER, qts INTEGER, lsv INTEGER, sg INTEGER, pbytes BLOB)", "INSERT INTO params VALUES(1, 0, 0, 0, 0, 0, 0, NULL)");
        eu2.A(sQLiteDatabase, "CREATE TABLE media_v4(mid INTEGER, uid INTEGER, date INTEGER, type INTEGER, data BLOB, PRIMARY KEY(mid, uid, type))", "CREATE INDEX IF NOT EXISTS uid_mid_type_date_idx_media_v4 ON media_v4(uid, mid, type, date);", "CREATE INDEX IF NOT EXISTS uid_type_date_mid_idx_media_v4 ON media_v4(uid, type, date DESC, mid DESC);", "CREATE INDEX IF NOT EXISTS media_v4_music_browse_idx ON media_v4(uid, date DESC, mid DESC) WHERE type = 4 AND mid > 0 AND uid != 0;");
        eu2.A(sQLiteDatabase, "CREATE TABLE bot_keyboard(uid INTEGER PRIMARY KEY, mid INTEGER, info BLOB)", "CREATE INDEX IF NOT EXISTS bot_keyboard_idx_mid_v2 ON bot_keyboard(mid, uid);", "CREATE TABLE bot_keyboard_topics(uid INTEGER, tid INTEGER, mid INTEGER, info BLOB, PRIMARY KEY(uid, tid))", "CREATE INDEX IF NOT EXISTS bot_keyboard_topics_idx_mid_v2 ON bot_keyboard_topics(mid, uid, tid);");
        eu2.A(sQLiteDatabase, "CREATE TABLE chat_settings_v2(uid INTEGER PRIMARY KEY, info BLOB, pinned INTEGER, online INTEGER, inviter INTEGER, links INTEGER, participants_count INTEGER)", "CREATE INDEX IF NOT EXISTS chat_settings_pinned_idx ON chat_settings_v2(uid, pinned) WHERE pinned != 0;", "CREATE TABLE user_settings(uid INTEGER PRIMARY KEY, info BLOB, pinned INTEGER)", "CREATE INDEX IF NOT EXISTS user_settings_pinned_idx ON user_settings(uid, pinned) WHERE pinned != 0;");
        eu2.A(sQLiteDatabase, "CREATE TABLE chat_pinned_v2(uid INTEGER, mid INTEGER, data BLOB, PRIMARY KEY (uid, mid));", "CREATE TABLE chat_pinned_count(uid INTEGER PRIMARY KEY, count INTEGER, end INTEGER);", "CREATE TABLE chat_hints(did INTEGER, type INTEGER, rating REAL, date INTEGER, PRIMARY KEY(did, type))", "CREATE INDEX IF NOT EXISTS chat_hints_rating_idx ON chat_hints(rating);");
        eu2.A(sQLiteDatabase, "CREATE TABLE botcache(id TEXT PRIMARY KEY, date INTEGER, data BLOB)", "CREATE INDEX IF NOT EXISTS botcache_date_idx ON botcache(date);", "CREATE TABLE users_data(uid INTEGER PRIMARY KEY, about TEXT)", "CREATE TABLE users(uid INTEGER PRIMARY KEY, name TEXT, status INTEGER, data BLOB)");
        eu2.A(sQLiteDatabase, "CREATE TABLE chats(uid INTEGER PRIMARY KEY, name TEXT, data BLOB)", "CREATE TABLE enc_chats(uid INTEGER PRIMARY KEY, user INTEGER, name TEXT, data BLOB, g BLOB, authkey BLOB, ttl INTEGER, layer INTEGER, seq_in INTEGER, seq_out INTEGER, use_count INTEGER, exchange_id INTEGER, key_date INTEGER, fprint INTEGER, fauthkey BLOB, khash BLOB, in_seq_no INTEGER, admin_id INTEGER, mtproto_seq INTEGER)", "CREATE TABLE channel_users_v2(did INTEGER, uid INTEGER, date INTEGER, data BLOB, PRIMARY KEY(did, uid))", "CREATE TABLE channel_admins_v3(did INTEGER, uid INTEGER, data BLOB, PRIMARY KEY(did, uid))");
        eu2.A(sQLiteDatabase, "CREATE TABLE contacts(uid INTEGER PRIMARY KEY, mutual INTEGER)", "CREATE TABLE dialog_photos(uid INTEGER, id INTEGER, num INTEGER, data BLOB, PRIMARY KEY (uid, id))", "CREATE TABLE dialog_photos_count(uid INTEGER PRIMARY KEY, count INTEGER)", "CREATE TABLE dialog_settings(did INTEGER PRIMARY KEY, flags INTEGER);");
        eu2.A(sQLiteDatabase, "CREATE TABLE web_recent_v3(id TEXT, type INTEGER, image_url TEXT, thumb_url TEXT, local_url TEXT, width INTEGER, height INTEGER, size INTEGER, date INTEGER, document BLOB, PRIMARY KEY (id, type));", "CREATE TABLE stickers_v2(id INTEGER PRIMARY KEY, data BLOB, date INTEGER, hash INTEGER);", "CREATE TABLE stickers_featured(id INTEGER PRIMARY KEY, data BLOB, unread BLOB, date INTEGER, hash INTEGER, premium INTEGER, emoji INTEGER);", "CREATE TABLE stickers_dice(emoji TEXT PRIMARY KEY, data BLOB, date INTEGER);");
        eu2.A(sQLiteDatabase, "CREATE TABLE hashtag_recent_v2(id TEXT PRIMARY KEY, date INTEGER);", "CREATE TABLE webpage_pending_v2(id INTEGER, mid INTEGER, uid INTEGER, PRIMARY KEY (id, mid, uid));", "CREATE TABLE sent_files_v2(uid TEXT, type INTEGER, data BLOB, parent TEXT, PRIMARY KEY (uid, type))", "CREATE TABLE search_recent(did INTEGER PRIMARY KEY, date INTEGER);");
        eu2.A(sQLiteDatabase, "CREATE TABLE media_counts_v2(uid INTEGER, type INTEGER, count INTEGER, old INTEGER, PRIMARY KEY(uid, type))", "CREATE TABLE keyvalue(id TEXT PRIMARY KEY, value TEXT)", "CREATE TABLE bot_info_v2(uid INTEGER, dialogId INTEGER, info BLOB, PRIMARY KEY(uid, dialogId))", "CREATE TABLE pending_tasks(id INTEGER PRIMARY KEY, data BLOB);");
        eu2.A(sQLiteDatabase, "CREATE TABLE requested_holes(uid INTEGER, seq_out_start INTEGER, seq_out_end INTEGER, PRIMARY KEY (uid, seq_out_start, seq_out_end));", "CREATE TABLE sharing_locations(uid INTEGER PRIMARY KEY, mid INTEGER, date INTEGER, period INTEGER, message BLOB, proximity INTEGER);", "CREATE TABLE stickersets2(id INTEGER PRIMATE KEY, data BLOB, hash INTEGER, date INTEGER, short_name TEXT);", "CREATE INDEX IF NOT EXISTS stickersets2_id_index ON stickersets2(id);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS stickersets2_id_short_name ON stickersets2(id, short_name);", "CREATE INDEX IF NOT EXISTS stickersets2_short_name ON stickersets2(short_name);", "CREATE INDEX IF NOT EXISTS stickers_featured_emoji_index ON stickers_featured(emoji);", "CREATE TABLE shortcut_widget(id INTEGER, did INTEGER, ord INTEGER, PRIMARY KEY (id, did));");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS shortcut_widget_did ON shortcut_widget(did);", "CREATE TABLE emoji_keywords_v2(lang TEXT, keyword TEXT, emoji TEXT, PRIMARY KEY(lang, keyword, emoji));", "CREATE INDEX IF NOT EXISTS emoji_keywords_v2_keyword ON emoji_keywords_v2(keyword);", "CREATE TABLE emoji_keywords_info_v2(lang TEXT PRIMARY KEY, alias TEXT, version INTEGER, date INTEGER);");
        eu2.A(sQLiteDatabase, "CREATE TABLE wallpapers2(uid INTEGER PRIMARY KEY, data BLOB, num INTEGER)", "CREATE INDEX IF NOT EXISTS wallpapers_num ON wallpapers2(num);", "CREATE TABLE unread_push_messages(uid INTEGER, mid INTEGER, random INTEGER, date INTEGER, data BLOB, fm TEXT, name TEXT, uname TEXT, flags INTEGER, topicId INTEGER, is_reaction INTEGER, PRIMARY KEY(uid, mid))", "CREATE INDEX IF NOT EXISTS unread_push_messages_idx_date ON unread_push_messages(date);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS unread_push_messages_idx_random ON unread_push_messages(random);", "CREATE TABLE polls_v2(mid INTEGER, uid INTEGER, id INTEGER, PRIMARY KEY (mid, uid));", "CREATE INDEX IF NOT EXISTS polls_id_v2 ON polls_v2(id);", "CREATE TABLE reactions(data BLOB, hash INTEGER, date INTEGER);");
        eu2.A(sQLiteDatabase, "CREATE TABLE reaction_mentions(message_id INTEGER, state INTEGER, dialog_id INTEGER, PRIMARY KEY(message_id, dialog_id))", "CREATE INDEX IF NOT EXISTS reaction_mentions_did ON reaction_mentions(dialog_id);", "CREATE TABLE downloading_documents(data BLOB, hash INTEGER, id INTEGER, state INTEGER, date INTEGER, PRIMARY KEY(hash, id));", "CREATE TABLE animated_emoji(document_id INTEGER PRIMARY KEY, data BLOB);");
        eu2.A(sQLiteDatabase, "CREATE TABLE attach_menu_bots(data BLOB, hash INTEGER, date INTEGER);", "CREATE TABLE premium_promo(data BLOB, date INTEGER);", "CREATE TABLE emoji_statuses(data BLOB, type INTEGER);", "CREATE TABLE messages_holes_topics(uid INTEGER, topic_id INTEGER, start INTEGER, end INTEGER, PRIMARY KEY(uid, topic_id, start));");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS uid_end_messages_holes_4_topics ON messages_holes_topics(uid, topic_id, end);", "CREATE TABLE messages_topics(mid INTEGER, uid INTEGER, topic_id INTEGER, read_state INTEGER, send_state INTEGER, date INTEGER, data BLOB, out INTEGER, ttl INTEGER, media INTEGER, replydata BLOB, imp INTEGER, mention INTEGER, forwards INTEGER, replies_data BLOB, thread_reply_id INTEGER, is_channel INTEGER, reply_to_message_id INTEGER, custom_params BLOB, reply_to_story_id INTEGER, PRIMARY KEY(mid, topic_id, uid))", "CREATE INDEX IF NOT EXISTS uid_date_mid_idx_messages_topics ON messages_topics(uid, date, mid);", "CREATE INDEX IF NOT EXISTS mid_out_idx_messages_topics ON messages_topics(mid, out);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS task_idx_messages_topics ON messages_topics(uid, out, read_state, ttl, date, send_state);", "CREATE INDEX IF NOT EXISTS send_state_idx_messages_topics ON messages_topics(mid, send_state, date);", "CREATE INDEX IF NOT EXISTS is_channel_idx_messages_topics ON messages_topics(mid, is_channel);", "CREATE INDEX IF NOT EXISTS reply_to_idx_messages_topics ON messages_topics(mid, reply_to_message_id);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS idx_to_reply_messages_topics ON messages_topics(reply_to_message_id, mid);", "CREATE INDEX IF NOT EXISTS mid_uid_messages_topics ON messages_topics(mid, uid);", "CREATE INDEX IF NOT EXISTS uid_mid_read_out_idx_messages_topics ON messages_topics(uid, topic_id, mid, read_state, out);", "CREATE INDEX IF NOT EXISTS uid_mention_idx_messages_topics ON messages_topics(uid, topic_id, mention, read_state);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS uid_topic_id_messages_topics ON messages_topics(uid, topic_id);", "CREATE INDEX IF NOT EXISTS uid_topic_id_date_mid_messages_topics ON messages_topics(uid, topic_id, date, mid);", "CREATE INDEX IF NOT EXISTS uid_topic_id_mid_messages_topics ON messages_topics(uid, topic_id, mid);", "CREATE INDEX IF NOT EXISTS unread_idx_messages_topics ON messages_topics(uid, topic_id, mid, date) WHERE out = 0 AND read_state IN(0,2);");
        eu2.A(sQLiteDatabase, "CREATE TABLE media_topics(mid INTEGER, uid INTEGER, topic_id INTEGER, date INTEGER, type INTEGER, data BLOB, PRIMARY KEY(mid, uid, topic_id, type))", "CREATE INDEX IF NOT EXISTS uid_mid_type_date_idx_media_topics ON media_topics(uid, topic_id, mid, type, date);", "CREATE INDEX IF NOT EXISTS uid_type_date_mid_idx_media_topics_v2 ON media_topics(uid, topic_id, type, date DESC, mid DESC) WHERE type IS NOT NULL;", "CREATE TABLE media_holes_topics(uid INTEGER, topic_id INTEGER, type INTEGER, start INTEGER, end INTEGER, PRIMARY KEY(uid, topic_id, type, start));");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS uid_end_media_holes_topics ON media_holes_topics(uid, topic_id, type, end);", "CREATE TABLE topics(did INTEGER, topic_id INTEGER, data BLOB, top_message INTEGER, topic_message BLOB, unread_count INTEGER, max_read_id INTEGER, unread_mentions INTEGER, unread_reactions INTEGER, read_outbox INTEGER, pinned INTEGER, total_messages_count INTEGER, hidden INTEGER, edit_date INTEGER, nopaid_messages_exception INTEGER, unread_poll_votes INTEGER, PRIMARY KEY(did, topic_id));", "CREATE INDEX IF NOT EXISTS did_top_message_topics ON topics(did, top_message);", "CREATE INDEX IF NOT EXISTS did_topics ON topics(did);");
        eu2.A(sQLiteDatabase, "CREATE TABLE media_counts_topics(uid INTEGER, topic_id INTEGER, type INTEGER, count INTEGER, old INTEGER, PRIMARY KEY(uid, topic_id, type))", "CREATE TABLE reaction_mentions_topics(message_id INTEGER, state INTEGER, dialog_id INTEGER, topic_id INTEGER, PRIMARY KEY(message_id, dialog_id, topic_id))", "CREATE INDEX IF NOT EXISTS reaction_mentions_topics_did ON reaction_mentions_topics(dialog_id, topic_id);", "CREATE TABLE emoji_groups(type INTEGER PRIMARY KEY, data BLOB)");
        eu2.A(sQLiteDatabase, "CREATE TABLE app_config(data BLOB)", "CREATE TABLE web_browser_settings(data BLOB)", "CREATE TABLE effects(data BLOB)", "CREATE TABLE stories (dialog_id INTEGER, story_id INTEGER, data BLOB, custom_params BLOB, PRIMARY KEY (dialog_id, story_id));");
        eu2.A(sQLiteDatabase, "CREATE TABLE stories_counter (dialog_id INTEGER PRIMARY KEY, count INTEGER, max_read INTEGER);", "CREATE TABLE profile_stories (dialog_id INTEGER, story_id INTEGER, data BLOB, type INTEGER, seen INTEGER, pin INTEGER, PRIMARY KEY(dialog_id, story_id, type));", "CREATE TABLE profile_stories_albums (dialog_id INTEGER, album_id INTEGER, order_index INTEGER, data BLOB, PRIMARY KEY(dialog_id, album_id));", "CREATE TABLE profile_stories_albums_links (dialog_id INTEGER, album_id INTEGER, story_id INTEGER, order_index INTEGER, PRIMARY KEY (dialog_id, album_id, story_id));");
        eu2.A(sQLiteDatabase, "CREATE TABLE story_drafts (id INTEGER PRIMARY KEY, date INTEGER, data BLOB, type INTEGER);", "CREATE TABLE story_pushes (uid INTEGER, sid INTEGER, date INTEGER, localName TEXT, flags INTEGER, expire_date INTEGER, live INTEGER, PRIMARY KEY(uid, sid));", "CREATE TABLE unconfirmed_auth (data BLOB);", "CREATE TABLE saved_reaction_tags (topic_id INTEGER PRIMARY KEY, data BLOB);");
        eu2.A(sQLiteDatabase, "CREATE TABLE tag_message_id(mid INTEGER, topic_id INTEGER, tag INTEGER, text TEXT);", "CREATE INDEX IF NOT EXISTS tag_idx_tag_message_id ON tag_message_id(tag);", "CREATE INDEX IF NOT EXISTS tag_text_idx_tag_message_id ON tag_message_id(tag, text COLLATE NOCASE);", "CREATE INDEX IF NOT EXISTS tag_topic_idx_tag_message_id ON tag_message_id(topic_id, tag);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS tag_topic_text_idx_tag_message_id ON tag_message_id(topic_id, tag, text COLLATE NOCASE);", "CREATE TABLE business_replies(topic_id INTEGER PRIMARY KEY, name TEXT, order_value INTEGER, count INTEGER);", "CREATE TABLE quick_replies_messages(mid INTEGER, topic_id INTEGER, send_state INTEGER, date INTEGER, data BLOB, ttl INTEGER, replydata BLOB, reply_to_message_id INTEGER, PRIMARY KEY(mid, topic_id))", "CREATE INDEX IF NOT EXISTS send_state_idx_quick_replies_messages ON quick_replies_messages(mid, send_state, date);");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS topic_date_idx_quick_replies_messages ON quick_replies_messages(topic_id, date);", "CREATE INDEX IF NOT EXISTS reply_to_idx_quick_replies_messages ON quick_replies_messages(mid, reply_to_message_id);", "CREATE INDEX IF NOT EXISTS idx_to_reply_quick_replies_messages ON quick_replies_messages(reply_to_message_id, mid);", "CREATE TABLE welcome_messages(mid INTEGER, dialog_id INTEGER, send_state INTEGER, date INTEGER, data BLOB, ttl INTEGER, replydata BLOB, reply_to_message_id INTEGER, PRIMARY KEY(mid, dialog_id))");
        eu2.A(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS send_state_idx_welcome_messages ON welcome_messages(mid, send_state, date);", "CREATE INDEX IF NOT EXISTS dialog_date_idx_welcome_messages ON welcome_messages(dialog_id, date);", "CREATE INDEX IF NOT EXISTS reply_to_idx_welcome_messages ON welcome_messages(mid, reply_to_message_id);", "CREATE INDEX IF NOT EXISTS idx_to_reply_welcome_messages ON welcome_messages(reply_to_message_id, mid);");
        eu2.A(sQLiteDatabase, "CREATE TABLE business_links(data BLOB, order_value INTEGER);", "CREATE TABLE fact_checks(hash INTEGER PRIMARY KEY, data BLOB, expires INTEGER);", "CREATE TABLE popular_bots(uid INTEGER PRIMARY KEY, time INTEGER, offset TEXT, pos INTEGER);", "CREATE TABLE star_gifts2(id INTEGER PRIMARY KEY, data BLOB, hash INTEGER, time INTEGER, pos INTEGER);");
        eu2.A(sQLiteDatabase, "CREATE TABLE star_gift_attributes(id INTEGER PRIMARY KEY, data BLOB, hash INTEGER);", "CREATE TABLE gift_themes (slug TEXT PRIMARY KEY, data BLOB);", "CREATE TABLE poll_votes_mentions(message_id INTEGER, state INTEGER, dialog_id INTEGER, PRIMARY KEY(message_id, dialog_id))", "CREATE INDEX IF NOT EXISTS poll_votes_mentions_did ON poll_votes_mentions(dialog_id);");
        eu2.A(sQLiteDatabase, "CREATE TABLE poll_votes_mentions_topics(message_id INTEGER, state INTEGER, dialog_id INTEGER, topic_id INTEGER, PRIMARY KEY(message_id, dialog_id, topic_id))", "CREATE INDEX IF NOT EXISTS poll_votes_mentions_topics_did ON poll_votes_mentions_topics(dialog_id, topic_id);", "CREATE TABLE ephemeral_messages (id INTEGER, dialog_id INTEGER, topic_id INTEGER, date INTEGER, data BLOB, PRIMARY KEY(dialog_id, id));", "CREATE INDEX IF NOT EXISTS ephemeral_messages_date_idx ON ephemeral_messages(date);");
        eu2.A(sQLiteDatabase, "CREATE TABLE widget_state(uid INTEGER, mid INTEGER, local TEXT, PRIMARY KEY(uid, mid));", "CREATE TABLE widget_heights(uid INTEGER, mid INTEGER, width INTEGER, height INTEGER, date INTEGER, anchor INTEGER default 0, PRIMARY KEY(uid, mid, width));", "CREATE TABLE onchain_offer_intents(slug TEXT, amount INTEGER, duration INTEGER, random_id INTEGER, used_at INTEGER, PRIMARY KEY(slug, amount, duration));", "CREATE TABLE news_feed_messages(feed_type INTEGER, pos INTEGER, uid INTEGER, mid INTEGER, date INTEGER, data BLOB, PRIMARY KEY(feed_type, pos));");
        sQLiteDatabase.executeFast("CREATE TABLE news_feed_state(feed_type INTEGER PRIMARY KEY, offset_pos BLOB, read_pos BLOB, updated_at INTEGER);").stepThis().dispose();
        E(sQLiteDatabase);
        sQLiteDatabase.executeFast("PRAGMA user_version = 189").stepThis().dispose();
    }

    public static void E(SQLiteDatabase sQLiteDatabase) {
        eu2.y(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS video_captions(uid INTEGER, mid INTEGER, chunk INTEGER, original INTEGER, lang TEXT, doc INTEGER, route TEXT, cut_from INTEGER, cut_to INTEGER, audio_end INTEGER, text TEXT, words BLOB, PRIMARY KEY(uid, mid, chunk, original, lang));", "CREATE TRIGGER IF NOT EXISTS video_captions_with_message AFTER DELETE ON messages_v2 BEGIN DELETE FROM video_captions WHERE uid = old.uid AND mid = old.mid; END;");
    }

    public static void M(TLRPC.Message message) {
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported_old) {
                if (messageMedia.bytes.length == 0) {
                    Pattern pattern = Utilities.a;
                    messageMedia.bytes = new byte[]{0, 0, 0, -16};
                }
            } else if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
                TLRPC.TL_messageMediaUnsupported_old tL_messageMediaUnsupported_old = new TLRPC.TL_messageMediaUnsupported_old();
                message.media = tL_messageMediaUnsupported_old;
                Pattern pattern2 = Utilities.a;
                tL_messageMediaUnsupported_old.bytes = new byte[]{0, 0, 0, -16};
                message.flags |= 512;
            }
        }
    }

    public static String N(k2d k2dVar) {
        StringBuilder sb = new StringBuilder();
        String str = k2dVar.first_name;
        if (str != null && str.length() > 0) {
            sb.append(k2dVar.first_name);
        }
        String str2 = k2dVar.last_name;
        if (str2 != null && str2.length() > 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(k2dVar.last_name);
        }
        sb.append(";;;");
        String str3 = k2dVar.username;
        if (str3 != null && str3.length() > 0) {
            sb.append(k2dVar.username);
        } else {
            ArrayList<a4d> arrayList = k2dVar.usernames;
            if (arrayList != null && arrayList.size() > 0) {
                for (int i = 0; i < k2dVar.usernames.size(); i++) {
                    a4d a4dVar = k2dVar.usernames.get(i);
                    if (a4dVar != null && a4dVar.active) {
                        sb.append(a4dVar.username);
                        sb.append(";;");
                    }
                }
            }
        }
        return sb.toString().toLowerCase();
    }

    public static ArrayList S1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g8c g8cVar = (g8c) arrayList.get(i);
                if (g8cVar != null) {
                    long j = g8cVar.user_id;
                    if (j == 0) {
                        long j2 = g8cVar.chat_id;
                        if (j2 == 0) {
                            j2 = g8cVar.channel_id;
                        }
                        j = -j2;
                    }
                    arrayList2.add(Long.valueOf(j));
                }
            }
        }
        return arrayList2;
    }

    public static void b(ukc ukcVar, ArrayList arrayList, ArrayList arrayList2) {
        if (ukcVar instanceof llc) {
            if (!arrayList.contains(Long.valueOf(ukcVar.user_id))) {
                arrayList.add(Long.valueOf(ukcVar.user_id));
            }
        } else if (ukcVar instanceof hlc) {
            if (!arrayList2.contains(Long.valueOf(ukcVar.channel_id))) {
                arrayList2.add(Long.valueOf(ukcVar.channel_id));
            }
        } else if ((ukcVar instanceof jlc) && !arrayList2.contains(Long.valueOf(ukcVar.chat_id))) {
            arrayList2.add(Long.valueOf(ukcVar.chat_id));
        }
    }

    public static void c(TLRPC.Message message, sp6 sp6Var, sp6 sp6Var2) {
        long E0;
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = messageReplyHeader.reply_to_msg_id;
        if ((message.flags & 1073741824) != 0) {
            E0 = message.quick_reply_shortcut_id;
        } else {
            ukc ukcVar = messageReplyHeader.reply_to_peer_id;
            if (ukcVar != null) {
                E0 = dc7.G1(ukcVar);
            } else {
                E0 = dc7.E0(message);
            }
        }
        SparseArray sparseArray = (SparseArray) sp6Var.f(E0);
        ArrayList arrayList = (ArrayList) sp6Var2.f(E0);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            sp6Var.k(E0, sparseArray);
        }
        if (arrayList == null) {
            arrayList = zt6.s(sp6Var2, E0);
        }
        ArrayList arrayList2 = (ArrayList) sparseArray.get(message.reply_to.reply_to_msg_id);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            sparseArray.put(message.reply_to.reply_to_msg_id, arrayList2);
            if (!arrayList.contains(Integer.valueOf(message.reply_to.reply_to_msg_id))) {
                arrayList.add(Integer.valueOf(message.reply_to.reply_to_msg_id));
            }
        }
        arrayList2.add(message);
    }

    public static cn7 c0(int i) {
        cn7 cn7Var;
        cn7 cn7Var2 = s0[i];
        if (cn7Var2 == null) {
            synchronized (t0[i]) {
                cn7Var = s0[i];
                if (cn7Var == null) {
                    cn7[] cn7VarArr = s0;
                    cn7 cn7Var3 = new cn7(i);
                    cn7VarArr[i] = cn7Var3;
                    cn7Var = cn7Var3;
                }
            }
            return cn7Var;
        }
        return cn7Var2;
    }

    public static void d(TLRPC.Message message, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        ukc ukcVar;
        ukc ukcVar2;
        String str;
        zhc zhcVar;
        ukc ukcVar3;
        ukc ukcVar4;
        d5d d5dVar;
        ukc ukcVar5;
        quc qucVar;
        TL_stories.StoryItem storyItem;
        ukc ukcVar6;
        ukc ukcVar7;
        long G1 = dc7.G1(message.from_id);
        if (gj3.D(G1)) {
            if (!arrayList.contains(Long.valueOf(G1))) {
                arrayList.add(Long.valueOf(G1));
            }
        } else if (gj3.y(G1)) {
            long j = -G1;
            if (!arrayList2.contains(Long.valueOf(j))) {
                arrayList2.add(Long.valueOf(j));
            }
        }
        long j2 = message.via_bot_id;
        if (j2 != 0 && !arrayList.contains(Long.valueOf(j2))) {
            arrayList.add(Long.valueOf(message.via_bot_id));
        }
        ukc ukcVar8 = message.guestchat_via_from;
        if (ukcVar8 != null) {
            b(ukcVar8, arrayList, arrayList2);
        }
        aec aecVar = message.action;
        if (aecVar != null) {
            long j3 = aecVar.user_id;
            if (j3 != 0 && !arrayList.contains(Long.valueOf(j3))) {
                arrayList.add(Long.valueOf(message.action.user_id));
            }
            long j4 = message.action.channel_id;
            if (j4 != 0 && !arrayList2.contains(Long.valueOf(j4))) {
                arrayList2.add(Long.valueOf(message.action.channel_id));
            }
            long j5 = message.action.chat_id;
            if (j5 != 0 && !arrayList2.contains(Long.valueOf(j5))) {
                arrayList2.add(Long.valueOf(message.action.chat_id));
            }
            aec aecVar2 = message.action;
            if (aecVar2 instanceof efc) {
                b(((efc) aecVar2).boost_peer, arrayList, arrayList2);
            }
            aec aecVar3 = message.action;
            if (aecVar3 instanceof dfc) {
                dfc dfcVar = (dfc) aecVar3;
                b(dfcVar.from_id, arrayList, arrayList2);
                b(dfcVar.to_id, arrayList, arrayList2);
            }
            aec aecVar4 = message.action;
            if (aecVar4 instanceof tfc) {
                arrayList.add(Long.valueOf(((tfc) aecVar4).bot_id));
            }
            aec aecVar5 = message.action;
            if (aecVar5 instanceof dec) {
                dec decVar = (dec) aecVar5;
                long j6 = decVar.inviter_id;
                if (j6 != 0 && !arrayList.contains(Long.valueOf(j6))) {
                    arrayList.add(Long.valueOf(decVar.inviter_id));
                }
            }
            aec aecVar6 = message.action;
            if (aecVar6 instanceof eec) {
                long j7 = ((eec) aecVar6).community_id;
                if (j7 > 0) {
                    arrayList2.add(Long.valueOf(j7));
                }
            }
            if (!message.action.users.isEmpty()) {
                for (int i = 0; i < message.action.users.size(); i++) {
                    Long l = message.action.users.get(i);
                    if (!arrayList.contains(l)) {
                        arrayList.add(l);
                    }
                }
            }
        }
        if (!message.entities.isEmpty()) {
            for (int i2 = 0; i2 < message.entities.size(); i2++) {
                TLRPC.MessageEntity messageEntity = message.entities.get(i2);
                if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                    arrayList.add(Long.valueOf(((TLRPC.TL_messageEntityMentionName) messageEntity).user_id));
                } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                    arrayList.add(Long.valueOf(((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id));
                } else if (arrayList3 != null && (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    arrayList3.add(Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document_id));
                }
            }
        }
        aec aecVar7 = message.action;
        if (aecVar7 instanceof ugc) {
            TL_stars.StarGift starGift = ((ugc) aecVar7).gift;
            if (starGift != null && (ukcVar7 = starGift.released_by) != null) {
                b(ukcVar7, arrayList, arrayList2);
            }
        } else if (aecVar7 instanceof ygc) {
            TL_stars.StarGift starGift2 = ((ygc) aecVar7).gift;
            if (starGift2 != null && (ukcVar = starGift2.released_by) != null) {
                b(ukcVar, arrayList, arrayList2);
            }
        } else if (aecVar7 instanceof lgc) {
            lgc lgcVar = (lgc) aecVar7;
            for (int i3 = 0; i3 < lgcVar.peers.size(); i3++) {
                b(lgcVar.peers.get(i3), arrayList, arrayList2);
            }
        }
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia != null) {
            long j8 = messageMedia.user_id;
            if (j8 != 0 && !arrayList.contains(Long.valueOf(j8))) {
                arrayList.add(Long.valueOf(message.media.user_id));
            }
            TLRPC.MessageMedia messageMedia2 = message.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                ArrayList<Long> arrayList4 = ((TLRPC.TL_messageMediaGiveaway) messageMedia2).channels;
                int size = arrayList4.size();
                int i4 = 0;
                while (i4 < size) {
                    Long l2 = arrayList4.get(i4);
                    i4++;
                    Long l3 = l2;
                    if (!arrayList2.contains(l3)) {
                        arrayList2.add(l3);
                    }
                }
            }
            TLRPC.MessageMedia messageMedia3 = message.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                ArrayList<Long> arrayList5 = ((TLRPC.TL_messageMediaGiveawayResults) messageMedia3).winners;
                int size2 = arrayList5.size();
                int i5 = 0;
                while (i5 < size2) {
                    Long l4 = arrayList5.get(i5);
                    i5++;
                    Long l5 = l4;
                    if (!arrayList.contains(l5)) {
                        arrayList.add(l5);
                    }
                }
            }
            TLRPC.MessageMedia messageMedia4 = message.media;
            if (messageMedia4 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia4;
                if (!tL_messageMediaPoll.poll.answers.isEmpty()) {
                    for (int i6 = 0; i6 < tL_messageMediaPoll.poll.answers.size(); i6++) {
                        ukc ukcVar9 = tL_messageMediaPoll.poll.answers.get(i6).added_by;
                        if (ukcVar9 != null) {
                            b(ukcVar9, arrayList, arrayList2);
                        }
                    }
                }
                jmc jmcVar = tL_messageMediaPoll.results;
                if (jmcVar != null) {
                    ArrayList<ukc> arrayList6 = jmcVar.recent_voters;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        for (int i7 = 0; i7 < tL_messageMediaPoll.results.recent_voters.size(); i7++) {
                            b(tL_messageMediaPoll.results.recent_voters.get(i7), arrayList, arrayList2);
                        }
                    }
                    if (!tL_messageMediaPoll.results.results.isEmpty()) {
                        ArrayList<hmc> arrayList7 = tL_messageMediaPoll.results.results;
                        int size3 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            hmc hmcVar = arrayList7.get(i8);
                            i8++;
                            hmc hmcVar2 = hmcVar;
                            ArrayList<ukc> arrayList8 = hmcVar2.recent_voters;
                            if (arrayList8 != null && !arrayList8.isEmpty()) {
                                ArrayList<ukc> arrayList9 = hmcVar2.recent_voters;
                                int size4 = arrayList9.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    ukc ukcVar10 = arrayList9.get(i9);
                                    i9++;
                                    b(ukcVar10, arrayList, arrayList2);
                                }
                            }
                        }
                    }
                }
            }
            TLRPC.MessageMedia messageMedia5 = message.media;
            if ((messageMedia5 instanceof TLRPC.TL_messageMediaStory) && (storyItem = messageMedia5.storyItem) != null) {
                quc qucVar2 = storyItem.fwd_from;
                if (qucVar2 != null) {
                    b(qucVar2.from, arrayList, arrayList2);
                }
                TL_stories.StoryItem storyItem2 = message.media.storyItem;
                if (storyItem2 != null && storyItem2.media_areas != null) {
                    for (int i10 = 0; i10 < message.media.storyItem.media_areas.size(); i10++) {
                        if (message.media.storyItem.media_areas.get(i10) instanceof sdc) {
                            long j9 = ((sdc) message.media.storyItem.media_areas.get(i10)).channel_id;
                            if (!arrayList2.contains(Long.valueOf(j9))) {
                                arrayList2.add(Long.valueOf(j9));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem3 = message.media.storyItem;
                if (storyItem3 != null && (ukcVar6 = storyItem3.from_id) != null) {
                    b(ukcVar6, arrayList, arrayList2);
                }
            }
            TLRPC.MessageMedia messageMedia6 = message.media;
            if ((messageMedia6 instanceof TLRPC.TL_messageMediaWebPage) && (d5dVar = messageMedia6.webpage) != null && d5dVar.attributes != null) {
                for (int i11 = 0; i11 < message.media.webpage.attributes.size(); i11++) {
                    if (message.media.webpage.attributes.get(i11) instanceof TLRPC.TL_webPageAttributeStory) {
                        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) message.media.webpage.attributes.get(i11);
                        TL_stories.StoryItem storyItem4 = tL_webPageAttributeStory.storyItem;
                        if (storyItem4 != null && (qucVar = storyItem4.fwd_from) != null) {
                            b(qucVar.from, arrayList, arrayList2);
                        }
                        TL_stories.StoryItem storyItem5 = tL_webPageAttributeStory.storyItem;
                        if (storyItem5 != null && storyItem5.media_areas != null) {
                            for (int i12 = 0; i12 < tL_webPageAttributeStory.storyItem.media_areas.size(); i12++) {
                                if (tL_webPageAttributeStory.storyItem.media_areas.get(i12) instanceof sdc) {
                                    long j10 = ((sdc) tL_webPageAttributeStory.storyItem.media_areas.get(i12)).channel_id;
                                    if (!arrayList2.contains(Long.valueOf(j10))) {
                                        arrayList2.add(Long.valueOf(j10));
                                    }
                                }
                            }
                        }
                        TL_stories.StoryItem storyItem6 = tL_webPageAttributeStory.storyItem;
                        if (storyItem6 != null && (ukcVar5 = storyItem6.from_id) != null) {
                            b(ukcVar5, arrayList, arrayList2);
                        }
                    }
                }
            }
            ukc ukcVar11 = message.media.peer;
            if (ukcVar11 != null) {
                b(ukcVar11, arrayList, arrayList2);
            }
        }
        nic nicVar = message.replies;
        if (nicVar != null) {
            int size5 = nicVar.recent_repliers.size();
            for (int i13 = 0; i13 < size5; i13++) {
                b(message.replies.recent_repliers.get(i13), arrayList, arrayList2);
            }
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        if (messageReplyHeader != null && (ukcVar4 = messageReplyHeader.reply_to_peer_id) != null) {
            b(ukcVar4, arrayList, arrayList2);
        }
        zhc zhcVar2 = message.fwd_from;
        if (zhcVar2 != null) {
            b(zhcVar2.from_id, arrayList, arrayList2);
            b(message.fwd_from.saved_from_peer, arrayList, arrayList2);
        }
        TLRPC.MessageReplyHeader messageReplyHeader2 = message.reply_to;
        if (messageReplyHeader2 != null && (zhcVar = messageReplyHeader2.reply_from) != null && (ukcVar3 = zhcVar.from_id) != null) {
            b(ukcVar3, arrayList, arrayList2);
        }
        HashMap<String, String> hashMap = message.params;
        if (hashMap != null && (str = hashMap.get("fwd_peer")) != null) {
            long longValue = Utilities.B(str).longValue();
            if (longValue < 0) {
                long j11 = -longValue;
                if (!arrayList2.contains(Long.valueOf(j11))) {
                    arrayList2.add(Long.valueOf(j11));
                }
            }
        }
        iic iicVar = message.reactions;
        if (iicVar != null && iicVar.top_reactors != null) {
            for (int i14 = 0; i14 < message.reactions.top_reactors.size(); i14++) {
                lic licVar = message.reactions.top_reactors.get(i14);
                if (licVar != null && (ukcVar2 = licVar.peer_id) != null) {
                    b(ukcVar2, arrayList, arrayList2);
                }
            }
        }
    }

    public static int f0(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            if ((message.media instanceof TLRPC.TL_messageMediaPhoto) || dc7.H3(message) || dc7.f5(message) || dc7.Z4(message) || dc7.w4(message)) {
                int i = message.ttl;
                if (i > 0 && i <= 60) {
                    return 1;
                }
                return 0;
            }
            return -1;
        }
        if (message instanceof TLRPC.TL_message) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (((messageMedia instanceof TLRPC.TL_messageMediaPhoto) || (messageMedia instanceof TLRPC.TL_messageMediaDocument)) && messageMedia.ttl_seconds != 0) {
                return 1;
            }
        }
        if (!(message.media instanceof TLRPC.TL_messageMediaPhoto) && !dc7.Z4(message)) {
            return -1;
        }
        return 0;
    }

    public static boolean u0(sp6 sp6Var) {
        if (sp6Var != null && sp6Var.m() != 0) {
            return false;
        }
        return true;
    }

    public static boolean v0(LongSparseIntArray longSparseIntArray) {
        if (longSparseIntArray != null && longSparseIntArray.size() != 0) {
            return false;
        }
        return true;
    }

    public static boolean x0(aec aecVar) {
        if (!(aecVar instanceof hgc) && !(aecVar instanceof cgc) && !(aecVar instanceof cfc) && !(aecVar instanceof lhc) && !(aecVar instanceof igc) && !(aecVar instanceof jgc)) {
            return false;
        }
        return true;
    }

    public static void y(long j, SQLitePreparedStatement sQLitePreparedStatement, SQLitePreparedStatement sQLitePreparedStatement2, int i, long j2) {
        int i2;
        int i3;
        int i4;
        int i5;
        sQLitePreparedStatement.requery();
        sQLitePreparedStatement.bindLong(1, j);
        int i6 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i6 != 0) {
            sQLitePreparedStatement.bindLong(2, j2);
            i2 = 3;
        } else {
            i2 = 2;
        }
        int i7 = i2 + 1;
        if (i == 1) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        sQLitePreparedStatement.bindInteger(i2, i3);
        sQLitePreparedStatement.bindInteger(i7, i);
        sQLitePreparedStatement.step();
        for (int i8 = 0; i8 < 9; i8++) {
            sQLitePreparedStatement2.requery();
            sQLitePreparedStatement2.bindLong(1, j);
            if (i6 != 0) {
                sQLitePreparedStatement2.bindLong(2, j2);
                i4 = 3;
            } else {
                i4 = 2;
            }
            int i9 = i4 + 1;
            sQLitePreparedStatement2.bindInteger(i4, i8);
            int i10 = i4 + 2;
            if (i == 1) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            sQLitePreparedStatement2.bindInteger(i9, i5);
            sQLitePreparedStatement2.bindInteger(i10, i);
            sQLitePreparedStatement2.step();
        }
    }

    public final void A(long j, TLRPC.Message message) {
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.topicStartMessage = message;
        tL_forumTopic.top_message = message.id;
        tL_forumTopic.topMessage = message;
        tL_forumTopic.from_id = message.from_id;
        tL_forumTopic.notify_settings = new TLObject();
        int i = 0;
        tL_forumTopic.unread_count = 0;
        aec aecVar = message.action;
        if (aecVar instanceof qhc) {
            qhc qhcVar = (qhc) aecVar;
            tL_forumTopic.id = message.id;
            long j2 = qhcVar.icon_emoji_id;
            tL_forumTopic.icon_emoji_id = j2;
            tL_forumTopic.title = qhcVar.title;
            tL_forumTopic.icon_color = qhcVar.icon_color;
            if (j2 != 0) {
                tL_forumTopic.flags |= 1;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(tL_forumTopic);
            J1(j, arrayList, false, false, message.date);
            nm.h3(new oj6(this, j, tL_forumTopic, (byte) 10));
        } else if (aecVar instanceof rhc) {
            rhc rhcVar = (rhc) aecVar;
            tL_forumTopic.id = (int) dc7.j2(this.currentAccount, message, true, false);
            tL_forumTopic.icon_emoji_id = rhcVar.icon_emoji_id;
            tL_forumTopic.title = rhcVar.title;
            tL_forumTopic.closed = rhcVar.closed;
            tL_forumTopic.hidden = rhcVar.hidden;
            int i2 = rhcVar.flags;
            if ((i2 & 1) != 0) {
                i = 1;
            }
            if ((i2 & 2) != 0) {
                i += 2;
            }
            if ((i2 & 4) != 0) {
                i += 8;
            }
            if ((i2 & 8) != 0) {
                i += 32;
            }
            this.a.b(new e90(this, i, tL_forumTopic, j, message.date));
        }
    }

    public final void A1(long j) {
        LongSparseIntArray longSparseIntArray;
        SQLiteCursor sQLiteCursor = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            Locale locale = Locale.ENGLISH;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT topic_id FROM topics WHERE did = " + j + " AND unread_count > 0", new Object[0]);
            try {
                if (!queryFinalized.next()) {
                    longSparseIntArray = new LongSparseIntArray();
                    longSparseIntArray.put(j, 0);
                } else {
                    longSparseIntArray = null;
                }
                queryFinalized.dispose();
                if (longSparseIntArray != null) {
                    this.b.executeFast("UPDATE dialogs SET unread_count = 0, unread_count_i = 0 WHERE did = " + j).stepThis().dispose();
                }
                d2(longSparseIntArray, null, true);
                getMessagesController().W3(longSparseIntArray, null);
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = queryFinalized;
                try {
                    p(th, true);
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final long B(NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return 0L;
        }
        long andAdd = this.f.getAndAdd(1L);
        this.a.b(new oj6(this, andAdd, nativeByteBuffer, (byte) 13));
        return andAdd;
    }

    public final void B0(int i, TLRPC.Message message) {
        NativeByteBuffer byteBufferValue;
        if (message != null && message.preTranscriptionLayout && !message.transcribed && !TextUtils.isEmpty(message.message)) {
            if (dc7.f5(message) || dc7.w4(message)) {
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = this.b.queryFinalized("SELECT data FROM messages_v2 WHERE mid = ? AND uid = ?", Integer.valueOf(i), Long.valueOf(dc7.E0(message)));
                        if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                            if (TLdeserialize != null && TLdeserialize.transcribed && TextUtils.equals(TLdeserialize.message, message.message)) {
                                message.transcribed = true;
                                message.transcription_timestamps = TLdeserialize.transcription_timestamps;
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Exception e) {
                        p(e, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                } catch (Throwable th) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            }
        }
    }

    public final void B1(String str, TLObject tLObject) {
        if (tLObject != null && !TextUtils.isEmpty(str)) {
            this.a.b(new kh7(this, tLObject, str, (byte) 9));
        }
    }

    public final void C0(TLRPC.Message message) {
        NativeByteBuffer byteBufferValue;
        if (message.videoSpeechLanguage == null && message.id > 0 && dc7.Z4(message)) {
            SQLiteCursor sQLiteCursor = null;
            try {
                try {
                    sQLiteCursor = this.b.queryFinalized("SELECT custom_params FROM messages_v2 WHERE mid = ? AND uid = ?", Integer.valueOf(message.id), Long.valueOf(dc7.E0(message)));
                    if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        bb7.b(tL_message, byteBufferValue);
                        byteBufferValue.reuse();
                        message.videoSpeechLanguage = tL_message.videoSpeechLanguage;
                    }
                    sQLiteCursor.dispose();
                } catch (Exception e) {
                    ug4.g(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            } catch (Throwable th) {
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
                throw th;
            }
        }
    }

    public final void C1(int i, long j) {
        this.a.b(new cl7(this, i, j, (byte) 2));
    }

    public final void D(long j, SparseArray sparseArray) {
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                ArrayList arrayList = new ArrayList();
                if (sparseArray.size() != 0) {
                    this.b.beginTransaction();
                    SQLitePreparedStatement executeFast = this.b.executeFast("REPLACE INTO enc_tasks_v4 VALUES(?, ?, ?, ?)");
                    int i = Integer.MAX_VALUE;
                    for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                        try {
                            int keyAt = sparseArray.keyAt(i2);
                            ArrayList arrayList2 = (ArrayList) sparseArray.get(keyAt);
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                                executeFast.requery();
                                executeFast.bindInteger(1, intValue);
                                executeFast.bindLong(2, j);
                                executeFast.bindInteger(3, keyAt);
                                executeFast.bindInteger(4, 1);
                                i = Math.min(i, intValue);
                                executeFast.step();
                                arrayList.add((Integer) arrayList2.get(i3));
                            }
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            p(e, true);
                            SQLiteDatabase sQLiteDatabase = this.b;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.commitTransaction();
                            }
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            sQLitePreparedStatement = executeFast;
                            SQLiteDatabase sQLiteDatabase2 = this.b;
                            if (sQLiteDatabase2 != null) {
                                sQLiteDatabase2.commitTransaction();
                            }
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    }
                    executeFast.dispose();
                    this.b.commitTransaction();
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase3.executeFast("UPDATE messages_v2 SET ttl = 0 WHERE uid = " + j + " AND mid IN(" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    getMessagesController().n0(i, j, sparseArray);
                }
                SQLiteDatabase sQLiteDatabase4 = this.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.commitTransaction();
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.D0():void");
    }

    public final void D1(sj7 sj7Var, boolean z) {
        int i;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        String str;
        ArrayList arrayList = this.L;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        try {
            try {
                if (!arrayList.contains(sj7Var)) {
                    if (z) {
                        if (((sj7) arrayList.get(0)).d()) {
                            arrayList.add(1, sj7Var);
                        } else {
                            arrayList.add(0, sj7Var);
                        }
                    } else {
                        arrayList.add(sj7Var);
                    }
                    this.M.put(sj7Var.a, sj7Var);
                }
                executeFast = this.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            int i2 = sj7Var.a;
            LongSparseIntArray longSparseIntArray = sj7Var.j;
            executeFast.bindInteger(1, i2);
            executeFast.bindInteger(2, sj7Var.f);
            executeFast.bindInteger(3, sj7Var.d);
            executeFast.bindInteger(4, sj7Var.g);
            if (sj7Var.a == 0) {
                str = "ALL_CHATS";
            } else {
                str = sj7Var.b;
            }
            executeFast.bindString(5, str);
            executeFast.bindInteger(6, sj7Var.m);
            Vector vector = new Vector(new r67((byte) 28));
            vector.objects.addAll(sj7Var.c);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
            vector.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(7, nativeByteBuffer);
            executeFast.bindInteger(8, sj7Var.n ? 1 : 0);
            executeFast.step();
            executeFast.dispose();
            nativeByteBuffer.reuse();
            this.b.executeFast("DELETE FROM dialog_filter_ep WHERE id = " + sj7Var.a).stepThis().dispose();
            this.b.executeFast("DELETE FROM dialog_filter_pin_v2 WHERE id = " + sj7Var.a).stepThis().dispose();
            this.b.beginTransaction();
            SQLitePreparedStatement executeFast2 = this.b.executeFast("REPLACE INTO dialog_filter_pin_v2 VALUES(?, ?, ?)");
            int size = sj7Var.h.size();
            for (int i3 = 0; i3 < size; i3++) {
                long longValue = ((Long) sj7Var.h.get(i3)).longValue();
                executeFast2.requery();
                executeFast2.bindInteger(1, sj7Var.a);
                executeFast2.bindLong(2, longValue);
                executeFast2.bindInteger(3, longSparseIntArray.get(longValue, Integer.MIN_VALUE));
                executeFast2.step();
            }
            int size2 = longSparseIntArray.size();
            for (int i4 = 0; i4 < size2; i4++) {
                long keyAt = longSparseIntArray.keyAt(i4);
                if (gj3.B(keyAt)) {
                    executeFast2.requery();
                    executeFast2.bindInteger(1, sj7Var.a);
                    executeFast2.bindLong(2, keyAt);
                    executeFast2.bindInteger(3, longSparseIntArray.valueAt(i4));
                    executeFast2.step();
                }
            }
            executeFast2.dispose();
            SQLitePreparedStatement executeFast3 = this.b.executeFast("REPLACE INTO dialog_filter_ep VALUES(?, ?)");
            int size3 = sj7Var.i.size();
            for (i = 0; i < size3; i++) {
                executeFast3.requery();
                executeFast3.bindInteger(1, sj7Var.a);
                executeFast3.bindLong(2, ((Long) sj7Var.i.get(i)).longValue());
                executeFast3.step();
            }
            executeFast3.dispose();
            this.b.commitTransaction();
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement3 = sQLitePreparedStatement2;
            p(e, true);
            SQLiteDatabase sQLiteDatabase2 = this.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement3 != null) {
                sQLitePreparedStatement3.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement3 = sQLitePreparedStatement;
            SQLiteDatabase sQLiteDatabase3 = this.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement3 != null) {
                sQLitePreparedStatement3.dispose();
            }
            throw th;
        }
    }

    public final void E0(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.E0(int, long):void");
    }

    public final void E1() {
        this.a.b(new i61(this, new ArrayList(getMessagesController().L0), (byte) 7));
    }

    public final void F(sj7 sj7Var) {
        try {
            this.L.remove(sj7Var);
            this.M.remove(sj7Var.a);
            SQLiteDatabase sQLiteDatabase = this.b;
            sQLiteDatabase.executeFast("DELETE FROM dialog_filter WHERE id = " + sj7Var.a).stepThis().dispose();
            SQLiteDatabase sQLiteDatabase2 = this.b;
            sQLiteDatabase2.executeFast("DELETE FROM dialog_filter_ep WHERE id = " + sj7Var.a).stepThis().dispose();
            SQLiteDatabase sQLiteDatabase3 = this.b;
            sQLiteDatabase3.executeFast("DELETE FROM dialog_filter_pin_v2 WHERE id = " + sj7Var.a).stepThis().dispose();
            SQLiteDatabase sQLiteDatabase4 = this.b;
            sQLiteDatabase4.executeFast("DELETE FROM dialog_filter_cache WHERE filter_id = " + sj7Var.a).stepThis().dispose();
        } catch (Exception e) {
            p(e, true);
        }
    }

    public final void F0(int r29, int r30, int r31, long[] r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.F0(int, int, int, long[], boolean):void");
    }

    public final void F1() {
        ArrayList arrayList = this.L;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                sQLitePreparedStatement = this.b.executeFast("UPDATE dialog_filter SET ord = ?, flags = ? WHERE id = ?");
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sj7 sj7Var = (sj7) arrayList.get(i);
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, sj7Var.f);
                    sQLitePreparedStatement.bindInteger(2, sj7Var.g);
                    sQLitePreparedStatement.bindInteger(3, sj7Var.a);
                    sQLitePreparedStatement.step();
                }
                sQLitePreparedStatement.dispose();
            } catch (Exception e) {
                p(e, true);
                if (sQLitePreparedStatement != null) {
                    sQLitePreparedStatement.dispose();
                }
            }
        } catch (Throwable th) {
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    public final void G(java.util.ArrayList r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.G(java.util.ArrayList, boolean):void");
    }

    public final void G0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.G0():void");
    }

    public final void G1(int i, int i2, int i3, int i4) {
        this.a.b(new dm7(this, i, i2, i3, i4, (byte) 0));
    }

    public final void H(ArrayList arrayList, long j) {
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            Locale locale = Locale.US;
            String join = TextUtils.join(",", arrayList);
            sQLiteDatabase.executeFast("DELETE FROM unread_push_messages WHERE uid = " + j + " AND mid IN(" + join + ")").stepThis().dispose();
        } catch (Exception e) {
            p(e, true);
        }
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.H0():void");
    }

    public final void H1(int i, int i2, int i3, int i4) {
        try {
            if (this.I == i && this.J == i2 && this.K == i3 && this.s == i4) {
                return;
            }
            SQLitePreparedStatement executeFast = this.b.executeFast("UPDATE params SET seq = ?, pts = ?, date = ?, qts = ? WHERE id = 1");
            executeFast.bindInteger(1, i);
            executeFast.bindInteger(2, i2);
            executeFast.bindInteger(3, i3);
            executeFast.bindInteger(4, i4);
            executeFast.step();
            executeFast.dispose();
            this.I = i;
            this.J = i2;
            this.K = i3;
        } catch (Exception e) {
            p(e, true);
        }
    }

    public final void I(int r19, int r20, long r21, long r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.I(int, int, long, long):void");
    }

    public final void I0(int r49, int r50, int r51, long r52, long r54, defpackage.ifd r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.I0(int, int, int, long, long, ifd, boolean):void");
    }

    public final void I1(int i, long j, List list, boolean z) {
        this.a.b(new vq3(this, j, list, z, i));
    }

    public final void J(int i, long j, long j2, String str) {
        SQLitePreparedStatement executeFast;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        SQLiteDatabase sQLiteDatabase = this.b;
        int i3 = 2;
        if (i2 != 0) {
            if (i == 0) {
                sQLiteDatabase.executeFast(String.format(Locale.US, zt6.o("DELETE FROM ", str, " WHERE uid = %d AND topic_id = %d"), Long.valueOf(j), Long.valueOf(j2))).stepThis().dispose();
            } else {
                sQLiteDatabase.executeFast(String.format(Locale.US, zt6.o("DELETE FROM ", str, " WHERE uid = %d AND topic_id = %d AND start = 0"), Long.valueOf(j), Long.valueOf(j2))).stepThis().dispose();
            }
        } else if (i == 0) {
            sQLiteDatabase.executeFast(String.format(Locale.US, zt6.o("DELETE FROM ", str, " WHERE uid = %d"), Long.valueOf(j))).stepThis().dispose();
        } else {
            sQLiteDatabase.executeFast(String.format(Locale.US, zt6.o("DELETE FROM ", str, " WHERE uid = %d AND start = 0"), Long.valueOf(j))).stepThis().dispose();
        }
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase2 = this.b;
                if (i2 != 0) {
                    executeFast = sQLiteDatabase2.executeFast("REPLACE INTO " + str + " VALUES(?, ?, ?, ?)");
                } else {
                    executeFast = sQLiteDatabase2.executeFast("REPLACE INTO " + str + " VALUES(?, ?, ?)");
                }
                sQLitePreparedStatement = executeFast;
                sQLitePreparedStatement.requery();
                sQLitePreparedStatement.bindLong(1, j);
                if (i2 != 0) {
                    sQLitePreparedStatement.bindLong(2, j2);
                    i3 = 3;
                }
                sQLitePreparedStatement.bindInteger(i3, 1);
                sQLitePreparedStatement.bindInteger(i3 + 1, 1);
                sQLitePreparedStatement.step();
                sQLitePreparedStatement.dispose();
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    public final dxb J0(final long j, final boolean z, final CountDownLatch countDownLatch, final boolean z2, final boolean z3, final int i) {
        final dxb[] dxbVarArr = new dxb[1];
        this.a.b(new Runnable(dxbVarArr, j, z, z2, z3, i, countDownLatch) {
            public final dxb[] b;
            public final long c;
            public final boolean d;
            public final boolean e;
            public final boolean f;
            public final CountDownLatch h;

            {
                this.h = countDownLatch;
            }

            @Override
            public final void run() {
                this.b[0] = cn7.this.K0(this.c, this.d, this.e, this.f);
                CountDownLatch countDownLatch2 = this.h;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }
        });
        if (countDownLatch != null) {
            try {
                countDownLatch.await();
            } catch (Throwable unused) {
            }
        }
        return dxbVarArr[0];
    }

    public final void J1(long r21, java.util.List r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.J1(long, java.util.List, boolean, boolean, int):void");
    }

    public final void K() {
        try {
            this.T.await();
        } catch (Throwable unused) {
        }
    }

    public final defpackage.dxb K0(final long r27, boolean r29, final boolean r30, final boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.K0(long, boolean, boolean, boolean):dxb");
    }

    public final void K1(long j) {
        rk7 rk7Var = this.a0;
        js3 js3Var = this.a;
        if (rk7Var != null) {
            js3Var.a(rk7Var);
        }
        rk7 rk7Var2 = new rk7(this, (byte) 1);
        this.a0 = rk7Var2;
        js3Var.c(rk7Var2, j);
    }

    public final void L(Runnable runnable) {
        Thread currentThread = Thread.currentThread();
        js3 js3Var = this.a;
        if (currentThread != js3Var) {
            js3Var.b(runnable);
        } else {
            runnable.run();
        }
    }

    public final defpackage.zdd L0(java.util.ArrayList r22, java.util.ArrayList r23, java.util.ArrayList r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.L0(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.lang.String):zdd");
    }

    public final void L1(long j, long j2) {
        this.a.b(new dl7(this, j, j2, (byte) 4));
    }

    public final void M0(java.util.HashSet r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.M0(java.util.HashSet):void");
    }

    public final void M1(long j, boolean z) {
        this.a.b(new xl7(this, j, z, (byte) 0));
    }

    public final void N0(ArrayList arrayList) {
        try {
            sp6 sp6Var = new sp6();
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((twe) arrayList.get(i)).i && !((twe) arrayList.get(i)).j && ((twe) arrayList.get(i)).g != null) {
                    long j = ((twe) arrayList.get(i)).g.grouped_id;
                    if (j != 0) {
                        ArrayList arrayList2 = (ArrayList) sp6Var.f(j);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            sp6Var.k(j, arrayList2);
                        }
                        arrayList2.add((twe) arrayList.get(i));
                    }
                }
            }
            for (int i2 = 0; i2 < sp6Var.m(); i2++) {
                long j2 = sp6Var.j(i2);
                ArrayList arrayList3 = (ArrayList) sp6Var.n(i2);
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + ((twe) arrayList3.get(0)).b + " AND group_id = " + j2 + " ORDER BY +date DESC, +mid DESC", new Object[0]);
                ArrayList arrayList4 = null;
                while (queryFinalized.next()) {
                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    if (TLdeserialize != null) {
                        TLdeserialize.readAttachPath(byteBufferValue, t9f.h(this.currentAccount).n);
                    }
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(new dc7(this.currentAccount, TLdeserialize, false, false));
                }
                queryFinalized.dispose();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    ((twe) arrayList3.get(i3)).h = arrayList4;
                }
            }
        } catch (Throwable th) {
            p(th, true);
        }
    }

    public final void N1(ArrayList arrayList, ArrayList arrayList2, long j, int i) {
        if (arrayList == null && arrayList2 == null && j == 0) {
            return;
        }
        this.a.b(new v00(this, arrayList, arrayList2, i, j, (byte) 8));
    }

    public final void O(String str, ArrayList arrayList) {
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM animated_emoji WHERE document_id IN (" + str + ")", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    try {
                        TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                        if (TLdeserialize != null && TLdeserialize.id != 0) {
                            arrayList.add(TLdeserialize);
                        }
                    } catch (Exception e) {
                        p(e, true);
                    }
                    if (byteBufferValue != null) {
                        byteBufferValue.reuse();
                    }
                }
            } catch (SQLiteException e2) {
                e2.printStackTrace();
                if (sQLiteCursor == null) {
                    return;
                }
            }
            sQLiteCursor.dispose();
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final void O0(ArrayList arrayList, long j) {
        if (arrayList != null) {
            try {
                sp6 sp6Var = new sp6();
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((TLRPC.TL_forumTopic) arrayList.get(i)).topMessage != null) {
                        long j2 = ((TLRPC.TL_forumTopic) arrayList.get(i)).topMessage.grouped_id;
                        if (j2 != 0) {
                            ArrayList arrayList2 = (ArrayList) sp6Var.f(j2);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                sp6Var.k(j2, arrayList2);
                            }
                            arrayList2.add((TLRPC.TL_forumTopic) arrayList.get(i));
                        }
                    }
                }
                for (int i2 = 0; i2 < sp6Var.m(); i2++) {
                    long j3 = sp6Var.j(i2);
                    ArrayList arrayList3 = (ArrayList) sp6Var.n(i2);
                    SQLiteDatabase sQLiteDatabase = this.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j + " AND group_id = " + j3 + " ORDER BY +date DESC, +mid DESC", new Object[0]);
                    ArrayList<dc7> arrayList4 = null;
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (TLdeserialize != null) {
                            TLdeserialize.readAttachPath(byteBufferValue, t9f.h(this.currentAccount).n);
                        }
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList<>();
                        }
                        arrayList4.add(new dc7(this.currentAccount, TLdeserialize, false, false));
                    }
                    queryFinalized.dispose();
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ((TLRPC.TL_forumTopic) arrayList3.get(i3)).groupedMessages = arrayList4;
                    }
                }
            } catch (Throwable th) {
                p(th, true);
            }
        }
    }

    public final void O1(int i) {
        K();
        this.n = i;
    }

    public final void P(String str, RequestDelegate requestDelegate) {
        this.a.b(new ya6(this, getConnectionsManager().getCurrentTime(), str, requestDelegate, (byte) 12));
    }

    public final void P0(defpackage.sp6 r22, defpackage.sp6 r23, java.util.ArrayList r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.P0(sp6, sp6, java.util.ArrayList, java.util.ArrayList, int):void");
    }

    public final void P1(int i) {
        K();
        this.r = i;
    }

    public final int Q(long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Integer[] numArr = {0};
        this.a.b(new qh7(this, j, numArr, countDownLatch, (byte) 25));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return numArr[0].intValue();
    }

    public final ArrayList Q0(HashSet hashSet) {
        ArrayList arrayList = new ArrayList();
        try {
            String join = TextUtils.join(",", hashSet);
            SQLiteDatabase sQLiteDatabase = this.b;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid IN(" + join + ")", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    l2d TLdeserialize = l2d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                    arrayList.add(TLdeserialize);
                    byteBufferValue.reuse();
                }
            }
            queryFinalized.dispose();
            return arrayList;
        } catch (Exception e) {
            p(e, true);
            return arrayList;
        }
    }

    public final void Q1(int i) {
        K();
        this.s = i;
    }

    public final bxb R(long j) {
        try {
            ArrayList arrayList = new ArrayList();
            T(String.valueOf(j), arrayList);
            if (arrayList.isEmpty()) {
                return null;
            }
            return (bxb) arrayList.get(0);
        } catch (Exception e) {
            p(e, true);
            return null;
        }
    }

    public final void R0(int r32, java.lang.String r33, java.util.ArrayList r34, java.util.ArrayList r35, java.util.ArrayList r36, java.util.ArrayList r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.R0(int, java.lang.String, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, int):void");
    }

    public final void R1(int i) {
        K();
        this.w = i;
    }

    public final bxb S(long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        bxb[] bxbVarArr = new bxb[1];
        this.a.b(new qh7(this, bxbVarArr, j, countDownLatch, (byte) 22));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return bxbVarArr[0];
    }

    public final void S0(int i, TLRPC.Message message) {
        this.a.b(new qm7(this, i, message, (byte) 0));
    }

    public final void T(String str, ArrayList arrayList) {
        if (str != null && str.length() != 0 && arrayList != null) {
            SQLiteDatabase sQLiteDatabase = this.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(zt6.o("SELECT data FROM chats WHERE uid IN(", str, ")"), new Object[0]);
            ArrayList arrayList2 = null;
            while (queryFinalized.next()) {
                try {
                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                    if (byteBufferValue != null) {
                        bxb TLdeserialize = bxb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                            if (TLdeserialize.linked_monoforum_id != 0) {
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(Long.valueOf(TLdeserialize.linked_monoforum_id));
                            }
                            if (TLdeserialize.linked_community_id != 0) {
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(Long.valueOf(TLdeserialize.linked_community_id));
                            }
                        }
                    }
                } catch (Exception e) {
                    p(e, true);
                }
            }
            queryFinalized.dispose();
            if (arrayList2 != null) {
                SQLiteDatabase sQLiteDatabase2 = this.b;
                Locale locale2 = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized(zt6.o("SELECT data FROM chats WHERE uid IN(", TextUtils.join(", ", arrayList2), ")"), new Object[0]);
                while (queryFinalized2.next()) {
                    try {
                        NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(0);
                        if (byteBufferValue2 != null) {
                            bxb TLdeserialize2 = bxb.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                            byteBufferValue2.reuse();
                            if (TLdeserialize2 != null) {
                                arrayList.add(TLdeserialize2);
                            }
                        }
                    } catch (Exception e2) {
                        p(e2, true);
                    }
                }
                queryFinalized2.dispose();
            }
        }
    }

    public final void T0(java.lang.String r19, java.lang.String r20, long r21, long r23, int r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.T0(java.lang.String, java.lang.String, long, long, int, boolean):void");
    }

    public final void T1(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, int i) {
        if (tL_chatBannedRights != null && j != 0) {
            this.a.b(new ef7(this, j, i, tL_chatBannedRights, (byte) 13));
        }
    }

    public final long U() {
        long j;
        File file = this.c;
        if (file != null) {
            j = file.length();
        } else {
            j = 0;
        }
        File file2 = this.e;
        if (file2 != null) {
            return file2.length() + j;
        }
        return j;
    }

    public final ArrayList U0(long j, ArrayList arrayList, boolean z, boolean z2, int i, int i2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        if (z) {
            this.a.b(new ax1(this, j, arrayList, z2, i, i2));
            return null;
        }
        return V0(i, i2, j, arrayList, z2);
    }

    public final void U1(dxb dxbVar, boolean z) {
        this.a.b(new kz6(this, dxbVar, z, (byte) 3));
    }

    public final int V(long j) {
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                int i = -1;
                if (this.N.f(j) == null) {
                    sQLiteCursor = this.b.queryFinalized("SELECT folder_id FROM dialogs WHERE did = ?", Long.valueOf(j));
                    if (sQLiteCursor.next()) {
                        i = sQLiteCursor.intValue(0);
                    }
                    sQLiteCursor.dispose();
                }
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
                return i;
            } catch (Exception e) {
                p(e, true);
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
                return 0;
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final java.util.ArrayList V0(int r47, int r48, long r49, java.util.ArrayList r51, boolean r52) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.V0(int, int, long, java.util.ArrayList, boolean):java.util.ArrayList");
    }

    public final void V1(tyb tybVar) {
        if (tybVar == null) {
            return;
        }
        this.a.b(new fk7(this, tybVar, (byte) 6));
    }

    public final int W(long j, boolean z) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Integer[] numArr = {0};
        this.a.b(new lg2(this, z, j, numArr, countDownLatch));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return numArr[0].intValue();
    }

    public final void W0(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, SparseIntArray sparseIntArray) {
        this.a.b(new f57(this, longSparseIntArray, longSparseIntArray2, sparseIntArray, (byte) 10));
    }

    public final void W1(int i) {
        long j;
        long j2;
        nm.h3(new rk7(this, (byte) 7));
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder m = mob.m(i, "MessagesStorage start db migration from ", " to 189, db size ");
        File file = this.c;
        if (file != null) {
            j = file.length();
        } else {
            j = -1;
        }
        nu8.r(j, m);
        int d = cb3.d(this, this.b, i);
        String[][] strArr = v0;
        try {
            File file2 = this.c;
            if (file2 != null) {
                j2 = file2.length();
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (j2 < 1073741824 && mk7.w1(this.currentAccount).d4.getBoolean("databaseMigrationEnabled", true)) {
                for (int i2 = 0; i2 < 4; i2++) {
                    String str = strArr[i2][0];
                    if (!s0(str)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int i3 = 1;
                        while (true) {
                            String[] strArr2 = strArr[i2];
                            if (i3 >= strArr2.length) {
                                break;
                            }
                            this.b.executeFast(strArr2[i3]).stepThis().dispose();
                            i3++;
                        }
                        ug4.b("deferred index " + str + " built during migration in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms, db size " + j2);
                    }
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        StringBuilder m2 = mob.m(d, "MessagesStorage db migration finished to varsion ", " in ");
        m2.append(System.currentTimeMillis() - currentTimeMillis);
        m2.append("ms");
        ug4.b(m2.toString());
        nm.h3(new rk7(this, (byte) 8));
    }

    public final void X(String str, ArrayList arrayList, ArrayList arrayList2) {
        if (str != null && str.length() != 0) {
            SQLiteDatabase sQLiteDatabase = this.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(zt6.o("SELECT data, user, g, authkey, ttl, layer, seq_in, seq_out, use_count, exchange_id, key_date, fprint, fauthkey, khash, in_seq_no, admin_id, mtproto_seq FROM enc_chats WHERE uid IN(", str, ")"), new Object[0]);
            while (queryFinalized.next()) {
                try {
                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                    if (byteBufferValue != null) {
                        TLRPC.EncryptedChat TLdeserialize = TLRPC.EncryptedChat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        if (TLdeserialize != null) {
                            long longValue = queryFinalized.longValue(1);
                            TLdeserialize.user_id = longValue;
                            if (arrayList2 != null && !arrayList2.contains(Long.valueOf(longValue))) {
                                arrayList2.add(Long.valueOf(TLdeserialize.user_id));
                            }
                            TLdeserialize.a_or_b = queryFinalized.byteArrayValue(2);
                            TLdeserialize.auth_key = queryFinalized.byteArrayValue(3);
                            TLdeserialize.ttl = queryFinalized.intValue(4);
                            TLdeserialize.layer = queryFinalized.intValue(5);
                            TLdeserialize.seq_in = queryFinalized.intValue(6);
                            TLdeserialize.seq_out = queryFinalized.intValue(7);
                            int intValue = queryFinalized.intValue(8);
                            TLdeserialize.key_use_count_in = (short) (intValue >> 16);
                            TLdeserialize.key_use_count_out = (short) intValue;
                            TLdeserialize.exchange_id = queryFinalized.longValue(9);
                            TLdeserialize.key_create_date = queryFinalized.intValue(10);
                            TLdeserialize.future_key_fingerprint = queryFinalized.longValue(11);
                            TLdeserialize.future_auth_key = queryFinalized.byteArrayValue(12);
                            TLdeserialize.key_hash = queryFinalized.byteArrayValue(13);
                            TLdeserialize.in_seq_no = queryFinalized.intValue(14);
                            long longValue2 = queryFinalized.longValue(15);
                            if (longValue2 != 0) {
                                TLdeserialize.admin_id = longValue2;
                            }
                            TLdeserialize.mtproto_seq = queryFinalized.intValue(16);
                            arrayList.add(TLdeserialize);
                        }
                    }
                } catch (Exception e) {
                    p(e, true);
                }
            }
            queryFinalized.dispose();
        }
    }

    public final void X0(int i, int i2, long j, ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            this.a.b(new e90(i2, i, j, this, arrayList));
        }
    }

    public final void X1(long j, int i, boolean z, boolean z2) {
        String str;
        if (z2) {
            str = "unread_reactions";
        } else {
            str = "unread_poll_votes";
        }
        String str2 = str;
        this.a.b(new vq3(this, z, str2, j, i, str2));
    }

    public final defpackage.k2c Y(int r5, long r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.Y(int, long):k2c");
    }

    public final void Y0(int r11, long r12, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.Y0(int, long, java.util.ArrayList):void");
    }

    public final void Y1(long j, long j2, ArrayList arrayList, ArrayList arrayList2) {
        L(new a15(this, j, j2, arrayList, arrayList2, (byte) 7));
    }

    public final ArrayList Z(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = this.b.queryFinalized("SELECT data FROM ephemeral_messages WHERE dialog_id = ? AND topic_id = ? AND date >= ? ORDER BY date DESC LIMIT 30", Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(getConnectionsManager().getCurrentTime() - 172800));
                while (sQLiteCursor.next()) {
                    k2c k2cVar = (k2c) sQLiteCursor.tlObjectValue(0, new r67((byte) 29), false);
                    if (k2cVar != null && k2cVar.anchor_msg_id == 0) {
                        arrayList.add(k2cVar);
                    }
                }
                sQLiteCursor.dispose();
                return arrayList;
            } catch (Exception e) {
                p(e, true);
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
                return arrayList;
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final void Z0(String str) {
        if ("unread_idx_messages_v2".equals(str)) {
            this.W = " INDEXED BY unread_idx_messages_v2";
        } else if ("unread_idx_messages_topics".equals(str)) {
            this.X = " INDEXED BY unread_idx_messages_topics";
        }
    }

    public final void Z1(long r24, long r26, java.util.ArrayList r28, java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.Z1(long, long, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final boolean a(org.telegram.tgnet.TLRPC.Message r11, java.util.ArrayList r12, java.util.ArrayList r13, java.util.ArrayList r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.a(org.telegram.tgnet.TLRPC$Message, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean):boolean");
    }

    public final ArrayList a0(ArrayList arrayList, long j) {
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            SQLiteCursor sQLiteCursor = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.b;
                    Locale locale = Locale.US;
                    String join = TextUtils.join(",", arrayList);
                    sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM ephemeral_messages WHERE dialog_id = " + j + " AND id IN (" + join + ")", new Object[0]);
                    while (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            k2c TLdeserialize = k2c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                            if (TLdeserialize != null) {
                                arrayList2.add(TLdeserialize);
                            }
                        }
                    }
                    sQLiteCursor.dispose();
                    return arrayList2;
                } catch (Exception e) {
                    p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            } catch (Throwable th) {
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
                throw th;
            }
        }
        return arrayList2;
    }

    public final void a1(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            nm.h3(new i61(this, arrayList, (byte) 5));
        }
    }

    public final void a2(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, sp6 sp6Var, LongSparseIntArray longSparseIntArray3) {
        if (v0(longSparseIntArray) && v0(longSparseIntArray2) && u0(sp6Var) && v0(longSparseIntArray3)) {
            return;
        }
        this.a.b(new rm7(this, longSparseIntArray, longSparseIntArray2, sp6Var, longSparseIntArray3));
    }

    public final int b0(long j) {
        LongSparseIntArray longSparseIntArray = this.V;
        int i = longSparseIntArray.get(j, -1);
        if (i == -1) {
            i = 0;
            if (j < 0) {
                bxb R = R(-j);
                if (R != null && R.forum) {
                    i = R.forum_tabs ? 3 : 1;
                }
                if (R != null && R.monoforum) {
                    i |= 4;
                }
            } else {
                k2d k0 = k0(j);
                if (k0 != null && k0.bot_forum_view) {
                    i = 8;
                }
            }
            longSparseIntArray.put(j, i);
        }
        return i;
    }

    public final void b1(int i) {
        if (!ps7.a) {
            int i2 = 0;
            while (!ps7.a) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                i2++;
                if (i2 > 5) {
                    break;
                }
            }
        }
        File h = a.h();
        if (this.currentAccount != 0) {
            File file = new File(h, mob.k(new StringBuilder("account"), this.currentAccount, "/"));
            file.mkdirs();
            h = file;
        }
        this.c = new File(h, "cache4.db");
        this.d = new File(h, "cache4.db-wal");
        this.e = new File(h, "cache4.db-shm");
        this.S = false;
        boolean exists = this.c.exists();
        int i3 = 3;
        try {
            SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(this.c.getPath());
            this.b = sQLiteDatabase;
            sQLiteDatabase.executeFast("PRAGMA secure_delete = ON").stepThis().dispose();
            this.b.executeFast("PRAGMA temp_store = MEMORY").stepThis().dispose();
            this.b.executeFast("PRAGMA journal_mode = WAL").stepThis().dispose();
            this.b.executeFast("PRAGMA journal_size_limit = 10485760").stepThis().dispose();
            if (!exists) {
                if (z21.a) {
                    ug4.b("create new database");
                }
                C(this.b);
            } else {
                int intValue = this.b.executeInt("PRAGMA user_version", new Object[0]).intValue();
                if (z21.a) {
                    ug4.b("current db version = " + intValue);
                }
                if (intValue != 0) {
                    try {
                        SQLiteCursor queryFinalized = this.b.queryFinalized("SELECT seq, pts, date, qts, lsv, sg, pbytes FROM params WHERE id = 1", new Object[0]);
                        if (queryFinalized.next()) {
                            this.w = queryFinalized.intValue(0);
                            this.r = queryFinalized.intValue(1);
                            this.n = queryFinalized.intValue(2);
                            this.s = queryFinalized.intValue(3);
                            this.x = queryFinalized.intValue(4);
                            this.H = queryFinalized.intValue(5);
                            if (queryFinalized.isNull(6)) {
                                this.y = null;
                            } else {
                                byte[] byteArrayValue = queryFinalized.byteArrayValue(6);
                                this.y = byteArrayValue;
                                if (byteArrayValue != null && byteArrayValue.length == 1) {
                                    this.y = null;
                                }
                            }
                        }
                        queryFinalized.dispose();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        if (e2.getMessage() != null && e2.getMessage().contains("malformed")) {
                            throw new RuntimeException("malformed");
                        }
                        try {
                            this.b.executeFast("CREATE TABLE IF NOT EXISTS params(id INTEGER PRIMARY KEY, seq INTEGER, pts INTEGER, date INTEGER, qts INTEGER, lsv INTEGER, sg INTEGER, pbytes BLOB)").stepThis().dispose();
                            this.b.executeFast("INSERT INTO params VALUES(1, 0, 0, 0, 0, 0, 0, NULL)").stepThis().dispose();
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                    }
                    if (intValue < 189) {
                        try {
                            W1(intValue);
                        } catch (Exception e4) {
                            boolean z = z21.a;
                            ug4.g(e4, true);
                            throw new RuntimeException("malformed");
                        }
                    }
                } else {
                    throw new Exception("malformed");
                }
            }
            this.S = true;
        } catch (Exception e5) {
            ug4.g(e5, true);
            if (i < 3 && e5.getMessage() != null && e5.getMessage().contains("malformed")) {
                if (i == 2) {
                    q(true);
                    t();
                } else {
                    q(false);
                }
                if (i == 1) {
                    i3 = 2;
                }
                b1(i3);
                return;
            }
        }
        nm.h3(new rk7(this, (byte) 5));
        l();
        this.a.b(new km7(this, (byte) 0));
        this.a.b(new rk7(this, (byte) 26));
        this.a.b(new km7(this, (byte) 1));
        try {
            this.T.countDown();
        } catch (Throwable unused) {
        }
        nm.h3(new rk7(this, (byte) 6));
    }

    public final void b2(java.util.ArrayList r24, org.telegram.messenger.support.LongSparseIntArray r25, org.telegram.messenger.support.LongSparseIntArray r26, defpackage.sp6 r27, org.telegram.messenger.support.LongSparseIntArray r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.b2(java.util.ArrayList, org.telegram.messenger.support.LongSparseIntArray, org.telegram.messenger.support.LongSparseIntArray, sp6, org.telegram.messenger.support.LongSparseIntArray):void");
    }

    public final void c1(ArrayList arrayList, ye7 ye7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        L(new kh7(this, arrayList, ye7Var, (byte) 6));
    }

    public final void c2(TLRPC.EncryptedChat encryptedChat) {
        if (encryptedChat == null) {
            return;
        }
        this.a.b(new zk7(this, encryptedChat, (byte) 1));
    }

    public final TLRPC.Message d0(long j, long j2) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        this.a.b(new a15(this, j, j2, atomicReference, countDownLatch, (byte) 6));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return (TLRPC.Message) atomicReference.get();
    }

    public final void d1(ArrayList arrayList, xe7 xe7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        L(new kh7(this, arrayList, xe7Var, (byte) 14));
    }

    public final void d2(org.telegram.messenger.support.LongSparseIntArray r31, org.telegram.messenger.support.LongSparseIntArray r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.d2(org.telegram.messenger.support.LongSparseIntArray, org.telegram.messenger.support.LongSparseIntArray, boolean):void");
    }

    public final void e(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.b(new kh7(this, str, str2, (byte) 8));
    }

    public final TLRPC.Message e0(long j, long j2) {
        TLRPC.Message message;
        SQLiteCursor sQLiteCursor = null;
        TLRPC.Message message2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        try {
            try {
                SQLiteCursor queryFinalized = this.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j + " AND mid = " + j2 + " LIMIT 1", new Object[0]);
                while (queryFinalized.next()) {
                    try {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, getUserConfig().n);
                            }
                            byteBufferValue.reuse();
                            message2 = TLdeserialize;
                        }
                    } catch (Exception e) {
                        e = e;
                        TLRPC.Message message3 = message2;
                        sQLiteCursor = queryFinalized;
                        message = message3;
                        p(e, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        return message;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor2 = queryFinalized;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                }
                queryFinalized.dispose();
                return message2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            message = null;
        }
    }

    public final void e1(zdd zddVar, zdd zddVar2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, SparseArray sparseArray, ArrayList arrayList4, HashMap hashMap, HashSet hashSet, Runnable runnable) {
        int i;
        s1(arrayList, arrayList2, true, false);
        int size = sparseArray.size();
        int i2 = 0;
        boolean z = false;
        while (i2 < size) {
            F((sj7) sparseArray.valueAt(i2));
            i2++;
            z = true;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            sj7 sj7Var = (sj7) this.M.get(((Integer) it.next()).intValue());
            if (sj7Var != null) {
                sj7Var.e = -1;
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            sj7 sj7Var2 = (sj7) this.M.get(((Integer) entry.getKey()).intValue());
            if (sj7Var2 != null) {
                Iterator it2 = ((HashSet) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    sj7Var2.j.delete(((Long) it2.next()).longValue());
                }
                z = true;
            }
        }
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            D1((sj7) arrayList3.get(i3), false);
            i3++;
            z = true;
        }
        int size3 = this.L.size();
        boolean z2 = false;
        for (int i4 = 0; i4 < size3; i4++) {
            sj7 sj7Var3 = (sj7) this.L.get(i4);
            int indexOf = arrayList4.indexOf(Integer.valueOf(sj7Var3.a));
            if (sj7Var3.f != indexOf) {
                sj7Var3.f = indexOf;
                z2 = true;
                z = true;
            }
        }
        if (z2) {
            Collections.sort(this.L, new il7((byte) 1));
            F1();
        }
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        i(true);
        mk7 messagesController = getMessagesController();
        ArrayList arrayList5 = new ArrayList(this.L);
        messagesController.getClass();
        Utilities.d.b(new ci7(messagesController, zddVar, null, zddVar2, i, arrayList5, arrayList, arrayList2, runnable));
    }

    public final void e2(long j, TLRPC.Message message) {
        this.a.b(new oj6(this, message, j, (byte) 15));
    }

    public final void f(SQLitePreparedStatement sQLitePreparedStatement, TLRPC.Message message) {
        ArrayList<TLRPC.ReactionCount> arrayList;
        long j;
        String str;
        long e = getUserConfig().e();
        iic iicVar = message.reactions;
        if (iicVar != null && iicVar.reactions_as_tags && (arrayList = iicVar.results) != null && !arrayList.isEmpty()) {
            fj6 D0 = fj6.D0();
            String str2 = message.message;
            if (str2 == null) {
                str2 = "";
            }
            int i = 0;
            String S0 = D0.S0(str2, true, false);
            ArrayList<TLRPC.ReactionCount> arrayList2 = message.reactions.results;
            int size = arrayList2.size();
            while (i < size) {
                TLRPC.ReactionCount reactionCount = arrayList2.get(i);
                i++;
                TLRPC.ReactionCount reactionCount2 = reactionCount;
                TLRPC.Reaction reaction = reactionCount2.reaction;
                if ((reaction instanceof TLRPC.TL_reactionEmoji) || (reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindLong(1, message.id);
                    sQLitePreparedStatement.bindLong(2, dc7.Y1(e, message));
                    TLRPC.Reaction reaction2 = reactionCount2.reaction;
                    if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                        j = ((TLRPC.TL_reactionEmoji) reaction2).emoticon.hashCode();
                    } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                        j = ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
                    } else {
                        j = 0;
                    }
                    sQLitePreparedStatement.bindLong(3, j);
                    if (S0 == null) {
                        str = "";
                    } else {
                        str = S0;
                    }
                    sQLitePreparedStatement.bindString(4, str);
                    sQLitePreparedStatement.step();
                }
            }
        }
    }

    public final void f1(HashMap hashMap, boolean z, boolean z2) {
        if (hashMap.isEmpty() && !z && !z2) {
            return;
        }
        this.a.b(new lh7(this, hashMap, z, (byte) 1));
    }

    public final void f2(long j, gmc gmcVar, jmc jmcVar) {
        this.a.b(new qh7(this, j, gmcVar, jmcVar, (byte) 27));
    }

    public final void g() {
        nm.h3(new rk7(this, (byte) 16));
    }

    public final TLRPC.TL_message g0(int i, long j) {
        SQLiteCursor queryFinalized;
        boolean z;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = this.b.queryFinalized("SELECT custom_params FROM messages_v2 WHERE mid = ? AND uid = ?", Integer.valueOf(i), Long.valueOf(j));
            } catch (SQLiteException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (queryFinalized.next()) {
                bb7.b(tL_message, queryFinalized.byteBufferValue(0));
                z = true;
            } else {
                z = false;
            }
            queryFinalized.dispose();
            if (!z) {
                sQLiteCursor = this.b.queryFinalized("SELECT custom_params FROM messages_topics WHERE mid = ? AND uid = ?", Integer.valueOf(i), Long.valueOf(j));
                if (sQLiteCursor.next()) {
                    bb7.b(tL_message, sQLiteCursor.byteBufferValue(0));
                }
                sQLiteCursor.dispose();
                return tL_message;
            }
        } catch (SQLiteException e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            return tL_message;
        } catch (Throwable th2) {
            th = th2;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        return tL_message;
    }

    public final void g1(sp6 sp6Var, sp6 sp6Var2, sp6 sp6Var3, boolean z) {
        if (u0(sp6Var) && u0(sp6Var2) && u0(sp6Var3)) {
            return;
        }
        this.a.b(new li7(this, sp6Var, sp6Var2, sp6Var3, z, (byte) 14));
    }

    public final void g2(long j, int i, iic iicVar) {
        this.a.b(new ef7(this, i, j, iicVar, (byte) 14));
    }

    public final void h(Long l) {
        int i;
        SQLiteCursor queryFinalized;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                i = 0;
                queryFinalized = sQLiteDatabase.queryFinalized("SELECT COUNT(mid) FROM scheduled_messages_v2 WHERE uid = " + l, new Object[0]);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            if (queryFinalized.next()) {
                i = queryFinalized.intValue(0);
            }
            queryFinalized.dispose();
            nm.h3(new nb5(this, l, i, (byte) 16));
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final defpackage.em7 h0(long r86, long r88, int r90, int r91, int r92, int r93, int r94, int r95, int r96, long r97, int r99, boolean r100, boolean r101, defpackage.xqe r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.h0(long, long, int, int, int, int, int, int, int, long, int, boolean, boolean, xqe):em7");
    }

    public final void h1(List list) {
        if (list != null && !list.isEmpty()) {
            SQLitePreparedStatement executeFast = this.b.executeFast("REPLACE INTO chats VALUES(?, ?, ?)");
            for (int i = 0; i < list.size(); i++) {
                bxb bxbVar = (bxb) list.get(i);
                if (bxbVar.min) {
                    SQLiteDatabase sQLiteDatabase = this.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(zt6.n(bxbVar.id, "SELECT data FROM chats WHERE uid = "), new Object[0]);
                    if (queryFinalized.next()) {
                        try {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                bxb TLdeserialize = bxb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                if (TLdeserialize != null) {
                                    TLdeserialize.title = bxbVar.title;
                                    TLdeserialize.photo = bxbVar.photo;
                                    TLdeserialize.broadcast = bxbVar.broadcast;
                                    TLdeserialize.verified = bxbVar.verified;
                                    TLdeserialize.megagroup = bxbVar.megagroup;
                                    TLdeserialize.call_not_empty = bxbVar.call_not_empty;
                                    TLdeserialize.call_active = bxbVar.call_active;
                                    TLdeserialize.monoforum = bxbVar.monoforum;
                                    TLdeserialize.broadcast_messages_allowed = bxbVar.broadcast_messages_allowed;
                                    if ((bxbVar.flags2 & 262144) != 0) {
                                        TLdeserialize.linked_monoforum_id = bxbVar.linked_monoforum_id;
                                        TLdeserialize.flags2 |= 262144;
                                    }
                                    if (uvg.a(bxbVar.flags2, 1048576)) {
                                        TLdeserialize.linked_community_id = bxbVar.linked_community_id;
                                        TLdeserialize.flags2 |= 1048576;
                                    }
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights = bxbVar.default_banned_rights;
                                    if (tL_chatBannedRights != null) {
                                        TLdeserialize.default_banned_rights = tL_chatBannedRights;
                                        TLdeserialize.flags |= 262144;
                                    }
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                                    if (tL_chatAdminRights != null) {
                                        TLdeserialize.admin_rights = tL_chatAdminRights;
                                        TLdeserialize.flags |= 16384;
                                    }
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bxbVar.banned_rights;
                                    if (tL_chatBannedRights2 != null) {
                                        TLdeserialize.banned_rights = tL_chatBannedRights2;
                                        TLdeserialize.flags |= 32768;
                                    }
                                    String str = bxbVar.username;
                                    if (str != null) {
                                        TLdeserialize.username = str;
                                        TLdeserialize.flags |= 64;
                                    } else {
                                        TLdeserialize.username = null;
                                        TLdeserialize.flags &= -65;
                                    }
                                    int i2 = bxbVar.participants_count;
                                    if (i2 > 0) {
                                        TLdeserialize.participants_count = i2;
                                    }
                                    bxbVar = TLdeserialize;
                                }
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                    queryFinalized.dispose();
                }
                executeFast.requery();
                bxbVar.flags |= 131072;
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(bxbVar.getObjectSize());
                bxbVar.serializeToStream(nativeByteBuffer);
                executeFast.bindLong(1, bxbVar.id);
                String str2 = bxbVar.title;
                if (str2 != null) {
                    executeFast.bindString(2, str2.toLowerCase());
                } else {
                    executeFast.bindString(2, "");
                }
                executeFast.bindByteBuffer(3, nativeByteBuffer);
                executeFast.step();
                nativeByteBuffer.reuse();
                this.V.delete(-bxbVar.id);
            }
            executeFast.dispose();
        }
    }

    public final long[] h2(long r35, long r37, java.lang.Integer r39, int r40, int r41, int r42, int r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.h2(long, long, java.lang.Integer, int, int, int, int):long[]");
    }

    public final void i(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.i(boolean):void");
    }

    public final Object[] i0(int i, String str) {
        if (str == null || str.toLowerCase().endsWith("attheme")) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Object[] objArr = new Object[2];
        this.a.b(new wk6(this, str, i, objArr, countDownLatch));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        if (objArr[0] == null) {
            return null;
        }
        return objArr;
    }

    public final void i1(ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty() && !z) {
            return;
        }
        this.a.b(new wk7(this, z, new ArrayList(arrayList)));
    }

    public final void i2(final int i, final long j, final long j2, final String str, final boolean z) {
        this.a.b(new Runnable() {
            @Override
            public final void run() {
                SQLiteDatabase sQLiteDatabase;
                cn7 cn7Var = cn7.this;
                int i2 = i;
                long j3 = j;
                boolean z2 = z;
                String str2 = str;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        cn7Var.b.beginTransaction();
                        TLRPC.TL_message g0 = cn7Var.g0(i2, j3);
                        boolean z3 = g0.voiceTranscriptionLocal;
                        long j4 = j2;
                        if (z3 && g0.voiceTranscriptionFinal && g0.voiceTranscriptionId != j4) {
                            sQLiteDatabase = cn7Var.b;
                            if (sQLiteDatabase == null) {
                                return;
                            }
                        } else {
                            g0.voiceTranscriptionFinal = z2;
                            g0.voiceTranscriptionId = j4;
                            g0.voiceTranscription = str2;
                            g0.voiceTranscriptionLocal = false;
                            g0.voiceTranscriptionWords = null;
                            SQLitePreparedStatement executeFast = cn7Var.b.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast.requery();
                                NativeByteBuffer c = bb7.c(g0);
                                if (c != null) {
                                    executeFast.bindByteBuffer(1, c);
                                } else {
                                    executeFast.bindNull(1);
                                }
                                executeFast.bindInteger(2, i2);
                                executeFast.bindLong(3, j3);
                                executeFast.step();
                                executeFast.dispose();
                                cn7Var.b.commitTransaction();
                                if (c != null) {
                                    c.reuse();
                                }
                                sQLiteDatabase = cn7Var.b;
                                if (sQLiteDatabase == null) {
                                    return;
                                }
                            } catch (Exception e) {
                                sQLitePreparedStatement = executeFast;
                                e = e;
                                cn7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                sQLitePreparedStatement = executeFast;
                                th = th;
                                SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        }
                        sQLiteDatabase.commitTransaction();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        });
    }

    public final boolean j() {
        if (!getMessagesController().t3 || !a.x || VoIPService.getSharedInstance() != null) {
            return false;
        }
        js3 js3Var = this.a;
        js3Var.getClass();
        try {
            js3Var.d.await();
        } catch (Exception e) {
            ug4.g(e, false);
        }
        Handler handler = js3Var.a;
        if (handler == null || !handler.getLooper().getQueue().isIdle()) {
            return false;
        }
        return true;
    }

    public final HashMap j0() {
        HashMap hashMap = new HashMap();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = this.b.queryFinalized("SELECT uid, info, participants_count FROM chat_settings_v2 WHERE participants_count > 1", new Object[0]);
                while (sQLiteCursor.next()) {
                    long longValue = sQLiteCursor.longValue(0);
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                    int intValue = sQLiteCursor.intValue(2);
                    if (byteBufferValue != null) {
                        dxb TLdeserialize = dxb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        if (TLdeserialize instanceof exb) {
                            hashMap.put(Long.valueOf(longValue), Integer.valueOf(intValue));
                        }
                    }
                }
                sQLiteCursor.dispose();
                return hashMap;
            } catch (Exception e) {
                p(e, true);
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
                return hashMap;
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final void j1(ydd yddVar, int i) {
        if (yddVar.dialogs.isEmpty()) {
            return;
        }
        this.a.b(new lg4(this, yddVar, i, (byte) 12));
    }

    public final void j2(long j, int i, TLRPC.Message message) {
        this.a.b(new ef7(this, i, j, message, (byte) 12));
    }

    public final void k(int i) {
        SparseArray sparseArray = this.h;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.a.a((Runnable) arrayList.get(i2));
        }
        sparseArray.remove(i);
    }

    public final k2d k0(long j) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(j));
            o0(arrayList2, arrayList, false);
            if (arrayList.isEmpty()) {
                return null;
            }
            return (k2d) arrayList.get(0);
        } catch (Exception e) {
            p(e, true);
            return null;
        }
    }

    public final void k1(defpackage.ydd r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.k1(ydd, int):void");
    }

    public final void k2(final long j, final ArrayList arrayList, final boolean z, final int i, final int i2, final boolean z2, final HashMap hashMap) {
        this.a.b(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.om7.run():void");
            }
        });
    }

    public final void l() {
        this.W = "";
        this.X = "";
        rk7 rk7Var = this.a0;
        if (rk7Var != null) {
            this.a.a(rk7Var);
            this.a0 = null;
        }
        if (this.b != null) {
            int i = 0;
            boolean z = false;
            while (true) {
                try {
                    String[][] strArr = v0;
                    if (i >= 4) {
                        break;
                    }
                    if (s0(strArr[i][0])) {
                        Z0(strArr[i][0]);
                    } else {
                        z = true;
                    }
                    i++;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
            if (z) {
                this.b0 = 0;
                this.f0 = 0;
                this.e0 = 0L;
                K1((this.currentAccount * 5000) + 15000);
            }
        }
    }

    public final k2d l0(long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        k2d[] k2dVarArr = new k2d[1];
        this.a.b(new qh7(this, k2dVarArr, j, countDownLatch, (byte) 23));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return k2dVarArr[0];
    }

    public final void l1(ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        L(new wk7(this, arrayList, z, (byte) 1));
    }

    public final void l2(int i, int i2, long j, long j2) {
        this.a.b(new ag7(this, j, j2, i, i2, (byte) 3));
    }

    public final void m(int i) {
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                boolean z = false;
                sQLiteCursor = this.b.queryFinalized("SELECT did FROM dialogs WHERE folder_id = ?", Integer.valueOf(i));
                while (true) {
                    if (sQLiteCursor.next()) {
                        long longValue = sQLiteCursor.longValue(0);
                        if (!gj3.D(longValue) && !gj3.B(longValue)) {
                            bxb R = R(-longValue);
                            if (!qe2.r0(R) && R.migrated_to == null) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                sQLiteCursor.dispose();
                if (z) {
                    nm.h3(new tk7(this, i, (byte) 3));
                    this.b.executeFast("DELETE FROM dialogs WHERE did = " + (i | 2305843009213693952L)).stepThis().dispose();
                }
                sQLiteCursor.dispose();
            } catch (Exception e) {
                p(e, true);
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final ArrayList m0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        try {
            o0(arrayList, arrayList2, false);
            return arrayList2;
        } catch (Exception e) {
            arrayList2.clear();
            p(e, true);
            return arrayList2;
        }
    }

    public final void m1(ArrayList arrayList, boolean z) {
        SQLitePreparedStatement sQLitePreparedStatement = 0;
        try {
            if (z) {
                try {
                    this.b.beginTransaction();
                } catch (Exception e) {
                    p(e, true);
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                        return;
                    }
                    return;
                }
            }
            sQLitePreparedStatement = this.b.executeFast("INSERT OR REPLACE INTO ephemeral_messages (dialog_id, id, topic_id, date, data) VALUES (?, ?, ?, ?, ?);");
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k2c k2cVar = (k2c) obj;
                if (!k2cVar.welcome) {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindLong(1, gj3.n(k2cVar.peer_id));
                    sQLitePreparedStatement.bindInteger(2, k2cVar.id);
                    sQLitePreparedStatement.bindInteger(3, k2cVar.top_msg_id);
                    sQLitePreparedStatement.bindInteger(4, k2cVar.date);
                    sQLitePreparedStatement.bindTlObject(5, k2cVar);
                    sQLitePreparedStatement.step();
                }
            }
            if (z) {
                this.b.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th) {
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    public final void m2(final int r27, int r28, final long r29, final long r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.m2(int, int, long, long):void");
    }

    public final boolean n(long j) {
        boolean[] zArr = new boolean[1];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a.b(new al7(this, j, zArr, countDownLatch, (byte) 2));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return zArr[0];
    }

    public final void n0(ArrayList arrayList, ArrayList arrayList2) {
        o0(arrayList, arrayList2, false);
    }

    public final void n1(int i, int i2, int i3, long j, long j2, ifd ifdVar, boolean z) {
        this.a.b(new ky6(this, i3, ifdVar, j, j2, i, i2, z));
    }

    public final void n2(long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        int currentTime = getConnectionsManager().getCurrentTime();
        if (tL_forumTopic == null) {
            return;
        }
        this.a.b(new e90(this, i, tL_forumTopic, j, currentTime));
    }

    public final void o(Exception exc) {
        p(exc, true);
    }

    public final void o0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        if (!arrayList.isEmpty() && arrayList2 != null) {
            if (arrayList.size() > 50) {
                int i = 0;
                while (i < arrayList.size()) {
                    Long l = (Long) arrayList.get(i);
                    l.getClass();
                    k2d b2 = getMessagesController().b2(l);
                    if (b2 != null) {
                        arrayList2.add(b2);
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (!arrayList.isEmpty()) {
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(zt6.o("SELECT data, status FROM users WHERE uid IN(", TextUtils.join(",", arrayList), ")"), new Object[0]);
                while (queryFinalized.next()) {
                    try {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            k2d TLdeserialize = k2d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                            if (TLdeserialize != null) {
                                h3d h3dVar = TLdeserialize.status;
                                if (h3dVar != null) {
                                    h3dVar.expires = queryFinalized.intValue(1);
                                }
                                arrayList2.add(TLdeserialize);
                                if (arrayList.size() > 50 && z) {
                                    getMessagesController().n4(TLdeserialize, true, false);
                                }
                            }
                        }
                    } catch (Exception e) {
                        p(e, true);
                    }
                }
                queryFinalized.dispose();
            }
        }
    }

    public final void o1(int i, int i2, long j, ArrayList arrayList, boolean z) {
        p1(arrayList, z, true, false, i, false, i2, j);
    }

    public final void o2(long j, long j2, long j3) {
        cn7 cn7Var;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT topic_id FROM topics WHERE did = " + j + " AND max_read_id < " + j3 + " AND (top_message > " + j2 + " OR unread_count > 0)", new Object[0]);
                while (sQLiteCursor.next()) {
                    cn7Var = this;
                    long j4 = j;
                    try {
                        cn7Var.m2((int) j3, -1, j4, sQLiteCursor.longValue(0));
                        this = cn7Var;
                        j = j4;
                    } catch (Exception e) {
                        e = e;
                        cn7Var.p(e, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                            return;
                        }
                        return;
                    }
                }
                sQLiteCursor.dispose();
            } catch (Exception e2) {
                e = e2;
                cn7Var = this;
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    public final void p(java.lang.Throwable r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.p(java.lang.Throwable, boolean):void");
    }

    public final void p0(ArrayList arrayList, HashSet hashSet) {
        if (!hashSet.isEmpty()) {
            if (hashSet.size() > 50) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    k2d b2 = getMessagesController().b2((Long) it.next());
                    if (b2 != null) {
                        arrayList.add(b2);
                        it.remove();
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(zt6.o("SELECT data, status FROM users WHERE uid IN(", TextUtils.join(",", hashSet), ")"), new Object[0]);
                while (queryFinalized.next()) {
                    try {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            k2d TLdeserialize = k2d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                            if (TLdeserialize != null) {
                                h3d h3dVar = TLdeserialize.status;
                                if (h3dVar != null) {
                                    h3dVar.expires = queryFinalized.intValue(1);
                                }
                                arrayList.add(TLdeserialize);
                            }
                        }
                    } catch (Exception e) {
                        p(e, true);
                    }
                }
                queryFinalized.dispose();
            }
        }
    }

    public final void p1(final ArrayList arrayList, final boolean z, boolean z2, final boolean z3, final int i, final boolean z4, final int i2, final long j) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z2) {
                this.a.b(new Runnable() {
                    @Override
                    public final void run() {
                        cn7.this.q1(arrayList, z, z3, i, z4, i2, j);
                    }
                });
                return;
            }
            q1(arrayList, z, z3, i, z4, i2, j);
        }
    }

    public final void p2(int i, long j, long j2, boolean z) {
        this.a.b(new sm7(this, j2, z, "unread_poll_votes", j, i, "poll_votes_mentions_topics", "unread_poll_votes", "poll_votes_mentions"));
    }

    public final void q(boolean z) {
        if (z) {
            y1();
        } else {
            r();
        }
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.b = null;
        }
        if (z) {
            File file = this.c;
            if (file != null) {
                file.delete();
                this.c = null;
            }
            File file2 = this.d;
            if (file2 != null) {
                file2.delete();
                this.d = null;
            }
            File file3 = this.e;
            if (file3 != null) {
                file3.delete();
                this.e = null;
            }
        }
    }

    public final void q0() {
        this.a.b(new km7(this, (byte) 2));
    }

    public final void q1(java.util.ArrayList r63, boolean r64, boolean r65, int r66, boolean r67, int r68, long r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.q1(java.util.ArrayList, boolean, boolean, int, boolean, int, long):void");
    }

    public final void q2(int i, long j, long j2, boolean z) {
        this.a.b(new sm7(this, j2, z, "unread_reactions", j, i, "reaction_mentions_topics", "unread_reactions", "reaction_mentions"));
    }

    public final void r() {
        this.n = 0;
        this.w = 0;
        this.r = 0;
        this.s = 0;
        this.x = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.L.clear();
        this.M.clear();
        this.N.b();
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.y = null;
        this.H = 0;
    }

    public final void r0(int i, int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a.b(new pm7(this, i, arrayList, arrayList2, arrayList3, z, i2, countDownLatch));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
    }

    public final void r1(String str, TLObject tLObject, int i, String str2) {
        if (str != null && tLObject != null) {
            this.a.b(new wk6(this, str, tLObject, i, str2, (byte) 3));
        }
    }

    public final void r2(l2d l2dVar, boolean z) {
        this.a.b(new kz6(this, l2dVar, z, (byte) 6));
    }

    public final void s(int i) {
        this.a.b(new nm7(this, i, (byte) 0));
    }

    public final boolean s0(String str) {
        SQLiteCursor queryFinalized = this.b.queryFinalized("SELECT 1 FROM sqlite_master WHERE type = 'index' AND name = ?", str);
        try {
            return queryFinalized.next();
        } finally {
            queryFinalized.dispose();
        }
    }

    public final void s1(List list, List list2, boolean z, boolean z2) {
        if (list != null && list.isEmpty() && list2 != null && list2.isEmpty()) {
            return;
        }
        if (z2) {
            this.a.b(new pj7(this, list, list2, z, (byte) 1));
            return;
        }
        t1(list, list2, z);
    }

    public final void s2(ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.a.b(new wk7(this, arrayList, z, (byte) 0));
    }

    public final void t() {
        for (int i = 0; i < 2; i++) {
            getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            getUserConfig().y(i, 0);
        }
        getUserConfig().u(false);
    }

    public final boolean t0(sp6 sp6Var, bxb bxbVar) {
        long j = bxbVar.linked_community_id;
        if (j != 0) {
            bxb bxbVar2 = (bxb) sp6Var.f(j);
            if (bxbVar2 == null) {
                bxbVar2 = R(bxbVar.linked_community_id);
                sp6Var.k(bxbVar.linked_community_id, bxbVar2);
            }
            if (bxbVar2 != null && bxbVar2.collapsed_in_dialogs) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void t1(List list, List list2, boolean z) {
        try {
            if (z) {
                try {
                    this.b.beginTransaction();
                } catch (Exception e) {
                    p(e, true);
                    SQLiteDatabase sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.commitTransaction();
                        return;
                    }
                    return;
                }
            }
            u1(list);
            h1(list2);
            SQLiteDatabase sQLiteDatabase2 = this.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
        } catch (Throwable th) {
            SQLiteDatabase sQLiteDatabase3 = this.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            throw th;
        }
    }

    public final void t2(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            try {
                SQLiteDatabase sQLiteDatabase = this.b;
                Locale locale = Locale.US;
                String join = TextUtils.join(",", arrayList);
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT id FROM shortcut_widget WHERE did IN(" + join + ",-1)", new Object[0]);
                ArrayList arrayList2 = null;
                while (queryFinalized.next()) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                }
                queryFinalized.dispose();
                if (arrayList2 != null) {
                    nm.h3(new kg(arrayList2, (byte) 6));
                }
            } catch (Exception e) {
                p(e, true);
            }
        }
    }

    public final void u(long j) {
        this.a.b(new cm7(this, j, (byte) 7));
    }

    public final void u1(List list) {
        int i;
        int i2;
        int i3;
        int i4;
        if (list != null && !list.isEmpty()) {
            SQLitePreparedStatement executeFast = this.b.executeFast("REPLACE INTO users VALUES(?, ?, ?, ?)");
            for (int i5 = 0; i5 < list.size(); i5++) {
                k2d k2dVar = (k2d) list.get(i5);
                if (k2dVar != null) {
                    if (k2dVar.min) {
                        SQLiteDatabase sQLiteDatabase = this.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized(zt6.n(k2dVar.id, "SELECT data FROM users WHERE uid = "), new Object[0]);
                        if (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    k2d TLdeserialize = k2d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    byteBufferValue.reuse();
                                    if (TLdeserialize != null) {
                                        String str = k2dVar.username;
                                        if (str != null) {
                                            TLdeserialize.username = str;
                                            i4 = TLdeserialize.flags | 8;
                                            TLdeserialize.flags = i4;
                                        } else {
                                            TLdeserialize.username = null;
                                            i4 = TLdeserialize.flags & (-9);
                                            TLdeserialize.flags = i4;
                                        }
                                        if (k2dVar.apply_min_photo) {
                                            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                                            if (userProfilePhoto != null) {
                                                TLdeserialize.photo = userProfilePhoto;
                                                TLdeserialize.flags = i4 | 32;
                                            } else {
                                                TLdeserialize.photo = null;
                                                TLdeserialize.flags = i4 & (-33);
                                            }
                                        }
                                        k2dVar = TLdeserialize;
                                    }
                                }
                            } catch (Exception e) {
                                p(e, true);
                            }
                        }
                        queryFinalized.dispose();
                    }
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(k2dVar.getObjectSize());
                    k2dVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, k2dVar.id);
                    executeFast.bindString(2, N(k2dVar));
                    h3d h3dVar = k2dVar.status;
                    if (h3dVar != null) {
                        if (h3dVar instanceof p3d) {
                            if (h3dVar.by_me) {
                                i3 = -1000;
                            } else {
                                i3 = -100;
                            }
                            h3dVar.expires = i3;
                        } else if (h3dVar instanceof l3d) {
                            if (h3dVar.by_me) {
                                i2 = -1001;
                            } else {
                                i2 = -101;
                            }
                            h3dVar.expires = i2;
                        } else if (h3dVar instanceof j3d) {
                            if (h3dVar.by_me) {
                                i = -1002;
                            } else {
                                i = -102;
                            }
                            h3dVar.expires = i;
                        }
                        executeFast.bindInteger(3, h3dVar.expires);
                    } else {
                        executeFast.bindInteger(3, 0);
                    }
                    executeFast.bindByteBuffer(4, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    this.V.delete(k2dVar.id);
                }
            }
            executeFast.dispose();
        }
    }

    public final void v(long r24, int r26, int r27, int r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.v(long, int, int, int, long):void");
    }

    public final void v1(int i, ArrayList arrayList) {
        this.a.b(new jl7(this, i, arrayList, (byte) 0));
    }

    public final void w(int r35, int r36, long r37, long r39, java.lang.String r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.w(int, int, long, long, java.lang.String):void");
    }

    public final boolean w0(int i, long j) {
        if ((b0(j) & i) != 0) {
            return true;
        }
        return false;
    }

    public final void w1(long j) {
        this.a.b(new cm7(this, j, (byte) 5));
    }

    public final boolean x(long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Boolean[] boolArr = {Boolean.FALSE};
        this.a.b(new qh7(this, j, boolArr, countDownLatch, (byte) 24));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            p(e, true);
        }
        return boolArr[0].booleanValue();
    }

    public final void x1(TLRPC.Message message, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty)) {
            this.a.b(new li7(this, message, z, arrayList, arrayList2, (byte) 1));
        }
    }

    public final boolean y0(long j) {
        return w0(4, j);
    }

    public final void y1() {
        r();
        nm.h3(new rk7(this, (byte) 12));
    }

    public final SQLiteCursor z(int i, int i2, long j) {
        SQLiteDatabase sQLiteDatabase = this.b;
        Locale locale = Locale.US;
        StringBuilder o = nu8.o(j, "SELECT data, seen, pin FROM profile_stories JOIN profile_stories_albums_links ON profile_stories.story_id = profile_stories_albums_links.story_id WHERE profile_stories.dialog_id = ", " AND profile_stories_albums_links.dialog_id = ");
        o.append(j);
        o.append("  AND profile_stories_albums_links.album_id = ");
        o.append(i);
        o.append(" AND profile_stories.type = ");
        o.append(i2);
        o.append(" ORDER BY profile_stories_albums_links.order_index ASC;");
        return sQLiteDatabase.queryFinalized(o.toString(), new Object[0]);
    }

    public final boolean z0(sp6 sp6Var, k2d k2dVar) {
        long j = k2dVar.linked_community_id;
        if (j != 0) {
            bxb bxbVar = (bxb) sp6Var.f(j);
            if (bxbVar == null) {
                bxbVar = R(k2dVar.linked_community_id);
                sp6Var.k(k2dVar.linked_community_id, bxbVar);
            }
            if (bxbVar != null && bxbVar.collapsed_in_dialogs) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void z1(boolean z) {
        int size = this.L.size();
        for (int i = 0; i < size; i++) {
            sj7 sj7Var = (sj7) this.L.get(i);
            if (z) {
                int i2 = sj7Var.g;
                int i3 = mk7.A5;
                if ((i2 & 32) != 0) {
                    sj7Var.e = -1;
                }
            } else {
                sj7Var.e = -1;
            }
        }
        i(false);
        nm.h3(new rk7(this, (byte) 29));
    }
}
