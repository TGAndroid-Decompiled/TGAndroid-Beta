package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class mua {
    public static void a(int i, long j, tw0 tw0Var) {
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
        TLRPC.UserFull c2 = cq7.w1(i).c2(j);
        if (c2 == null) {
            cq7.w1(i).k3(b2, 0, true, new j91(tw0Var, i, b2, (byte) 5));
        } else {
            b(i, b2, c2, tw0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final tw0 tw0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            tw0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = cn.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = yuc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        lua luaVar = new lua(f);
        int i2 = d7c.F5;
        int v0 = d7c.v0(null, i2, false);
        ef efVar = alertDialog$Builder.a;
        efVar.f0 = luaVar;
        efVar.g0 = v0;
        efVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.X = cn.W2(uo6.a0(null, null, 2131753043, lvc.r(user), lvc.r(user)));
        alertDialog$Builder.j(uo6.M0(2131753045, null), new we() {
            @Override
            public final void y(ef efVar2, int i3) {
                int i4 = i;
                boolean p = yuc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                tw0 tw0Var2 = tw0Var;
                if (!p) {
                    new a19(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        tw0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                mua.e(context, i4, user2.id);
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = cq7.w1(i4).u1(user2);
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new q39(zArr4, tw0Var2, userFull));
            }
        });
        alertDialog$Builder.g(uo6.M0(2131753044, null), null);
        ef efVar2 = alertDialog$Builder.a;
        efVar2.show();
        efVar2.setOnDismissListener(new k53(zArr2, zArr, context, i, user, tw0Var));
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
        return jz6.x("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final tw0 tw0Var) {
        TLRPC.Document e = rn.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new fua(tw0Var, e, (byte) 1));
        } else {
            rn.g(i).b(j, new on() {
                @Override
                public final void a(TLRPC.Document document) {
                    cn.g3(new e21(i, user, document, i2, tw0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, cxc cxcVar) {
        SpannableStringBuilder W2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            cxcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = cn.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = yuc.h(i).f();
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
                sb.append(uo6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(uo6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(uo6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            W2 = cn.W2(uo6.a0(null, null, 2131753040, lvc.r(user), sb));
        } else {
            W2 = cn.W2(uo6.a0(null, null, 2131753041, lvc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        lua luaVar = new lua(f, document);
        int i6 = d7c.F5;
        int v0 = d7c.v0(null, i6, false);
        ef efVar = alertDialog$Builder.a;
        efVar.f0 = luaVar;
        efVar.g0 = v0;
        efVar.h0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.X = W2;
        alertDialog$Builder.j(uo6.M0(2131753046, null), new pp0(i, zArr2, document, i2, zArr, cxcVar));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        ef efVar2 = alertDialog$Builder.a;
        efVar2.show();
        efVar2.setOnDismissListener(new yg(zArr2, zArr, cxcVar, (byte) 7));
    }
}
