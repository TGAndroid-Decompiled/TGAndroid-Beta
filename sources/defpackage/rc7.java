package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
public final class rc7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final TLObject c;

    public rc7(li7 li7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = li7Var;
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
        li7 li7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                li7Var.n2 = false;
                SharedPreferences.Editor edit = li7Var.Z3.edit();
                edit.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit.commit();
                li7Var.getUserConfig().U = true;
                li7Var.getUserConfig().u(false);
                return;
            case 1:
                li7Var.M0 = false;
                ArrayList arrayList = li7Var.O0;
                arrayList.clear();
                if (tLObject instanceof Vector) {
                    arrayList.addAll(((Vector) tLObject).objects);
                }
                li7Var.getNotificationCenter().k(190, new Object[0]);
                return;
            case 2:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit2 = li7Var.Z3.edit();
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
                    li7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings.sound, edit2, 0L, 0L, 4);
                    edit2.apply();
                    li7Var.getNotificationCenter().k(45, new Object[0]);
                    return;
                }
                return;
            case 3:
                if (tLObject instanceof TL_account.contentSettings) {
                    li7Var.g5 = (TL_account.contentSettings) tLObject;
                    li7Var.f5 = System.currentTimeMillis();
                }
                li7Var.d5 = false;
                TL_account.contentSettings contentsettings = li7Var.g5;
                if (contentsettings != null && (set = li7Var.N3) != null) {
                    if (contentsettings.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = li7Var.a4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", li7Var.N3).apply();
                    }
                }
                ArrayList arrayList2 = li7Var.e5;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ((xkc) obj).a(li7Var.g5);
                    }
                    li7Var.e5.clear();
                    li7Var.e5 = null;
                }
                li7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 4:
                TLRPC.TL_help_recentMeUrls tL_help_recentMeUrls = (TLRPC.TL_help_recentMeUrls) tLObject;
                li7Var.k4(tL_help_recentMeUrls.users, false);
                li7Var.d4(tL_help_recentMeUrls.chats, false);
                ArrayList arrayList3 = li7Var.s;
                arrayList3.clear();
                arrayList3.addAll(tL_help_recentMeUrls.urls);
                li7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 5:
                li7Var.m2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit3 = li7Var.Z3.edit();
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
                    li7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (li7Var.m2 == 0) {
                    li7Var.getUserConfig().T = true;
                    li7Var.getUserConfig().u(false);
                    return;
                }
                return;
            case 6:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        li7 li7Var2 = this.b;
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
                                li7Var2.getMessagesStorage().I1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) li7Var2.T.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        li7Var2.p2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        } else {
                            li7Var2.getUserConfig().x = true;
                            li7Var2.getUserConfig().u(false);
                            li7Var2.getNotificationCenter().k(2, 256);
                            li7Var2.Y1 = false;
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                li7Var.Z3((TLRPC.Updates) tLObject, false);
                return;
        }
    }
}
