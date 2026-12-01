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
public abstract class mha {
    public static void a(int i, long j, ku0 ku0Var) {
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = fg7.s1(i).Y1(j);
        if (Y1 == null) {
            fg7.s1(i).f3(X1, 0, true, new u61(ku0Var, i, X1, (byte) 5));
        } else {
            b(i, X1, Y1, ku0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final ku0 ku0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            ku0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = gl.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = dgc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        lha lhaVar = new lha(f);
        int i2 = etb.L5;
        int w0 = etb.w0(null, i2, false);
        hd hdVar = alertDialog$Builder.a;
        hdVar.c0 = lhaVar;
        hdVar.d0 = w0;
        hdVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = gl.T2(ue6.a0(null, null, 2131753073, rgc.r(user), rgc.r(user)));
        alertDialog$Builder.j(ue6.M0(2131753075, null), new ed() {
            @Override
            public final void r(hd hdVar2, int i3) {
                int i4 = i;
                boolean p = dgc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                ku0 ku0Var2 = ku0Var;
                if (!p) {
                    new op8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        ku0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                mha.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = fg7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new es8(zArr4, ku0Var2, userFull));
            }
        });
        alertDialog$Builder.g(ue6.M0(2131753074, null), null);
        hd hdVar2 = alertDialog$Builder.a;
        hdVar2.show();
        hdVar2.setOnDismissListener(new r13(zArr2, zArr, context, i, user, ku0Var));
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
        return rw6.w("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final ku0 ku0Var) {
        TLRPC.Document e = vl.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new fha(ku0Var, e, (byte) 1));
        } else {
            vl.g(i).b(j, new sl() {
                @Override
                public final void a(TLRPC.Document document) {
                    gl.d3(new tz0(i, user, document, i2, ku0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, vhc vhcVar) {
        SpannableStringBuilder T2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            vhcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = gl.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = dgc.h(i).f();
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
                sb.append(ue6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(ue6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(ue6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            T2 = gl.T2(ue6.a0(null, null, 2131753070, rgc.r(user), sb));
        } else {
            T2 = gl.T2(ue6.a0(null, null, 2131753071, rgc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        lha lhaVar = new lha(f, document);
        int i6 = etb.L5;
        int w0 = etb.w0(null, i6, false);
        hd hdVar = alertDialog$Builder.a;
        hdVar.c0 = lhaVar;
        hdVar.d0 = w0;
        hdVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = T2;
        alertDialog$Builder.j(ue6.M0(2131753076, null), new bn0(i, zArr2, document, i2, zArr, vhcVar));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        hd hdVar2 = alertDialog$Builder.a;
        hdVar2.show();
        hdVar2.setOnDismissListener(new bf(zArr2, zArr, vhcVar, (byte) 8));
    }
}
