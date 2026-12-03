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
public abstract class aia {
    public static void a(int i, long j, wu0 wu0Var) {
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = yg7.s1(i).Y1(j);
        if (Y1 == null) {
            yg7.s1(i).e3(X1, 0, true, new g71(wu0Var, i, X1, (byte) 5));
        } else {
            b(i, X1, Y1, wu0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final wu0 wu0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            wu0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = ol.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = xgc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        zha zhaVar = new zha(f);
        int i2 = wtb.L5;
        int w0 = wtb.w0(null, i2, false);
        pd pdVar = alertDialog$Builder.a;
        pdVar.c0 = zhaVar;
        pdVar.d0 = w0;
        pdVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = ol.T2(of6.a0(null, null, 2131753073, lhc.r(user), lhc.r(user)));
        alertDialog$Builder.j(of6.M0(2131753075, null), new md() {
            @Override
            public final void n(pd pdVar2, int i3) {
                int i4 = i;
                boolean p = xgc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                wu0 wu0Var2 = wu0Var;
                if (!p) {
                    new cq8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        wu0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                aia.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = yg7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new ss8(zArr4, wu0Var2, userFull));
            }
        });
        alertDialog$Builder.g(of6.M0(2131753074, null), null);
        pd pdVar2 = alertDialog$Builder.a;
        pdVar2.show();
        pdVar2.setOnDismissListener(new k23(zArr2, zArr, context, i, user, wu0Var));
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
        return my6.v("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final wu0 wu0Var) {
        TLRPC.Document e = dm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new tha(wu0Var, e, (byte) 1));
        } else {
            dm.g(i).b(j, new am() {
                @Override
                public final void a(TLRPC.Document document) {
                    ol.d3(new f01(i, user, document, i2, wu0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, pic picVar) {
        SpannableStringBuilder T2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            picVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = ol.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = xgc.h(i).f();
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
                sb.append(of6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(of6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(of6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            T2 = ol.T2(of6.a0(null, null, 2131753070, lhc.r(user), sb));
        } else {
            T2 = ol.T2(of6.a0(null, null, 2131753071, lhc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        zha zhaVar = new zha(f, document);
        int i6 = wtb.L5;
        int w0 = wtb.w0(null, i6, false);
        pd pdVar = alertDialog$Builder.a;
        pdVar.c0 = zhaVar;
        pdVar.d0 = w0;
        pdVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = T2;
        alertDialog$Builder.j(of6.M0(2131753076, null), new nn0(i, zArr2, document, i2, zArr, picVar));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        pd pdVar2 = alertDialog$Builder.a;
        pdVar2.show();
        pdVar2.setOnDismissListener(new kf(zArr2, zArr, picVar, (byte) 8));
    }
}
