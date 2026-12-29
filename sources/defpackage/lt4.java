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
public abstract class lt4 {
    public static final int a = 0;

    public static void a(yv1 yv1Var, bn7 bn7Var) {
        TLRPC.TL_forumTopic g;
        if (bn7Var.b != 0 && (g = yv1Var.getMessagesController().m4.g(-bn7Var.a, bn7Var.b)) != null) {
            if (bn7Var.a > 0) {
                if (faf.w(yv1Var.getMessagesController().b2(Long.valueOf(bn7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new dc7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                    yv1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                    yv1Var.getMessagesController().c5(-bn7Var.a, bn7Var.b);
                    return;
                }
                return;
            }
            bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-bn7Var.a));
            if (O0 == null) {
                return;
            }
            if (qe2.p0(O0)) {
                if (qe2.A(t9f.w0, O0, 24)) {
                    int i = g.read_inbox_max_id;
                    int i2 = g.read_outbox_max_id;
                    yv1Var.E4 = i;
                    yv1Var.F4 = i2;
                    yv1Var.G4 = Math.max(1, i);
                    yv1Var.w4 = gj3.n(g.from_id);
                    yv1Var.Cd();
                    yv1Var.Ud(false);
                    yv1Var.hd(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new dc7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                yv1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
            }
            yv1Var.getMessagesController().c5(-bn7Var.a, bn7Var.b);
        }
    }

    public static void b(dc7 dc7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = dc7Var.k;
        int i = dc7Var.K1;
        if (dc7.E0(message) <= 0 && (g = mk7.w1(i).m4.g(-dc7.E0(dc7Var.k), dc7.j2(i, dc7Var.k, true, false))) != null) {
            Drawable drawable = dc7Var.j2[0];
            if (drawable instanceof it4) {
                ((it4) drawable).b(g.icon_color);
            }
        }
    }

    public static kt4 c(Context context, float f, int i, boolean z) {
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

    public static wo2 d(int i, String str) {
        String str2;
        it4 it4Var = new it4(i);
        r96 r96Var = new r96(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        r96Var.a(str2);
        wo2 wo2Var = new wo2(it4Var, r96Var, 0, 0);
        wo2Var.x = true;
        return wo2Var;
    }

    public static wo2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != dc7.j2(((dc7) arrayList.get(i)).K1, ((dc7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static yv1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic g;
        if (eVar != null && tL_forumTopic != null) {
            bxb O0 = eVar.getMessagesController().O0(Long.valueOf(j));
            bundle.putLong("chat_id", j);
            if (i != 0) {
                bundle.putInt("message_id", i);
            } else if (tL_forumTopic.read_inbox_max_id == 0) {
                bundle.putInt("message_id", tL_forumTopic.id);
            }
            bundle.putInt("unread_count", tL_forumTopic.unread_count);
            bundle.putBoolean("historyPreloaded", false);
            yv1 yv1Var = new yv1(bundle);
            TLRPC.Message message = tL_forumTopic.topicStartMessage;
            if (message == null && (g = eVar.getMessagesController().m4.g(j, tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new dc7(eVar.getCurrentAccount(), message, false, false));
                yv1Var.cc(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                if (i != 0) {
                    yv1Var.k8 = i;
                }
                return yv1Var;
            }
            return null;
        }
        return null;
    }

    public static String h(int i, long j) {
        return i(i, mk7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, bxb bxbVar, boolean z) {
        if (qe2.p0(bxbVar)) {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                if (z) {
                    return str;
                }
                return fj6.a0(null, null, 2131747947, str);
            }
        } else if (bxbVar != null && bxbVar.linked_monoforum_id != 0) {
            String str2 = bxbVar.title;
            if (z) {
                return str2;
            }
            return fj6.a0(null, null, 2131747947, str2);
        }
        if (bxbVar == null) {
            return null;
        }
        return bxbVar.title;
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
                        color = yle.v0(null, yle.ld, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    kt4 c = c(context, 1.0f, color, false);
                    if (textPaint == null) {
                        textSize = nm.M(14.0f);
                    } else {
                        textSize = (int) textPaint.getTextSize();
                    }
                    if (textPaint == null) {
                        textSize2 = nm.M(14.0f);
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
                nn nnVar = new nn(j, 0.95f, fontMetricsInt);
                spannableStringBuilder.setSpan(nnVar, 0, 1, 33);
                nnVar.top = true;
                nnVar.cacheType = 13;
            } else {
                spannableStringBuilder.append((CharSequence) " ");
                wo2 e = e(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = e.a;
                }
                e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
                Drawable drawable = e.b;
                if (drawable instanceof r96) {
                    ((r96) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    to2 to2Var = new to2(0, e);
                    to2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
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

    public static boolean k(dc7 dc7Var) {
        if (dc7Var != null && (dc7Var.k.action instanceof qhc)) {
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
            roc rocVar = (roc) obj;
            if (rocVar instanceof soc) {
                soc socVar = (soc) rocVar;
                long n = gj3.n(socVar.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = socVar.top_message;
                tL_forumTopic.read_inbox_max_id = socVar.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = socVar.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = socVar.unread_reactions_count;
                tL_forumTopic.unread_count = socVar.unread_count;
                tL_forumTopic.draft = socVar.draft;
                tL_forumTopic.notify_settings = new TLObject();
                tL_forumTopic.from_id = socVar.peer;
                tL_forumTopic.nopaid_messages_exception = socVar.nopaid_messages_exception;
                arrayList2.add(tL_forumTopic);
            }
        }
        return arrayList2;
    }

    public static void m(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        yv1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, bxb bxbVar, sd0 sd0Var, cg0 cg0Var) {
        TLObject tLObject;
        if (qe2.p0(bxbVar)) {
            tLObject = mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            bxbVar = tLObject;
        }
        sd0Var.o(bxbVar);
        cg0Var.g(tLObject, sd0Var);
    }

    public static void o(int i, bxb bxbVar, sd0 sd0Var, ImageReceiver imageReceiver) {
        bxb bxbVar2;
        if (qe2.p0(bxbVar)) {
            bxbVar2 = mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id));
        } else {
            bxbVar2 = null;
        }
        if (bxbVar2 != null) {
            bxbVar = bxbVar2;
        }
        sd0Var.o(bxbVar);
        imageReceiver.S(bxbVar2, sd0Var, null);
    }

    public static void p(cg0 cg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, ule uleVar) {
        int i;
        ColorFilter m0;
        if (tL_forumTopic != null && cg0Var != null) {
            if (tL_forumTopic.id == 1) {
                cg0Var.setAnimatedEmojiDrawable(null);
                Context context = cg0Var.getContext();
                int i2 = yle.p8;
                kt4 c = c(context, 0.75f, yle.u0(i2, uleVar), z2);
                cg0Var.setImageDrawable(c);
                if (c != null) {
                    ane.x(cg0Var, c, i2, uleVar, PorterDuff.Mode.MULTIPLY);
                }
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                cg0Var.setImageDrawable(null);
                cn cnVar = cg0Var.e;
                if (cnVar == null || tL_forumTopic.icon_emoji_id != cnVar.h()) {
                    if (z2) {
                        i = 11;
                    } else {
                        i = 10;
                    }
                    cn cnVar2 = new cn(i, t9f.w0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        m0 = new PorterDuffColorFilter(yle.v0(null, yle.u8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        m0 = yle.m0(uleVar);
                    }
                    cnVar2.setColorFilter(m0);
                    cg0Var.setAnimatedEmojiDrawable(cnVar2);
                }
            } else {
                cg0Var.setAnimatedEmojiDrawable(null);
                cg0Var.setImageDrawable(e(tL_forumTopic));
            }
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof yv1) {
            yv1 yv1Var = (yv1) lastFragment;
            if ((-yv1Var.a()) == j && yv1Var.getMessagesController().O0(Long.valueOf(j)).forum && yv1Var.getParentLayout() != null) {
                if (((ActionBarLayout) yv1Var.getParentLayout()).i()) {
                    nm.i3(new mq1(yv1Var, (byte) 10), 500L);
                } else {
                    xxe.U0(yv1Var);
                }
            }
        }
        if (lastFragment instanceof xxe) {
            xxe xxeVar = (xxe) lastFragment;
            long j2 = xxeVar.a;
            if ((-(-j2)) == j && !xxeVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                if (xxeVar.getParentLayout() != null && ((ActionBarLayout) xxeVar.getParentLayout()).i()) {
                    nm.i3(new jt4(xxeVar, (byte) 0), 500L);
                    return;
                }
                xxeVar.L = true;
                yv1 yv1Var2 = new yv1(zt6.k(j2, "chat_id"));
                yv1Var2.Sa = true;
                xxeVar.presentFragment(yv1Var2);
            }
        }
    }
}
