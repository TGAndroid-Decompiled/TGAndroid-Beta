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
public abstract class ps4 {
    public static final int a = 0;

    public static void a(zv1 zv1Var, dn7 dn7Var) {
        TLRPC.TL_forumTopic g;
        if (dn7Var.b != 0 && (g = zv1Var.getMessagesController().j4.g(-dn7Var.a, dn7Var.b)) != null) {
            if (dn7Var.a > 0) {
                if (moc.w(zv1Var.getMessagesController().Z1(Long.valueOf(dn7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new fc7(zv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                    zv1Var.Qb(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                    zv1Var.getMessagesController().a5(-dn7Var.a, dn7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-dn7Var.a));
            if (M0 == null) {
                return;
            }
            if (bf2.p0(M0)) {
                if (bf2.A(znc.t0, M0, 24)) {
                    int i = g.read_inbox_max_id;
                    int i2 = g.read_outbox_max_id;
                    zv1Var.B4 = i;
                    zv1Var.C4 = i2;
                    zv1Var.D4 = Math.max(1, i);
                    zv1Var.t4 = qi3.n(g.from_id);
                    zv1Var.md();
                    zv1Var.Ed(false);
                    zv1Var.Sc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new fc7(zv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                zv1Var.Qb(arrayList2, M0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
            }
            zv1Var.getMessagesController().a5(-dn7Var.a, dn7Var.b);
        }
    }

    public static void b(fc7 fc7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = fc7Var.k;
        int i = fc7Var.K1;
        if (fc7.E0(message) <= 0 && (g = pk7.u1(i).j4.g(-fc7.E0(fc7Var.k), fc7.f2(i, fc7Var.k, true, false))) != null) {
            Drawable drawable = fc7Var.j2[0];
            if (drawable instanceof ms4) {
                ((ms4) drawable).b(g.icon_color);
            }
        }
    }

    public static os4 c(Context context, float f, int i, boolean z) {
        int i2;
        if (context == null) {
            return null;
        }
        ?? drawable = new Drawable();
        Resources resources = context.getResources();
        if (z) {
            i2 = 2131232159;
        } else {
            i2 = 2131232158;
        }
        drawable.a = resources.getDrawable(i2).mutate();
        drawable.b = f;
        drawable.a(i);
        return drawable;
    }

    public static jp2 d(int i, String str) {
        String str2;
        ms4 ms4Var = new ms4(i);
        w96 w96Var = new w96(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        w96Var.a(str2);
        jp2 jp2Var = new jp2(ms4Var, w96Var, 0, 0);
        jp2Var.x = true;
        return jp2Var;
    }

    public static jp2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != fc7.f2(((fc7) arrayList.get(i)).K1, ((fc7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static zv1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic g;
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
            zv1 zv1Var = new zv1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (g = eVar.getMessagesController().j4.g(j, tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new fc7(eVar.getCurrentAccount(), message, false, false));
                zv1Var.Qb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    zv1Var.g8 = i;
                }
                return zv1Var;
            }
            return null;
        }
        return null;
    }

    public static String h(int i, long j) {
        return i(i, pk7.u1(i).M0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (bf2.p0(chat)) {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return wi6.a0(null, null, 2131748008, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return wi6.a0(null, null, 2131748008, str2);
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
                        color = p0c.v0(null, p0c.ld, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    os4 c = c(context, 1.0f, color, false);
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
                bn bnVar = new bn(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(bnVar, 0, 1, 33);
                bnVar.top = true;
                bnVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                jp2 e = e(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = e.a;
                }
                e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
                Drawable drawable = e.b;
                if (drawable instanceof w96) {
                    ((w96) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    gp2 gp2Var = new gp2(0, e);
                    gp2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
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

    public static boolean k(fc7 fc7Var) {
        if (fc7Var != null && (fc7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = qi3.n(tL_monoForumDialog.peer);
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
        zv1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, ad0 ad0Var, mf0 mf0Var) {
        TLObject tLObject;
        if (bf2.p0(chat)) {
            tLObject = pk7.u1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            chat = tLObject;
        }
        ad0Var.p(chat);
        mf0Var.g(tLObject, ad0Var);
    }

    public static void o(int i, TLRPC.Chat chat, ad0 ad0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat chat2;
        if (bf2.p0(chat)) {
            chat2 = pk7.u1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        ad0Var.p(chat);
        imageReceiver.S(chat2, ad0Var, null);
    }

    public static void p(mf0 mf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, k0c k0cVar) {
        int i;
        ColorFilter m0;
        if (tL_forumTopic != null && mf0Var != null) {
            if (tL_forumTopic.id == 1) {
                mf0Var.setAnimatedEmojiDrawable(null);
                Context context = mf0Var.getContext();
                int i2 = p0c.p8;
                os4 c = c(context, 0.75f, p0c.u0(i2, k0cVar), z2);
                mf0Var.setImageDrawable(c);
                if (c != null) {
                    r1c.x(mf0Var, c, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                mf0Var.setImageDrawable(null);
                qm qmVar = mf0Var.e;
                if (qmVar == null || tL_forumTopic.icon_emoji_id != qmVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    qm qmVar2 = new qm(i, znc.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        m0 = new PorterDuffColorFilter(p0c.v0(null, p0c.u8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        m0 = p0c.m0(k0cVar);
                    }
                    qmVar2.setColorFilter(m0);
                    mf0Var.setAnimatedEmojiDrawable(qmVar2);
                }
            } else {
                mf0Var.setAnimatedEmojiDrawable(null);
                mf0Var.setImageDrawable(e(tL_forumTopic));
            }
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof zv1) {
            zv1 zv1Var = (zv1) lastFragment;
            if ((-zv1Var.a()) == j && zv1Var.getMessagesController().M0(Long.valueOf(j)).forum && zv1Var.getParentLayout() != null) {
                if (((ActionBarLayout) zv1Var.getParentLayout()).h()) {
                    bm.h3(new eq1(zv1Var, (byte) 10), 500L);
                } else {
                    scc.N0(zv1Var);
                }
            }
        }
        if (lastFragment instanceof scc) {
            scc sccVar = (scc) lastFragment;
            long j2 = sccVar.a;
            if ((-(-j2)) == j && !sccVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (sccVar.getParentLayout() != null && ((ActionBarLayout) sccVar.getParentLayout()).h()) {
                    bm.h3(new ns4(sccVar, (byte) 0), 500L);
                    return;
                }
                sccVar.I = true;
                zv1 zv1Var2 = new zv1(j47.k(j2, "chat_id"));
                zv1Var2.Na = true;
                sccVar.presentFragment(zv1Var2);
            }
        }
    }
}
