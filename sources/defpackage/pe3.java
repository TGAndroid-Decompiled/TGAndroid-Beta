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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public final class pe3 extends uuc {
    public static void k0(String str, StringBuilder sb) {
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
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131751569, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        boolean z;
        int i;
        long j;
        Long l;
        long j2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        String str6;
        int i3 = j38.u1;
        int i4 = htcVar.d;
        String str7 = "";
        int i5 = 0;
        switch (i4) {
            case 1:
                z = true;
                getUserConfig().Y = true;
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
                et7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new wq7(messagesStorage, -1, (byte) 2));
                z = true;
                break;
            case 6:
                g41.a = !g41.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g41.a).commit();
                if (g41.a) {
                    j19.r(a.s, new StringBuilder("app start time = "));
                    try {
                        tk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        tk4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                yxa.t0 = !yxa.t0;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putBoolean("inappCamera", yxa.t0);
                edit.apply();
                z = true;
                break;
            case 8:
                et7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new cr7(messagesStorage2, (byte) 15));
                oj2 e2 = oj2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                ajf.a();
                z = true;
                break;
            case 9:
                d8d.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                yxa.T = !yxa.T;
                SharedPreferences.Editor edit2 = pq7.f1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", yxa.T);
                edit2.apply();
                break;
            case 12:
                yxa.f1 = null;
                yxa.z();
                j38.e().k(j38.Z4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().A3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i3, new Object[0]);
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
                yxa.L();
                Activity parentActivity = getParentActivity();
                if (yxa.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(parentActivity, xo6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                yxa.U = !yxa.U;
                SharedPreferences.Editor edit3 = pq7.f1().edit();
                edit3.putBoolean("forceDisableTabletMode", yxa.U);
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
                dbf.a((LaunchActivity) getParentActivity(), !yxa.t1, true);
                z = true;
                break;
            case 19:
                getMessagesController().d3(true);
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new me3(this, (byte) 0));
                z = true;
                break;
            case 20:
                int i6 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                long j10 = 0;
                while (i7 < i6) {
                    StringBuilder sb2 = new StringBuilder("/sys/devices/system/cpu/cpu");
                    sb2.append(i7);
                    long j11 = j3;
                    sb2.append("/cpufreq/cpuinfo_min_freq");
                    Long l1 = cn.l1(sb2.toString());
                    Long l12 = cn.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = cn.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = cn.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i7);
                    sb.append(" ");
                    if (l1 != null) {
                        sb.append("min=");
                        l = l12;
                        sb.append(l1.longValue() / 1000);
                        sb.append(" ");
                        j2 = (l1.longValue() / 1000) + j11;
                        j4++;
                    } else {
                        l = l12;
                        j2 = j11;
                    }
                    long j12 = j2;
                    if (l != null) {
                        sb.append("cur=");
                        sb.append(l.longValue() / 1000);
                        sb.append(" ");
                        j6++;
                        j5 = (l.longValue() / 1000) + j5;
                    }
                    if (l13 != null) {
                        sb.append("max=");
                        sb.append(l13.longValue() / 1000);
                        sb.append(" ");
                        j8++;
                        j7 = (l13.longValue() / 1000) + j7;
                    }
                    if (l14 != null) {
                        sb.append("cpc=");
                        sb.append(l14);
                        sb.append(" ");
                        j10++;
                        j9 = l14.longValue() + j9;
                    }
                    sb.append("\n");
                    i7++;
                    j3 = j12;
                }
                long j13 = j3;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Build.MANUFACTURER);
                sb3.append(", ");
                sb3.append(Build.MODEL);
                sb3.append(" (");
                sb3.append(Build.PRODUCT);
                sb3.append(", ");
                sb3.append(Build.DEVICE);
                sb3.append(")  (android ");
                int i8 = Build.VERSION.SDK_INT;
                sb3.append(i8);
                sb3.append(")\n");
                if (i8 >= 31) {
                    sb3.append("SoC: ");
                    sb3.append(Build.SOC_MANUFACTURER);
                    sb3.append(", ");
                    sb3.append(Build.SOC_MODEL);
                    sb3.append("\n");
                }
                String m1 = cn.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = cn.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = cn.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = cn.l1("/sys/kernel/gpu/gpu_max_clock");
                    if (l15 != null) {
                        sb3.append(", min=");
                        j = j4;
                        sb3.append(l15.longValue() / 1000);
                    } else {
                        j = j4;
                    }
                    if (l16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(l16.longValue() / 1000);
                    }
                    if (l17 != null) {
                        sb3.append(", max=");
                        sb3.append(l17.longValue() / 1000);
                    }
                    sb3.append("\n");
                } else {
                    j = j4;
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(cn.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(cn.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(cn.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(cn.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(yxa.w(yxa.o()));
                sb3.append(", measured: ");
                sb3.append(yxa.w(yxa.u()));
                if (i8 >= 31) {
                    sb3.append(", suggest=");
                    sb3.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb3.append("\n");
                sb3.append(i6);
                sb3.append(" CPUs");
                if (j > 0) {
                    sb3.append(", avgMinFreq=");
                    sb3.append(j13 / j);
                }
                if (j6 > 0) {
                    sb3.append(", avgCurFreq=");
                    sb3.append(j5 / j6);
                }
                if (j8 > 0) {
                    sb3.append(", avgMaxFreq=");
                    sb3.append(j7 / j8);
                }
                if (j10 > 0) {
                    sb3.append(", avgCapacity=");
                    sb3.append(j9 / j10);
                }
                sb3.append("\n");
                sb3.append((CharSequence) sb);
                k0("video/avc", sb3);
                k0("video/hevc", sb3);
                k0("video/x-vnd.on2.vp8", sb3);
                k0("video/x-vnd.on2.vp9", sb3);
                showDialog(new oe3(this, getParentActivity(), sb3.toString()));
                z = true;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = yxa.o();
                int u = yxa.u();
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
                SpannableStringBuilder W2 = cn.W2(str.concat(str2));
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
                SpannableStringBuilder W22 = cn.W2(str3.concat(str4));
                if (o == 0) {
                    str5 = "**LOW**";
                } else {
                    str5 = "LOW";
                }
                if (u == 0) {
                    str7 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{W2, W22, cn.W2(str5.concat(str7))}, new ne3(u, (byte) 0));
                j19.z(null, 2131752532, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 31:
            case 38:
            case 40:
            case 42:
            case 46:
            case 50:
            default:
                return;
            case 23:
                boolean g0 = wy3.g0(getParentActivity());
                pq7.f1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751556;
                    } else {
                        i2 = 2131751558;
                    }
                    Toast.makeText(parentActivity3, xo6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                yxa.O();
                while (i5 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i5)).clearSheets();
                    i5++;
                }
                z = true;
                break;
            case 25:
                yxa.N();
                z = true;
                break;
            case 26:
                yxa.M();
                z = true;
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                break;
            case 29:
                tr0.a();
                st0.b();
                ls0.a();
                mva.c();
                z = true;
                break;
            case 30:
                k70.a();
                z = true;
                break;
            case 32:
                yxa.K();
                z = true;
                break;
            case 33:
                yxa.N0 = !yxa.N0;
                SharedPreferences.Editor edit4 = pq7.f1().edit();
                edit4.putBoolean("debugVideoQualities", yxa.N0);
                edit4.apply();
                z = true;
                break;
            case 34:
                yxa.R0 = !yxa.R0;
                cn.a = null;
                SharedPreferences.Editor edit5 = pq7.f1().edit();
                edit5.putBoolean("useSystemBoldFont", yxa.R0);
                edit5.apply();
                z = true;
                break;
            case 35:
                pq7.v1(this.currentAccount).d3(true);
                z = true;
                break;
            case 36:
                yxa.m = !yxa.m;
                SharedPreferences.Editor edit6 = pq7.f1().edit();
                edit6.putBoolean("forceForumTabs", yxa.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                tk4.j();
                tk4.c(true);
                z = true;
                break;
            case 39:
                yxa.n = !yxa.n;
                SharedPreferences.Editor edit7 = pq7.f1().edit();
                edit7.putBoolean("frameMetricsEnabled", yxa.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !yxa.c1;
                yxa.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 43:
                while (i5 < 4) {
                    if (hwc.h(i5).o()) {
                        et7 a0 = et7.a0(i5);
                        a0.a.b(new cr7(a0, (byte) 4));
                    }
                    i5++;
                }
                d61.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                yxa.G0 = !yxa.G0;
                pq7.f1().edit().putBoolean("widgetStaticLayers", yxa.G0).apply();
                z = true;
                break;
            case 45:
                yxa.E(false);
                yz6.h(yz6.h(yz6.h(yz6.h(yz6.h(yz6.h(yz6.h(yz6.h(yz6.h(yz6.h(pq7.f1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                gdf.a();
                DictationLid.b();
                ajf.a();
                nnf.a(this.currentAccount);
                pq7.v1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                pq7.g1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                yxa.H = 0;
                yxa.M = 0;
                yxa.P = false;
                yxa.N = false;
                yxa.O = false;
                yxa.Y0 = 3;
                yxa.Z0 = 3;
                yxa.a1 = 3;
                yxa.r1 = 3;
                yxa.Z = 2;
                yxa.R(2);
                yxa.I(false);
                yxa.H(false);
                yxa.D(false);
                getNotificationCenter().k(i3, new Object[0]);
                rv9.h0();
                vn8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str8 : sharedPreferences.getAll().keySet()) {
                    if (str8.contains("show_gift_for_") || str8.contains("bdayhint_") || str8.contains("bdayanim_") || str8.startsWith("ask_paid_message_") || str8.startsWith("topicssidetabs")) {
                        edit9.remove(str8);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = pq7.v1(this.currentAccount).c4.edit();
                for (String str9 : pq7.v1(this.currentAccount).c4.getAll().keySet()) {
                    if (str9.startsWith("dialog_bar_botver")) {
                        edit10.remove(str9);
                    }
                }
                edit10.apply();
                z = true;
                break;
            case 47:
                String[] strArr = {"", "java", "opensles", "auto"};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i9 = 0;
                while (true) {
                    if (i9 < 4) {
                        if (strArr[i9].equals(debugOverride)) {
                            i5 = i9;
                        } else {
                            i9++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i5 + 1) % 4]);
                this.a.j3.O(true);
                z = true;
                break;
            case 48:
                String[] strArr2 = {"", "reference", "custom"};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i10 = 0;
                while (true) {
                    if (i10 < 3) {
                        if (strArr2[i10].equals(debugOverride2)) {
                            i5 = i10;
                        } else {
                            i10++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i5 + 1) % 3]);
                this.a.j3.O(true);
                z = true;
                break;
            case 49:
                cn.g3(new cr7(et7.a0(this.currentAccount), (byte) 1));
                d61.b0(this).Q(2131624084, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
            case 51:
                presentFragment(new g7a(null, (byte) 0));
                z = true;
                break;
            case 52:
                presentFragment(new g7a(null, (byte) 1));
                z = true;
                break;
            case 53:
                ?? uucVar = new uuc();
                uucVar.e = true;
                presentFragment((e) uucVar);
                z = true;
                break;
            case 54:
                presentFragment(new k78());
                z = true;
                break;
            case 55:
                e4b.l0(this, new wd((byte) 10));
                z = true;
                break;
            case 56:
            case 57:
            case 58:
                if (i4 != 57) {
                    if (i4 == 58) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                }
                if (i5 == 0) {
                    str6 = "Matched";
                } else if (i5 == 2) {
                    str6 = "Number mismatch";
                } else {
                    str6 = "SIM missing";
                }
                k4b n = k4b.n(this.currentAccount);
                if (!n.r()) {
                    d61.b0(this).Q(2131624084, 36, "This session is not the SIM binding primary: nothing is reported").j();
                } else {
                    Utilities.d.b(new jk4(n, new ww1(this, str6, (byte) 15), i5, (byte) 15));
                }
                z = true;
                break;
        }
        if (htcVar.a == 4) {
            this.a.j3.O(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        return false;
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
