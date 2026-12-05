package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class ija {
    public static void a(int i, long j, xu0 xu0Var) {
        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = kh7.s1(i).Y1(j);
        if (Y1 == null) {
            kh7.s1(i).f3(X1, 0, true, new h71(xu0Var, i, X1, (byte) 5));
        } else {
            b(i, X1, Y1, xu0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final xu0 xu0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            xu0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = pl.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = nic.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        hja hjaVar = new hja(f);
        int i2 = lvb.L5;
        int w0 = lvb.w0(null, i2, false);
        qd qdVar = alertDialog$Builder.a;
        qdVar.c0 = hjaVar;
        qdVar.d0 = w0;
        qdVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = pl.U2(ag6.a0(null, null, 2131753073, bjc.r(user), bjc.r(user)));
        alertDialog$Builder.j(ag6.M0(2131753075, null), new nd() {
            @Override
            public final void n(qd qdVar2, int i3) {
                int i4 = i;
                boolean p = nic.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                xu0 xu0Var2 = xu0Var;
                if (!p) {
                    new mr8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        xu0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                ija.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = kh7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new du8(zArr4, xu0Var2, userFull));
            }
        });
        alertDialog$Builder.g(ag6.M0(2131753074, null), null);
        qd qdVar2 = alertDialog$Builder.a;
        qdVar2.show();
        qdVar2.setOnDismissListener(new k23(zArr2, zArr, context, i, user, xu0Var));
    }

    public static void c() {
        Context context = a.b;
        if (context != null) {
            for (int i = 0; i < 4; i++) {
                context.getSharedPreferences("botemojistatus_" + i, 0).edit().clear().apply();
            }
        }
    }

    public static boolean d(Activity activity, int i, long j) {
        if (activity == null) {
            return false;
        }
        return wx6.w("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final xu0 xu0Var) {
        TLRPC.Document e = em.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new bja(xu0Var, e, (byte) 1));
        } else {
            em.g(i).b(j, new bm() {
                @Override
                public final void a(TLRPC.Document document) {
                    pl.e3(new g01(i, user, document, i2, xu0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, fkc fkcVar) {
        SpannableStringBuilder U2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            fkcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = pl.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = nic.h(i).f();
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        if (i2 > 0) {
            int i3 = i2 / 86400;
            int i4 = i2 - (86400 * i3);
            int i5 = i4 / 3600;
            int round = Math.round((i4 - (i5 * 3600)) / 60.0f);
            StringBuilder sb = new StringBuilder();
            if (i3 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(ag6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(ag6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(ag6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            U2 = pl.U2(ag6.a0(null, null, 2131753070, bjc.r(user), sb));
        } else {
            U2 = pl.U2(ag6.a0(null, null, 2131753071, bjc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        hja hjaVar = new hja(f, document);
        int i6 = lvb.L5;
        int w0 = lvb.w0(null, i6, false);
        qd qdVar = alertDialog$Builder.a;
        qdVar.c0 = hjaVar;
        qdVar.d0 = w0;
        qdVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = U2;
        alertDialog$Builder.j(ag6.M0(2131753076, null), new on0(i, zArr2, document, i2, zArr, fkcVar));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        qd qdVar2 = alertDialog$Builder.a;
        qdVar2.show();
        qdVar2.setOnDismissListener(new lf(zArr2, zArr, fkcVar, (byte) 8));
    }
}
