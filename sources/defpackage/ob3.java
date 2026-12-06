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
public final class ob3 extends jhc {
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
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        arrayList.add(yfc.v("Contacts and chats"));
        arrayList.add(yfc.e(1, fg6.M0(2131751587, null)));
        arrayList.add(yfc.e(2, fg6.M0(2131751581, null)));
        arrayList.add(yfc.e(3, fg6.M0(2131751580, null)));
        arrayList.add(yfc.e(4, fg6.M0(2131751579, null)));
        arrayList.add(yfc.e(5, fg6.M0(2131751582, null)));
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v("Data"));
        arrayList.add(yfc.e(8, fg6.M0(2131751601, null)));
        arrayList.add(yfc.e(45, "Forget all hints"));
        arrayList.add(yfc.e(35, "Reload app config"));
        boolean z = j21.a;
        arrayList.add(yfc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v("App"));
        a.t();
        a.m();
        arrayList.add(yfc.e(10, fg6.M0(2131751602, null)));
        arrayList.add(yfc.e(37, "Make Memory Dump"));
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v(fg6.M0(2131745156, null)));
        arrayList.add(yfc.e(51, fg6.M0(2131745657, null)));
        arrayList.add(yfc.e(52, fg6.M0(2131753904, null)));
        arrayList.add(yfc.e(53, fg6.M0(2131749077, null)));
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v("Interface"));
        ul.R1();
        if (Build.VERSION.SDK_INT >= 28) {
            yfc i = yfc.i(34, fg6.M0(2131751578, null));
            i.M(fma.Q0);
            arrayList.add(i);
        }
        yfc i2 = yfc.i(36, "Force Forum Tabs");
        i2.M(fma.m);
        arrayList.add(i2);
        yfc i3 = yfc.i(50, "New profile design");
        i3.M(fma.n);
        arrayList.add(i3);
        yfc i4 = yfc.i(39, "Frame metrics");
        i4.M(fma.o);
        arrayList.add(i4);
        yfc i5 = yfc.i(46, fg6.M0(2131751790, null));
        i5.M(fma.C0);
        arrayList.add(i5);
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v("Camera and media"));
        yfc i6 = yfc.i(7, fg6.M0(2131751590, null));
        i6.M(fma.u0);
        arrayList.add(i6);
        yfc i7 = yfc.i(23, fg6.M0(2131751592, null));
        i7.M(iu3.g0(getParentActivity()));
        arrayList.add(i7);
        yfc i8 = yfc.i(24, "SurfaceView in stories");
        i8.M(fma.X);
        arrayList.add(i8);
        yfc i9 = yfc.i(33, "Video qualities debug");
        i9.M(fma.M0);
        arrayList.add(i9);
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v("Calls"));
        arrayList.add(yfc.e(9, fg6.M0(2131751603, null)));
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v("WebView"));
        arrayList.add(yfc.e(15, fg6.M0(2131751599, null)));
        yfc i10 = yfc.i(16, fg6.M0(2131751588, null));
        i10.M(fma.E0);
        arrayList.add(i10);
        yfc i11 = yfc.i(32, "Adaptive browser colors");
        i11.M(fma.r0);
        arrayList.add(i11);
        yfc i12 = yfc.i(26, "Invoice Payment");
        i12.M(fma.Z);
        arrayList.add(i12);
        arrayList.add(yfc.D(null));
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131751604, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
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
        int i3 = yt7.u1;
        String str6 = "";
        int i4 = 0;
        switch (yfcVar.d) {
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
                gk7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new vh7(messagesStorage, -1, (byte) 3));
                z = true;
                break;
            case 6:
                j21.a = !j21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", j21.a).commit();
                if (j21.a) {
                    er8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        if4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        if4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                fma.u0 = !fma.u0;
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putBoolean("inappCamera", fma.u0);
                edit.apply();
                z = true;
                break;
            case 8:
                gk7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new di7(messagesStorage2, (byte) 14));
                vg2 e2 = vg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().a4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                c3f.a();
                z = true;
                break;
            case 9:
                xsc.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                fma.U = !fma.U;
                SharedPreferences.Editor edit2 = qh7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", fma.U);
                edit2.apply();
                break;
            case 12:
                fma.e1 = null;
                fma.x();
                yt7.e().k(yt7.V4, new Object[0]);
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
                fma.J();
                Activity parentActivity = getParentActivity();
                if (fma.E0) {
                    i = 2131751576;
                } else {
                    i = 2131751577;
                }
                Toast.makeText(parentActivity, fg6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                fma.V = !fma.V;
                SharedPreferences.Editor edit3 = qh7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", fma.V);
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
                mue.a((LaunchActivity) getParentActivity(), !fma.s1, true);
                z = true;
                break;
            case 19:
                getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new lb3(this, (byte) 0));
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
                    Long j1 = ul.j1(sb2.toString());
                    Long j12 = ul.j1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_cur_freq");
                    Long j13 = ul.j1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                    Long j14 = ul.j1("/sys/devices/system/cpu/cpu" + i6 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i6);
                    sb.append(" ");
                    if (j1 != null) {
                        sb.append("min=");
                        l = j12;
                        sb.append(j1.longValue() / 1000);
                        sb.append(" ");
                        j3++;
                        j10 = (j1.longValue() / 1000) + j10;
                    } else {
                        l = j12;
                    }
                    if (l != null) {
                        sb.append("cur=");
                        sb.append(l.longValue() / 1000);
                        sb.append(" ");
                        j5++;
                        j4 = (l.longValue() / 1000) + j4;
                    }
                    if (j13 != null) {
                        sb.append("max=");
                        sb.append(j13.longValue() / 1000);
                        sb.append(" ");
                        j7++;
                        j6 = (j13.longValue() / 1000) + j6;
                    }
                    if (j14 != null) {
                        sb.append("cpc=");
                        sb.append(j14);
                        sb.append(" ");
                        j9++;
                        j8 = j14.longValue() + j8;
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
                String k1 = ul.k1("/sys/kernel/gpu/gpu_model");
                if (k1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(k1);
                    Long j15 = ul.j1("/sys/kernel/gpu/gpu_min_clock");
                    Long j16 = ul.j1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long j17 = ul.j1("/sys/kernel/gpu/gpu_max_clock");
                    if (j15 != null) {
                        sb3.append(", min=");
                        j = j3;
                        sb3.append(j15.longValue() / 1000);
                    } else {
                        j = j3;
                    }
                    if (j16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(j16.longValue() / 1000);
                    }
                    if (j17 != null) {
                        sb3.append(", max=");
                        sb3.append(j17.longValue() / 1000);
                    }
                    sb3.append("\n");
                } else {
                    j = j3;
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(ul.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(ul.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(ul.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(ul.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(fma.w(fma.o()));
                sb3.append(", measured: ");
                sb3.append(fma.w(fma.u()));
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
                d0("video/avc", sb3);
                d0("video/hevc", sb3);
                d0("video/x-vnd.on2.vp8", sb3);
                d0("video/x-vnd.on2.vp9", sb3);
                showDialog(new nb3(this, getParentActivity(), sb3.toString()));
                z = true;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = fma.o();
                int u = fma.u();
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
                SpannableStringBuilder U2 = ul.U2(str.concat(str2));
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
                SpannableStringBuilder U22 = ul.U2(str3.concat(str4));
                if (o == 0) {
                    str5 = "**LOW**";
                } else {
                    str5 = "LOW";
                }
                if (u == 0) {
                    str6 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{U2, U22, ul.U2(str5.concat(str6))}, new mb3(u, (byte) 0));
                er8.y(null, 2131752563, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 31:
            case 38:
            case 40:
            case 42:
            default:
                return;
            case 23:
                boolean g0 = iu3.g0(getParentActivity());
                qh7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751591;
                    } else {
                        i2 = 2131751593;
                    }
                    Toast.makeText(parentActivity3, fg6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                fma.M();
                while (i4 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i4)).clearSheets();
                    i4++;
                }
                z = true;
                break;
            case 25:
                fma.L();
                z = true;
                break;
            case 26:
                fma.K();
                z = true;
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                break;
            case 29:
                xp0.a();
                wr0.b();
                pq0.a();
                tja.c();
                z = true;
                break;
            case 30:
                t50.a();
                z = true;
                break;
            case 32:
                fma.I();
                z = true;
                break;
            case 33:
                fma.M0 = !fma.M0;
                SharedPreferences.Editor edit4 = qh7.e1().edit();
                edit4.putBoolean("debugVideoQualities", fma.M0);
                edit4.apply();
                z = true;
                break;
            case 34:
                fma.Q0 = !fma.Q0;
                ul.a = null;
                SharedPreferences.Editor edit5 = qh7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", fma.Q0);
                edit5.apply();
                z = true;
                break;
            case 35:
                qh7.s1(this.currentAccount).a3(true);
                z = true;
                break;
            case 36:
                fma.m = !fma.m;
                SharedPreferences.Editor edit6 = qh7.e1().edit();
                edit6.putBoolean("forceForumTabs", fma.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                if4.j();
                if4.c(true);
                z = true;
                break;
            case 39:
                fma.o = !fma.o;
                SharedPreferences.Editor edit7 = qh7.e1().edit();
                edit7.putBoolean("frameMetricsEnabled", fma.o);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !fma.b1;
                fma.b1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 43:
                while (i4 < 4) {
                    if (uic.h(i4).o()) {
                        gk7 a0 = gk7.a0(i4);
                        a0.a.b(new di7(a0, (byte) 4));
                    }
                    i4++;
                }
                h41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                fma.F0 = !fma.F0;
                qh7.e1().edit().putBoolean("widgetStaticLayers", fma.F0).apply();
                z = true;
                break;
            case 45:
                fma.C(false);
                ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(qh7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                bxe.a();
                DictationLid.b();
                c3f.a();
                n7f.a(this.currentAccount);
                qh7.s1(this.currentAccount).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                qh7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                fma.I = 0;
                fma.N = 0;
                fma.Q = false;
                fma.O = false;
                fma.P = false;
                fma.X0 = 3;
                fma.Y0 = 3;
                fma.Z0 = 3;
                fma.q1 = 3;
                fma.a0 = 2;
                fma.P(2);
                fma.G(false);
                fma.F(false);
                fma.B(false);
                getNotificationCenter().k(i3, new Object[0]);
                gl9.a0();
                pd8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().a4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str7 : sharedPreferences.getAll().keySet()) {
                    if (str7.contains("show_gift_for_") || str7.contains("bdayhint_") || str7.contains("bdayanim_") || str7.startsWith("ask_paid_message_") || str7.startsWith("topicssidetabs")) {
                        edit9.remove(str7);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = qh7.s1(this.currentAccount).Z3.edit();
                for (String str8 : qh7.s1(this.currentAccount).Z3.getAll().keySet()) {
                    if (str8.startsWith("dialog_bar_botver")) {
                        edit10.remove(str8);
                    }
                }
                edit10.apply();
                z = true;
                break;
            case 46:
                fma.C0 = !fma.C0;
                SharedPreferences.Editor edit11 = qh7.e1().edit();
                edit11.putBoolean("compactMode", fma.C0);
                edit11.apply();
                svb.j(false, false);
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
                ul.e3(new di7(gk7.a0(this.currentAccount), (byte) 1));
                h41.b0(this).Q(2131624069, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
            case 50:
                fma.n = !fma.n;
                qh7.e1().edit().putBoolean("profileNewDesign", fma.n).apply();
                z = true;
                break;
            case 51:
                presentFragment(new mw9(null, (byte) 0));
                z = true;
                break;
            case 52:
                presentFragment(new mw9(null, (byte) 1));
                z = true;
                break;
            case 53:
                ?? jhcVar = new jhc();
                jhcVar.e = true;
                presentFragment((e) jhcVar);
                z = true;
                break;
        }
        if (yfcVar.a == 4) {
            this.a.h3.O(z);
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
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
    public final ce9 getListViewForSimpleGlass() {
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
