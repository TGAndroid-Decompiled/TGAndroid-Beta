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
public abstract class ms4 {
    public static final int a = 0;

    public static void a(gw1 gw1Var, vl7 vl7Var) {
        TLRPC.TL_forumTopic f;
        if (vl7Var.b != 0 && (f = gw1Var.getMessagesController().j4.f(-vl7Var.a, vl7Var.b)) != null) {
            if (vl7Var.a > 0) {
                if (klc.w(gw1Var.getMessagesController().X1(Long.valueOf(vl7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new xa7(gw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                    gw1Var.Nb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                    gw1Var.getMessagesController().Y4(-vl7Var.a, vl7Var.b);
                    return;
                }
                return;
            }
            TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-vl7Var.a));
            if (M0 == null) {
                return;
            }
            if (bf2.p0(M0)) {
                if (bf2.A(wkc.t0, M0, 24)) {
                    int i = f.read_inbox_max_id;
                    int i2 = f.read_outbox_max_id;
                    gw1Var.A4 = i;
                    gw1Var.B4 = i2;
                    gw1Var.C4 = Math.max(1, i);
                    gw1Var.s4 = ri3.n(f.from_id);
                    gw1Var.id();
                    gw1Var.Ad(false);
                    gw1Var.Oc(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new xa7(gw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                gw1Var.Nb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
            }
            gw1Var.getMessagesController().Y4(-vl7Var.a, vl7Var.b);
        }
    }

    public static void b(xa7 xa7Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = xa7Var.k;
        int i = xa7Var.K1;
        if (xa7.B0(message) <= 0 && (f = ij7.s1(i).j4.f(-xa7.B0(xa7Var.k), xa7.c2(i, xa7Var.k, true, false))) != null) {
            Drawable drawable = xa7Var.i2[0];
            if (drawable instanceof js4) {
                ((js4) drawable).b(f.icon_color);
            }
        }
    }

    public static ls4 c(Context context, float f, int i, boolean z) {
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

    public static lp2 d(int i, String str) {
        String str2;
        js4 js4Var = new js4(i);
        f96 f96Var = new f96(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        f96Var.a(str2);
        lp2 lp2Var = new lp2(js4Var, f96Var, 0, 0);
        lp2Var.x = true;
        return lp2Var;
    }

    public static lp2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != xa7.c2(((xa7) arrayList.get(i)).K1, ((xa7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static gw1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
            gw1 gw1Var = new gw1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (f = eVar.getMessagesController().j4.f(j, tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new xa7(eVar.getCurrentAccount(), message, false, false));
                gw1Var.Nb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    gw1Var.e8 = i;
                }
                return gw1Var;
            }
            return null;
        }
        return null;
    }

    public static String h(int i, long j) {
        return i(i, ij7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (bf2.p0(chat)) {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                if (z) {
                    return str;
                }
                return fi6.a0(null, null, 2131748057, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            if (z) {
                return str2;
            }
            return fi6.a0(null, null, 2131748057, str2);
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
                        color = vxb.v0(null, vxb.ld, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    ls4 c = c(context, 1.0f, color, false);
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
                lp2 e = e(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = e.a;
                }
                e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
                Drawable drawable = e.b;
                if (drawable instanceof f96) {
                    ((f96) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    ip2 ip2Var = new ip2(0, e);
                    ip2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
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

    public static boolean k(xa7 xa7Var) {
        if (xa7Var != null && (xa7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate)) {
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
                long n = ri3.n(tL_monoForumDialog.peer);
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
        gw1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, ad0 ad0Var, mf0 mf0Var) {
        TLObject tLObject;
        if (bf2.p0(chat)) {
            tLObject = ij7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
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
            chat2 = ij7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
        } else {
            chat2 = null;
        }
        if (chat2 != null) {
            chat = chat2;
        }
        ad0Var.p(chat);
        imageReceiver.U(chat2, ad0Var, null);
    }

    public static void p(mf0 mf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, rxb rxbVar) {
        int i;
        ColorFilter l0;
        if (tL_forumTopic != null && mf0Var != null) {
            if (tL_forumTopic.id == 1) {
                mf0Var.setAnimatedEmojiDrawable(null);
                Context context = mf0Var.getContext();
                int i2 = vxb.p8;
                ls4 c = c(context, 0.75f, vxb.u0(i2, rxbVar), z2);
                mf0Var.setImageDrawable(c);
                if (c != null) {
                    xyb.x(mf0Var, c, i2, rxbVar, PorterDuff.Mode.MULTIPLY);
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
                    qm qmVar2 = new qm(i, wkc.t0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        l0 = new PorterDuffColorFilter(vxb.v0(null, vxb.u8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        l0 = vxb.l0(rxbVar);
                    }
                    qmVar2.setColorFilter(l0);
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
        if (lastFragment instanceof gw1) {
            gw1 gw1Var = (gw1) lastFragment;
            if ((-gw1Var.a()) == j && gw1Var.getMessagesController().M0(Long.valueOf(j)).forum && gw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) gw1Var.getParentLayout()).h()) {
                    bm.g3(new iq1(gw1Var, (byte) 9), 500L);
                } else {
                    s9c.N0(gw1Var);
                }
            }
        }
        if (lastFragment instanceof s9c) {
            s9c s9cVar = (s9c) lastFragment;
            long j2 = s9cVar.a;
            if ((-(-j2)) == j && !s9cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                if (s9cVar.getParentLayout() != null && ((ActionBarLayout) s9cVar.getParentLayout()).h()) {
                    bm.g3(new ks4(s9cVar, (byte) 0), 500L);
                    return;
                }
                s9cVar.I = true;
                gw1 gw1Var2 = new gw1(a37.k(j2, "chat_id"));
                gw1Var2.La = true;
                s9cVar.presentFragment(gw1Var2);
            }
        }
    }
}
