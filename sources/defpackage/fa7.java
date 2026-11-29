package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
public final class fa7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TLObject c;

    public fa7(ye7 ye7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        Set set;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.a;
        boolean z4 = true;
        ye7 ye7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                ye7Var.l2 = false;
                SharedPreferences.Editor edit = ye7Var.X3.edit();
                edit.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit.commit();
                ye7Var.getUserConfig().U = true;
                ye7Var.getUserConfig().u(false);
                return;
            case 1:
                if (tLObject instanceof TL_account.contentSettings) {
                    ye7Var.d5 = (TL_account.contentSettings) tLObject;
                    ye7Var.c5 = System.currentTimeMillis();
                }
                ye7Var.a5 = false;
                TL_account.contentSettings contentsettings = ye7Var.d5;
                if (contentsettings != null && (set = ye7Var.L3) != null) {
                    if (contentsettings.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = ye7Var.Y3;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", ye7Var.L3).apply();
                    }
                }
                ArrayList arrayList = ye7Var.b5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((rfc) obj).a(ye7Var.d5);
                    }
                    ye7Var.b5.clear();
                    ye7Var.b5 = null;
                }
                ye7Var.getNotificationCenter().k(246, new Object[0]);
                return;
            case 2:
                TLRPC.TL_help_recentMeUrls tL_help_recentMeUrls = (TLRPC.TL_help_recentMeUrls) tLObject;
                ye7Var.k4(tL_help_recentMeUrls.users, false);
                ye7Var.d4(tL_help_recentMeUrls.chats, false);
                ArrayList arrayList2 = ye7Var.s;
                arrayList2.clear();
                arrayList2.addAll(tL_help_recentMeUrls.urls);
                ye7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 3:
                ye7Var.k2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit2 = ye7Var.X3.edit();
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
                    if (tL_reactionsNotifySettings.stories_notify_from != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    edit2.putBoolean("EnableReactionsStories", z2);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom2 = tL_reactionsNotifySettings.stories_notify_from;
                    if (reactionNotificationsFrom2 != null) {
                        edit2.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom2 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit2.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings.show_previews);
                    ye7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings.sound, edit2, 0L, 0L, 4);
                    edit2.apply();
                }
                if (ye7Var.k2 == 0) {
                    ye7Var.getUserConfig().T = true;
                    ye7Var.getUserConfig().u(false);
                    return;
                }
                return;
            case 4:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        ye7 ye7Var2 = this.b;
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
                                ye7Var2.getMessagesStorage().H1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) ye7Var2.R.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        ye7Var2.q2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        } else {
                            ye7Var2.getUserConfig().x = true;
                            ye7Var2.getUserConfig().u(false);
                            ye7Var2.getNotificationCenter().k(2, 256);
                            ye7Var2.W1 = false;
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 5:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit3 = ye7Var.X3.edit();
                    if (tL_reactionsNotifySettings2.messages_notify_from != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    edit3.putBoolean("EnableReactionsMessages", z3);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom3 = tL_reactionsNotifySettings2.messages_notify_from;
                    if (reactionNotificationsFrom3 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom3 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    if (tL_reactionsNotifySettings2.stories_notify_from == null) {
                        z4 = false;
                    }
                    edit3.putBoolean("EnableReactionsStories", z4);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom4 = tL_reactionsNotifySettings2.stories_notify_from;
                    if (reactionNotificationsFrom4 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom4 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit3.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings2.show_previews);
                    ye7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                    ye7Var.getNotificationCenter().k(43, new Object[0]);
                    return;
                }
                return;
            case 6:
                ye7Var.K0 = false;
                ArrayList arrayList3 = ye7Var.M0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                ye7Var.getNotificationCenter().k(188, new Object[0]);
                return;
            default:
                ye7Var.Z3((TLRPC.Updates) tLObject, false);
                return;
        }
    }
}
