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
public final class fc3 extends vjc {
    public static void e0(String str, StringBuilder sb) {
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
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        arrayList.add(iic.v("Contacts and chats"));
        arrayList.add(iic.e(1, ii6.M0(2131751588, null)));
        arrayList.add(iic.e(2, ii6.M0(2131751582, null)));
        arrayList.add(iic.e(3, ii6.M0(2131751581, null)));
        arrayList.add(iic.e(4, ii6.M0(2131751580, null)));
        arrayList.add(iic.e(5, ii6.M0(2131751583, null)));
        arrayList.add(iic.E(null));
        arrayList.add(iic.v("Data"));
        arrayList.add(iic.e(8, ii6.M0(2131751602, null)));
        arrayList.add(iic.e(45, "Forget all hints"));
        arrayList.add(iic.e(35, "Reload app config"));
        boolean z = o21.a;
        arrayList.add(iic.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(iic.E(null));
        arrayList.add(iic.v("App"));
        a.t();
        a.m();
        arrayList.add(iic.e(10, ii6.M0(2131751603, null)));
        arrayList.add(iic.e(37, "Make Memory Dump"));
        arrayList.add(iic.E(null));
        arrayList.add(iic.v(ii6.M0(2131745117, null)));
        arrayList.add(iic.e(51, ii6.M0(2131745624, null)));
        arrayList.add(iic.e(52, ii6.M0(2131753904, null)));
        arrayList.add(iic.e(53, ii6.M0(2131749051, null)));
        arrayList.add(iic.E(null));
        arrayList.add(iic.v("Interface"));
        bm.S1();
        if (Build.VERSION.SDK_INT >= 28) {
            iic i = iic.i(34, ii6.M0(2131751579, null));
            i.N(hoa.R0);
            arrayList.add(i);
        }
        iic i2 = iic.i(36, "Force Forum Tabs");
        i2.N(hoa.m);
        arrayList.add(i2);
        iic i3 = iic.i(50, "New profile design");
        i3.N(hoa.n);
        arrayList.add(i3);
        iic i4 = iic.i(39, "Frame metrics");
        i4.N(hoa.o);
        arrayList.add(i4);
        arrayList.add(iic.E(null));
        arrayList.add(iic.v("Camera and media"));
        iic i5 = iic.i(7, ii6.M0(2131751591, null));
        i5.N(hoa.u0);
        arrayList.add(i5);
        iic i6 = iic.i(23, ii6.M0(2131751593, null));
        i6.N(bv3.g0(getParentActivity()));
        arrayList.add(i6);
        iic i7 = iic.i(24, "SurfaceView in stories");
        i7.N(hoa.X);
        arrayList.add(i7);
        iic i8 = iic.i(33, "Video qualities debug");
        i8.N(hoa.N0);
        arrayList.add(i8);
        arrayList.add(iic.E(null));
        arrayList.add(iic.v("Calls"));
        arrayList.add(iic.e(9, ii6.M0(2131751604, null)));
        arrayList.add(iic.E(null));
        arrayList.add(iic.v("WebView"));
        arrayList.add(iic.e(15, ii6.M0(2131751600, null)));
        iic i9 = iic.i(16, ii6.M0(2131751589, null));
        i9.N(hoa.F0);
        arrayList.add(i9);
        iic i10 = iic.i(32, "Adaptive browser colors");
        i10.N(hoa.r0);
        arrayList.add(i10);
        iic i11 = iic.i(26, "Invoice Payment");
        i11.N(hoa.Z);
        arrayList.add(i11);
        arrayList.add(iic.E(null));
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131751605, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        boolean z;
        int i;
        long j;
        Long l;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        int i3 = sv7.u1;
        String str6 = "";
        int i4 = 0;
        switch (iicVar.d) {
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
                am7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new tj7(messagesStorage, -1, (byte) 2));
                z = true;
                break;
            case 6:
                o21.a = !o21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                if (o21.a) {
                    dt8.r(a.s, new StringBuilder("app start time = "));
                    try {
                        cg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        cg4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                hoa.u0 = !hoa.u0;
                SharedPreferences.Editor edit = mj7.e1().edit();
                edit.putBoolean("inappCamera", hoa.u0);
                edit.apply();
                z = true;
                break;
            case 8:
                am7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new yj7(messagesStorage2, (byte) 15));
                hh2 e2 = hh2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().a4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                u5f.a();
                z = true;
                break;
            case 9:
                jvc.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                hoa.U = !hoa.U;
                SharedPreferences.Editor edit2 = mj7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", hoa.U);
                edit2.apply();
                break;
            case 12:
                hoa.f1 = null;
                hoa.x();
                sv7.e().k(sv7.V4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().x3;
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
                hoa.J();
                Activity parentActivity = getParentActivity();
                if (hoa.F0) {
                    i = 2131751577;
                } else {
                    i = 2131751578;
                }
                Toast.makeText(parentActivity, ii6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                hoa.V = !hoa.V;
                SharedPreferences.Editor edit3 = mj7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", hoa.V);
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
                rxe.a((LaunchActivity) getParentActivity(), !hoa.t1, true);
                z = true;
                break;
            case 19:
                getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new cc3(this, (byte) 0));
                z = true;
                break;
            case 20:
                int i5 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                while (i6 < i5) {
                    StringBuilder sb2 = new StringBuilder("/sys/devices/system/cpu/cpu");
                    sb2.append(i6);
                    long j10 = j2;
                    sb2.append("/cpufreq/cpuinfo_min_freq");
                    Long k1 = bm.k1(sb2.toString());
                    Long k12 = bm.k1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_cur_freq");
                    Long k13 = bm.k1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                    Long k14 = bm.k1("/sys/devices/system/cpu/cpu" + i6 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i6);
                    sb.append(" ");
                    if (k1 != null) {
                        sb.append("min=");
                        l = k12;
                        sb.append(k1.longValue() / 1000);
                        sb.append(" ");
                        j3++;
                        j10 = (k1.longValue() / 1000) + j10;
                    } else {
                        l = k12;
                    }
                    if (l != null) {
                        sb.append("cur=");
                        sb.append(l.longValue() / 1000);
                        sb.append(" ");
                        j5++;
                        j4 = (l.longValue() / 1000) + j4;
                    }
                    if (k13 != null) {
                        sb.append("max=");
                        sb.append(k13.longValue() / 1000);
                        sb.append(" ");
                        j7++;
                        j6 = (k13.longValue() / 1000) + j6;
                    }
                    if (k14 != null) {
                        sb.append("cpc=");
                        sb.append(k14);
                        sb.append(" ");
                        j9++;
                        j8 = k14.longValue() + j8;
                    }
                    sb.append("\n");
                    i6++;
                    j2 = j10;
                }
                long j11 = j2;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Build.MANUFACTURER);
                sb3.append(", ");
                sb3.append(Build.MODEL);
                sb3.append(" (");
                sb3.append(Build.PRODUCT);
                sb3.append(", ");
                sb3.append(Build.DEVICE);
                sb3.append(")  (android ");
                int i7 = Build.VERSION.SDK_INT;
                sb3.append(i7);
                sb3.append(")\n");
                if (i7 >= 31) {
                    sb3.append("SoC: ");
                    sb3.append(Build.SOC_MANUFACTURER);
                    sb3.append(", ");
                    sb3.append(Build.SOC_MODEL);
                    sb3.append("\n");
                }
                String l1 = bm.l1("/sys/kernel/gpu/gpu_model");
                if (l1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(l1);
                    Long k15 = bm.k1("/sys/kernel/gpu/gpu_min_clock");
                    Long k16 = bm.k1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long k17 = bm.k1("/sys/kernel/gpu/gpu_max_clock");
                    if (k15 != null) {
                        sb3.append(", min=");
                        j = j3;
                        sb3.append(k15.longValue() / 1000);
                    } else {
                        j = j3;
                    }
                    if (k16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(k16.longValue() / 1000);
                    }
                    if (k17 != null) {
                        sb3.append(", max=");
                        sb3.append(k17.longValue() / 1000);
                    }
                    sb3.append("\n");
                } else {
                    j = j3;
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(bm.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(bm.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(bm.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(bm.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(hoa.w(hoa.o()));
                sb3.append(", measured: ");
                sb3.append(hoa.w(hoa.u()));
                if (i7 >= 31) {
                    sb3.append(", suggest=");
                    sb3.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb3.append("\n");
                sb3.append(i5);
                sb3.append(" CPUs");
                if (j > 0) {
                    sb3.append(", avgMinFreq=");
                    sb3.append(j11 / j);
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
                e0("video/avc", sb3);
                e0("video/hevc", sb3);
                e0("video/x-vnd.on2.vp8", sb3);
                e0("video/x-vnd.on2.vp9", sb3);
                showDialog(new ec3(this, getParentActivity(), sb3.toString()));
                z = true;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = hoa.o();
                int u = hoa.u();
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
                SpannableStringBuilder V2 = bm.V2(str.concat(str2));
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
                SpannableStringBuilder V22 = bm.V2(str3.concat(str4));
                if (o == 0) {
                    str5 = "**LOW**";
                } else {
                    str5 = "LOW";
                }
                if (u == 0) {
                    str6 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{V2, V22, bm.V2(str5.concat(str6))}, new dc3(u, (byte) 0));
                dt8.z(null, 2131752564, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 31:
            case 38:
            case 40:
            case 42:
            case 46:
            default:
                return;
            case 23:
                boolean g0 = bv3.g0(getParentActivity());
                mj7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751592;
                    } else {
                        i2 = 2131751594;
                    }
                    Toast.makeText(parentActivity3, ii6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                hoa.M();
                while (i4 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i4)).clearSheets();
                    i4++;
                }
                z = true;
                break;
            case 25:
                hoa.L();
                z = true;
                break;
            case 26:
                hoa.K();
                z = true;
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                break;
            case 29:
                dq0.a();
                cs0.b();
                vq0.a();
                wla.c();
                z = true;
                break;
            case 30:
                z50.a();
                z = true;
                break;
            case 32:
                hoa.I();
                z = true;
                break;
            case 33:
                hoa.N0 = !hoa.N0;
                SharedPreferences.Editor edit4 = mj7.e1().edit();
                edit4.putBoolean("debugVideoQualities", hoa.N0);
                edit4.apply();
                z = true;
                break;
            case 34:
                hoa.R0 = !hoa.R0;
                bm.a = null;
                SharedPreferences.Editor edit5 = mj7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", hoa.R0);
                edit5.apply();
                z = true;
                break;
            case 35:
                mj7.s1(this.currentAccount).a3(true);
                z = true;
                break;
            case 36:
                hoa.m = !hoa.m;
                SharedPreferences.Editor edit6 = mj7.e1().edit();
                edit6.putBoolean("forceForumTabs", hoa.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                cg4.j();
                cg4.c(true);
                z = true;
                break;
            case 39:
                hoa.o = !hoa.o;
                SharedPreferences.Editor edit7 = mj7.e1().edit();
                edit7.putBoolean("frameMetricsEnabled", hoa.o);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !hoa.c1;
                hoa.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 43:
                while (i4 < 4) {
                    if (glc.h(i4).o()) {
                        am7 a0 = am7.a0(i4);
                        a0.a.b(new yj7(a0, (byte) 4));
                    }
                    i4++;
                }
                m41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                hoa.G0 = !hoa.G0;
                mj7.e1().edit().putBoolean("widgetStaticLayers", hoa.G0).apply();
                z = true;
                break;
            case 45:
                hoa.C(false);
                e37.i(e37.i(e37.i(e37.i(e37.i(e37.i(e37.i(e37.i(e37.i(e37.i(mj7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                wze.a();
                DictationLid.b();
                u5f.a();
                gaf.a(this.currentAccount);
                mj7.s1(this.currentAccount).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                mj7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                hoa.I = 0;
                hoa.N = 0;
                hoa.Q = false;
                hoa.O = false;
                hoa.P = false;
                hoa.Y0 = 3;
                hoa.Z0 = 3;
                hoa.a1 = 3;
                hoa.r1 = 3;
                hoa.a0 = 2;
                hoa.P(2);
                hoa.G(false);
                hoa.F(false);
                hoa.B(false);
                getNotificationCenter().k(i3, new Object[0]);
                zm9.b0();
                rf8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().a4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str7 : sharedPreferences.getAll().keySet()) {
                    if (str7.contains("show_gift_for_") || str7.contains("bdayhint_") || str7.contains("bdayanim_") || str7.startsWith("ask_paid_message_") || str7.startsWith("topicssidetabs")) {
                        edit9.remove(str7);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = mj7.s1(this.currentAccount).Z3.edit();
                for (String str8 : mj7.s1(this.currentAccount).Z3.getAll().keySet()) {
                    if (str8.startsWith("dialog_bar_botver")) {
                        edit10.remove(str8);
                    }
                }
                edit10.apply();
                z = true;
                break;
            case 47:
                String[] strArr = {"", "java", "opensles", "auto"};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i8 = 0;
                while (true) {
                    if (i8 < 4) {
                        if (strArr[i8].equals(debugOverride)) {
                            i4 = i8;
                        } else {
                            i8++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i4 + 1) % 4]);
                this.a.h3.O(true);
                z = true;
                break;
            case 48:
                String[] strArr2 = {"", "reference", "custom"};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i9 = 0;
                while (true) {
                    if (i9 < 3) {
                        if (strArr2[i9].equals(debugOverride2)) {
                            i4 = i9;
                        } else {
                            i9++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i4 + 1) % 3]);
                this.a.h3.O(true);
                z = true;
                break;
            case 49:
                bm.f3(new yj7(am7.a0(this.currentAccount), (byte) 1));
                m41.b0(this).Q(2131624069, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
            case 50:
                hoa.n = !hoa.n;
                mj7.e1().edit().putBoolean("profileNewDesign", hoa.n).apply();
                z = true;
                break;
            case 51:
                presentFragment(new jy9(null, (byte) 0));
                z = true;
                break;
            case 52:
                presentFragment(new jy9(null, (byte) 1));
                z = true;
                break;
            case 53:
                ?? vjcVar = new vjc();
                vjcVar.e = true;
                presentFragment((e) vjcVar);
                z = true;
                break;
        }
        if (iicVar.a == 4) {
            this.a.h3.O(z);
        }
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
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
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
