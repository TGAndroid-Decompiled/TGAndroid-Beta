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
public abstract class tr4 {
    public static final int a = 0;

    public static void a(bw1 bw1Var, zj7 zj7Var) {
        TLRPC.TL_forumTopic f;
        if (zj7Var.b != 0 && (f = bw1Var.getMessagesController().j4.f(-zj7Var.a, zj7Var.b)) != null) {
            if (zj7Var.a > 0) {
                if (bjc.w(bw1Var.getMessagesController().X1(Long.valueOf(zj7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new e97(bw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    bw1Var.Pb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    bw1Var.getMessagesController().Y4(-zj7Var.a, zj7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-zj7Var.a));
            if (M0 == null) {
                return;
            }
            if (ne2.p0(M0)) {
                if (ne2.A(nic.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    bw1Var.A4 = i;
                    bw1Var.B4 = i2;
                    bw1Var.C4 = Math.max(1, i);
                    bw1Var.s4 = uh3.n(f.from_id);
                    bw1Var.id();
                    bw1Var.Ad(false);
                    bw1Var.Pc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new e97(bw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                bw1Var.Pb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            bw1Var.getMessagesController().Y4(-zj7Var.a, zj7Var.b);
        }
    }

    public static void b(e97 e97Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = e97Var.k;
        int i = e97Var.K1;
        if (e97.B0(message) <= 0 && (f = kh7.s1(i).j4.f(-e97.B0(e97Var.k), e97.c2(i, e97Var.k, true, false))) != null) {
            Drawable drawable = e97Var.i2[0];
            if (drawable instanceof qr4) {
                ((qr4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, e97 e97Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = e97Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return pl.I2(ag6.M0(2131743597, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long a1 = e97Var.a1();
                boolean D = uh3.D(a1);
                int i3 = e97Var.K1;
                if (D) {
                    user = kh7.s1(i3).X1(Long.valueOf(a1));
                    M0 = null;
                } else {
                    M0 = kh7.s1(i3).M0(Long.valueOf(-a1));
                    user = null;
                }
                if (user != null) {
                    str = ix2.m(0, user.first_name, user.last_name);
                } else if (M0 != null) {
                    str = M0.title;
                } else {
                    str = null;
                }
                int i4 = tL_messageActionTopicEdit.flags;
                if ((i4 & 8) != 0) {
                    if (tL_messageActionTopicEdit.hidden) {
                        i2 = 2131743615;
                    } else {
                        i2 = 2131743601;
                    }
                    return pl.I2(ag6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743598;
                    } else {
                        i = 2131743593;
                    }
                    return pl.I2(pl.I2(ag6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return pl.I2(pl.I2(ag6.M0(2131743594, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return pl.I2(pl.I2(ag6.M0(2131743595, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return pl.I2(pl.I2(ag6.M0(2131743596, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
                    }
                }
            }
        }
        return null;
    }

    public static sr4 d(Context context, float f, int i, boolean z) {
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

    public static qo2 e(int i, String str) {
        String str2;
        qr4 qr4Var = new qr4(i);
        z66 z66Var = new z66(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        z66Var.a(str2);
        qo2 qo2Var = new qo2(qr4Var, z66Var, 0, 0);
        qo2Var.x = true;
        return qo2Var;
    }

    public static qo2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != e97.c2(((e97) arrayList.get(i)).K1, ((e97) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static bw1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
            bw1 bw1Var = new bw1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().j4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new e97(eVar.getCurrentAccount(), message, false, false));
                bw1Var.Pb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    bw1Var.e8 = i;
                }
                return bw1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, kh7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (ne2.p0(chat)) {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return ag6.a0(null, null, 2131748089, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return ag6.a0(null, null, 2131748089, str2);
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
                        color = lvb.w0(null, lvb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    sr4 d = d(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = pl.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = pl.M(14.0f);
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
                pm pmVar = new pm(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(pmVar, 0, 1, 33);
                pmVar.top = true;
                pmVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                qo2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof z66) {
                    ((z66) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    no2 no2Var = new no2(0, f);
                    no2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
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

    public static boolean l(e97 e97Var) {
        if (e97Var != null && (e97Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = uh3.n(tL_monoForumDialog.peer);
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
        bw1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, pc0 pc0Var, bf0 bf0Var) {
        TLObject tLObject;
        if (ne2.p0(chat)) {
            tLObject = kh7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        pc0Var.p(chat);
        bf0Var.g(tLObject, pc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, pc0 pc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (ne2.p0(chat)) {
            chat2 = kh7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        pc0Var.p(chat);
        imageReceiver.U(chat2, pc0Var, null);
    }

    public static void q(bf0 bf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, hvb hvbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && bf0Var != null) {
            if (tL_forumTopic.id == 1) {
                bf0Var.setAnimatedEmojiDrawable(null);
                Context context = bf0Var.getContext();
                int i2 = lvb.v8;
                sr4 d = d(context, 0.75f, lvb.v0(i2, hvbVar), z2);
                bf0Var.setImageDrawable(d);
                if (d != null) {
                    jwb.x(bf0Var, d, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                bf0Var.setImageDrawable(null);
                em emVar = bf0Var.e;
                if (emVar == null || tL_forumTopic.icon_emoji_id != emVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    em emVar2 = new em(i, nic.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(lvb.w0(null, lvb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = lvb.n0(hvbVar);
                    }
                    emVar2.setColorFilter(n0);
                    bf0Var.setAnimatedEmojiDrawable(emVar2);
                }
            } else {
                bf0Var.setAnimatedEmojiDrawable(null);
                bf0Var.setImageDrawable(f(tL_forumTopic));
            }
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof bw1) {
            bw1 bw1Var = (bw1) lastFragment;
            if ((-bw1Var.a()) == j && bw1Var.getMessagesController().M0(Long.valueOf(j)).forum && bw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) bw1Var.getParentLayout()).h()) {
                    pl.f3(new bq1(bw1Var, (byte) 9), 500L);
                } else {
                    f7c.M0(bw1Var);
                }
            }
        }
        if (lastFragment instanceof f7c) {
            f7c f7cVar = (f7c) lastFragment;
            long j2 = f7cVar.a;
            if ((-(-j2)) == j && !f7cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (f7cVar.getParentLayout() != null && ((ActionBarLayout) f7cVar.getParentLayout()).h()) {
                    pl.f3(new rr4(f7cVar, (byte) 0), 500L);
                    return;
                }
                f7cVar.I = true;
                bw1 bw1Var2 = new bw1(wx6.k(j2, "chat_id"));
                bw1Var2.Ia = true;
                f7cVar.presentFragment(bw1Var2);
            }
        }
    }
}
