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
public abstract class qq4 {
    public static final int a = 0;

    public static void a(ov1 ov1Var, ui7 ui7Var) {
        TLRPC.TL_forumTopic f;
        if (ui7Var.b != 0 && (f = ov1Var.getMessagesController().h4.f(-ui7Var.a, ui7Var.b)) != null) {
            if (ui7Var.a > 0) {
                if (rgc.w(ov1Var.getMessagesController().X1(Long.valueOf(ui7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new z77(ov1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    ov1Var.Ob(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    ov1Var.getMessagesController().X4(-ui7Var.a, ui7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-ui7Var.a));
            if (M0 == null) {
                return;
            }
            if (ae2.p0(M0)) {
                if (ae2.A(dgc.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    ov1Var.A4 = i;
                    ov1Var.B4 = i2;
                    ov1Var.C4 = Math.max(1, i);
                    ov1Var.s4 = bh3.n(f.from_id);
                    ov1Var.gd();
                    ov1Var.yd(false);
                    ov1Var.Oc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new z77(ov1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                ov1Var.Ob(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            ov1Var.getMessagesController().X4(-ui7Var.a, ui7Var.b);
        }
    }

    public static void b(z77 z77Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = z77Var.k;
        int i = z77Var.K1;
        if (z77.B0(message) <= 0 && (f = fg7.s1(i).h4.f(-z77.B0(z77Var.k), z77.b2(i, z77Var.k, true, false))) != null) {
            Drawable drawable = z77Var.i2[0];
            if (drawable instanceof nq4) {
                ((nq4) drawable).b(f.icon_color);
            }
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, z77 z77Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i;
        int i2;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = z77Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return gl.H2(ue6.M0(2131743643, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long Z0 = z77Var.Z0();
                boolean D = bh3.D(Z0);
                int i3 = z77Var.K1;
                if (D) {
                    user = fg7.s1(i3).X1(Long.valueOf(Z0));
                    M0 = null;
                } else {
                    M0 = fg7.s1(i3).M0(Long.valueOf(-Z0));
                    user = null;
                }
                if (user != null) {
                    str = pw2.m(0, user.first_name, user.last_name);
                } else if (M0 != null) {
                    str = M0.title;
                } else {
                    str = null;
                }
                int i4 = tL_messageActionTopicEdit.flags;
                if ((i4 & 8) != 0) {
                    if (tL_messageActionTopicEdit.hidden) {
                        i2 = 2131743661;
                    } else {
                        i2 = 2131743647;
                    }
                    return gl.H2(ue6.M0(i2, null), str, "%s");
                } else if ((i4 & 4) != 0) {
                    if (tL_messageActionTopicEdit.closed) {
                        i = 2131743644;
                    } else {
                        i = 2131743639;
                    }
                    return gl.H2(gl.H2(ue6.M0(i, null), k(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                } else {
                    int i5 = i4 & 1;
                    int i6 = i4 & 2;
                    if (i5 != 0) {
                        if (i6 != 0) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                            tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                            tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                            return gl.H2(gl.H2(ue6.M0(2131743640, null), k(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                        }
                        return gl.H2(gl.H2(ue6.M0(2131743641, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                    } else if (i6 != 0) {
                        TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                        tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                        tL_forumTopic3.title = "";
                        return gl.H2(gl.H2(ue6.M0(2131743642, null), k(tL_forumTopic3, null, null), "%2$s"), str, "%1$s");
                    }
                }
            }
        }
        return null;
    }

    public static pq4 d(Context context, float f, int i, boolean z) {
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

    public static co2 e(int i, String str) {
        String str2;
        nq4 nq4Var = new nq4(i);
        u56 u56Var = new u56(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        u56Var.a(str2);
        co2 co2Var = new co2(nq4Var, u56Var, 0, 0);
        co2Var.x = true;
        return co2Var;
    }

    public static co2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != z77.b2(((z77) arrayList.get(i)).K1, ((z77) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static ov1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
            ov1 ov1Var = new ov1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().h4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new z77(eVar.getCurrentAccount(), message, false, false));
                ov1Var.Ob(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    ov1Var.e8 = i;
                }
                return ov1Var;
            }
            return null;
        }
        return null;
    }

    public static String i(int i, long j) {
        return j(i, fg7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (ae2.p0(chat)) {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return ue6.a0(null, null, 2131748089, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return ue6.a0(null, null, 2131748089, str2);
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
                        color = etb.w0(null, etb.rd, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    pq4 d = d(context, 1.0f, color, false);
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
                co2 f = f(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = f.a;
                }
                f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
                Drawable drawable = f.b;
                if (drawable instanceof u56) {
                    ((u56) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    zn2 zn2Var = new zn2(0, f);
                    zn2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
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

    public static boolean l(z77 z77Var) {
        if (z77Var != null && (z77Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = bh3.n(tL_monoForumDialog.peer);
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
        ov1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, bc0 bc0Var, ne0 ne0Var) {
        TLObject tLObject;
        if (ae2.p0(chat)) {
            tLObject = fg7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        bc0Var.p(chat);
        ne0Var.g(tLObject, bc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, bc0 bc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (ae2.p0(chat)) {
            chat2 = fg7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        bc0Var.p(chat);
        imageReceiver.U(chat2, bc0Var, null);
    }

    public static void q(ne0 ne0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, atb atbVar) {
        int i;
        ColorFilter n0;
        if (tL_forumTopic != null && ne0Var != null) {
            if (tL_forumTopic.id == 1) {
                ne0Var.setAnimatedEmojiDrawable(null);
                Context context = ne0Var.getContext();
                int i2 = etb.v8;
                pq4 d = d(context, 0.75f, etb.v0(i2, atbVar), z2);
                ne0Var.setImageDrawable(d);
                if (d != null) {
                    cub.x(ne0Var, d, i2, atbVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                ne0Var.setImageDrawable(null);
                vl vlVar = ne0Var.e;
                if (vlVar == null || tL_forumTopic.icon_emoji_id != vlVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    vl vlVar2 = new vl(i, dgc.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        n0 = new PorterDuffColorFilter(etb.w0(null, etb.A8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        n0 = etb.n0(atbVar);
                    }
                    vlVar2.setColorFilter(n0);
                    ne0Var.setAnimatedEmojiDrawable(vlVar2);
                }
            } else {
                ne0Var.setAnimatedEmojiDrawable(null);
                ne0Var.setImageDrawable(f(tL_forumTopic));
            }
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof ov1) {
            ov1 ov1Var = (ov1) lastFragment;
            if ((-ov1Var.a()) == j && ov1Var.getMessagesController().M0(Long.valueOf(j)).forum && ov1Var.getParentLayout() != null) {
                if (((ActionBarLayout) ov1Var.getParentLayout()).h()) {
                    gl.e3(new np1(ov1Var, (byte) 8), 500L);
                } else {
                    y4c.M0(ov1Var);
                }
            }
        }
        if (lastFragment instanceof y4c) {
            y4c y4cVar = (y4c) lastFragment;
            long j2 = y4cVar.a;
            if ((-(-j2)) == j && !y4cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (y4cVar.getParentLayout() != null && ((ActionBarLayout) y4cVar.getParentLayout()).h()) {
                    gl.e3(new oq4(y4cVar, (byte) 0), 500L);
                    return;
                }
                y4cVar.I = true;
                ov1 ov1Var2 = new ov1(rw6.k(j2, "chat_id"));
                ov1Var2.Ia = true;
                y4cVar.presentFragment(ov1Var2);
            }
        }
    }
}
