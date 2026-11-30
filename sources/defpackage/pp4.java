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
public abstract class pp4 {
    public static final int a = 0;

    public static void a(cv1 cv1Var, qg7 qg7Var) {
        TLRPC.TL_forumTopic f;
        if (qg7Var.b != 0 && (f = cv1Var.getMessagesController().h4.f(-qg7Var.a, qg7Var.b)) != null) {
            if (qg7Var.a > 0) {
                if (cec.w(cv1Var.getMessagesController().X1(Long.valueOf(qg7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new y57(cv1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    cv1Var.Nb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    cv1Var.getMessagesController().X4(-qg7Var.a, qg7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-qg7Var.a));
            if (M0 == null) {
                return;
            }
            if (fd2.p0(M0)) {
                if (fd2.A(pdc.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    cv1Var.A4 = i;
                    cv1Var.B4 = i2;
                    cv1Var.C4 = Math.max(1, i);
                    cv1Var.s4 = fg3.n(f.from_id);
                    cv1Var.gd();
                    cv1Var.yd(false);
                    cv1Var.Oc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new y57(cv1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                cv1Var.Nb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            cv1Var.getMessagesController().X4(-qg7Var.a, qg7Var.b);
        }
    }

    public static void b(y57 y57Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = y57Var.k;
        int i = y57Var.K1;
        if (y57.B0(message) <= 0 && (f = ce7.s1(i).h4.f(-y57.B0(y57Var.k), y57.b2(i, y57Var.k, true, false))) != null) {
            Drawable drawable = y57Var.i2[0];
            if (drawable instanceof mp4) {
                ((mp4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, y57 y57Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return gl.H2(sc6.M0(2131743648, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long Z0 = y57Var.Z0();
                boolean D = fg3.D(Z0);
                int i3 = y57Var.K1;
                if (D) {
                    user = ce7.s1(i3).X1(Long.valueOf(Z0));
                    M0 = null;
                } else {
                    M0 = ce7.s1(i3).M0(Long.valueOf(-Z0));
                    user = null;
                }
                if (user != null) {
                    str = uv2.m(0, user.first_name, user.last_name);
                } else if (M0 != null) {
                    str = M0.title;
                } else {
                    str = null;
                }
                int i4 = tL_messageActionTopicEdit.flags;
                if ((i4 & 8) != 0) {
                    if (tL_messageActionTopicEdit.hidden) {
                        i2 = 2131743666;
                    } else {
                        i2 = 2131743652;
                    }
                    return gl.H2(sc6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743649;
                    } else {
                        i = 2131743644;
                    }
                    return gl.H2(gl.H2(sc6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return gl.H2(gl.H2(sc6.M0(2131743645, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return gl.H2(gl.H2(sc6.M0(2131743646, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return gl.H2(gl.H2(sc6.M0(2131743647, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
                    }
                }
            }
        }
        return null;
    }

    public static op4 d(Context context, float f, int i, boolean z) {
        int i2;
        if (context == null) {
            return null;
        }
        ?? drawable = new Drawable();
        Resources resources = context.getResources();
        if (z) {
            i2 = 2131232153;
        } else {
            i2 = 2131232152;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static in2 e(int i, String str) {
        String str2;
        mp4 mp4Var = new mp4(i);
        u36 u36Var = new u36(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        u36Var.a(str2);
        in2 in2Var = new in2(mp4Var, u36Var, 0, 0);
        in2Var.x = true;
        return in2Var;
    }

    public static in2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != y57.b2(((y57) arrayList.get(i)).K1, ((y57) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static cv1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic f;
        if (eVar != null && tL_forumTopic != null) {
            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(j));
            bundle.putLong("chat_id", j);
            if (i != 0) {
                bundle.putInt("message_id", i);
            } else if (tL_forumTopic.read_inbox_max_id == 0) {
                bundle.putInt("message_id", tL_forumTopic.id);
            }
            bundle.putInt("unread_count", tL_forumTopic.unread_count);
            bundle.putBoolean("historyPreloaded", false);
            cv1 cv1Var = new cv1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().h4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new y57(eVar.getCurrentAccount(), message, false, false));
                cv1Var.Nb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    cv1Var.d8 = i;
                }
                return cv1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, ce7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (fd2.p0(chat)) {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return sc6.a0(null, null, 2131748092, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return sc6.a0(null, null, 2131748092, str2);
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
                        color = pqb.w0(null, pqb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    op4 d = d(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = gl.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = gl.M(14.0f);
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
                gm gmVar = new gm(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(gmVar, 0, 1, 33);
                gmVar.top = true;
                gmVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                in2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof u36) {
                    ((u36) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    fn2 fn2Var = new fn2(0, f);
                    fn2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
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

    public static boolean l(y57 y57Var) {
        if (y57Var != null && (y57Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = fg3.n(tL_monoForumDialog.peer);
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
        cv1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, rb0 rb0Var, de0 de0Var) {
        TLObject tLObject;
        if (fd2.p0(chat)) {
            tLObject = ce7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        rb0Var.p(chat);
        de0Var.g(tLObject, rb0Var);
    }

    public static void p(int i, TLRPC.Chat chat, rb0 rb0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (fd2.p0(chat)) {
            chat2 = ce7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        rb0Var.p(chat);
        imageReceiver.U(chat2, rb0Var, null);
    }

    public static void q(de0 de0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, kqb kqbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && de0Var != null) {
            if (tL_forumTopic.id == 1) {
                de0Var.setAnimatedEmojiDrawable(null);
                Context context = de0Var.getContext();
                int i2 = pqb.v8;
                op4 d = d(context, 0.75f, pqb.v0(i2, kqbVar), z2);
                de0Var.setImageDrawable(d);
                if (d != null) {
                    nrb.x(de0Var, d, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                de0Var.setImageDrawable(null);
                vl vlVar = de0Var.e;
                if (vlVar == null || tL_forumTopic.icon_emoji_id != vlVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    vl vlVar2 = new vl(i, pdc.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(pqb.w0(null, pqb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = pqb.n0(kqbVar);
                    }
                    vlVar2.setColorFilter(n0);
                    de0Var.setAnimatedEmojiDrawable(vlVar2);
                }
            } else {
                de0Var.setAnimatedEmojiDrawable(null);
                de0Var.setImageDrawable(f(tL_forumTopic));
            }
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof cv1) {
            cv1 cv1Var = (cv1) lastFragment;
            if ((-cv1Var.a()) == j && cv1Var.getMessagesController().M0(Long.valueOf(j)).forum && cv1Var.getParentLayout() != null) {
                if (((ActionBarLayout) cv1Var.getParentLayout()).h()) {
                    gl.e3(new bp1(cv1Var, (byte) 8), 500L);
                } else {
                    k2c.L0(cv1Var);
                }
            }
        }
        if (lastFragment instanceof k2c) {
            k2c k2cVar = (k2c) lastFragment;
            long j2 = k2cVar.a;
            if ((-(-j2)) == j && !k2cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (k2cVar.getParentLayout() != null && ((ActionBarLayout) k2cVar.getParentLayout()).h()) {
                    gl.e3(new np4(k2cVar, (byte) 0), 500L);
                    return;
                }
                k2cVar.I = true;
                cv1 cv1Var2 = new cv1(uv6.k(j2, "chat_id"));
                cv1Var2.Ha = true;
                k2cVar.presentFragment(cv1Var2);
            }
        }
    }
}
