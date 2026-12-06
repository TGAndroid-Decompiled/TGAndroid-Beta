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
public abstract class tja {
    public static void a(int i, long j, cv0 cv0Var) {
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = qh7.s1(i).Y1(j);
        if (Y1 == null) {
            qh7.s1(i).f3(X1, 0, true, new m71(cv0Var, i, X1, (byte) 5));
        } else {
            b(i, X1, Y1, cv0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final cv0 cv0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            cv0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = ul.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = uic.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        sja sjaVar = new sja(f);
        int i2 = svb.L5;
        int x0 = svb.x0(null, i2, false);
        wd wdVar = alertDialog$Builder.a;
        wdVar.c0 = sjaVar;
        wdVar.d0 = x0;
        wdVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = ul.U2(fg6.a0(null, null, 2131753074, ijc.r(user), ijc.r(user)));
        alertDialog$Builder.j(fg6.M0(2131753076, null), new td() {
            @Override
            public final void r(wd wdVar2, int i3) {
                int i4 = i;
                boolean p = uic.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                cv0 cv0Var2 = cv0Var;
                if (!p) {
                    new tr8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        cv0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                tja.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = qh7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new ju8(zArr4, cv0Var2, userFull));
            }
        });
        alertDialog$Builder.g(fg6.M0(2131753075, null), null);
        wd wdVar2 = alertDialog$Builder.a;
        wdVar2.show();
        wdVar2.setOnDismissListener(new p23(zArr2, zArr, context, i, user, cv0Var));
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
        return ez6.v("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final cv0 cv0Var) {
        TLRPC.Document e = jm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new mja(cv0Var, e, (byte) 1));
        } else {
            jm.g(i).b(j, new gm() {
                @Override
                public final void a(TLRPC.Document document) {
                    ul.e3(new l01(i, user, document, i2, cv0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, mkc mkcVar) {
        SpannableStringBuilder U2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            mkcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = ul.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = uic.h(i).f();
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
                sb.append(fg6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(fg6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(fg6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            U2 = ul.U2(fg6.a0(null, null, 2131753071, ijc.r(user), sb));
        } else {
            U2 = ul.U2(fg6.a0(null, null, 2131753072, ijc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        sja sjaVar = new sja(f, document);
        int i6 = svb.L5;
        int x0 = svb.x0(null, i6, false);
        wd wdVar = alertDialog$Builder.a;
        wdVar.c0 = sjaVar;
        wdVar.d0 = x0;
        wdVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = U2;
        alertDialog$Builder.j(fg6.M0(2131753077, null), new tn0(i, zArr2, document, i2, zArr, mkcVar));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        wd wdVar2 = alertDialog$Builder.a;
        wdVar2.show();
        wdVar2.setOnDismissListener(new rf(zArr2, zArr, mkcVar, (byte) 7));
    }
}
