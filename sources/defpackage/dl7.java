package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
public final class dl7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final TLObject c;

    public dl7(kq7 kq7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        Set set;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        byte b = this.a;
        j7c j7cVar = j7c.reactionNotificationsFromContacts;
        boolean z8 = true;
        kq7 kq7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit = kq7Var.c4.edit();
                    if (tL_reactionsNotifySettings.messages_notify_from != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    edit.putBoolean("EnableReactionsMessages", z);
                    j7c j7cVar2 = tL_reactionsNotifySettings.messages_notify_from;
                    if (j7cVar2 != null) {
                        if (j7cVar2 == j7cVar) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        edit.putBoolean("EnableReactionsMessagesContacts", z3);
                    }
                    if (tL_reactionsNotifySettings.stories_notify_from != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    edit.putBoolean("EnableReactionsStories", z2);
                    j7c j7cVar3 = tL_reactionsNotifySettings.stories_notify_from;
                    if (j7cVar3 != null) {
                        if (j7cVar3 != j7cVar) {
                            z8 = false;
                        }
                        edit.putBoolean("EnableReactionsStoriesContacts", z8);
                    }
                    edit.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings.show_previews);
                    kq7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings.sound, edit, 0L, 0L, 4);
                    edit.apply();
                    kq7Var.getNotificationCenter().k(45, new Object[0]);
                    return;
                }
                return;
            case 1:
                if (tLObject instanceof ahc) {
                    kq7Var.k5 = (ahc) tLObject;
                    kq7Var.j5 = System.currentTimeMillis();
                }
                kq7Var.h5 = false;
                ahc ahcVar = kq7Var.k5;
                if (ahcVar != null && (set = kq7Var.Q3) != null) {
                    if (ahcVar.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = kq7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", kq7Var.Q3).apply();
                    }
                }
                ArrayList arrayList = kq7Var.i5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((qhe) obj).a(kq7Var.k5);
                    }
                    kq7Var.i5.clear();
                    kq7Var.i5 = null;
                }
                kq7Var.getNotificationCenter().k(251, new Object[0]);
                return;
            case 2:
                ft ftVar = kq7Var.r4;
                if (!kq7Var.getUserConfig().o() && (tLObject instanceof TLRPC.TL_help_appConfig)) {
                    TLRPC.JSONValue jSONValue = ((TLRPC.TL_help_appConfig) tLObject).config;
                    if (jSONValue instanceof TLRPC.TL_jsonObject) {
                        SharedPreferences.Editor edit2 = kq7Var.d4.edit();
                        ftVar.a(edit2, (TLRPC.TL_jsonObject) jSONValue);
                        edit2.apply();
                        ftVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                okc okcVar = (okc) tLObject;
                kq7Var.q4(okcVar.users, false);
                kq7Var.j4(okcVar.chats, false);
                ArrayList arrayList2 = kq7Var.s;
                arrayList2.clear();
                arrayList2.addAll(okcVar.urls);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                kq7Var.p2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit3 = kq7Var.c4.edit();
                    if (tL_reactionsNotifySettings2.messages_notify_from != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    edit3.putBoolean("EnableReactionsMessages", z4);
                    j7c j7cVar4 = tL_reactionsNotifySettings2.messages_notify_from;
                    if (j7cVar4 != null) {
                        if (j7cVar4 == j7cVar) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        edit3.putBoolean("EnableReactionsMessagesContacts", z7);
                    }
                    if (tL_reactionsNotifySettings2.stories_notify_from != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    edit3.putBoolean("EnableReactionsStories", z5);
                    j7c j7cVar5 = tL_reactionsNotifySettings2.stories_notify_from;
                    if (j7cVar5 != null) {
                        if (j7cVar5 == j7cVar) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        edit3.putBoolean("EnableReactionsStoriesContacts", z6);
                    }
                    edit3.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings2.show_previews);
                    kq7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (kq7Var.p2 == 0) {
                    kq7Var.getUserConfig().W = true;
                    kq7Var.getUserConfig().u(false);
                    return;
                }
                return;
            case 5:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        kq7 kq7Var2 = this.b;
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
                                kq7Var2.getMessagesStorage().L1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) kq7Var2.W.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        kq7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        } else {
                            kq7Var2.getUserConfig().x = true;
                            kq7Var2.getUserConfig().u(false);
                            kq7Var2.getNotificationCenter().k(2, 256);
                            kq7Var2.b2 = false;
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 6:
                kq7Var.q2 = false;
                SharedPreferences.Editor edit4 = kq7Var.c4.edit();
                edit4.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit4.commit();
                kq7Var.getUserConfig().X = true;
                kq7Var.getUserConfig().u(false);
                return;
            case 7:
                kq7Var.P0 = false;
                ArrayList arrayList3 = kq7Var.R0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                kq7Var.getNotificationCenter().k(190, new Object[0]);
                return;
            default:
                kq7Var.f4((TLRPC.Updates) tLObject, false);
                return;
        }
    }
}
