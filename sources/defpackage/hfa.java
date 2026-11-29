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
public abstract class hfa {
    public static void a(int i, long j, yu0 yu0Var) {
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
        TLRPC.UserFull Z1 = ye7.t1(i).Z1(j);
        if (Z1 == null) {
            ye7.t1(i).g3(Y1, 0, true, new i71(yu0Var, i, Y1, (byte) 4));
        } else {
            b(i, Y1, Z1, yu0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final yu0 yu0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            yu0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context W = hm.W(LaunchActivity.H1);
        if (W == null) {
            W = a.b;
        }
        final Context context = W;
        TLRPC.User f = aec.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        gfa gfaVar = new gfa(f);
        int i2 = brb.L5;
        int w0 = brb.w0(null, i2, false);
        ie ieVar = alertDialog$Builder.a;
        ieVar.c0 = gfaVar;
        ieVar.d0 = w0;
        ieVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = hm.S2(nd6.a0(null, null, 2131753049, nec.r(user), nec.r(user)));
        alertDialog$Builder.j(nd6.M0(2131753051, null), new fe() {
            @Override
            public final void v(ie ieVar2, int i3) {
                int i4 = i;
                boolean p = aec.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                yu0 yu0Var2 = yu0Var;
                if (!p) {
                    new jn8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        yu0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                hfa.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = ye7.t1(i4).r1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new dq8(zArr4, yu0Var2, userFull, (byte) 13));
            }
        });
        alertDialog$Builder.g(nd6.M0(2131753050, null), null);
        ie ieVar2 = alertDialog$Builder.a;
        ieVar2.show();
        ieVar2.setOnDismissListener(new t13(zArr2, zArr, context, i, user, yu0Var));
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
        return ow6.v("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final yu0 yu0Var) {
        TLRPC.Document e = wm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new afa(yu0Var, e, (byte) 1));
        } else {
            wm.g(i).b(j, new tm() {
                @Override
                public final void a(TLRPC.Document document) {
                    hm.c3(new h01(i, user, document, i2, yu0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, rfc rfcVar) {
        SpannableStringBuilder S2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            rfcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context W = hm.W(LaunchActivity.H1);
        if (W == null) {
            W = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = aec.h(i).f();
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
                sb.append(nd6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(nd6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(nd6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            S2 = hm.S2(nd6.a0(null, null, 2131753046, nec.r(user), sb));
        } else {
            S2 = hm.S2(nd6.a0(null, null, 2131753047, nec.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, W);
        gfa gfaVar = new gfa(f, document);
        int i6 = brb.L5;
        int w0 = brb.w0(null, i6, false);
        ie ieVar = alertDialog$Builder.a;
        ieVar.c0 = gfaVar;
        ieVar.d0 = w0;
        ieVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = S2;
        alertDialog$Builder.j(nd6.M0(2131753052, null), new qn0(i, zArr2, document, i2, zArr, rfcVar));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        ie ieVar2 = alertDialog$Builder.a;
        ieVar2.show();
        ieVar2.setOnDismissListener(new dg(zArr2, zArr, rfcVar, (byte) 8));
    }
}
