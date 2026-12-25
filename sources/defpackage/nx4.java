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
public abstract class nx4 {
    public static final int a = 0;

    public static void a(wx1 wx1Var, ps7 ps7Var) {
        TLRPC.TL_forumTopic g;
        if (ps7Var.b != 0 && (g = wx1Var.getMessagesController().m4.g(-ps7Var.a, ps7Var.b)) != null) {
            if (ps7Var.a > 0) {
                if (lvc.w(wx1Var.getMessagesController().b2(Long.valueOf(ps7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new qh7(wx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                    wx1Var.Zb(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                    wx1Var.getMessagesController().d5(-ps7Var.a, ps7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat O0 = wx1Var.getMessagesController().O0(Long.valueOf(-ps7Var.a));
            if (O0 == null) {
                return;
            }
            if (fh2.p0(O0)) {
                if (fh2.A(yuc.w0, O0, 24)) {
                    int i = g.read_inbox_max_id;
                    int i2 = g.read_outbox_max_id;
                    wx1Var.E4 = i;
                    wx1Var.F4 = i2;
                    wx1Var.G4 = Math.max(1, i);
                    wx1Var.w4 = im3.n(g.from_id);
                    wx1Var.wd();
                    wx1Var.Od(false);
                    wx1Var.cd(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new qh7(wx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                wx1Var.Zb(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
            }
            wx1Var.getMessagesController().d5(-ps7Var.a, ps7Var.b);
        }
    }

    public static void b(qh7 qh7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = qh7Var.k;
        int i = qh7Var.K1;
        if (qh7.E0(message) <= 0 && (g = cq7.w1(i).m4.g(-qh7.E0(qh7Var.k), qh7.i2(i, qh7Var.k, true, false))) != null) {
            Drawable drawable = qh7Var.j2[0];
            if (drawable instanceof kx4) {
                ((kx4) drawable).b(g.icon_color);
            }
        }
    }

    public static mx4 c(Context context, float f, int i, boolean z) {
        int i2;
        if (context == null) {
            return null;
        }
        ?? drawable = new Drawable();
        Resources resources = context.getResources();
        if (z) {
            i2 = 2131232160;
        } else {
            i2 = 2131232159;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static qr2 d(int i, String str) {
        String str2;
        kx4 kx4Var = new kx4(i);
        uf6 uf6Var = new uf6(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        uf6Var.a(str2);
        qr2 qr2Var = new qr2(kx4Var, uf6Var, 0, 0);
        qr2Var.x = true;
        return qr2Var;
    }

    public static qr2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != qh7.i2(((qh7) arrayList.get(i)).K1, ((qh7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static wx1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic g;
        if (eVar != null && tL_forumTopic != null) {
            TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(j));
            bundle.putLong("chat_id", j);
            if (i != 0) {
                bundle.putInt("message_id", i);
            } else if (tL_forumTopic.read_inbox_max_id == 0) {
                bundle.putInt("message_id", tL_forumTopic.id);
            }
            bundle.putInt("unread_count", tL_forumTopic.unread_count);
            bundle.putBoolean("historyPreloaded", false);
            wx1 wx1Var = new wx1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (g = eVar.getMessagesController().m4.g(j, tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new qh7(eVar.getCurrentAccount(), message, false, false));
                wx1Var.Zb(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    wx1Var.j8 = i;
                }
                return wx1Var;
            }
            return null;
        }
        return null;
    }

    public static String h(int i, long j) {
        return i(i, cq7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (fh2.p0(chat)) {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                if (z) {
                    return str;
                }
                return uo6.a0(null, null, 2131747980, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return uo6.a0(null, null, 2131747980, str2);
        }
        if (chat == null) {
            return null;
        }
        return chat.title;
    }

    public static CharSequence j(TLRPC.ForumTopic forumTopic, TextPaint textPaint, Drawable[] drawableArr) {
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
                        color = d7c.v0(null, d7c.ld, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    mx4 c = c(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = cn.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = cn.M(14.0f);
                    } else {
                        textSize2 = (int) textPaint.getTextSize();
                    }
                    c.setBounds(0, 0, textSize, textSize2);
                    spannableStringBuilder.append((CharSequence) " ");
                    if (drawableArr != null) {
                        drawableArr[0] = c;
                    }
                    spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
                } catch (Exception unused) {
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                spannableStringBuilder.append((CharSequence) " ");
                long j = tL_forumTopic.icon_emoji_id;
                if (textPaint != null) {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                co coVar = new co(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(coVar, 0, 1, 33);
                coVar.top = true;
                coVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                qr2 e = e(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = e.a;
                }
                e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
                Drawable drawable = e.b;
                if (drawable instanceof uf6) {
                    ((uf6) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    nr2 nr2Var = new nr2(0, e);
                    nr2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                } else {
                    spannableStringBuilder.setSpan(new ImageSpan(e), 0, 1, 33);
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

    public static boolean k(qh7 qh7Var) {
        if (qh7Var != null && (qh7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
            return true;
        }
        return false;
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.savedDialog saveddialog = (TLRPC.savedDialog) obj;
            if (saveddialog instanceof TLRPC.TL_monoForumDialog) {
                TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) saveddialog;
                long n = im3.n(tL_monoForumDialog.peer);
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

    public static void m(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        wx1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, le0 le0Var, yg0 yg0Var) {
        TLObject tLObject;
        if (fh2.p0(chat)) {
            tLObject = cq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        le0Var.p(chat);
        yg0Var.g(tLObject, le0Var);
    }

    public static void o(int i, TLRPC.Chat chat, le0 le0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (fh2.p0(chat)) {
            chat2 = cq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        le0Var.p(chat);
        imageReceiver.T(chat2, le0Var, null);
    }

    public static void p(yg0 yg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, z6c z6cVar) {
        int i;
        ColorFilter m0;
        if (tL_forumTopic != null && yg0Var != null) {
            if (tL_forumTopic.id == 1) {
                yg0Var.setAnimatedEmojiDrawable(null);
                Context context = yg0Var.getContext();
                int i2 = d7c.p8;
                mx4 c = c(context, 0.75f, d7c.u0(i2, z6cVar), z2);
                yg0Var.setImageDrawable(c);
                if (c != null) {
                    f8c.x(yg0Var, c, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                yg0Var.setImageDrawable(null);
                rn rnVar = yg0Var.e;
                if (rnVar == null || tL_forumTopic.icon_emoji_id != rnVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    rn rnVar2 = new rn(i, yuc.w0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        m0 = new PorterDuffColorFilter(d7c.v0(null, d7c.u8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        m0 = d7c.m0(z6cVar);
                    }
                    rnVar2.setColorFilter(m0);
                    yg0Var.setAnimatedEmojiDrawable(rnVar2);
                }
            } else {
                yg0Var.setAnimatedEmojiDrawable(null);
                yg0Var.setImageDrawable(e(tL_forumTopic));
            }
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof wx1) {
            wx1 wx1Var = (wx1) lastFragment;
            if ((-wx1Var.a()) == j && wx1Var.getMessagesController().O0(Long.valueOf(j)).forum && wx1Var.getParentLayout() != null) {
                if (((ActionBarLayout) wx1Var.getParentLayout()).i()) {
                    cn.h3(new zr1(wx1Var, (byte) 10), 500L);
                } else {
                    gjc.U0(wx1Var);
                }
            }
        }
        if (lastFragment instanceof gjc) {
            gjc gjcVar = (gjc) lastFragment;
            long j2 = gjcVar.a;
            if ((-(-j2)) == j && !gjcVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                if (gjcVar.getParentLayout() != null && ((ActionBarLayout) gjcVar.getParentLayout()).i()) {
                    cn.h3(new lx4(gjcVar, (byte) 0), 500L);
                    return;
                }
                gjcVar.L = true;
                wx1 wx1Var2 = new wx1(jz6.j(j2, "chat_id"));
                wx1Var2.Ra = true;
                gjcVar.presentFragment(wx1Var2);
            }
        }
    }
}
