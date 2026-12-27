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
public abstract class jx4 {
    public static final int a = 0;

    public static void a(rx1 rx1Var, zs7 zs7Var) {
        TLRPC.TL_forumTopic g;
        if (zs7Var.b != 0 && (g = rx1Var.getMessagesController().m4.g(-zs7Var.a, zs7Var.b)) != null) {
            if (zs7Var.a > 0) {
                if (zfe.w(rx1Var.getMessagesController().b2(Long.valueOf(zs7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new vh7(rx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                    rx1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                    rx1Var.getMessagesController().e5(-zs7Var.a, zs7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(-zs7Var.a));
            if (O0 == null) {
                return;
            }
            if (yg2.p0(O0)) {
                if (yg2.A(mfe.w0, O0, 24)) {
                    int i = g.read_inbox_max_id;
                    int i2 = g.read_outbox_max_id;
                    rx1Var.E4 = i;
                    rx1Var.F4 = i2;
                    rx1Var.G4 = Math.max(1, i);
                    rx1Var.w4 = dm3.n(g.from_id);
                    rx1Var.Ad();
                    rx1Var.Sd(false);
                    rx1Var.fd(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new vh7(rx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                rx1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
            }
            rx1Var.getMessagesController().e5(-zs7Var.a, zs7Var.b);
        }
    }

    public static void b(vh7 vh7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = vh7Var.k;
        int i = vh7Var.K1;
        if (vh7.E0(message) <= 0 && (g = kq7.w1(i).m4.g(-vh7.E0(vh7Var.k), vh7.i2(i, vh7Var.k, true, false))) != null) {
            Drawable drawable = vh7Var.j2[0];
            if (drawable instanceof gx4) {
                ((gx4) drawable).b(g.icon_color);
            }
        }
    }

    public static ix4 c(Context context, float f, int i, boolean z) {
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

    public static kr2 d(int i, String str) {
        String str2;
        gx4 gx4Var = new gx4(i);
        pf6 pf6Var = new pf6(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        pf6Var.a(str2);
        kr2 kr2Var = new kr2(gx4Var, pf6Var, 0, 0);
        kr2Var.x = true;
        return kr2Var;
    }

    public static kr2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != vh7.i2(((vh7) arrayList.get(i)).K1, ((vh7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static rx1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
            rx1 rx1Var = new rx1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (g = eVar.getMessagesController().m4.g(j, tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new vh7(eVar.getCurrentAccount(), message, false, false));
                rx1Var.cc(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    rx1Var.k8 = i;
                }
                return rx1Var;
            }
            return null;
        }
        return null;
    }

    public static String h(int i, long j) {
        return i(i, kq7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (yg2.p0(chat)) {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                if (z) {
                    return str;
                }
                return qo6.a0(null, null, 2131747980, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return qo6.a0(null, null, 2131747980, str2);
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
                        color = ord.v0(null, ord.ld, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    ix4 c = c(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = an.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = an.M(14.0f);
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
                ao aoVar = new ao(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(aoVar, 0, 1, 33);
                aoVar.top = true;
                aoVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                kr2 e = e(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = e.a;
                }
                e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
                Drawable drawable = e.b;
                if (drawable instanceof pf6) {
                    ((pf6) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    hr2 hr2Var = new hr2(0, e);
                    hr2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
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

    public static boolean k(vh7 vh7Var) {
        if (vh7Var != null && (vh7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = dm3.n(tL_monoForumDialog.peer);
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
        rx1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, je0 je0Var, vg0 vg0Var) {
        TLObject tLObject;
        if (yg2.p0(chat)) {
            tLObject = kq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        je0Var.p(chat);
        vg0Var.g(tLObject, je0Var);
    }

    public static void o(int i, TLRPC.Chat chat, je0 je0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (yg2.p0(chat)) {
            chat2 = kq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        je0Var.p(chat);
        imageReceiver.T(chat2, je0Var, null);
    }

    public static void p(vg0 vg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, krd krdVar) {
        int i;
        ColorFilter m0;
        if (tL_forumTopic != null && vg0Var != null) {
            if (tL_forumTopic.id == 1) {
                vg0Var.setAnimatedEmojiDrawable(null);
                Context context = vg0Var.getContext();
                int i2 = ord.p8;
                ix4 c = c(context, 0.75f, ord.u0(i2, krdVar), z2);
                vg0Var.setImageDrawable(c);
                if (c != null) {
                    qsd.x(vg0Var, c, i2, krdVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                vg0Var.setImageDrawable(null);
                pn pnVar = vg0Var.e;
                if (pnVar == null || tL_forumTopic.icon_emoji_id != pnVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    pn pnVar2 = new pn(i, mfe.w0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        m0 = new PorterDuffColorFilter(ord.v0(null, ord.u8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        m0 = ord.m0(krdVar);
                    }
                    pnVar2.setColorFilter(m0);
                    vg0Var.setAnimatedEmojiDrawable(pnVar2);
                }
            } else {
                vg0Var.setAnimatedEmojiDrawable(null);
                vg0Var.setImageDrawable(e(tL_forumTopic));
            }
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof rx1) {
            rx1 rx1Var = (rx1) lastFragment;
            if ((-rx1Var.a()) == j && rx1Var.getMessagesController().O0(Long.valueOf(j)).forum && rx1Var.getParentLayout() != null) {
                if (((ActionBarLayout) rx1Var.getParentLayout()).i()) {
                    an.i3(new vr1(rx1Var, (byte) 10), 500L);
                } else {
                    u3e.U0(rx1Var);
                }
            }
        }
        if (lastFragment instanceof u3e) {
            u3e u3eVar = (u3e) lastFragment;
            long j2 = u3eVar.a;
            if ((-(-j2)) == j && !u3eVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                if (u3eVar.getParentLayout() != null && ((ActionBarLayout) u3eVar.getParentLayout()).i()) {
                    an.i3(new hx4(u3eVar, (byte) 0), 500L);
                    return;
                }
                u3eVar.L = true;
                rx1 rx1Var2 = new rx1(qz6.j(j2, "chat_id"));
                rx1Var2.Sa = true;
                u3eVar.presentFragment(rx1Var2);
            }
        }
    }
}
