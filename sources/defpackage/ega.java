package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class ega {
    public static void a(int i, long j, ev0 ev0Var) {
        s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
        t8d c2 = gg7.w1(i).c2(j);
        if (c2 == null) {
            gg7.w1(i).i3(b2, 0, true, new p71(ev0Var, i, b2, (byte) 5));
        } else {
            b(i, b2, c2, ev0Var);
        }
    }

    public static void b(final int i, final s8d s8dVar, final t8d t8dVar, final ev0 ev0Var) {
        if (t8dVar.bot_can_manage_emoji_status) {
            ev0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = pm.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        s8d f = zhf.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        dga dgaVar = new dga(f);
        int i2 = ave.F5;
        int v0 = ave.v0(null, i2, false);
        bf bfVar = alertDialog$Builder.a;
        bfVar.f0 = dgaVar;
        bfVar.g0 = v0;
        bfVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.X = pm.X2(rf6.a0(null, null, 2131753043, iif.r(s8dVar), iif.r(s8dVar)));
        alertDialog$Builder.j(rf6.M0(2131753045, null), new te() {
            @Override
            public final void q(bf bfVar2, int i3) {
                int i4 = i;
                boolean p = zhf.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                ev0 ev0Var2 = ev0Var;
                if (!p) {
                    new gq8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        ev0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                s8d s8dVar2 = s8dVar;
                ega.e(context, i4, s8dVar2.id);
                ?? tLMethod = new TLMethod();
                tLMethod.bot = gg7.w1(i4).u1(s8dVar2);
                tLMethod.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new z78(zArr4, ev0Var2, t8dVar, (byte) 17));
            }
        });
        alertDialog$Builder.g(rf6.M0(2131753044, null), null);
        bf bfVar2 = alertDialog$Builder.a;
        bfVar2.show();
        bfVar2.setOnDismissListener(new v03(zArr2, zArr, context, i, s8dVar, ev0Var));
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
        return zo6.y("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final s8d s8dVar, long j, final int i2, final ev0 ev0Var) {
        TLRPC.Document e = en.e(i, j);
        if (e != null) {
            g(i, s8dVar, e, i2, new xfa(ev0Var, e, (byte) 0));
        } else {
            en.g(i).b(j, new bn() {
                @Override
                public final void a(TLRPC.Document document) {
                    pm.h3(new o01(i, s8dVar, document, i2, ev0Var));
                }
            });
        }
    }

    public static void g(int i, s8d s8dVar, TLRPC.Document document, int i2, yjf yjfVar) {
        SpannableStringBuilder X2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            yjfVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = pm.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        s8d f = zhf.h(i).f();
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
                sb.append(rf6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(rf6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(rf6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            X2 = pm.X2(rf6.a0(null, null, 2131753040, iif.r(s8dVar), sb));
        } else {
            X2 = pm.X2(rf6.a0(null, null, 2131753041, iif.r(s8dVar)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        dga dgaVar = new dga(f, document);
        int i6 = ave.F5;
        int v0 = ave.v0(null, i6, false);
        bf bfVar = alertDialog$Builder.a;
        bfVar.f0 = dgaVar;
        bfVar.g0 = v0;
        bfVar.h0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.X = X2;
        alertDialog$Builder.j(rf6.M0(2131753046, null), new ko0(i, zArr2, document, i2, zArr, yjfVar));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        bf bfVar2 = alertDialog$Builder.a;
        bfVar2.show();
        bfVar2.setOnDismissListener(new vg(zArr2, zArr, yjfVar, (byte) 7));
    }
}
