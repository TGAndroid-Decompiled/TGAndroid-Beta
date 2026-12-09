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
public abstract class bs4 {
    public static final int a = 0;

    public static void a(kw1 kw1Var, ll7 ll7Var) {
        TLRPC.TL_forumTopic f;
        if (ll7Var.b != 0 && (f = kw1Var.getMessagesController().j4.f(-ll7Var.a, ll7Var.b)) != null) {
            if (ll7Var.a > 0) {
                if (bkc.w(kw1Var.getMessagesController().X1(Long.valueOf(ll7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new pa7(kw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    kw1Var.Pb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    kw1Var.getMessagesController().Y4(-ll7Var.a, ll7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-ll7Var.a));
            if (M0 == null) {
                return;
            }
            if (we2.p0(M0)) {
                if (we2.A(njc.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    kw1Var.A4 = i;
                    kw1Var.B4 = i2;
                    kw1Var.C4 = Math.max(1, i);
                    kw1Var.s4 = gi3.n(f.from_id);
                    kw1Var.jd();
                    kw1Var.Bd(false);
                    kw1Var.Qc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new pa7(kw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                kw1Var.Pb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            kw1Var.getMessagesController().Y4(-ll7Var.a, ll7Var.b);
        }
    }

    public static void b(pa7 pa7Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = pa7Var.k;
        int i = pa7Var.K1;
        if (pa7.B0(message) <= 0 && (f = xi7.s1(i).j4.f(-pa7.B0(pa7Var.k), pa7.c2(i, pa7Var.k, true, false))) != null) {
            Drawable drawable = pa7Var.i2[0];
            if (drawable instanceof yr4) {
                ((yr4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, pa7 pa7Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = pa7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return bm.J2(kh6.M0(2131743589, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long a1 = pa7Var.a1();
                boolean D = gi3.D(a1);
                int i3 = pa7Var.K1;
                if (D) {
                    user = xi7.s1(i3).X1(Long.valueOf(a1));
                    M0 = null;
                } else {
                    M0 = xi7.s1(i3).M0(Long.valueOf(-a1));
                    user = null;
                }
                if (user != null) {
                    str = sx2.m(0, user.first_name, user.last_name);
                } else if (M0 != null) {
                    str = M0.title;
                } else {
                    str = null;
                }
                int i4 = tL_messageActionTopicEdit.flags;
                if ((i4 & 8) != 0) {
                    if (tL_messageActionTopicEdit.hidden) {
                        i2 = 2131743607;
                    } else {
                        i2 = 2131743593;
                    }
                    return bm.J2(kh6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743590;
                    } else {
                        i = 2131743585;
                    }
                    return bm.J2(bm.J2(kh6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return bm.J2(bm.J2(kh6.M0(2131743586, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return bm.J2(bm.J2(kh6.M0(2131743587, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return bm.J2(bm.J2(kh6.M0(2131743588, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
                    }
                }
            }
        }
        return null;
    }

    public static as4 d(Context context, float f, int i, boolean z) {
        int i2;
        if (context == null) {
            return null;
        }
        ?? drawable = new Drawable();
        Resources resources = context.getResources();
        if (z) {
            i2 = 2131232155;
        } else {
            i2 = 2131232154;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static zo2 e(int i, String str) {
        String str2;
        yr4 yr4Var = new yr4(i);
        l86 l86Var = new l86(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        l86Var.a(str2);
        zo2 zo2Var = new zo2(yr4Var, l86Var, 0, 0);
        zo2Var.x = true;
        return zo2Var;
    }

    public static zo2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != pa7.c2(((pa7) arrayList.get(i)).K1, ((pa7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static kw1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
            kw1 kw1Var = new kw1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().j4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new pa7(eVar.getCurrentAccount(), message, false, false));
                kw1Var.Pb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    kw1Var.e8 = i;
                }
                return kw1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, xi7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (we2.p0(chat)) {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return kh6.a0(null, null, 2131748081, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return kh6.a0(null, null, 2131748081, str2);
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
                        color = nwb.x0(null, nwb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    as4 d = d(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = bm.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = bm.M(14.0f);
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
                bn bnVar = new bn(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(bnVar, 0, 1, 33);
                bnVar.top = true;
                bnVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                zo2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof l86) {
                    ((l86) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    wo2 wo2Var = new wo2(0, f);
                    wo2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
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

    public static boolean l(pa7 pa7Var) {
        if (pa7Var != null && (pa7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = gi3.n(tL_monoForumDialog.peer);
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
        kw1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, zc0 zc0Var, lf0 lf0Var) {
        TLObject tLObject;
        if (we2.p0(chat)) {
            tLObject = xi7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        zc0Var.p(chat);
        lf0Var.g(tLObject, zc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, zc0 zc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (we2.p0(chat)) {
            chat2 = xi7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        zc0Var.p(chat);
        imageReceiver.U(chat2, zc0Var, null);
    }

    public static void q(lf0 lf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, iwb iwbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && lf0Var != null) {
            if (tL_forumTopic.id == 1) {
                lf0Var.setAnimatedEmojiDrawable(null);
                Context context = lf0Var.getContext();
                int i2 = nwb.v8;
                as4 d = d(context, 0.75f, nwb.w0(i2, iwbVar), z2);
                lf0Var.setImageDrawable(d);
                if (d != null) {
                    lxb.x(lf0Var, d, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                lf0Var.setImageDrawable(null);
                qm qmVar = lf0Var.e;
                if (qmVar == null || tL_forumTopic.icon_emoji_id != qmVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    qm qmVar2 = new qm(i, njc.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(nwb.x0(null, nwb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = nwb.n0(iwbVar);
                    }
                    qmVar2.setColorFilter(n0);
                    lf0Var.setAnimatedEmojiDrawable(qmVar2);
                }
            } else {
                lf0Var.setAnimatedEmojiDrawable(null);
                lf0Var.setImageDrawable(f(tL_forumTopic));
            }
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof kw1) {
            kw1 kw1Var = (kw1) lastFragment;
            if ((-kw1Var.a()) == j && kw1Var.getMessagesController().M0(Long.valueOf(j)).forum && kw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) kw1Var.getParentLayout()).h()) {
                    bm.g3(new mq1(kw1Var, (byte) 9), 500L);
                } else {
                    f8c.M0(kw1Var);
                }
            }
        }
        if (lastFragment instanceof f8c) {
            f8c f8cVar = (f8c) lastFragment;
            long j2 = f8cVar.a;
            if ((-(-j2)) == j && !f8cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (f8cVar.getParentLayout() != null && ((ActionBarLayout) f8cVar.getParentLayout()).h()) {
                    bm.g3(new zr4(f8cVar, (byte) 0), 500L);
                    return;
                }
                f8cVar.I = true;
                kw1 kw1Var2 = new kw1(j07.k(j2, "chat_id"));
                kw1Var2.Ia = true;
                f8cVar.presentFragment(kw1Var2);
            }
        }
    }
}
