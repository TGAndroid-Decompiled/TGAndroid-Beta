package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public abstract class up4 {
    public static final int a = 0;

    public static void a(zv1 zv1Var, mh7 mh7Var) {
        TLRPC.TL_forumTopic f;
        if (mh7Var.b != 0 && (f = zv1Var.getMessagesController().h4.f(-mh7Var.a, mh7Var.b)) != null) {
            if (mh7Var.a > 0) {
                if (nec.w(zv1Var.getMessagesController().Y1(Long.valueOf(mh7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new s67(zv1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    zv1Var.Ob(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    zv1Var.getMessagesController().Y4(-mh7Var.a, mh7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-mh7Var.a));
            if (N0 == null) {
                return;
            }
            if (de2.p0(N0)) {
                if (de2.A(aec.t0, N0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    zv1Var.A4 = i;
                    zv1Var.B4 = i2;
                    zv1Var.C4 = Math.max(1, i);
                    zv1Var.s4 = fh3.n(f.from_id);
                    zv1Var.id();
                    zv1Var.Ad(false);
                    zv1Var.Qc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new s67(zv1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                zv1Var.Ob(arrayList2, N0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            zv1Var.getMessagesController().Y4(-mh7Var.a, mh7Var.b);
        }
    }

    public static void b(s67 s67Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = s67Var.k;
        int i = s67Var.K1;
        if (s67.B0(message) <= 0 && (f = ye7.t1(i).h4.f(-s67.B0(s67Var.k), s67.b2(i, s67Var.k, true, false))) != null) {
            Drawable drawable = s67Var.i2[0];
            if (drawable instanceof rp4) {
                ((rp4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, s67 s67Var) {
        TLRPC.Chat N0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return hm.G2(nd6.M0(2131743624, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long Z0 = s67Var.Z0();
                boolean D = fh3.D(Z0);
                int i3 = s67Var.K1;
                if (D) {
                    user = ye7.t1(i3).Y1(Long.valueOf(Z0));
                    N0 = null;
                } else {
                    N0 = ye7.t1(i3).N0(Long.valueOf(-Z0));
                    user = null;
                }
                if (user != null) {
                    str = rw2.m(0, user.first_name, user.last_name);
                } else if (N0 != null) {
                    str = N0.title;
                } else {
                    str = null;
                }
                int i4 = tL_messageActionTopicEdit.flags;
                if ((i4 & 8) != 0) {
                    if (tL_messageActionTopicEdit.hidden) {
                        i2 = 2131743642;
                    } else {
                        i2 = 2131743628;
                    }
                    return hm.G2(nd6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743625;
                    } else {
                        i = 2131743620;
                    }
                    return hm.G2(hm.G2(nd6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return hm.G2(hm.G2(nd6.M0(2131743621, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return hm.G2(hm.G2(nd6.M0(2131743622, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return hm.G2(hm.G2(nd6.M0(2131743623, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
                    }
                }
            }
        }
        return null;
    }

    public static tp4 d(Context context, float f, int i, boolean z) {
        int i2;
        if (context == null) {
            return null;
        }
        ?? drawable = new Drawable();
        Resources resources = context.getResources();
        if (z) {
            i2 = 2131232151;
        } else {
            i2 = 2131232150;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static go2 e(int i, String str) {
        String str2;
        rp4 rp4Var = new rp4(i);
        p46 p46Var = new p46(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        p46Var.a(str2);
        go2 go2Var = new go2(rp4Var, p46Var, 0, 0);
        go2Var.x = true;
        return go2Var;
    }

    public static go2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != s67.b2(((s67) arrayList.get(i)).K1, ((s67) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static zv1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic f;
        if (eVar != null && tL_forumTopic != null) {
            TLRPC.Chat N0 = eVar.getMessagesController().N0(Long.valueOf(j));
            bundle.putLong("chat_id", j);
            if (i != 0) {
                bundle.putInt("message_id", i);
            } else if (tL_forumTopic.read_inbox_max_id == 0) {
                bundle.putInt("message_id", tL_forumTopic.id);
            }
            bundle.putInt("unread_count", tL_forumTopic.unread_count);
            bundle.putBoolean("historyPreloaded", false);
            zv1 zv1Var = new zv1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().h4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new s67(eVar.getCurrentAccount(), message, false, false));
                zv1Var.Ob(arrayList, N0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    zv1Var.d8 = i;
                }
                return zv1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, ye7.t1(i).N0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (de2.p0(chat)) {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(chat.linked_monoforum_id));
            if (N0 != null) {
                String str = N0.title;
                if (z) {
                    return str;
                }
                return nd6.a0(null, null, 2131748068, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return nd6.a0(null, null, 2131748068, str2);
        }
        if (chat == null) {
            return null;
        }
        return chat.title;
    }

    public static CharSequence k(TLRPC.ForumTopic forumTopic, TextPaint textPaint, Drawable[] drawableArr) {
        int color;
        int textSize;
        int textSize2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (forumTopic instanceof TLRPC.TL_forumTopic) {
            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) forumTopic;
            Paint.FontMetricsInt fontMetricsInt = null;
            if (tL_forumTopic.id == 1) {
                try {
                    Context context = a.b;
                    if (textPaint == null) {
                        color = brb.w0(null, brb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    tp4 d = d(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = hm.L(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = hm.L(14.0f);
                    } else {
                        textSize2 = (int) textPaint.getTextSize();
                    }
                    d.setBounds(0, 0, textSize, textSize2);
                    spannableStringBuilder.append((CharSequence) " ");
                    if (drawableArr != null) {
                        drawableArr[0] = d;
                    }
                    spannableStringBuilder.setSpan(new ImageSpan(d, 2), 0, 1, 33);
                } catch (Exception unused) {
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                spannableStringBuilder.append((CharSequence) " ");
                long j = tL_forumTopic.icon_emoji_id;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                hn hnVar = new hn(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(hnVar, 0, 1, 33);
                hnVar.top = true;
                hnVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                go2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof p46) {
                    ((p46) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    do2 do2Var = new do2(0, f);
                    do2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                } else {
                    spannableStringBuilder.setSpan(new ImageSpan(f), 0, 1, 33);
                }
            }
            if (!TextUtils.isEmpty(tL_forumTopic.title)) {
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
            }
            return spannableStringBuilder;
        }
        return "DELETED";
    }

    public static boolean l(s67 s67Var) {
        if (s67Var != null && (s67Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
            return true;
        }
        return false;
    }

    public static ArrayList m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.savedDialog saveddialog = (TLRPC.savedDialog) obj;
            if (saveddialog instanceof TLRPC.TL_monoForumDialog) {
                TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) saveddialog;
                long n = fh3.n(tL_monoForumDialog.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = tL_monoForumDialog.top_message;
                tL_forumTopic.read_inbox_max_id = tL_monoForumDialog.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = tL_monoForumDialog.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = tL_monoForumDialog.unread_reactions_count;
                tL_forumTopic.unread_count = tL_monoForumDialog.unread_count;
                tL_forumTopic.draft = tL_monoForumDialog.draft;
                tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                tL_forumTopic.from_id = tL_monoForumDialog.peer;
                tL_forumTopic.nopaid_messages_exception = tL_monoForumDialog.nopaid_messages_exception;
                arrayList2.add(tL_forumTopic);
            }
        }
        return arrayList2;
    }

    public static void n(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        zv1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, rc0 rc0Var, df0 df0Var) {
        TLObject tLObject;
        if (de2.p0(chat)) {
            tLObject = ye7.t1(i).N0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        rc0Var.p(chat);
        df0Var.g(tLObject, rc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, rc0 rc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (de2.p0(chat)) {
            chat2 = ye7.t1(i).N0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        rc0Var.p(chat);
        imageReceiver.U(chat2, rc0Var, null);
    }

    public static void q(df0 df0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, wqb wqbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && df0Var != null) {
            if (tL_forumTopic.id == 1) {
                df0Var.setAnimatedEmojiDrawable(null);
                Context context = df0Var.getContext();
                int i2 = brb.v8;
                tp4 d = d(context, 0.75f, brb.v0(i2, wqbVar), z2);
                df0Var.setImageDrawable(d);
                if (d != null) {
                    asb.x(df0Var, d, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                df0Var.setImageDrawable(null);
                wm wmVar = df0Var.e;
                if (wmVar == null || tL_forumTopic.icon_emoji_id != wmVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    wm wmVar2 = new wm(i, aec.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(brb.w0(null, brb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = brb.n0(wqbVar);
                    }
                    wmVar2.setColorFilter(n0);
                    df0Var.setAnimatedEmojiDrawable(wmVar2);
                }
            } else {
                df0Var.setAnimatedEmojiDrawable(null);
                df0Var.setImageDrawable(f(tL_forumTopic));
            }
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof zv1) {
            zv1 zv1Var = (zv1) lastFragment;
            if ((-zv1Var.a()) == j && zv1Var.getMessagesController().N0(Long.valueOf(j)).forum && zv1Var.getParentLayout() != null) {
                if (((ActionBarLayout) zv1Var.getParentLayout()).h()) {
                    hm.d3(new zp1(zv1Var, (byte) 8), 500L);
                } else {
                    u2c.M0(zv1Var);
                }
            }
        }
        if (lastFragment instanceof u2c) {
            u2c u2cVar = (u2c) lastFragment;
            long j2 = u2cVar.a;
            if ((-(-j2)) == j && !u2cVar.getMessagesController().N0(Long.valueOf(j)).forum) {
                if (u2cVar.getParentLayout() != null && ((ActionBarLayout) u2cVar.getParentLayout()).h()) {
                    hm.d3(new sp4(u2cVar, (byte) 0), 500L);
                    return;
                }
                u2cVar.I = true;
                zv1 zv1Var2 = new zv1(ow6.k(j2, "chat_id"));
                zv1Var2.Ha = true;
                u2cVar.presentFragment(zv1Var2);
            }
        }
    }
}
