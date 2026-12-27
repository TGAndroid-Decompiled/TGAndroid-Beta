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
public abstract class lre {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            for (String str : kq7.w1(mfe.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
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
        wg2 i1;
        TLRPC.ChatFull P0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull P02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? 200 : 2000)) {
                if (z5 && chat != null && !z4 && (P02 = kq7.w1(k5Var.a).P0(chat.id)) != null && (peer = P02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer n1 = kq7.w1(k5Var.a).n1(vh7.F1(peer));
                    v86.z0(activity, -chat.id, k5Var, new rs7() {
                        @Override
                        public final void p(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = n1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (!z8 && str2 != null) {
                                jre jreVar = new jre(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                                if (eVar2 != null) {
                                    eVar2.showDialog(jreVar);
                                    return;
                                }
                                return;
                            }
                            lre.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                        }
                    });
                } else if (z5 && chat != null) {
                    v86.A0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new dre(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                } else if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!yg2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = qo6.M0(yg2.W(chat) ? 2131742892 : 2131742751, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(yg2.W(chat) ? 2131742922 : 2131742814, null);
                    alertDialog$Builder.j(qo6.M0(2131742887, null), new ve() {
                        @Override
                        public final void o(df dfVar2, int i) {
                            lre.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    g19.z(null, 2131752532, alertDialog$Builder, null);
                } else {
                    if (chat != null && inputPeer != null && (P0 = kq7.w1(k5Var.a).P0(chat.id)) != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            P0.groupcall_default_join_as = tL_peerUser;
                            tL_peerUser.user_id = inputPeer.user_id;
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                            P0.groupcall_default_join_as = tL_peerChat;
                            tL_peerChat.chat_id = inputPeer.chat_id;
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                            P0.groupcall_default_join_as = tL_peerChannel;
                            tL_peerChannel.channel_id = inputPeer.channel_id;
                        }
                        boolean z8 = P0 instanceof TLRPC.TL_chatFull;
                        int i = P0.flags;
                        if (z8) {
                            P0.flags = i | 32768;
                        } else {
                            P0.flags = i | 67108864;
                        }
                    }
                    if (chat != null && !z4 && (i1 = kq7.w1(k5Var.a).i1(chat.id, false, null)) != null && i1.k()) {
                        pl5.O0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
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
                    intent.putExtra("account", mfe.w0);
                    try {
                        activity.startService(intent);
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                }
            }
        }
    }

    public static int c() {
        boolean z = cx3.q(0).N.f;
        boolean z2 = cx3.q(0).O.f;
        boolean z3 = cx3.q(0).P.f;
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
            if (a41.a) {
                mk4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = a41.a;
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
                                pl5.O0((LaunchActivity) activity, k5.a(mfe.w0), null, null, false, null);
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
                                long n = dm3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i3)).peer);
                                if (n != mfe.h(account).e()) {
                                    i4++;
                                    if (sb.length() > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(dm3.r(account, n));
                                    if (i4 >= 2) {
                                        break;
                                    }
                                }
                                i3 = i5 + 1;
                            }
                            if (i4 < sharedInstance.groupCall.d.m() - 1) {
                                sb.append(qo6.G((sharedInstance.groupCall.d.m() - 1) - i4, "AndOther", new Object[0]));
                            }
                        } else {
                            j2 = 0;
                        }
                        if (j > j2) {
                            i = 2131742712;
                        } else {
                            i = 2131742711;
                        }
                        str2 = sb.toString();
                    } else {
                        c = 1;
                        j2 = 0;
                        if (callerId > 0) {
                            TLRPC.User user2 = sharedInstance.getUser();
                            str2 = b03.m(0, user2.first_name, user2.last_name);
                            if (j > 0) {
                                i = 2131742718;
                            } else {
                                i = 2131742717;
                            }
                        } else {
                            str2 = sharedInstance.getChat().title;
                            if (j > 0) {
                                i = 2131742714;
                            } else {
                                i = 2131742715;
                            }
                        }
                    }
                    if (user != null) {
                        str3 = b03.m(0, user.first_name, user.last_name);
                    } else {
                        str3 = chat.title;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    if (callerId < j2) {
                        i2 = 2131742713;
                    } else {
                        i2 = 2131742716;
                    }
                    String M0 = qo6.M0(i2, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    Object[] objArr = new Object[2];
                    objArr[0] = str2;
                    objArr[c] = str3;
                    dfVar.X = an.X2(qo6.a0(null, null, i, objArr));
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new dre(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
                    g19.z(null, 2131752532, alertDialog$Builder, null);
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
            VoIPService.getSharedInstance().hangUp(new fe5(activity, i, inputGroupCall, z, groupCall, hashSet));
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
            mk4.g(th, true);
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
            i2 = 2131742729;
        } else {
            i2 = 2131742728;
        }
        SpannableStringBuilder X2 = an.X2(qo6.M0(i2, null));
        df dfVar = alertDialog$Builder.a;
        dfVar.X = X2;
        alertDialog$Builder.j(qo6.M0(2131745051, null), new jg(activity, (byte) 4));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        dfVar.setOnDismissListener(new qf(runnable, (byte) 3));
        if (z) {
            i3 = 2131624137;
        } else {
            i3 = 2131624141;
        }
        int i4 = ord.F5;
        alertDialog$Builder.l(i3, 72, ord.v0(null, i4, false), null);
        alertDialog$Builder.m(i4, null);
        alertDialog$Builder.o();
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = kq7.g1();
        LinearLayout m = kl4.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        qsd.X(textView, ord.d5, null);
        m.addView(textView, tzg.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final lod lodVar = new lod(activity);
        lodVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        lodVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                lod lodVar2 = lodVar;
                SharedPreferences sharedPreferences = g1;
                switch (b) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        lodVar2.setChecked(z2);
                        return;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        lodVar2.setChecked(z4);
                        return;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        lodVar2.setChecked(z6);
                        return;
                }
            }
        });
        m.addView(lodVar);
        if (a41.a) {
            final lod lodVar2 = new lod(activity);
            lodVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            lodVar2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    lod lodVar22 = lodVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            lodVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            lodVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            lodVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(lodVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final lod lodVar3 = new lod(activity);
            lodVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            lodVar3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r3;
                    lod lodVar22 = lodVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            lodVar22.setChecked(z2);
                            return;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            lodVar22.setChecked(z4);
                            return;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            lodVar22.setChecked(z6);
                            return;
                    }
                }
            });
            m.addView(lodVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = qo6.M0(2131751568, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, g8e g8eVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = a41.a;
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
        LinearLayout m = kl4.m(activity, 1);
        int M = an.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        qsd.X(textView, ord.d5, null);
        de9.p(textView, 17, null, 2131742701);
        m.addView(textView);
        final ?? view = new View(activity);
        view.c = new Paint();
        view.d = (byte) 5;
        view.e = 0;
        view.a = BitmapFactory.decodeResource(view.getResources(), 2131231467).extractAlpha();
        view.b = BitmapFactory.decodeResource(view.getResources(), 2131231466).extractAlpha();
        m.addView((View) view, tzg.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        o30 o30Var = new o30((byte) 17);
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
                al2 al2Var = new al2(activity, i2);
                al2Var.setClipToPadding(false);
                al2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = qo6.M0(2131745980, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = qo6.M0(2131745979, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = qo6.M0(2131745985, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = qo6.M0(2131745983, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = qo6.M0(2131745984, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = qo6.M0(2131745987, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = qo6.M0(2131745982, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = qo6.M0(2131745981, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = qo6.M0(2131745986, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                al2Var.e(str3, null, false, false, false);
                al2Var.setOnClickListener(o30Var);
                al2Var.setTag(strArr[i3]);
                linearLayout.addView(al2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, tzg.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(qo6.M0(2131742852, null));
        editTextBoldCursor.setInputType(147457);
        qsd.X(editTextBoldCursor, ord.d5, null);
        qsd.D(editTextBoldCursor, ord.n5, null);
        editTextBoldCursor.setBackground(null);
        qsd.F(editTextBoldCursor, ord.o5, ord.p5, ord.k7, null);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, tzg.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final al2 al2Var2 = new al2(activity, 1);
        tld tldVar = new tld(zArr, al2Var2, (byte) 17);
        al2Var2.e(qo6.M0(2131752547, null), null, true, false, false);
        al2Var2.setClipToPadding(false);
        al2Var2.setOnClickListener(tldVar);
        m.addView(al2Var2, tzg.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        g19.y(textView2, ord.l5, null, null, 2131752546);
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setOnClickListener(tldVar);
        m.addView(textView2);
        al2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = qo6.M0(2131752557, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(qo6.M0(2131745196, null), new oga((byte) 8));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new ar8(g8eVar, (byte) 17));
        final df dfVar = alertDialog$Builder.a;
        if (a41.a && file4.exists()) {
            ire ireVar = new ire(activity, file4, (byte) 0);
            dfVar.v0 = "Send log";
            dfVar.w0 = ireVar;
        }
        dfVar.show();
        dfVar.getWindow().setSoftInputMode(3);
        final View d = dfVar.d(-1);
        d.setEnabled(false);
        view.setOnRatingChangeListener(new ap0(d));
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                al2 al2Var3;
                jk0 jk0Var = jk0.this;
                int rating = jk0Var.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                df dfVar2 = dfVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        jk0Var.setVisibility(8);
                        textView.setVisibility(8);
                        dfVar2.setTitle(qo6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            al2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(qo6.M0(2131745196, null).toUpperCase());
                        return;
                    }
                }
                int i4 = mfe.w0;
                ?? tLMethod = new TLMethod();
                tLMethod.rating = jk0Var.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    if (((al2) linearLayout2.getChildAt(i5)).b()) {
                        arrayList.add("#" + al2Var3.getTag());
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
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ov(i4, zArr2, file5, (xgd) tLMethod, arrayList, activity));
                dfVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        for (String str : kq7.w1(mfe.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET)) {
            String[] split = str.split(" ");
            if (split.length >= 2) {
                String str2 = split[0];
                if (str2.equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), mfe.w0, true);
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
        if (ConnectionsManager.getInstance(mfe.w0).getConnectionState() != 3) {
            boolean z2 = false;
            if (Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0) {
                z2 = true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            if (z2) {
                i = 2131742721;
            } else {
                i = 2131742719;
            }
            String M0 = qo6.M0(i, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (z2) {
                i2 = 2131742800;
            } else {
                i2 = 2131742801;
            }
            dfVar.X = qo6.M0(i2, null);
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            if (z2) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(qo6.M0(2131742720, null), new hre(activity, intent, (byte) 1));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
    }

    public static void m(org.telegram.tgnet.TLRPC.User r10, boolean r11, boolean r12, android.app.Activity r13, org.telegram.tgnet.TLRPC.UserFull r14, defpackage.k5 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lre.m(org.telegram.tgnet.TLRPC$User, boolean, boolean, android.app.Activity, org.telegram.tgnet.TLRPC$UserFull, k5):void");
    }
}
