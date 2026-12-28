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
public abstract class kt4 {
    public static final int a = 0;

    public static void a(yv1 yv1Var, wl7 wl7Var) {
        TLRPC.TL_forumTopic g;
        if (wl7Var.b != 0 && (g = yv1Var.getMessagesController().m4.g(-wl7Var.a, wl7Var.b)) != null) {
            if (wl7Var.a > 0) {
                if (n6f.w(yv1Var.getMessagesController().b2(Long.valueOf(wl7Var.a)))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new xa7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                    yv1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                    yv1Var.getMessagesController().e5(-wl7Var.a, wl7Var.b);
                    return;
                }
                return;
            }
            tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-wl7Var.a));
            if (O0 == null) {
                return;
            }
            if (pe2.p0(O0)) {
                if (pe2.A(b6f.w0, O0, 24)) {
                    int i = g.read_inbox_max_id;
                    int i2 = g.read_outbox_max_id;
                    yv1Var.E4 = i;
                    yv1Var.F4 = i2;
                    yv1Var.G4 = Math.max(1, i);
                    yv1Var.w4 = fj3.n(g.from_id);
                    yv1Var.Ad();
                    yv1Var.Sd(false);
                    yv1Var.fd(false);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new xa7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                yv1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
            }
            yv1Var.getMessagesController().e5(-wl7Var.a, wl7Var.b);
        }
    }

    public static void b(xa7 xa7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = xa7Var.k;
        int i = xa7Var.K1;
        if (xa7.E0(message) <= 0 && (g = gj7.w1(i).m4.g(-xa7.E0(xa7Var.k), xa7.j2(i, xa7Var.k, true, false))) != null) {
            Drawable drawable = xa7Var.j2[0];
            if (drawable instanceof ht4) {
                ((ht4) drawable).b(g.icon_color);
            }
        }
    }

    public static jt4 c(Context context, float f, int i, boolean z) {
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

    public static vo2 d(int i, String str) {
        String str2;
        ht4 ht4Var = new ht4(i);
        n96 n96Var = new n96(1, null);
        String trim = str.trim();
        if (trim.length() >= 1) {
            str2 = trim.substring(0, 1).toUpperCase();
        } else {
            str2 = "";
        }
        n96Var.a(str2);
        vo2 vo2Var = new vo2(ht4Var, n96Var, 0, 0);
        vo2Var.x = true;
        return vo2Var;
    }

    public static vo2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != xa7.j2(((xa7) arrayList.get(i)).K1, ((xa7) arrayList.get(i)).k, true, false)) {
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
            tub O0 = eVar.getMessagesController().O0(Long.valueOf(j));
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
                arrayList.add(new xa7(eVar.getCurrentAccount(), message, false, false));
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
        return i(i, gj7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, tub tubVar, boolean z) {
        if (pe2.p0(tubVar)) {
            tub O0 = gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                if (z) {
                    return str;
                }
                return ki6.a0(null, null, 2131747980, str);
            }
        } else if (tubVar != null && tubVar.linked_monoforum_id != 0) {
            String str2 = tubVar.title;
            if (z) {
                return str2;
            }
            return ki6.a0(null, null, 2131747980, str2);
        }
        if (tubVar == null) {
            return null;
        }
        return tubVar.title;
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
                        color = aje.v0(null, aje.ld, false);
                    } else {
                        color = textPaint.getColor();
                    }
                    jt4 c = c(context, 1.0f, color, false);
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
                vo2 e = e(tL_forumTopic);
                if (drawableArr != null) {
                    drawableArr[0] = e.a;
                }
                e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
                Drawable drawable = e.b;
                if (drawable instanceof n96) {
                    ((n96) drawable).i = 0.7f;
                }
                if (textPaint != null) {
                    so2 so2Var = new so2(0, e);
                    so2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                    spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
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
        if (xa7Var != null && (xa7Var.k.action instanceof yec)) {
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
            zlc zlcVar = (zlc) obj;
            if (zlcVar instanceof amc) {
                amc amcVar = (amc) zlcVar;
                long n = fj3.n(amcVar.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = amcVar.top_message;
                tL_forumTopic.read_inbox_max_id = amcVar.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = amcVar.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = amcVar.unread_reactions_count;
                tL_forumTopic.unread_count = amcVar.unread_count;
                tL_forumTopic.draft = amcVar.draft;
                tL_forumTopic.notify_settings = new TLObject();
                tL_forumTopic.from_id = amcVar.peer;
                tL_forumTopic.nopaid_messages_exception = amcVar.nopaid_messages_exception;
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

    public static void n(int i, tub tubVar, sd0 sd0Var, cg0 cg0Var) {
        TLObject tLObject;
        if (pe2.p0(tubVar)) {
            tLObject = gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id));
        } else {
            tLObject = null;
        }
        if (tLObject != null) {
            tubVar = tLObject;
        }
        sd0Var.o(tubVar);
        cg0Var.g(tLObject, sd0Var);
    }

    public static void o(int i, tub tubVar, sd0 sd0Var, ImageReceiver imageReceiver) {
        tub tubVar2;
        if (pe2.p0(tubVar)) {
            tubVar2 = gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id));
        } else {
            tubVar2 = null;
        }
        if (tubVar2 != null) {
            tubVar = tubVar2;
        }
        sd0Var.o(tubVar);
        imageReceiver.S(tubVar2, sd0Var, null);
    }

    public static void p(cg0 cg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, wie wieVar) {
        int i;
        ColorFilter m0;
        if (tL_forumTopic != null && cg0Var != null) {
            if (tL_forumTopic.id == 1) {
                cg0Var.setAnimatedEmojiDrawable(null);
                Context context = cg0Var.getContext();
                int i2 = aje.p8;
                jt4 c = c(context, 0.75f, aje.u0(i2, wieVar), z2);
                cg0Var.setImageDrawable(c);
                if (c != null) {
                    cke.x(cg0Var, c, i2, wieVar, PorterDuff.Mode.MULTIPLY);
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
                    cn cnVar2 = new cn(i, b6f.w0, tL_forumTopic.icon_emoji_id);
                    if (z) {
                        m0 = new PorterDuffColorFilter(aje.v0(null, aje.u8, false), PorterDuff.Mode.SRC_IN);
                    } else {
                        m0 = aje.m0(wieVar);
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
                    nm.i3(new kq1(yv1Var, (byte) 10), 500L);
                } else {
                    uue.U0(yv1Var);
                }
            }
        }
        if (lastFragment instanceof uue) {
            uue uueVar = (uue) lastFragment;
            long j2 = uueVar.a;
            if ((-(-j2)) == j && !uueVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                if (uueVar.getParentLayout() != null && ((ActionBarLayout) uueVar.getParentLayout()).i()) {
                    nm.i3(new it4(uueVar, (byte) 0), 500L);
                    return;
                }
                uueVar.L = true;
                yv1 yv1Var2 = new yv1(ss6.k(j2, "chat_id"));
                yv1Var2.Sa = true;
                uueVar.presentFragment(yv1Var2);
            }
        }
    }
}
