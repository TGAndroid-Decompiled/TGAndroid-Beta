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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
public final class kb3 extends q4f {
    public static void l0(String str, StringBuilder sb) {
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
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131751569, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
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
        int i3 = yv7.u1;
        int i4 = d3fVar.d;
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
                getMessagesController().B0();
                z = true;
                break;
            case 5:
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new nj7(messagesStorage, -1, (byte) 2));
                z = true;
                break;
            case 6:
                y21.a = !y21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", y21.a).commit();
                if (y21.a) {
                    vs8.r(a.s, new StringBuilder("app start time = "));
                    try {
                        tg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        tg4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                fna.t0 = !fna.t0;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putBoolean("inappCamera", fna.t0);
                edit.apply();
                z = true;
                break;
            case 8:
                xl7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new lj7(messagesStorage2, (byte) 15));
                sg2 e2 = sg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                cth.a();
                z = true;
                break;
            case 9:
                yhf.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                fna.T = !fna.T;
                SharedPreferences.Editor edit2 = gj7.g1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", fna.T);
                edit2.apply();
                break;
            case 12:
                fna.f1 = null;
                fna.z();
                yv7.e().k(yv7.Z4, new Object[0]);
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
                fna.L();
                Activity parentActivity = getParentActivity();
                if (fna.F0) {
                    i = 2131751541;
                } else {
                    i = 2131751542;
                }
                Toast.makeText(parentActivity, ki6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                fna.U = !fna.U;
                SharedPreferences.Editor edit3 = gj7.g1().edit();
                edit3.putBoolean("forceDisableTabletMode", fna.U);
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
                dlh.a((LaunchActivity) getParentActivity(), !fna.t1, true);
                z = true;
                break;
            case 19:
                getMessagesController().e3(true);
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PHONE_NUMBER";
                tLMethod.peer = new TLObject();
                getConnectionsManager().sendRequest(tLMethod, new hb3(this, (byte) 0));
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
                    Long l1 = nm.l1(sb2.toString());
                    Long l12 = nm.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = nm.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = nm.l1("/sys/devices/system/cpu/cpu" + i7 + "/cpu_capacity");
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
                String m1 = nm.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = nm.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = nm.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = nm.l1("/sys/kernel/gpu/gpu_max_clock");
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
                sb3.append(nm.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(nm.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(nm.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(nm.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(fna.w(fna.o()));
                sb3.append(", measured: ");
                sb3.append(fna.w(fna.u()));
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
                l0("video/avc", sb3);
                l0("video/hevc", sb3);
                l0("video/x-vnd.on2.vp8", sb3);
                l0("video/x-vnd.on2.vp9", sb3);
                showDialog(new jb3(this, getParentActivity(), sb3.toString()));
                z = true;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = fna.o();
                int u = fna.u();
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
                SpannableStringBuilder X2 = nm.X2(str.concat(str2));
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
                SpannableStringBuilder X22 = nm.X2(str3.concat(str4));
                if (o == 0) {
                    str5 = "**LOW**";
                } else {
                    str5 = "LOW";
                }
                if (u == 0) {
                    str7 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{X2, X22, nm.X2(str5.concat(str7))}, new ib3(u, (byte) 0));
                vs8.z(null, 2131752532, alertDialog$Builder, null);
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
            case 54:
            default:
                return;
            case 23:
                boolean g0 = pv3.g0(getParentActivity());
                gj7.g1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751556;
                    } else {
                        i2 = 2131751558;
                    }
                    Toast.makeText(parentActivity3, ki6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                fna.O();
                while (i5 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i5)).clearSheets();
                    i5++;
                }
                z = true;
                break;
            case 25:
                fna.N();
                z = true;
                break;
            case 26:
                fna.M();
                z = true;
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                break;
            case 29:
                qq0.a();
                ps0.b();
                ir0.a();
                uka.c();
                z = true;
                break;
            case 30:
                qqg.a();
                z = true;
                break;
            case 32:
                fna.K();
                z = true;
                break;
            case 33:
                fna.N0 = !fna.N0;
                SharedPreferences.Editor edit4 = gj7.g1().edit();
                edit4.putBoolean("debugVideoQualities", fna.N0);
                edit4.apply();
                z = true;
                break;
            case 34:
                fna.R0 = !fna.R0;
                nm.a = null;
                SharedPreferences.Editor edit5 = gj7.g1().edit();
                edit5.putBoolean("useSystemBoldFont", fna.R0);
                edit5.apply();
                z = true;
                break;
            case 35:
                gj7.w1(this.currentAccount).e3(true);
                z = true;
                break;
            case 36:
                fna.m = !fna.m;
                SharedPreferences.Editor edit6 = gj7.g1().edit();
                edit6.putBoolean("forceForumTabs", fna.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                tg4.j();
                tg4.c(true);
                z = true;
                break;
            case 39:
                fna.n = !fna.n;
                SharedPreferences.Editor edit7 = gj7.g1().edit();
                edit7.putBoolean("frameMetricsEnabled", fna.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !fna.c1;
                fna.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 43:
                for (int i9 = 0; i9 < 4; i9++) {
                    if (b6f.h(i9).o()) {
                        xl7 b0 = xl7.b0(i9);
                        b0.a.b(new lj7(b0, (byte) 0));
                    }
                }
                u41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                fna.G0 = !fna.G0;
                gj7.g1().edit().putBoolean("widgetStaticLayers", fna.G0).apply();
                z = true;
                break;
            case 45:
                fna.E(false);
                ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(gj7.g1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                hnh.a();
                DictationLid.b();
                cth.a();
                nxh.a(this.currentAccount);
                gj7.w1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                gj7.h1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                fna.H = 0;
                fna.M = 0;
                fna.P = false;
                fna.N = false;
                fna.O = false;
                fna.Y0 = 3;
                fna.Z0 = 3;
                fna.a1 = 3;
                fna.r1 = 3;
                fna.Z = 2;
                fna.R(2);
                fna.I(false);
                fna.H(false);
                fna.D(false);
                getNotificationCenter().k(i3, new Object[0]);
                gm9.i0();
                nf8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str8 : sharedPreferences.getAll().keySet()) {
                    if (str8.contains("show_gift_for_") || str8.contains("bdayhint_") || str8.contains("bdayanim_") || str8.startsWith("ask_paid_message_") || str8.startsWith("topicssidetabs")) {
                        edit9.remove(str8);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = gj7.w1(this.currentAccount).c4.edit();
                for (String str9 : gj7.w1(this.currentAccount).c4.getAll().keySet()) {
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
                int i10 = 0;
                while (true) {
                    if (i10 < 4) {
                        if (strArr[i10].equals(debugOverride)) {
                            i5 = i10;
                        } else {
                            i10++;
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
                int i11 = 0;
                while (true) {
                    if (i11 < 3) {
                        if (strArr2[i11].equals(debugOverride2)) {
                            i5 = i11;
                        } else {
                            i11++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i5 + 1) % 3]);
                this.a.j3.O(true);
                z = true;
                break;
            case 49:
                nm.h3(new lj7(xl7.b0(this.currentAccount), (byte) 2));
                u41.b0(this).Q(2131624084, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
            case 51:
                presentFragment(new px9(null, (byte) 0));
                z = true;
                break;
            case 52:
                presentFragment(new px9(null, (byte) 1));
                z = true;
                break;
            case 53:
                ?? q4fVar = new q4f();
                q4fVar.e = true;
                presentFragment((e) q4fVar);
                z = true;
                break;
            case 55:
                ysa.m0(this, new sd((byte) 10));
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
                eta n = eta.n(this.currentAccount);
                if (!n.r()) {
                    u41.b0(this).Q(2131624084, 36, "This session is not the SIM binding primary: nothing is reported").j();
                } else {
                    Utilities.d.b(new kg4(n, new av1(this, str6, (byte) 15), i5, (byte) 15));
                }
                z = true;
                break;
        }
        if (d3fVar.a == 4) {
            this.a.j3.O(z);
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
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
