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
public abstract class oka {
    public static void a(int i, long j, hv0 hv0Var) {
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = xi7.s1(i).Y1(j);
        if (Y1 == null) {
            xi7.s1(i).f3(X1, 0, true, new r71(hv0Var, i, X1, (byte) 4));
        } else {
            b(i, X1, Y1, hv0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final hv0 hv0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            hv0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = bm.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = njc.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        nka nkaVar = new nka(f);
        int i2 = nwb.L5;
        int x0 = nwb.x0(null, i2, false);
        de deVar = alertDialog$Builder.a;
        deVar.c0 = nkaVar;
        deVar.d0 = x0;
        deVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.U = bm.V2(kh6.a0(null, null, 2131753074, bkc.r(user), bkc.r(user)));
        alertDialog$Builder.j(kh6.M0(2131753076, null), new vd() {
            @Override
            public final void m(de deVar2, int i3) {
                int i4 = i;
                boolean p = njc.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                hv0 hv0Var2 = hv0Var;
                if (!p) {
                    new ys8(new e(null), 12, false).show();
                    if (!zArr3[0] && !zArr4[0]) {
                        zArr4[0] = true;
                        hv0Var2.a(Boolean.TRUE, "cancelled");
                        return;
                    }
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                oka.e(context, i4, user2.id);
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = xi7.s1(i4).q1(user2);
                toggleuseremojistatuspermission.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(toggleuseremojistatuspermission, new ov8(zArr4, hv0Var2, userFull));
            }
        });
        alertDialog$Builder.g(kh6.M0(2131753075, null), null);
        de deVar2 = alertDialog$Builder.a;
        deVar2.show();
        deVar2.setOnDismissListener(new u23(zArr2, zArr, context, i, user, hv0Var));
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
        return j07.v("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("botemojistatus_" + i, 0).edit();
        edit.putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final hv0 hv0Var) {
        TLRPC.Document e = qm.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new hka(hv0Var, e, (byte) 1));
        } else {
            qm.g(i).b(j, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    bm.f3(new q01(i, user, document, i2, hv0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, glc glcVar) {
        SpannableStringBuilder V2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            glcVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = bm.X(LaunchActivity.H1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = njc.h(i).f();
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
                sb.append(kh6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i5 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(kh6.G(i5, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(kh6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            V2 = bm.V2(kh6.a0(null, null, 2131753071, bkc.r(user), sb));
        } else {
            V2 = bm.V2(kh6.a0(null, null, 2131753072, bkc.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        nka nkaVar = new nka(f, document);
        int i6 = nwb.L5;
        int x0 = nwb.x0(null, i6, false);
        de deVar = alertDialog$Builder.a;
        deVar.c0 = nkaVar;
        deVar.d0 = x0;
        deVar.e0 = -1;
        alertDialog$Builder.m(i6, null);
        alertDialog$Builder.a.U = V2;
        alertDialog$Builder.j(kh6.M0(2131753077, null), new yn0(i, zArr2, document, i2, zArr, glcVar));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        de deVar2 = alertDialog$Builder.a;
        deVar2.show();
        deVar2.setOnDismissListener(new xf(zArr2, zArr, glcVar, (byte) 7));
    }
}
