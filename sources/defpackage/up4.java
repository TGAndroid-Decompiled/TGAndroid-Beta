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

    public static void a(cv1 cv1Var, th7 th7Var) {
        TLRPC.TL_forumTopic f;
        if (th7Var.b != 0 && (f = cv1Var.getMessagesController().h4.f(-th7Var.a, th7Var.b)) != null) {
            if (th7Var.a > 0) {
                if (jfc.w(cv1Var.getMessagesController().X1(Long.valueOf(th7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new a77(cv1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    cv1Var.Nb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    cv1Var.getMessagesController().X4(-th7Var.a, th7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-th7Var.a));
            if (M0 == null) {
                return;
            }
            if (gd2.p0(M0)) {
                if (gd2.A(wec.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    cv1Var.A4 = i;
                    cv1Var.B4 = i2;
                    cv1Var.C4 = Math.max(1, i);
                    cv1Var.s4 = ig3.n(f.from_id);
                    cv1Var.gd();
                    cv1Var.yd(false);
                    cv1Var.Oc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new a77(cv1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                cv1Var.Nb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            cv1Var.getMessagesController().X4(-th7Var.a, th7Var.b);
        }
    }

    public static void b(a77 a77Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = a77Var.k;
        int i = a77Var.K1;
        if (a77.B0(message) <= 0 && (f = ef7.s1(i).h4.f(-a77.B0(a77Var.k), a77.b2(i, a77Var.k, true, false))) != null) {
            Drawable drawable = a77Var.i2[0];
            if (drawable instanceof rp4) {
                ((rp4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, a77 a77Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = a77Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return hl.H2(xd6.M0(2131743648, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long Z0 = a77Var.Z0();
                boolean D = ig3.D(Z0);
                int i3 = a77Var.K1;
                if (D) {
                    user = ef7.s1(i3).X1(Long.valueOf(Z0));
                    M0 = null;
                } else {
                    M0 = ef7.s1(i3).M0(Long.valueOf(-Z0));
                    user = null;
                }
                if (user != null) {
                    str = wv2.m(0, user.first_name, user.last_name);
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
                    return hl.H2(xd6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743649;
                    } else {
                        i = 2131743644;
                    }
                    return hl.H2(hl.H2(xd6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return hl.H2(hl.H2(xd6.M0(2131743645, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return hl.H2(hl.H2(xd6.M0(2131743646, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return hl.H2(hl.H2(xd6.M0(2131743647, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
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
            i2 = 2131232153;
        } else {
            i2 = 2131232152;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static jn2 e(int i, String str) {
        String str2;
        rp4 rp4Var = new rp4(i);
        x46 x46Var = new x46(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        x46Var.a(str2);
        jn2 jn2Var = new jn2(rp4Var, x46Var, 0, 0);
        jn2Var.x = true;
        return jn2Var;
    }

    public static jn2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != a77.b2(((a77) arrayList.get(i)).K1, ((a77) arrayList.get(i)).k, true, false)) {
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
                arrayList.add(new a77(eVar.getCurrentAccount(), message, false, false));
                cv1Var.Nb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    cv1Var.e8 = i;
                }
                return cv1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, ef7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (gd2.p0(chat)) {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return xd6.a0(null, null, 2131748092, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return xd6.a0(null, null, 2131748092, str2);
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
                        color = xrb.w0(null, xrb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    tp4 d = d(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = hl.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = hl.M(14.0f);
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
                hm hmVar = new hm(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(hmVar, 0, 1, 33);
                hmVar.top = true;
                hmVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                jn2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof x46) {
                    ((x46) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    gn2 gn2Var = new gn2(0, f);
                    gn2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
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

    public static boolean l(a77 a77Var) {
        if (a77Var != null && (a77Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = ig3.n(tL_monoForumDialog.peer);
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
        if (gd2.p0(chat)) {
            tLObject = ef7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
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
        if (gd2.p0(chat)) {
            chat2 = ef7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        rb0Var.p(chat);
        imageReceiver.U(chat2, rb0Var, null);
    }

    public static void q(de0 de0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, trb trbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && de0Var != null) {
            if (tL_forumTopic.id == 1) {
                de0Var.setAnimatedEmojiDrawable(null);
                Context context = de0Var.getContext();
                int i2 = xrb.v8;
                tp4 d = d(context, 0.75f, xrb.v0(i2, trbVar), z2);
                de0Var.setImageDrawable(d);
                if (d != null) {
                    vsb.x(de0Var, d, i2, trbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                de0Var.setImageDrawable(null);
                wl wlVar = de0Var.e;
                if (wlVar == null || tL_forumTopic.icon_emoji_id != wlVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    wl wlVar2 = new wl(i, wec.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(xrb.w0(null, xrb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = xrb.n0(trbVar);
                    }
                    wlVar2.setColorFilter(n0);
                    de0Var.setAnimatedEmojiDrawable(wlVar2);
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
                    hl.e3(new bp1(cv1Var, (byte) 8), 500L);
                } else {
                    r3c.L0(cv1Var);
                }
            }
        }
        if (lastFragment instanceof r3c) {
            r3c r3cVar = (r3c) lastFragment;
            long j2 = r3cVar.a;
            if ((-(-j2)) == j && !r3cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (r3cVar.getParentLayout() != null && ((ActionBarLayout) r3cVar.getParentLayout()).h()) {
                    hl.e3(new sp4(r3cVar, (byte) 0), 500L);
                    return;
                }
                r3cVar.I = true;
                cv1 cv1Var2 = new cv1(uv6.k(j2, "chat_id"));
                cv1Var2.Ia = true;
                r3cVar.presentFragment(cv1Var2);
            }
        }
    }
}
