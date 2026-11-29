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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public abstract class aoc {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            for (String str : ye7.t1(aec.t0).X3.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
                String[] split = str.split(" ");
                if (split.length >= 2) {
                    String str2 = split[0];
                    if (str2.equals(tL_messageActionPhoneCall.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final TLRPC.User user, final TLRPC.Chat chat, final String str, final TLRPC.InputPeer inputPeer, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final k5 k5Var, boolean z5, boolean z6, boolean z7) {
        be2 h1;
        TLRPC.ChatFull O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull O02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? 200 : 2000)) {
                if (z5 && chat != null && !z4 && (O02 = ye7.t1(k5Var.a).O0(chat.id)) != null && (peer = O02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer k1 = ye7.t1(k5Var.a).k1(s67.B1(peer));
                    xx5.E0(activity, -chat.id, k5Var, new fh7() {
                        @Override
                        public final void A(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = k1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (!z8 && str2 != null) {
                                ync yncVar = new ync(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                                if (eVar2 != null) {
                                    eVar2.showDialog(yncVar);
                                    return;
                                }
                                return;
                            }
                            aoc.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                        }
                    });
                } else if (z5 && chat != null) {
                    xx5.F0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new tnc(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                } else if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!de2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = nd6.M0(de2.W(chat) ? 2131743067 : 2131742926, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(de2.W(chat) ? 2131743097 : 2131742989, null);
                    alertDialog$Builder.j(nd6.M0(2131743062, null), new fe() {
                        @Override
                        public final void v(ie ieVar2, int i) {
                            aoc.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    um8.y(null, 2131752538, alertDialog$Builder, null);
                } else {
                    if (chat != null && inputPeer != null && (O0 = ye7.t1(k5Var.a).O0(chat.id)) != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            O0.groupcall_default_join_as = tL_peerUser;
                            tL_peerUser.user_id = inputPeer.user_id;
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                            O0.groupcall_default_join_as = tL_peerChat;
                            tL_peerChat.chat_id = inputPeer.chat_id;
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                            O0.groupcall_default_join_as = tL_peerChannel;
                            tL_peerChannel.channel_id = inputPeer.channel_id;
                        }
                        boolean z8 = O0 instanceof TLRPC.TL_chatFull;
                        int i = O0.flags;
                        if (z8) {
                            O0.flags = i | 32768;
                        } else {
                            O0.flags = i | 67108864;
                        }
                    }
                    if (chat != null && !z4 && (h1 = ye7.t1(k5Var.a).h1(chat.id, false, null)) != null && h1.k()) {
                        db5.T0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
                        return;
                    }
                    a = SystemClock.elapsedRealtime();
                    Intent intent = new Intent(activity, VoIPService.class);
                    if (user != null) {
                        intent.putExtra("user_id", user.id);
                    } else {
                        intent.putExtra("chat_id", chat.id);
                        intent.putExtra("createGroupCall", z4);
                        intent.putExtra("hasFewPeers", z);
                        intent.putExtra("isRtmpStream", z7);
                        intent.putExtra("hash", str);
                        if (inputPeer != null) {
                            intent.putExtra("peerChannelId", inputPeer.channel_id);
                            intent.putExtra("peerChatId", inputPeer.chat_id);
                            intent.putExtra("peerUserId", inputPeer.user_id);
                            intent.putExtra("peerAccessHash", inputPeer.access_hash);
                        }
                    }
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", true);
                    intent.putExtra("video_call", z2);
                    intent.putExtra("can_video_call", z3);
                    intent.putExtra("account", aec.t0);
                    try {
                        activity.startService(intent);
                    } catch (Throwable th) {
                        fd4.g(th, true);
                    }
                }
            }
        }
    }

    public static int c() {
        boolean z = sr3.q(0).K.f;
        boolean z2 = sr3.q(0).L.f;
        boolean z3 = sr3.q(0).M.f;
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
            if (f21.a) {
                fd4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = f21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(TLRPC.User user, TLRPC.Chat chat, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        boolean z4;
        long j;
        k5 k5Var2;
        char c;
        long j2;
        String str2;
        int i;
        String str3;
        int i2;
        String str4;
        if (activity != null) {
            if (user != null || chat != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (user != null) {
                        j = user.id;
                    } else {
                        j = -chat.id;
                    }
                    long callerId = sharedInstance.getCallerId();
                    if (callerId == j) {
                        k5Var2 = k5Var;
                        if (sharedInstance.getAccount() == k5Var2.a) {
                            if (user == null && (activity instanceof LaunchActivity)) {
                                if (!TextUtils.isEmpty(str)) {
                                    sharedInstance.setGroupCallHash(str);
                                }
                                db5.T0((LaunchActivity) activity, k5.a(aec.t0), null, null, false, null);
                                return;
                            }
                            Intent intent = new Intent(activity, LaunchActivity.class);
                            if (user != null) {
                                str4 = "voip";
                            } else {
                                str4 = "voip_chat";
                            }
                            activity.startActivity(intent.setAction(str4));
                            return;
                        }
                    } else {
                        k5Var2 = k5Var;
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
                                long n = fh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i3)).peer);
                                if (n != aec.h(account).e()) {
                                    i4++;
                                    if (sb.length() > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fh3.r(account, n));
                                    if (i4 >= 2) {
                                        break;
                                    }
                                }
                                i3 = i5 + 1;
                            }
                            if (i4 < sharedInstance.groupCall.d.m() - 1) {
                                sb.append(nd6.G((sharedInstance.groupCall.d.m() - 1) - i4, "AndOther", new Object[0]));
                            }
                        } else {
                            j2 = 0;
                        }
                        if (j > j2) {
                            i = 2131742887;
                        } else {
                            i = 2131742886;
                        }
                        str2 = sb.toString();
                    } else {
                        c = 1;
                        j2 = 0;
                        if (callerId > 0) {
                            TLRPC.User user2 = sharedInstance.getUser();
                            str2 = rw2.m(0, user2.first_name, user2.last_name);
                            if (j > 0) {
                                i = 2131742893;
                            } else {
                                i = 2131742892;
                            }
                        } else {
                            str2 = sharedInstance.getChat().title;
                            if (j > 0) {
                                i = 2131742889;
                            } else {
                                i = 2131742890;
                            }
                        }
                    }
                    if (user != null) {
                        str3 = rw2.m(0, user.first_name, user.last_name);
                    } else {
                        str3 = chat.title;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    if (callerId < j2) {
                        i2 = 2131742888;
                    } else {
                        i2 = 2131742891;
                    }
                    String M0 = nd6.M0(i2, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    Object[] objArr = new Object[2];
                    objArr[0] = str2;
                    objArr[c] = str3;
                    ieVar.U = hm.S2(nd6.a0(null, null, i, objArr));
                    alertDialog$Builder.j(nd6.M0(2131747526, null), new tnc(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
                    um8.y(null, 2131752538, alertDialog$Builder, null);
                } else if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    if (bool != null) {
                        z4 = bool.booleanValue();
                    } else {
                        z4 = true;
                    }
                    b(user, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, z4, true, false);
                }
            }
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new j45(activity, i, inputGroupCall, z, groupCall, hashSet));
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
        SerializedData serializedData = new SerializedData(inputGroupCall.getObjectSize());
        inputGroupCall.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (groupCall != null) {
            SerializedData serializedData2 = new SerializedData(groupCall.getObjectSize());
            groupCall.serializeToStream(serializedData2);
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
            fd4.g(th, true);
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
            i2 = 2131742904;
        } else {
            i2 = 2131742903;
        }
        SpannableStringBuilder S2 = hm.S2(nd6.M0(i2, null));
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = S2;
        alertDialog$Builder.j(nd6.M0(2131745191, null), new pf(activity, (byte) 4));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        ieVar.setOnDismissListener(new ue(runnable, (byte) 3));
        if (z) {
            i3 = 2131624117;
        } else {
            i3 = 2131624121;
        }
        int i4 = brb.L5;
        alertDialog$Builder.l(i3, 72, brb.w0(null, i4, false), null);
        alertDialog$Builder.m(i4, null);
        alertDialog$Builder.o();
    }

    public static void i(Activity activity) {
        final SharedPreferences f1 = ye7.f1();
        LinearLayout m = ht2.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        asb.X(textView, brb.j5, null);
        m.addView(textView, dve.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final xnb xnbVar = new xnb(activity);
        xnbVar.f("Force TCP", f1.getBoolean("dbg_force_tcp_in_calls", false), false);
        xnbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                xnb xnbVar2 = xnbVar;
                SharedPreferences sharedPreferences = f1;
                switch (b) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        xnbVar2.setChecked(z2);
                        return;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        xnbVar2.setChecked(z4);
                        return;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        xnbVar2.setChecked(z6);
                        return;
                }
            }
        });
        m.addView(xnbVar);
        if (f21.a) {
            final xnb xnbVar2 = new xnb(activity);
            xnbVar2.f("Dump detailed stats", f1.getBoolean("dbg_dump_call_stats", false), false);
            xnbVar2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    xnb xnbVar22 = xnbVar2;
                    SharedPreferences sharedPreferences = f1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            xnbVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            xnbVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            xnbVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(xnbVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final xnb xnbVar3 = new xnb(activity);
            xnbVar3.f("Enable ConnectionService", f1.getBoolean("dbg_force_connection_service", false), false);
            xnbVar3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    xnb xnbVar22 = xnbVar3;
                    SharedPreferences sharedPreferences = f1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            xnbVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            xnbVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            xnbVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(xnbVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = nd6.M0(2131751578, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, l0c l0cVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = f21.a;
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
        LinearLayout m = ht2.m(activity, 1);
        int L = hm.L(16.0f);
        m.setPadding(L, L, L, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        asb.X(textView, brb.j5, null);
        mk9.q(textView, 17, null, 2131742876);
        m.addView(textView);
        final ?? view = new View(activity);
        view.c = new Paint();
        view.d = (byte) 5;
        view.e = 0;
        view.a = BitmapFactory.decodeResource(view.getResources(), 2131231462).extractAlpha();
        view.b = BitmapFactory.decodeResource(view.getResources(), 2131231461).extractAlpha();
        m.addView((View) view, dve.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        x10 x10Var = new x10((byte) 16);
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
                ai2 ai2Var = new ai2(activity, i2);
                ai2Var.setClipToPadding(false);
                ai2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = nd6.M0(2131746111, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = nd6.M0(2131746110, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = nd6.M0(2131746116, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = nd6.M0(2131746114, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = nd6.M0(2131746115, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = nd6.M0(2131746118, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = nd6.M0(2131746113, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = nd6.M0(2131746112, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = nd6.M0(2131746117, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                ai2Var.e(str3, null, false, false, false);
                ai2Var.setOnClickListener(x10Var);
                ai2Var.setTag(strArr[i3]);
                linearLayout.addView(ai2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, dve.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(nd6.M0(2131743027, null));
        editTextBoldCursor.setInputType(147457);
        asb.X(editTextBoldCursor, brb.j5, null);
        asb.D(editTextBoldCursor, brb.t5, null);
        editTextBoldCursor.setBackground(null);
        asb.F(editTextBoldCursor, brb.u5, brb.v5, brb.q7, null);
        editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, dve.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final ai2 ai2Var2 = new ai2(activity, 1);
        jmb jmbVar = new jmb((byte) 14, ai2Var2, zArr);
        ai2Var2.e(nd6.M0(2131752553, null), null, true, false, false);
        ai2Var2.setClipToPadding(false);
        ai2Var2.setOnClickListener(jmbVar);
        m.addView(ai2Var2, dve.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        um8.x(textView2, brb.r5, null, null, 2131752552);
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        textView2.setOnClickListener(jmbVar);
        m.addView(textView2);
        ai2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = nd6.M0(2131752563, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(nd6.M0(2131745336, null), new ou9((byte) 22));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.a.setOnDismissListener(new pn8(l0cVar, (byte) 15));
        final ie ieVar = alertDialog$Builder.a;
        if (f21.a && file4.exists()) {
            sz9 sz9Var = new sz9(activity, file4, (byte) 23);
            ieVar.s0 = "Send log";
            ieVar.t0 = sz9Var;
        }
        ieVar.show();
        ieVar.getWindow().setSoftInputMode(3);
        final View c = ieVar.c(-1);
        c.setEnabled(false);
        view.setOnRatingChangeListener(new en0(c));
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ai2 ai2Var3;
                ri0 ri0Var = ri0.this;
                int rating = ri0Var.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                ie ieVar2 = ieVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        ri0Var.setVisibility(8);
                        textView.setVisibility(8);
                        ieVar2.setTitle(nd6.M0(2131752554, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            ai2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) c).setText(nd6.M0(2131745336, null).toUpperCase());
                        return;
                    }
                }
                int i4 = aec.t0;
                TL_phone.setCallRating setcallrating = new TL_phone.setCallRating();
                setcallrating.rating = ri0Var.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    if (((ai2) linearLayout2.getChildAt(i5)).b()) {
                        arrayList.add("#" + ai2Var3.getTag());
                    }
                }
                if (setcallrating.rating < 5) {
                    setcallrating.comment = editTextBoldCursor2.getText().toString();
                } else {
                    setcallrating.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    setcallrating.comment += " " + TextUtils.join(" ", arrayList);
                }
                TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
                setcallrating.peer = tL_inputPhoneCall;
                tL_inputPhoneCall.access_hash = j2;
                tL_inputPhoneCall.id = j;
                setcallrating.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(setcallrating, new qu(i4, zArr2, file5, setcallrating, arrayList, activity));
                ieVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        for (String str : ye7.t1(aec.t0).X3.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
            String[] split = str.split(" ");
            if (split.length >= 2) {
                String str2 = split[0];
                if (str2.equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), aec.t0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void l(TLRPC.Chat chat, String str, boolean z, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        int i;
        int i2;
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(aec.t0).getConnectionState() != 3) {
            boolean z2 = false;
            if (Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0) {
                z2 = true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            if (z2) {
                i = 2131742896;
            } else {
                i = 2131742894;
            }
            String M0 = nd6.M0(i, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (z2) {
                i2 = 2131742975;
            } else {
                i2 = 2131742976;
            }
            ieVar.U = nd6.M0(i2, null);
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            if (z2) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(nd6.M0(2131742895, null), new xnc(activity, intent, (byte) 1));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
    }

    public static void m(org.telegram.tgnet.TLRPC.User r10, boolean r11, boolean r12, android.app.Activity r13, org.telegram.tgnet.TLRPC.UserFull r14, defpackage.k5 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aoc.m(org.telegram.tgnet.TLRPC$User, boolean, boolean, android.app.Activity, org.telegram.tgnet.TLRPC$UserFull, k5):void");
    }
}
