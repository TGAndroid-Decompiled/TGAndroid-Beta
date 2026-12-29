package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public abstract class ulf {
    public static long a;

    public static boolean a(ggc ggcVar) {
        plc plcVar = ggcVar.reason;
        if (!(plcVar instanceof qlc) && !(plcVar instanceof tlc)) {
            for (String str : mk7.w1(t9f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
                String[] split = str.split(" ");
                if (split.length >= 2) {
                    String str2 = split[0];
                    if (str2.equals(ggcVar.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final k2d k2dVar, final bxb bxbVar, final String str, final g8c g8cVar, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final j5 j5Var, boolean z5, boolean z6, boolean z7) {
        oe2 i1;
        dxb P0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        dxb P02;
        ukc ukcVar;
        if (activity != null) {
            if (k2dVar == null && bxbVar == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (bxbVar != null ? 200 : 2000)) {
                if (z5 && bxbVar != null && !z4 && (P02 = mk7.w1(j5Var.a).P0(bxbVar.id)) != null && (ukcVar = P02.groupcall_default_join_as) != null) {
                    z26.z0(activity, -bxbVar.id, j5Var, new vp1(str, activity, bxbVar, k2dVar, mk7.w1(j5Var.a).n1(dc7.G1(ukcVar)), z2, z3, eVar, j5Var));
                } else if (z5 && bxbVar != null) {
                    z26.A0(activity, -bxbVar.id, j5Var, eVar, !z4 ? 1 : 0, null, new nlf(z4, activity, j5Var, bxbVar, str, k2dVar, z2, z3, eVar));
                } else if (z6 && !z && (g8cVar instanceof q8c) && bxbVar != null && (tL_chatAdminRights = bxbVar.admin_rights) != null && tL_chatAdminRights.anonymous && (!qe2.T(bxbVar) || bxbVar.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fj6.M0(qe2.W(bxbVar) ? 2131742857 : 2131742716, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(qe2.W(bxbVar) ? 2131742887 : 2131742779, null);
                    alertDialog$Builder.j(fj6.M0(2131742852, null), new re() {
                        @Override
                        public final void u(ze zeVar2, int i) {
                            ulf.b(k2d.this, bxbVar, str, g8cVar, false, z2, z3, z4, activity, eVar, j5Var, false, false, false);
                        }
                    });
                    nu8.z(null, 2131752532, alertDialog$Builder, null);
                } else {
                    if (bxbVar != null && g8cVar != null && (P0 = mk7.w1(j5Var.a).P0(bxbVar.id)) != null) {
                        if (g8cVar instanceof q8c) {
                            ?? tLObject = new TLObject();
                            P0.groupcall_default_join_as = tLObject;
                            tLObject.user_id = g8cVar.user_id;
                        } else if (g8cVar instanceof m8c) {
                            ?? tLObject2 = new TLObject();
                            P0.groupcall_default_join_as = tLObject2;
                            tLObject2.chat_id = g8cVar.chat_id;
                        } else if (g8cVar instanceof i8c) {
                            ?? tLObject3 = new TLObject();
                            P0.groupcall_default_join_as = tLObject3;
                            tLObject3.channel_id = g8cVar.channel_id;
                        }
                        boolean z8 = P0 instanceof yxb;
                        int i = P0.flags;
                        if (z8) {
                            P0.flags = i | 32768;
                        } else {
                            P0.flags = i | 67108864;
                        }
                    }
                    if (bxbVar != null && !z4 && (i1 = mk7.w1(j5Var.a).i1(bxbVar.id, false, null)) != null && i1.k()) {
                        og5.O0((LaunchActivity) activity, j5Var, bxbVar, g8cVar, z, str);
                        return;
                    }
                    a = SystemClock.elapsedRealtime();
                    Intent intent = new Intent(activity, VoIPService.class);
                    if (k2dVar != null) {
                        intent.putExtra("user_id", k2dVar.id);
                    } else {
                        intent.putExtra("chat_id", bxbVar.id);
                        intent.putExtra("createGroupCall", z4);
                        intent.putExtra("hasFewPeers", z);
                        intent.putExtra("isRtmpStream", z7);
                        intent.putExtra("hash", str);
                        if (g8cVar != null) {
                            intent.putExtra("peerChannelId", g8cVar.channel_id);
                            intent.putExtra("peerChatId", g8cVar.chat_id);
                            intent.putExtra("peerUserId", g8cVar.user_id);
                            intent.putExtra("peerAccessHash", g8cVar.access_hash);
                        }
                    }
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", true);
                    intent.putExtra("video_call", z2);
                    intent.putExtra("can_video_call", z3);
                    intent.putExtra("account", t9f.w0);
                    try {
                        activity.startService(intent);
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
            }
        }
    }

    public static int c() {
        boolean z = bu3.q(0).N.f;
        boolean z2 = bu3.q(0).O.f;
        boolean z3 = bu3.q(0).P.f;
        if (z || z2 || z3) {
            if (z && !z2 && !z3) {
                return 3;
            }
            if (z && z2 && !z3) {
                return 1;
            }
            if (z && z2 && z3) {
                return 2;
            }
            if (z21.a) {
                ug4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
            }
        }
        return 0;
    }

    public static String d(String str) {
        Calendar calendar = Calendar.getInstance();
        return new File(a.b.getExternalFilesDir(null), String.format(Locale.US, "logs/%02d_%02d_%04d_%02d_%02d_%02d_%s.txt", Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), str)).getAbsolutePath();
    }

    public static String e(String str) {
        File file = new File(a.b.getCacheDir(), "voip_logs");
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean z = z21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(k2d k2dVar, bxb bxbVar, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        boolean z4;
        long j;
        j5 j5Var2;
        char c;
        long j2;
        String str2;
        int i;
        String str3;
        int i2;
        String str4;
        if (activity != null) {
            if (k2dVar != null || bxbVar != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (k2dVar != null) {
                        j = k2dVar.id;
                    } else {
                        j = -bxbVar.id;
                    }
                    long callerId = sharedInstance.getCallerId();
                    if (callerId == j) {
                        j5Var2 = j5Var;
                        if (sharedInstance.getAccount() == j5Var2.a) {
                            if (k2dVar == null && (activity instanceof LaunchActivity)) {
                                if (!TextUtils.isEmpty(str)) {
                                    sharedInstance.setGroupCallHash(str);
                                }
                                og5.O0((LaunchActivity) activity, j5.a(t9f.w0), null, null, false, null);
                                return;
                            }
                            Intent intent = new Intent(activity, LaunchActivity.class);
                            if (k2dVar != null) {
                                str4 = "voip";
                            } else {
                                str4 = "voip_chat";
                            }
                            activity.startActivity(intent.setAction(str4));
                            return;
                        }
                    } else {
                        j5Var2 = j5Var;
                    }
                    if (sharedInstance.isConference()) {
                        StringBuilder sb = new StringBuilder();
                        c = 1;
                        if (sharedInstance.groupCall != null) {
                            int account = sharedInstance.getAccount();
                            int i3 = 0;
                            int i4 = 0;
                            j2 = 0;
                            while (i3 < sharedInstance.groupCall.d.m()) {
                                int i5 = i3;
                                long n = gj3.n(((u3c) sharedInstance.groupCall.d.n(i3)).peer);
                                if (n != t9f.h(account).e()) {
                                    i4++;
                                    if (sb.length() > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(gj3.r(account, n));
                                    if (i4 >= 2) {
                                        break;
                                    }
                                }
                                i3 = i5 + 1;
                            }
                            if (i4 < sharedInstance.groupCall.d.m() - 1) {
                                sb.append(fj6.G((sharedInstance.groupCall.d.m() - 1) - i4, "AndOther", new Object[0]));
                            }
                        } else {
                            j2 = 0;
                        }
                        if (j > j2) {
                            i = 2131742677;
                        } else {
                            i = 2131742676;
                        }
                        str2 = sb.toString();
                    } else {
                        c = 1;
                        j2 = 0;
                        if (callerId > 0) {
                            k2d user = sharedInstance.getUser();
                            str2 = jx2.m(0, user.first_name, user.last_name);
                            if (j > 0) {
                                i = 2131742683;
                            } else {
                                i = 2131742682;
                            }
                        } else {
                            str2 = sharedInstance.getChat().title;
                            if (j > 0) {
                                i = 2131742679;
                            } else {
                                i = 2131742680;
                            }
                        }
                    }
                    if (k2dVar != null) {
                        str3 = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                    } else {
                        str3 = bxbVar.title;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    if (callerId < j2) {
                        i2 = 2131742678;
                    } else {
                        i2 = 2131742681;
                    }
                    String M0 = fj6.M0(i2, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    Object[] objArr = new Object[2];
                    objArr[0] = str2;
                    objArr[c] = str3;
                    zeVar.X = nm.X2(fj6.a0(null, null, i, objArr));
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new nlf(k2dVar, bxbVar, str, z, z2, z3, activity, eVar, j5Var2));
                    nu8.z(null, 2131752532, alertDialog$Builder, null);
                } else if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    if (bool != null) {
                        z4 = bool.booleanValue();
                    } else {
                        z4 = true;
                    }
                    b(k2dVar, bxbVar, str, null, false, z, z2, z3, activity, eVar, j5Var, z4, true, false);
                }
            }
        }
    }

    public static void g(Activity activity, int i, y6c y6cVar, boolean z, r3c r3cVar, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new da5(activity, i, y6cVar, z, r3cVar, hashSet));
            return;
        }
        a = SystemClock.elapsedRealtime();
        Intent intent = new Intent(activity, VoIPService.class);
        intent.putExtra("chat_id", 0L);
        int i2 = 0;
        intent.putExtra("createGroupCall", false);
        intent.putExtra("hasFewPeers", false);
        intent.putExtra("isRtmpStream", false);
        intent.putExtra("hash", (String) null);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", true);
        intent.putExtra("video_call", false);
        SerializedData serializedData = new SerializedData(y6cVar.getObjectSize());
        y6cVar.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (r3cVar != null) {
            SerializedData serializedData2 = new SerializedData(r3cVar.getObjectSize());
            r3cVar.serializeToStream(serializedData2);
            intent.putExtra("joinConferenceCall", serializedData2.toByteArray());
        }
        if (hashSet != null) {
            long[] jArr = new long[hashSet.size()];
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jArr[i2] = ((Long) it.next()).longValue();
                i2++;
            }
            intent.putExtra("inviteUsers", jArr);
        }
        intent.putExtra("account", i);
        intent.putExtra("video_call", z);
        intent.putExtra("can_video_call", true);
        try {
            activity.startService(intent);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z;
        int i2;
        int i3;
        if (i == 102) {
            z = true;
        } else {
            z = false;
        }
        if (activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") && (!z || activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        if (z) {
            i2 = 2131742694;
        } else {
            i2 = 2131742693;
        }
        SpannableStringBuilder X2 = nm.X2(fj6.M0(i2, null));
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        alertDialog$Builder.j(fj6.M0(2131745018, null), new hg(activity, (byte) 4));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        zeVar.setOnDismissListener(new dg(runnable, (byte) 3));
        if (z) {
            i3 = 2131624137;
        } else {
            i3 = 2131624141;
        }
        int i4 = yle.F5;
        alertDialog$Builder.l(i3, 72, yle.v0(null, i4, false), null);
        alertDialog$Builder.m(i4, null);
        alertDialog$Builder.o();
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = mk7.g1();
        LinearLayout m = sh4.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        ane.X(textView, yle.d5, null);
        m.addView(textView, euh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final tie tieVar = new tie(activity);
        tieVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        tieVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                tie tieVar2 = tieVar;
                SharedPreferences sharedPreferences = g1;
                switch (b) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        tieVar2.setChecked(z2);
                        return;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        tieVar2.setChecked(z4);
                        return;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        tieVar2.setChecked(z6);
                        return;
                }
            }
        });
        m.addView(tieVar);
        if (z21.a) {
            final tie tieVar2 = new tie(activity);
            tieVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            tieVar2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    tie tieVar22 = tieVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tieVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tieVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tieVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(tieVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final tie tieVar3 = new tie(activity);
            tieVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            tieVar3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    tie tieVar22 = tieVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tieVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tieVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tieVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(tieVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = fj6.M0(2131751568, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(Activity activity, ggc ggcVar) {
        for (String str : mk7.w1(t9f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
            String[] split = str.split(" ");
            if (split.length >= 2) {
                String str2 = split[0];
                if (str2.equals(ggcVar.call_id + "")) {
                    try {
                        k(activity, null, ggcVar.video, ggcVar.call_id, Long.parseLong(split[1]), t9f.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void k(final Activity activity, zff zffVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = z21.a;
        File file2 = new File(a.b.getExternalFilesDir(null), "logs");
        String[] list = file2.list();
        if (list != null) {
            for (String str4 : list) {
                if (str4.endsWith("voip" + j + ".txt")) {
                    file = new File(file2, str4);
                    break;
                }
            }
        }
        File file3 = new File(a.b.getCacheDir(), "voip_logs");
        if (!file3.exists()) {
            file3.mkdirs();
        }
        file = new File(file3, j + ".log");
        final File file4 = file;
        final int[] iArr = {0};
        int i2 = 1;
        LinearLayout m = sh4.m(activity, 1);
        int M = nm.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        ane.X(textView, yle.d5, null);
        y69.p(textView, 17, null, 2131742666);
        m.addView(textView);
        final ?? view = new View(activity);
        view.c = new Paint();
        view.d = (byte) 5;
        view.e = 0;
        view.a = BitmapFactory.decodeResource(view.getResources(), 2131231467).extractAlpha();
        view.b = BitmapFactory.decodeResource(view.getResources(), 2131231466).extractAlpha();
        m.addView((View) view, euh.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        z20 z20Var = new z20((byte) 17);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        int i3 = 0;
        while (i3 < 9) {
            if (strArr[i3] != null) {
                oi2 oi2Var = new oi2(activity, i2);
                oi2Var.setClipToPadding(false);
                oi2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = fj6.M0(2131745947, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = fj6.M0(2131745946, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = fj6.M0(2131745952, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = fj6.M0(2131745950, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = fj6.M0(2131745951, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = fj6.M0(2131745954, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = fj6.M0(2131745949, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = fj6.M0(2131745948, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = fj6.M0(2131745953, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                oi2Var.e(str3, null, false, false, false);
                oi2Var.setOnClickListener(z20Var);
                oi2Var.setTag(strArr[i3]);
                linearLayout.addView(oi2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, euh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(fj6.M0(2131742817, null));
        editTextBoldCursor.setInputType(147457);
        ane.X(editTextBoldCursor, yle.d5, null);
        ane.D(editTextBoldCursor, yle.n5, null);
        editTextBoldCursor.setBackground(null);
        ane.F(editTextBoldCursor, yle.o5, yle.p5, yle.k7, null);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, euh.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final oi2 oi2Var2 = new oi2(activity, 1);
        hge hgeVar = new hge(zArr, oi2Var2, (byte) 18);
        oi2Var2.e(fj6.M0(2131752547, null), null, true, false, false);
        oi2Var2.setClipToPadding(false);
        oi2Var2.setOnClickListener(hgeVar);
        m.addView(oi2Var2, euh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        nu8.y(textView2, yle.l5, null, null, 2131752546);
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setOnClickListener(hgeVar);
        m.addView(textView2);
        oi2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = fj6.M0(2131752557, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131745163, null), new xha((byte) 7));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new jk8(zffVar, (byte) 17));
        final ze zeVar = alertDialog$Builder.a;
        if (z21.a && file4.exists()) {
            wkf wkfVar = new wkf(activity, file4, (byte) 1);
            zeVar.v0 = "Send log";
            zeVar.w0 = wkfVar;
        }
        zeVar.show();
        zeVar.getWindow().setSoftInputMode(3);
        final View d = zeVar.d(-1);
        d.setEnabled(false);
        view.setOnRatingChangeListener(new eo0(d));
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                oi2 oi2Var3;
                qj0 qj0Var = qj0.this;
                int rating = qj0Var.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                ze zeVar2 = zeVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        qj0Var.setVisibility(8);
                        textView.setVisibility(8);
                        zeVar2.setTitle(fj6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            oi2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(fj6.M0(2131745163, null).toUpperCase());
                        return;
                    }
                }
                int i4 = t9f.w0;
                ?? tLMethod = new TLMethod();
                tLMethod.rating = qj0Var.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    if (((oi2) linearLayout2.getChildAt(i5)).b()) {
                        arrayList.add("#" + oi2Var3.getTag());
                    }
                }
                if (tLMethod.rating < 5) {
                    tLMethod.comment = editTextBoldCursor2.getText().toString();
                } else {
                    tLMethod.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    tLMethod.comment += " " + TextUtils.join(" ", arrayList);
                }
                ?? tLObject = new TLObject();
                tLMethod.peer = tLObject;
                tLObject.access_hash = j2;
                tLObject.id = j;
                tLMethod.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new av(i4, zArr2, file5, (sbe) tLMethod, arrayList, activity));
                zeVar2.dismiss();
            }
        });
    }

    public static void l(bxb bxbVar, String str, boolean z, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        boolean z2;
        int i;
        int i2;
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(t9f.w0).getConnectionState() != 3) {
            if (Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            if (z2) {
                i = 2131742686;
            } else {
                i = 2131742684;
            }
            String M0 = fj6.M0(i, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (z2) {
                i2 = 2131742765;
            } else {
                i2 = 2131742766;
            }
            zeVar.X = fj6.M0(i2, null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            if (z2) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(fj6.M0(2131742685, null), new rlf(activity, intent, (byte) 0));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        f(null, bxbVar, str, false, false, z, bool, activity, eVar, j5Var);
    }

    public static void m(defpackage.k2d r10, boolean r11, boolean r12, android.app.Activity r13, defpackage.l2d r14, defpackage.j5 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulf.m(k2d, boolean, boolean, android.app.Activity, l2d, j5):void");
    }
}
