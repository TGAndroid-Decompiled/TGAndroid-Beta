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
public final class jb3 extends mfc {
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
    public final CharSequence a0() {
        return of6.M0(2131751603, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        boolean z;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2;
        int i3 = 0;
        switch (becVar.d) {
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
                oj7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new dh7(messagesStorage, -1, (byte) 3));
                z = true;
                break;
            case 6:
                d21.a = !d21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", d21.a).commit();
                if (d21.a) {
                    np8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        ue4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        ue4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                lka.u0 = !lka.u0;
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putBoolean("inappCamera", lka.u0);
                edit.apply();
                z = true;
                break;
            case 8:
                oj7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.c(new kh7(messagesStorage2, (byte) 13));
                qg2 e2 = qg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().Y3.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                z = true;
                break;
            case 9:
                arc.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                lka.T = !lka.T;
                SharedPreferences.Editor edit2 = yg7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", lka.T);
                edit2.apply();
                break;
            case 12:
                lka.e1 = null;
                lka.x();
                ds7.e().k(ds7.T4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().v3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(ds7.s1, new Object[0]);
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
                lka.J();
                Activity parentActivity = getParentActivity();
                if (lka.E0) {
                    i = 2131751575;
                } else {
                    i = 2131751576;
                }
                Toast.makeText(parentActivity, of6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                lka.U = !lka.U;
                SharedPreferences.Editor edit3 = yg7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", lka.U);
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
                rse.a((LaunchActivity) getParentActivity(), !lka.s1, true);
                z = true;
                break;
            case 19:
                getMessagesController().Z2(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new gb3(this, (byte) 0));
                z = true;
                break;
            case 20:
                String str7 = "/sys/devices/system/cpu/cpu";
                int i4 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                while (i5 < i4) {
                    Long i1 = ol.i1(str7 + i5 + "/cpufreq/cpuinfo_min_freq");
                    Long i12 = ol.i1(str7 + i5 + "/cpufreq/cpuinfo_cur_freq");
                    Long i13 = ol.i1(str7 + i5 + "/cpufreq/cpuinfo_max_freq");
                    Long i14 = ol.i1(str7 + i5 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i5);
                    sb.append(" ");
                    if (i1 != null) {
                        sb.append("min=");
                        str = str7;
                        sb.append(i1.longValue() / 1000);
                        sb.append(" ");
                        j = (i1.longValue() / 1000) + j;
                        j2++;
                    } else {
                        str = str7;
                    }
                    if (i12 != null) {
                        sb.append("cur=");
                        sb.append(i12.longValue() / 1000);
                        sb.append(" ");
                        j3 = (i12.longValue() / 1000) + j3;
                        j4++;
                    }
                    if (i13 != null) {
                        sb.append("max=");
                        sb.append(i13.longValue() / 1000);
                        sb.append(" ");
                        j5 = (i13.longValue() / 1000) + j5;
                        j6++;
                    }
                    if (i14 != null) {
                        sb.append("cpc=");
                        sb.append(i14);
                        sb.append(" ");
                        j7 = i14.longValue() + j7;
                        j8++;
                    }
                    sb.append("\n");
                    i5++;
                    str7 = str;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Build.MANUFACTURER);
                sb2.append(", ");
                sb2.append(Build.MODEL);
                sb2.append(" (");
                sb2.append(Build.PRODUCT);
                sb2.append(", ");
                sb2.append(Build.DEVICE);
                sb2.append(")  (android ");
                int i6 = Build.VERSION.SDK_INT;
                sb2.append(i6);
                sb2.append(")\n");
                if (i6 >= 31) {
                    sb2.append("SoC: ");
                    sb2.append(Build.SOC_MANUFACTURER);
                    sb2.append(", ");
                    sb2.append(Build.SOC_MODEL);
                    sb2.append("\n");
                }
                String j1 = ol.j1("/sys/kernel/gpu/gpu_model");
                if (j1 != null) {
                    sb2.append("GPU: ");
                    sb2.append(j1);
                    Long i15 = ol.i1("/sys/kernel/gpu/gpu_min_clock");
                    Long i16 = ol.i1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long i17 = ol.i1("/sys/kernel/gpu/gpu_max_clock");
                    if (i15 != null) {
                        sb2.append(", min=");
                        sb2.append(i15.longValue() / 1000);
                    }
                    if (i16 != null) {
                        sb2.append(", mmin=");
                        sb2.append(i16.longValue() / 1000);
                    }
                    if (i17 != null) {
                        sb2.append(", max=");
                        sb2.append(i17.longValue() / 1000);
                    }
                    sb2.append("\n");
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb2.append("GLES Version: ");
                sb2.append(deviceConfigurationInfo.getGlEsVersion());
                sb2.append("\nMemory: class=");
                sb2.append(ol.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb2.append(", total=");
                sb2.append(ol.j0(memoryInfo.totalMem, false, false));
                sb2.append(", avail=");
                sb2.append(ol.j0(memoryInfo.availMem, false, false));
                sb2.append(", low?=");
                sb2.append(memoryInfo.lowMemory);
                sb2.append(" (threshold=");
                sb2.append(ol.j0(memoryInfo.threshold, false, false));
                sb2.append(")\nCurrent class: ");
                sb2.append(lka.w(lka.o()));
                sb2.append(", measured: ");
                sb2.append(lka.w(lka.u()));
                if (i6 >= 31) {
                    sb2.append(", suggest=");
                    sb2.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb2.append("\n");
                sb2.append(i4);
                sb2.append(" CPUs");
                if (j2 > 0) {
                    sb2.append(", avgMinFreq=");
                    sb2.append(j / j2);
                }
                if (j4 > 0) {
                    sb2.append(", avgCurFreq=");
                    sb2.append(j3 / j4);
                }
                if (j6 > 0) {
                    sb2.append(", avgMaxFreq=");
                    sb2.append(j5 / j6);
                }
                if (j8 > 0) {
                    sb2.append(", avgCapacity=");
                    sb2.append(j7 / j8);
                }
                sb2.append("\n");
                sb2.append((CharSequence) sb);
                d0("video/avc", sb2);
                d0("video/hevc", sb2);
                d0("video/x-vnd.on2.vp8", sb2);
                d0("video/x-vnd.on2.vp9", sb2);
                showDialog(new ib3(this, getParentActivity(), sb2.toString()));
                z = true;
                break;
            case 21:
                String str8 = "";
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = lka.o();
                int u = lka.u();
                if (o == 2) {
                    str2 = "**HIGH**";
                } else {
                    str2 = "HIGH";
                }
                if (u != 2) {
                    str3 = "";
                } else {
                    str3 = " (measured)";
                }
                SpannableStringBuilder T2 = ol.T2(str2.concat(str3));
                if (o == 1) {
                    str4 = "**AVERAGE**";
                } else {
                    str4 = "AVERAGE";
                }
                if (u != 1) {
                    str5 = "";
                } else {
                    str5 = " (measured)";
                }
                SpannableStringBuilder T22 = ol.T2(str4.concat(str5));
                if (o == 0) {
                    str6 = "**LOW**";
                } else {
                    str6 = "LOW";
                }
                if (u == 0) {
                    str8 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{T2, T22, ol.T2(str6.concat(str8))}, new hb3(u, (byte) 0));
                np8.y(null, 2131752562, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 38:
            case 40:
            default:
                return;
            case 23:
                boolean g0 = cu3.g0(getParentActivity());
                yg7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751590;
                    } else {
                        i2 = 2131751592;
                    }
                    Toast.makeText(parentActivity3, of6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                lka.M();
                while (i3 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i3)).clearSheets();
                    i3++;
                }
                z = true;
                break;
            case 25:
                lka.L();
                z = true;
                break;
            case 26:
                lka.K();
                z = true;
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                break;
            case 29:
                rp0.a();
                qr0.b();
                jq0.a();
                aia.c();
                z = true;
                break;
            case 30:
                n50.a();
                z = true;
                break;
            case 31:
                lka.O();
                z = true;
                break;
            case 32:
                lka.I();
                z = true;
                break;
            case 33:
                lka.M0 = !lka.M0;
                SharedPreferences.Editor edit4 = yg7.e1().edit();
                edit4.putBoolean("debugVideoQualities", lka.M0);
                edit4.apply();
                z = true;
                break;
            case 34:
                lka.Q0 = !lka.Q0;
                ol.a = null;
                SharedPreferences.Editor edit5 = yg7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", lka.Q0);
                edit5.apply();
                z = true;
                break;
            case 35:
                yg7.s1(this.currentAccount).Z2(true);
                z = true;
                break;
            case 36:
                lka.m = !lka.m;
                SharedPreferences.Editor edit6 = yg7.e1().edit();
                edit6.putBoolean("forceForumTabs", lka.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                ue4.j();
                ue4.c(true);
                z = true;
                break;
            case 39:
                lka.n = !lka.n;
                SharedPreferences.Editor edit7 = yg7.e1().edit();
                edit7.putBoolean("frameMetricsEnabled", lka.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !lka.b1;
                lka.b1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 42:
                fn0 fn0Var = kod.a;
                synchronized (fn0Var) {
                    if (!fn0Var.b) {
                        SharedPreferences sharedPreferences = lha.a;
                        fn0Var.c = sharedPreferences.contains("experimental_settings_allowed");
                        fn0Var.d = sharedPreferences.getBoolean("experimental_settings_allowed", true);
                        fn0Var.b = true;
                    }
                    boolean z3 = !fn0Var.d;
                    fn0Var.d = z3;
                    fn0Var.c = true;
                    fn0Var.b = true;
                    lha.a.edit().putBoolean("experimental_settings_allowed", z3).apply();
                }
                z = true;
                break;
            case 43:
                while (i3 < 4) {
                    if (xgc.h(i3).o()) {
                        oj7 a0 = oj7.a0(i3);
                        a0.a.c(new kh7(a0, (byte) 4));
                    }
                    i3++;
                }
                b41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                lka.F0 = !lka.F0;
                yg7.e1().edit().putBoolean("widgetStaticLayers", lka.F0).apply();
                z = true;
                break;
            case 45:
                lka.C(false);
                my6.i(my6.i(my6.i(my6.i(my6.i(my6.i(my6.i(my6.i(my6.i(my6.i(yg7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                gve.a();
                DictationLid.b();
                p5f.a(this.currentAccount);
                yg7.s1(this.currentAccount).Z3.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                yg7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                lka.H = 0;
                lka.M = 0;
                lka.P = false;
                lka.N = false;
                lka.O = false;
                lka.X0 = 3;
                lka.Y0 = 3;
                lka.Z0 = 3;
                lka.q1 = 3;
                lka.a0 = 2;
                lka.Q(2);
                lka.G(false);
                lka.F(false);
                lka.B(false);
                getNotificationCenter().k(ds7.s1, new Object[0]);
                oj9.a0();
                zb8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences2 = getMessagesController().Y3;
                SharedPreferences.Editor edit9 = sharedPreferences2.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str9 : sharedPreferences2.getAll().keySet()) {
                    if (str9.contains("show_gift_for_") || str9.contains("bdayhint_") || str9.contains("bdayanim_") || str9.startsWith("ask_paid_message_") || str9.startsWith("topicssidetabs")) {
                        edit9.remove(str9);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = yg7.s1(this.currentAccount).X3.edit();
                for (String str10 : yg7.s1(this.currentAccount).X3.getAll().keySet()) {
                    if (str10.startsWith("dialog_bar_botver")) {
                        edit10.remove(str10);
                    }
                }
                edit10.apply();
                z = true;
                break;
            case 46:
                lka.C0 = !lka.C0;
                SharedPreferences.Editor edit11 = yg7.e1().edit();
                edit11.putBoolean("compactMode", lka.C0);
                edit11.apply();
                wtb.j(false, false);
                z = true;
                break;
            case 47:
                String[] strArr = {"", "java", "opensles", "auto"};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i7 = 0;
                while (true) {
                    if (i7 < 4) {
                        if (strArr[i7].equals(debugOverride)) {
                            i3 = i7;
                        } else {
                            i7++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i3 + 1) % 4]);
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
                ol.d3(new kh7(oj7.a0(this.currentAccount), (byte) 1));
                b41.b0(this).Q(2131624068, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
        }
        if (becVar.a == 4) {
            this.a.g3.O(z);
        }
    }

    @Override
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
