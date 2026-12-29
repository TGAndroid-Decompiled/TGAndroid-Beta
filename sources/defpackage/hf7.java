package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hf7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final TLObject c;

    public hf7(mk7 mk7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mk7Var;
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
        unc uncVar = unc.reactionNotificationsFromContacts;
        boolean z8 = true;
        mk7 mk7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                if (tLObject instanceof vnc) {
                    vnc vncVar = (vnc) tLObject;
                    SharedPreferences.Editor edit = mk7Var.c4.edit();
                    if (vncVar.messages_notify_from != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    edit.putBoolean("EnableReactionsMessages", z);
                    unc uncVar2 = vncVar.messages_notify_from;
                    if (uncVar2 != null) {
                        if (uncVar2 == uncVar) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        edit.putBoolean("EnableReactionsMessagesContacts", z3);
                    }
                    if (vncVar.stories_notify_from != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    edit.putBoolean("EnableReactionsStories", z2);
                    unc uncVar3 = vncVar.stories_notify_from;
                    if (uncVar3 != null) {
                        if (uncVar3 != uncVar) {
                            z8 = false;
                        }
                        edit.putBoolean("EnableReactionsStoriesContacts", z8);
                    }
                    edit.putBoolean("EnableReactionsPreview", vncVar.show_previews);
                    mk7Var.getNotificationsController().k0.a(vncVar.sound, edit, 0L, 0L, 4);
                    edit.apply();
                    mk7Var.getNotificationCenter().k(45, new Object[0]);
                    return;
                }
                return;
            case 1:
                if (tLObject instanceof z5d) {
                    mk7Var.k5 = (z5d) tLObject;
                    mk7Var.j5 = System.currentTimeMillis();
                }
                mk7Var.h5 = false;
                z5d z5dVar = mk7Var.k5;
                if (z5dVar != null && (set = mk7Var.Q3) != null) {
                    if (z5dVar.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = mk7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", mk7Var.Q3).apply();
                    }
                }
                ArrayList arrayList = mk7Var.i5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ubf) obj).a(mk7Var.k5);
                    }
                    mk7Var.i5.clear();
                    mk7Var.i5 = null;
                }
                mk7Var.getNotificationCenter().k(251, new Object[0]);
                return;
            case 2:
                ss ssVar = mk7Var.r4;
                if (!mk7Var.getUserConfig().o() && (tLObject instanceof fbd)) {
                    pcc pccVar = ((fbd) tLObject).config;
                    if (pccVar instanceof ucc) {
                        SharedPreferences.Editor edit2 = mk7Var.d4.edit();
                        ssVar.a(edit2, (ucc) pccVar);
                        edit2.apply();
                        ssVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gcd gcdVar = (gcd) tLObject;
                mk7Var.o4(gcdVar.users, false);
                mk7Var.h4(gcdVar.chats, false);
                ArrayList arrayList2 = mk7Var.s;
                arrayList2.clear();
                arrayList2.addAll(gcdVar.urls);
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                mk7Var.p2--;
                if (tLObject instanceof vnc) {
                    vnc vncVar2 = (vnc) tLObject;
                    SharedPreferences.Editor edit3 = mk7Var.c4.edit();
                    if (vncVar2.messages_notify_from != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    edit3.putBoolean("EnableReactionsMessages", z4);
                    unc uncVar4 = vncVar2.messages_notify_from;
                    if (uncVar4 != null) {
                        if (uncVar4 == uncVar) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        edit3.putBoolean("EnableReactionsMessagesContacts", z7);
                    }
                    if (vncVar2.stories_notify_from != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    edit3.putBoolean("EnableReactionsStories", z5);
                    unc uncVar5 = vncVar2.stories_notify_from;
                    if (uncVar5 != null) {
                        if (uncVar5 == uncVar) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        edit3.putBoolean("EnableReactionsStoriesContacts", z6);
                    }
                    edit3.putBoolean("EnableReactionsPreview", vncVar2.show_previews);
                    mk7Var.getNotificationsController().k0.a(vncVar2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (mk7Var.p2 == 0) {
                    mk7Var.getUserConfig().W = true;
                    mk7Var.getUserConfig().u(false);
                    return;
                }
                return;
            case 5:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        mk7 mk7Var2 = this.b;
                        if (i2 < size2) {
                            m0c m0cVar = (m0c) vector.objects.get(i2);
                            if (m0cVar instanceof n0c) {
                                ukc ukcVar = ((n0c) m0cVar).peer;
                                long j = ukcVar.user_id;
                                if (j == 0) {
                                    long j2 = ukcVar.chat_id;
                                    if (j2 != 0) {
                                        j = -j2;
                                    } else {
                                        j = -ukcVar.channel_id;
                                    }
                                }
                                long j3 = j;
                                mk7Var2.getMessagesStorage().M1(j3, true);
                                g0c g0cVar = (g0c) mk7Var2.W.f(j3);
                                if (g0cVar != null && !g0cVar.unread_mark) {
                                    g0cVar.unread_mark = true;
                                    if (g0cVar.unread_count == 0) {
                                        mk7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        } else {
                            mk7Var2.getUserConfig().x = true;
                            mk7Var2.getUserConfig().u(false);
                            mk7Var2.getNotificationCenter().k(2, 256);
                            mk7Var2.b2 = false;
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 6:
                mk7Var.q2 = false;
                SharedPreferences.Editor edit4 = mk7Var.c4.edit();
                edit4.putBoolean("EnableContactJoined", mob.d(psb.boolFalse, tLObject));
                edit4.commit();
                mk7Var.getUserConfig().X = true;
                mk7Var.getUserConfig().u(false);
                return;
            case 7:
                mk7Var.P0 = false;
                ArrayList arrayList3 = mk7Var.R0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                mk7Var.getNotificationCenter().k(190, new Object[0]);
                return;
            default:
                mk7Var.d4((y1d) tLObject, false);
                return;
        }
    }
}
