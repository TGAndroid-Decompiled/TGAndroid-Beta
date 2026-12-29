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
public abstract class pma {
    public static void a(int i, long j, pv0 pv0Var) {
        k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
        l2d c2 = mk7.w1(i).c2(j);
        if (c2 == null) {
            mk7.w1(i).i3(b2, 0, true, new b81(pv0Var, i, b2, (byte) 5));
        } else {
            b(i, b2, c2, pv0Var);
        }
    }

    public static void b(final int i, final k2d k2dVar, final l2d l2dVar, final pv0 pv0Var) {
        if (l2dVar.bot_can_manage_emoji_status) {
            pv0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = nm.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        k2d f = t9f.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        oma omaVar = new oma(f);
        int i2 = yle.F5;
        int v0 = yle.v0(null, i2, false);
        ze zeVar = alertDialog$Builder.a;
        zeVar.f0 = omaVar;
        zeVar.g0 = v0;
        zeVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131753043, faf.r(k2dVar), faf.r(k2dVar)));
        alertDialog$Builder.j(fj6.M0(2131753045, null), new re() {
            @Override
            public final void u(ze zeVar2, int i3) {
                int i4 = i;
                boolean p = t9f.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                pv0 pv0Var2 = pv0Var;
                if (!p) {
                    new dv8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        pv0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                k2d k2dVar2 = k2dVar;
                pma.e(context, i4, k2dVar2.id);
                ?? tLMethod = new TLMethod();
                tLMethod.bot = mk7.w1(i4).u1(k2dVar2);
                tLMethod.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new pc8(zArr4, pv0Var2, l2dVar, (byte) 17));
            }
        });
        alertDialog$Builder.g(fj6.M0(2131753044, null), null);
        ze zeVar2 = alertDialog$Builder.a;
        zeVar2.show();
        zeVar2.setOnDismissListener(new k23(zArr2, zArr, context, i, k2dVar, pv0Var));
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
        return zt6.y("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final k2d k2dVar, long j, final int i2, final pv0 pv0Var) {
        TLRPC.Document e = cn.e(i, j);
        if (e != null) {
            g(i, k2dVar, e, i2, new ima(pv0Var, e, (byte) 0));
        } else {
            cn.g(i).b(j, new zm() {
                @Override
                public final void a(TLRPC.Document document) {
                    nm.h3(new z01(i, k2dVar, document, i2, pv0Var));
                }
            });
        }
    }

    public static void g(int i, k2d k2dVar, TLRPC.Document document, int i2, ubf ubfVar) {
        SpannableStringBuilder X2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            ubfVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = nm.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        k2d f = t9f.h(i).f();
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
                sb.append(fj6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(fj6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(fj6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            X2 = nm.X2(fj6.a0(null, null, 2131753040, faf.r(k2dVar), sb));
        } else {
            X2 = nm.X2(fj6.a0(null, null, 2131753041, faf.r(k2dVar)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        oma omaVar = new oma(f, document);
        int i6 = yle.F5;
        int v0 = yle.v0(null, i6, false);
        ze zeVar = alertDialog$Builder.a;
        zeVar.f0 = omaVar;
        zeVar.g0 = v0;
        zeVar.h0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.X = X2;
        alertDialog$Builder.j(fj6.M0(2131753046, null), new qo0(i, zArr2, document, i2, zArr, ubfVar));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        ze zeVar2 = alertDialog$Builder.a;
        zeVar2.show();
        zeVar2.setOnDismissListener(new ug(zArr2, zArr, ubfVar, (byte) 7));
    }
}
