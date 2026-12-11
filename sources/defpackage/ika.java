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
public abstract class ika {
    public static void a(int i, long j, hv0 hv0Var) {
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = li7.s1(i).Y1(j);
        if (Y1 == null) {
            li7.s1(i).f3(X1, 0, true, new r71(hv0Var, i, X1, (byte) 4));
        } else {
            b(i, X1, Y1, hv0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final hv0 hv0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            hv0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = am.X(LaunchActivity.I1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = djc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        hka hkaVar = new hka(f);
        int i2 = jwb.L5;
        int x0 = jwb.x0(null, i2, false);
        ce ceVar = alertDialog$Builder.a;
        ceVar.c0 = hkaVar;
        ceVar.d0 = x0;
        ceVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = am.V2(jh6.a0(null, null, 2131753075, rjc.r(user), rjc.r(user)));
        alertDialog$Builder.j(jh6.M0(2131753077, null), new ud() {
            @Override
            public final void p(ce ceVar2, int i3) {
                int i4 = i;
                boolean p = djc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                hv0 hv0Var2 = hv0Var;
                if (!p) {
                    new os8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        hv0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                ika.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = li7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new fv8(zArr4, hv0Var2, userFull));
            }
        });
        alertDialog$Builder.g(jh6.M0(2131753076, null), null);
        ce ceVar2 = alertDialog$Builder.a;
        ceVar2.show();
        ceVar2.setOnDismissListener(new s23(zArr2, zArr, context, i, user, hv0Var));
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
        return xz6.v("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final hv0 hv0Var) {
        TLRPC.Document e = pm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new aka(hv0Var, e, (byte) 1));
        } else {
            pm.g(i).b(j, new mm() {
                @Override
                public final void a(TLRPC.Document document) {
                    am.f3(new q01(i, user, document, i2, hv0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, xkc xkcVar) {
        SpannableStringBuilder V2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            xkcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = am.X(LaunchActivity.I1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = djc.h(i).f();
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
                sb.append(jh6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(jh6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(jh6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            V2 = am.V2(jh6.a0(null, null, 2131753072, rjc.r(user), sb));
        } else {
            V2 = am.V2(jh6.a0(null, null, 2131753073, rjc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        hka hkaVar = new hka(f, document);
        int i6 = jwb.L5;
        int x0 = jwb.x0(null, i6, false);
        ce ceVar = alertDialog$Builder.a;
        ceVar.c0 = hkaVar;
        ceVar.d0 = x0;
        ceVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = V2;
        alertDialog$Builder.j(jh6.M0(2131753078, null), new zn0(i, zArr2, document, i2, zArr, xkcVar));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        ce ceVar2 = alertDialog$Builder.a;
        ceVar2.show();
        ceVar2.setOnDismissListener(new wf(zArr2, zArr, xkcVar, (byte) 7));
    }
}
