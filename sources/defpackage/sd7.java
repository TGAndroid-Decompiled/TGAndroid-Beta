package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
public final class sd7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final TLObject c;

    public sd7(mj7 mj7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        boolean z;
        Set set;
        boolean z2;
        boolean z3;
        byte b = this.a;
        boolean z4 = true;
        mj7 mj7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                mj7Var.n2 = false;
                SharedPreferences.Editor edit = mj7Var.Z3.edit();
                edit.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit.commit();
                mj7Var.getUserConfig().U = true;
                mj7Var.getUserConfig().u(false);
                return;
            case 1:
                mj7Var.M0 = false;
                ArrayList arrayList = mj7Var.O0;
                arrayList.clear();
                if (tLObject instanceof Vector) {
                    arrayList.addAll(((Vector) tLObject).objects);
                }
                mj7Var.getNotificationCenter().k(190, new Object[0]);
                return;
            case 2:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit2 = mj7Var.Z3.edit();
                    if (tL_reactionsNotifySettings.messages_notify_from != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    edit2.putBoolean("EnableReactionsMessages", z);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom = tL_reactionsNotifySettings.messages_notify_from;
                    if (reactionNotificationsFrom != null) {
                        edit2.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    if (tL_reactionsNotifySettings.stories_notify_from == null) {
                        z4 = false;
                    }
                    edit2.putBoolean("EnableReactionsStories", z4);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom2 = tL_reactionsNotifySettings.stories_notify_from;
                    if (reactionNotificationsFrom2 != null) {
                        edit2.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom2 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit2.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings.show_previews);
                    mj7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings.sound, edit2, 0L, 0L, 4);
                    edit2.apply();
                    mj7Var.getNotificationCenter().k(45, new Object[0]);
                    return;
                }
                return;
            case 3:
                if (tLObject instanceof TL_account.contentSettings) {
                    mj7Var.g5 = (TL_account.contentSettings) tLObject;
                    mj7Var.f5 = System.currentTimeMillis();
                }
                mj7Var.d5 = false;
                TL_account.contentSettings contentsettings = mj7Var.g5;
                if (contentsettings != null && (set = mj7Var.N3) != null) {
                    if (contentsettings.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = mj7Var.a4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", mj7Var.N3).apply();
                    }
                }
                ArrayList arrayList2 = mj7Var.e5;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ((zmc) obj).a(mj7Var.g5);
                    }
                    mj7Var.e5.clear();
                    mj7Var.e5 = null;
                }
                mj7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 4:
                TLRPC.TL_help_recentMeUrls tL_help_recentMeUrls = (TLRPC.TL_help_recentMeUrls) tLObject;
                mj7Var.k4(tL_help_recentMeUrls.users, false);
                mj7Var.d4(tL_help_recentMeUrls.chats, false);
                ArrayList arrayList3 = mj7Var.s;
                arrayList3.clear();
                arrayList3.addAll(tL_help_recentMeUrls.urls);
                mj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 5:
                mj7Var.m2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit3 = mj7Var.Z3.edit();
                    if (tL_reactionsNotifySettings2.messages_notify_from != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    edit3.putBoolean("EnableReactionsMessages", z2);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom3 = tL_reactionsNotifySettings2.messages_notify_from;
                    if (reactionNotificationsFrom3 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom3 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    if (tL_reactionsNotifySettings2.stories_notify_from != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    edit3.putBoolean("EnableReactionsStories", z3);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom4 = tL_reactionsNotifySettings2.stories_notify_from;
                    if (reactionNotificationsFrom4 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom4 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit3.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings2.show_previews);
                    mj7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (mj7Var.m2 == 0) {
                    mj7Var.getUserConfig().T = true;
                    mj7Var.getUserConfig().u(false);
                    return;
                }
                return;
            case 6:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        mj7 mj7Var2 = this.b;
                        if (i2 < size2) {
                            TLRPC.DialogPeer dialogPeer = (TLRPC.DialogPeer) vector.objects.get(i2);
                            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                                TLRPC.Peer peer = ((TLRPC.TL_dialogPeer) dialogPeer).peer;
                                long j = peer.user_id;
                                if (j == 0) {
                                    long j2 = peer.chat_id;
                                    if (j2 != 0) {
                                        j = -j2;
                                    } else {
                                        j = -peer.channel_id;
                                    }
                                }
                                long j3 = j;
                                mj7Var2.getMessagesStorage().K1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) mj7Var2.T.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        mj7Var2.p2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        } else {
                            mj7Var2.getUserConfig().x = true;
                            mj7Var2.getUserConfig().u(false);
                            mj7Var2.getNotificationCenter().k(2, 256);
                            mj7Var2.Y1 = false;
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                mj7Var.Z3((TLRPC.Updates) tLObject, false);
                return;
        }
    }
}
