package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public final class sa3 extends pcc {
    public static void d0(String str, StringBuilder sb) {
        String[] supportedTypes;
        ArrayList arrayList;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= supportedTypes.length) {
                            break;
                        } else if (supportedTypes[i2].equals(str)) {
                            if (codecInfoAt.isEncoder()) {
                                arrayList = arrayList3;
                            } else {
                                arrayList = arrayList2;
                            }
                            arrayList.add(Integer.valueOf(i));
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                sb.append("\n");
                sb.append(arrayList2.size());
                sb.append("+");
                sb.append(arrayList3.size());
                sb.append(" ");
                sb.append(str.substring(6));
                sb.append(" codecs:\n");
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append("\n");
                    }
                    MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(((Integer) arrayList2.get(i3)).intValue());
                    sb.append("{d} ");
                    sb.append(codecInfoAt2.getName());
                    sb.append(" (");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (codecInfoAt2.isHardwareAccelerated()) {
                            sb.append("gpu");
                        }
                        if (codecInfoAt2.isSoftwareOnly()) {
                            sb.append("cpu");
                        }
                        if (codecInfoAt2.isVendor()) {
                            sb.append(", v");
                        }
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt2.getCapabilitiesForType(str);
                    sb.append("; mi=");
                    sb.append(capabilitiesForType.getMaxSupportedInstances());
                    sb.append(")");
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    if (i4 > 0 || !arrayList2.isEmpty()) {
                        sb.append("\n");
                    }
                    MediaCodecInfo codecInfoAt3 = MediaCodecList.getCodecInfoAt(((Integer) arrayList3.get(i4)).intValue());
                    sb.append("{e} ");
                    sb.append(codecInfoAt3.getName());
                    sb.append(" (");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (codecInfoAt3.isHardwareAccelerated()) {
                            sb.append("gpu");
                        }
                        if (codecInfoAt3.isSoftwareOnly()) {
                            sb.append("cpu");
                        }
                        if (codecInfoAt3.isVendor()) {
                            sb.append(", v");
                        }
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt3.getCapabilitiesForType(str);
                    sb.append("; mi=");
                    sb.append(capabilitiesForType2.getMaxSupportedInstances());
                    sb.append(")");
                }
                sb.append("\n");
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        arrayList.add(ebc.u("Contacts and chats"));
        arrayList.add(ebc.e(1, nd6.M0(2131751562, null)));
        arrayList.add(ebc.e(2, nd6.M0(2131751556, null)));
        arrayList.add(ebc.e(3, nd6.M0(2131751555, null)));
        arrayList.add(ebc.e(4, nd6.M0(2131751554, null)));
        arrayList.add(ebc.e(5, nd6.M0(2131751557, null)));
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u("Data"));
        arrayList.add(ebc.e(8, nd6.M0(2131751576, null)));
        arrayList.add(ebc.e(45, "Forget all hints"));
        arrayList.add(ebc.e(35, "Reload app config"));
        boolean z = f21.a;
        arrayList.add(ebc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u("App"));
        a.t();
        a.m();
        arrayList.add(ebc.e(10, nd6.M0(2131751577, null)));
        arrayList.add(ebc.e(37, "Make Memory Dump"));
        ebc i = ebc.i(42, "Experimental settings");
        in0 in0Var = zkd.a;
        in0Var.a();
        i.L(in0Var.e);
        arrayList.add(i);
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u("Interface"));
        hm.P1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            ebc i3 = ebc.i(34, nd6.M0(2131751553, null));
            i3.L(rha.R0);
            arrayList.add(i3);
        }
        if (rha.e() && i2 >= 31) {
            ebc i4 = ebc.i(31, "New GPU blur");
            i4.L(rha.X);
            arrayList.add(i4);
        }
        ebc i5 = ebc.i(36, "Force Forum Tabs");
        i5.L(rha.m);
        arrayList.add(i5);
        ebc i6 = ebc.i(39, "Frame metrics");
        i6.L(rha.o);
        arrayList.add(i6);
        ebc i7 = ebc.i(46, nd6.M0(2131751765, null));
        i7.L(rha.D0);
        arrayList.add(i7);
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u("Camera and media"));
        ebc i8 = ebc.i(7, nd6.M0(2131751565, null));
        i8.L(rha.v0);
        arrayList.add(i8);
        ebc i9 = ebc.i(23, nd6.M0(2131751567, null));
        i9.L(jt3.g0(getParentActivity()));
        arrayList.add(i9);
        ebc i10 = ebc.i(24, "SurfaceView in stories");
        i10.L(rha.Y);
        arrayList.add(i10);
        ebc i11 = ebc.i(33, "Video qualities debug");
        i11.L(rha.N0);
        arrayList.add(i11);
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u("Calls"));
        arrayList.add(ebc.e(9, nd6.M0(2131751578, null)));
        arrayList.add(ebc.C(null));
        arrayList.add(ebc.u("WebView"));
        arrayList.add(ebc.e(15, nd6.M0(2131751574, null)));
        ebc i12 = ebc.i(16, nd6.M0(2131751563, null));
        i12.L(rha.F0);
        arrayList.add(i12);
        ebc i13 = ebc.i(32, "Adaptive browser colors");
        i13.L(rha.s0);
        arrayList.add(i13);
        ebc i14 = ebc.i(26, "Invoice Payment");
        i14.L(rha.a0);
        arrayList.add(i14);
        arrayList.add(ebc.C(null));
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131751579, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        boolean z;
        int i;
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        boolean z2;
        String str6;
        String str7 = "";
        int i3 = 0;
        switch (ebcVar.d) {
            case 1:
                z = true;
                getUserConfig().V = true;
                getUserConfig().u(false);
                getContactsController().l();
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                break;
            case 3:
                getContactsController().K();
                z = true;
                break;
            case 4:
                getMessagesController().A0();
                z = true;
                break;
            case 5:
                nh7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new ff7(messagesStorage, -1, (byte) 2));
                z = true;
                break;
            case 6:
                f21.a = !f21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", f21.a).commit();
                if (f21.a) {
                    um8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        fd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        fd4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                rha.v0 = !rha.v0;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("inappCamera", rha.v0);
                edit.apply();
                z = true;
                break;
            case 8:
                nh7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.c(new lf7(messagesStorage2, (byte) 13));
                gg2 e2 = gg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().Y3.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                z = true;
                break;
            case 9:
                aoc.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                rha.U = !rha.U;
                SharedPreferences.Editor edit2 = ye7.f1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", rha.U);
                edit2.apply();
                break;
            case 12:
                rha.f1 = null;
                rha.x();
                op7.e().k(op7.T4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().v3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(op7.s1, new Object[0]);
                z = true;
                break;
            case 14:
                a.b.deleteDatabase("webview.db");
                a.b.deleteDatabase("webviewCache.db");
                WebStorage.getInstance().deleteAllData();
                try {
                    WebView webView = new WebView(a.b);
                    webView.clearHistory();
                    webView.destroy();
                } catch (Exception unused) {
                }
                z = true;
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                break;
            case 16:
                rha.J();
                Activity parentActivity = getParentActivity();
                if (rha.F0) {
                    i = 2131751551;
                } else {
                    i = 2131751552;
                }
                Toast.makeText(parentActivity, nd6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                rha.V = !rha.V;
                SharedPreferences.Editor edit3 = ye7.f1().edit();
                edit3.putBoolean("forceDisableTabletMode", rha.V);
                edit3.apply();
                Activity parentActivity2 = getParentActivity();
                if (parentActivity2 != null) {
                    Intent launchIntentForPackage = parentActivity2.getPackageManager().getLaunchIntentForPackage(parentActivity2.getPackageName());
                    parentActivity2.finishAffinity();
                    parentActivity2.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                break;
            case 18:
                z = true;
                cpe.a((LaunchActivity) getParentActivity(), !rha.t1, true);
                break;
            case 19:
                getMessagesController().b3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new pa3(this, (byte) 0));
                z = true;
                break;
            case 20:
                String str8 = "/sys/devices/system/cpu/cpu";
                int i4 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                while (i5 < i4) {
                    Long h1 = hm.h1(str8 + i5 + "/cpufreq/cpuinfo_min_freq");
                    Long h12 = hm.h1(str8 + i5 + "/cpufreq/cpuinfo_cur_freq");
                    Long h13 = hm.h1(str8 + i5 + "/cpufreq/cpuinfo_max_freq");
                    StringBuilder sb2 = new StringBuilder(str8);
                    sb2.append(i5);
                    String str9 = str8;
                    sb2.append("/cpu_capacity");
                    Long h14 = hm.h1(sb2.toString());
                    sb.append("#");
                    sb.append(i5);
                    sb.append(" ");
                    if (h1 != null) {
                        sb.append("min=");
                        sb.append(h1.longValue() / 1000);
                        sb.append(" ");
                        j2 = (h1.longValue() / 1000) + j2;
                        j3++;
                    }
                    if (h12 != null) {
                        sb.append("cur=");
                        j = j2;
                        sb.append(h12.longValue() / 1000);
                        sb.append(" ");
                        j5++;
                        j4 = (h12.longValue() / 1000) + j4;
                    } else {
                        j = j2;
                    }
                    if (h13 != null) {
                        sb.append("max=");
                        sb.append(h13.longValue() / 1000);
                        sb.append(" ");
                        j7++;
                        j6 = (h13.longValue() / 1000) + j6;
                    }
                    if (h14 != null) {
                        sb.append("cpc=");
                        sb.append(h14);
                        sb.append(" ");
                        j9++;
                        j8 = h14.longValue() + j8;
                    }
                    sb.append("\n");
                    i5++;
                    str8 = str9;
                    j2 = j;
                }
                long j10 = j2;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Build.MANUFACTURER);
                sb3.append(", ");
                sb3.append(Build.MODEL);
                sb3.append(" (");
                sb3.append(Build.PRODUCT);
                sb3.append(", ");
                sb3.append(Build.DEVICE);
                sb3.append(")  (android ");
                int i6 = Build.VERSION.SDK_INT;
                sb3.append(i6);
                sb3.append(")\n");
                if (i6 >= 31) {
                    sb3.append("SoC: ");
                    sb3.append(Build.SOC_MANUFACTURER);
                    sb3.append(", ");
                    sb3.append(Build.SOC_MODEL);
                    sb3.append("\n");
                }
                String i1 = hm.i1("/sys/kernel/gpu/gpu_model");
                if (i1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(i1);
                    Long h15 = hm.h1("/sys/kernel/gpu/gpu_min_clock");
                    Long h16 = hm.h1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long h17 = hm.h1("/sys/kernel/gpu/gpu_max_clock");
                    if (h15 != null) {
                        sb3.append(", min=");
                        sb3.append(h15.longValue() / 1000);
                    }
                    if (h16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(h16.longValue() / 1000);
                    }
                    if (h17 != null) {
                        sb3.append(", max=");
                        sb3.append(h17.longValue() / 1000);
                    }
                    sb3.append("\n");
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(hm.i0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(hm.i0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(hm.i0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(hm.i0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(rha.w(rha.o()));
                sb3.append(", measured: ");
                sb3.append(rha.w(rha.u()));
                if (i6 >= 31) {
                    sb3.append(", suggest=");
                    sb3.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb3.append("\n");
                sb3.append(i4);
                sb3.append(" CPUs");
                if (j3 > 0) {
                    sb3.append(", avgMinFreq=");
                    sb3.append(j10 / j3);
                }
                if (j5 > 0) {
                    sb3.append(", avgCurFreq=");
                    sb3.append(j4 / j5);
                }
                if (j7 > 0) {
                    sb3.append(", avgMaxFreq=");
                    sb3.append(j6 / j7);
                }
                if (j9 > 0) {
                    sb3.append(", avgCapacity=");
                    sb3.append(j8 / j9);
                }
                sb3.append("\n");
                sb3.append((CharSequence) sb);
                d0("video/avc", sb3);
                d0("video/hevc", sb3);
                d0("video/x-vnd.on2.vp8", sb3);
                d0("video/x-vnd.on2.vp9", sb3);
                showDialog(new ra3(this, getParentActivity(), sb3.toString()));
                z = true;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = rha.o();
                int u = rha.u();
                if (o == 2) {
                    str = "**HIGH**";
                } else {
                    str = "HIGH";
                }
                if (u != 2) {
                    str2 = "";
                } else {
                    str2 = " (measured)";
                }
                SpannableStringBuilder S2 = hm.S2(str.concat(str2));
                if (o == 1) {
                    str3 = "**AVERAGE**";
                } else {
                    str3 = "AVERAGE";
                }
                if (u != 1) {
                    str4 = "";
                } else {
                    str4 = " (measured)";
                }
                SpannableStringBuilder S22 = hm.S2(str3.concat(str4));
                if (o == 0) {
                    str5 = "**LOW**";
                } else {
                    str5 = "LOW";
                }
                if (u == 0) {
                    str7 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{S2, S22, hm.S2(str5.concat(str7))}, new qa3(u, (byte) 0));
                um8.y(null, 2131752538, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 40:
            default:
                return;
            case 23:
                boolean g0 = jt3.g0(getParentActivity());
                ye7.f1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751566;
                    } else {
                        i2 = 2131751568;
                    }
                    Toast.makeText(parentActivity3, nd6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                rha.M();
                while (i3 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i3)).clearSheets();
                    i3++;
                }
                z = true;
                break;
            case 25:
                rha.L();
                z = true;
                break;
            case 26:
                rha.K();
                z = true;
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                break;
            case 29:
                up0.a();
                tr0.b();
                mq0.a();
                hfa.c();
                z = true;
                break;
            case 30:
                q50.a();
                z = true;
                break;
            case 31:
                rha.O();
                z = true;
                break;
            case 32:
                rha.I();
                z = true;
                break;
            case 33:
                rha.N0 = !rha.N0;
                SharedPreferences.Editor edit4 = ye7.f1().edit();
                edit4.putBoolean("debugVideoQualities", rha.N0);
                edit4.apply();
                z = true;
                break;
            case 34:
                rha.R0 = !rha.R0;
                hm.a = null;
                SharedPreferences.Editor edit5 = ye7.f1().edit();
                edit5.putBoolean("useSystemBoldFont", rha.R0);
                edit5.apply();
                z = true;
                break;
            case 35:
                ye7.t1(this.currentAccount).b3(true);
                z = true;
                break;
            case 36:
                rha.m = !rha.m;
                SharedPreferences.Editor edit6 = ye7.f1().edit();
                edit6.putBoolean("forceForumTabs", rha.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                fd4.j();
                fd4.c(true);
                z = true;
                break;
            case 38:
                rha.n = !rha.n;
                SharedPreferences.Editor edit7 = ye7.f1().edit();
                edit7.putBoolean("fastWallpaperDisabled", rha.n);
                edit7.apply();
                z = true;
                break;
            case 39:
                rha.o = !rha.o;
                SharedPreferences.Editor edit8 = ye7.f1().edit();
                edit8.putBoolean("frameMetricsEnabled", rha.o);
                edit8.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit9 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z3 = !rha.c1;
                rha.c1 = z3;
                edit9.putBoolean("debugViewMetrics", z3).apply();
                z = true;
                break;
            case 42:
                zkd.a.b();
                z = true;
                break;
            case 43:
                while (i3 < 4) {
                    if (aec.h(i3).o()) {
                        nh7 a0 = nh7.a0(i3);
                        a0.a.c(new lf7(a0, (byte) 4));
                    }
                    i3++;
                }
                d41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                rha.G0 = !rha.G0;
                ye7.f1().edit().putBoolean("widgetStaticLayers", rha.G0).apply();
                z = true;
                break;
            case 45:
                rha.C(false);
                ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ye7.f1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                sre.a();
                DictationLid.b();
                f2f.a(this.currentAccount);
                ye7.t1(this.currentAccount).Z3.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                ye7.g1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                rha.I = 0;
                rha.N = 0;
                rha.Q = false;
                rha.O = false;
                rha.P = false;
                rha.Y0 = 3;
                rha.Z0 = 3;
                rha.a1 = 3;
                rha.r1 = 3;
                rha.b0 = 2;
                rha.Q(2);
                rha.G(false);
                rha.F(false);
                rha.B(false);
                getNotificationCenter().k(op7.s1, new Object[0]);
                yg9.a0();
                j98.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().Y3;
                SharedPreferences.Editor edit10 = sharedPreferences.edit();
                edit10.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str10 : sharedPreferences.getAll().keySet()) {
                    if (str10.contains("show_gift_for_") || str10.contains("bdayhint_") || str10.contains("bdayanim_") || str10.startsWith("ask_paid_message_") || str10.startsWith("topicssidetabs")) {
                        edit10.remove(str10);
                    }
                }
                edit10.apply();
                SharedPreferences.Editor edit11 = ye7.t1(this.currentAccount).X3.edit();
                for (String str11 : ye7.t1(this.currentAccount).X3.getAll().keySet()) {
                    if (str11.startsWith("dialog_bar_botver")) {
                        edit11.remove(str11);
                    }
                }
                edit11.apply();
                z = true;
                break;
            case 46:
                rha.D0 = !rha.D0;
                SharedPreferences.Editor edit12 = ye7.f1().edit();
                edit12.putBoolean("compactMode", rha.D0);
                edit12.apply();
                brb.j(false, false);
                z = true;
                break;
            case 47:
                String[] strArr = {"", "legacy", "java", "opensles", "auto"};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i7 = 0;
                while (true) {
                    if (i7 < 5) {
                        if (strArr[i7].equals(debugOverride)) {
                            i3 = i7;
                        } else {
                            i7++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i3 + 1) % 5]);
                this.a.g3.O(true);
                z = true;
                break;
            case 48:
                String[] strArr2 = {"", "reference", "custom"};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i8 = 0;
                while (true) {
                    if (i8 < 3) {
                        if (strArr2[i8].equals(debugOverride2)) {
                            i3 = i8;
                        } else {
                            i8++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i3 + 1) % 3]);
                this.a.g3.O(true);
                z = true;
                break;
            case 49:
                hm.c3(new lf7(nh7.a0(this.currentAccount), (byte) 1));
                d41.b0(this).Q(2131624068, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
            case 50:
                in0 in0Var = zkd.l;
                synchronized (in0Var) {
                    if (!in0Var.c) {
                        SharedPreferences sharedPreferences2 = sea.a;
                        in0Var.d = sharedPreferences2.contains("mtproto_rust_engine");
                        in0Var.e = sharedPreferences2.getBoolean("mtproto_rust_engine", false);
                        in0Var.c = true;
                    }
                    z2 = in0Var.e;
                    boolean z4 = !z2;
                    in0Var.e = z4;
                    in0Var.d = true;
                    in0Var.c = true;
                    sea.a.edit().putBoolean("mtproto_rust_engine", z4).apply();
                }
                d41 b0 = d41.b0(this);
                if (!z2) {
                    str6 = "Rust MTProto engine after a restart";
                } else {
                    str6 = "tgnet sessions after a restart";
                }
                b0.Q(2131624068, 36, str6).j();
                z = true;
                break;
        }
        if (ebcVar.a == 4) {
            this.a.g3.O(z);
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        DictationLid.b();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
