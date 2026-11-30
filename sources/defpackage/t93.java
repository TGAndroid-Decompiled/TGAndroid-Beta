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
public final class t93 extends ecc {
    public static void b0(String str, StringBuilder sb) {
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
    public final void X(ArrayList arrayList, ccc cccVar) {
        arrayList.add(tac.u("Contacts and chats"));
        arrayList.add(tac.e(1, sc6.M0(2131751586, null)));
        arrayList.add(tac.e(2, sc6.M0(2131751580, null)));
        arrayList.add(tac.e(3, sc6.M0(2131751579, null)));
        arrayList.add(tac.e(4, sc6.M0(2131751578, null)));
        arrayList.add(tac.e(5, sc6.M0(2131751581, null)));
        arrayList.add(tac.C(null));
        arrayList.add(tac.u("Data"));
        arrayList.add(tac.e(8, sc6.M0(2131751600, null)));
        arrayList.add(tac.e(45, "Forget all hints"));
        arrayList.add(tac.e(35, "Reload app config"));
        boolean z = g11.a;
        arrayList.add(tac.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(tac.C(null));
        arrayList.add(tac.u("App"));
        a.t();
        a.m();
        arrayList.add(tac.e(10, sc6.M0(2131751601, null)));
        arrayList.add(tac.e(37, "Make Memory Dump"));
        tac i = tac.i(42, "Experimental settings");
        im0 im0Var = mkd.a;
        im0Var.a();
        i.L(im0Var.d);
        arrayList.add(i);
        arrayList.add(tac.C(null));
        arrayList.add(tac.u("Interface"));
        gl.Q1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            tac i3 = tac.i(34, sc6.M0(2131751577, null));
            i3.L(kha.R0);
            arrayList.add(i3);
        }
        if (kha.e() && i2 >= 31) {
            tac i4 = tac.i(31, "New GPU blur");
            i4.L(kha.X);
            arrayList.add(i4);
        }
        tac i5 = tac.i(36, "Force Forum Tabs");
        i5.L(kha.m);
        arrayList.add(i5);
        tac i6 = tac.i(39, "Frame metrics");
        i6.L(kha.o);
        arrayList.add(i6);
        tac i7 = tac.i(46, sc6.M0(2131751789, null));
        i7.L(kha.D0);
        arrayList.add(i7);
        arrayList.add(tac.C(null));
        arrayList.add(tac.u("Camera and media"));
        tac i8 = tac.i(7, sc6.M0(2131751589, null));
        i8.L(kha.v0);
        arrayList.add(i8);
        tac i9 = tac.i(23, sc6.M0(2131751591, null));
        i9.L(ks3.g0(getParentActivity()));
        arrayList.add(i9);
        tac i10 = tac.i(24, "SurfaceView in stories");
        i10.L(kha.Y);
        arrayList.add(i10);
        tac i11 = tac.i(33, "Video qualities debug");
        i11.L(kha.N0);
        arrayList.add(i11);
        arrayList.add(tac.C(null));
        arrayList.add(tac.u("Calls"));
        arrayList.add(tac.e(9, sc6.M0(2131751602, null)));
        arrayList.add(tac.C(null));
        arrayList.add(tac.u("WebView"));
        arrayList.add(tac.e(15, sc6.M0(2131751598, null)));
        tac i12 = tac.i(16, sc6.M0(2131751587, null));
        i12.L(kha.F0);
        arrayList.add(i12);
        tac i13 = tac.i(32, "Adaptive browser colors");
        i13.L(kha.s0);
        arrayList.add(i13);
        tac i14 = tac.i(26, "Invoice Payment");
        i14.L(kha.a0);
        arrayList.add(i14);
        arrayList.add(tac.C(null));
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131751603, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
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
        switch (tacVar.d) {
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
                rg7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new je7(messagesStorage, -1, (byte) 2));
                z = true;
                break;
            case 6:
                g11.a = !g11.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g11.a).commit();
                if (g11.a) {
                    km8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        yc4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        yc4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                kha.v0 = !kha.v0;
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putBoolean("inappCamera", kha.v0);
                edit.apply();
                z = true;
                break;
            case 8:
                rg7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.c(new pe7(messagesStorage2, (byte) 13));
                jf2 e2 = jf2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().Y3.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                z = true;
                break;
            case 9:
                pnc.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                kha.U = !kha.U;
                SharedPreferences.Editor edit2 = ce7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", kha.U);
                edit2.apply();
                break;
            case 12:
                kha.f1 = null;
                kha.x();
                ep7.e().k(ep7.T4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().v3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(ep7.s1, new Object[0]);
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
                kha.J();
                Activity parentActivity = getParentActivity();
                if (kha.F0) {
                    i = 2131751575;
                } else {
                    i = 2131751576;
                }
                Toast.makeText(parentActivity, sc6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                kha.V = !kha.V;
                SharedPreferences.Editor edit3 = ce7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", kha.V);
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
                koe.a((LaunchActivity) getParentActivity(), !kha.t1, true);
                z = true;
                break;
            case 19:
                getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new q93(this, (byte) 0));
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
                    Long i1 = gl.i1(str7 + i5 + "/cpufreq/cpuinfo_min_freq");
                    Long i12 = gl.i1(str7 + i5 + "/cpufreq/cpuinfo_cur_freq");
                    Long i13 = gl.i1(str7 + i5 + "/cpufreq/cpuinfo_max_freq");
                    Long i14 = gl.i1(str7 + i5 + "/cpu_capacity");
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
                String j1 = gl.j1("/sys/kernel/gpu/gpu_model");
                if (j1 != null) {
                    sb2.append("GPU: ");
                    sb2.append(j1);
                    Long i15 = gl.i1("/sys/kernel/gpu/gpu_min_clock");
                    Long i16 = gl.i1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long i17 = gl.i1("/sys/kernel/gpu/gpu_max_clock");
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
                sb2.append(gl.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb2.append(", total=");
                sb2.append(gl.j0(memoryInfo.totalMem, false, false));
                sb2.append(", avail=");
                sb2.append(gl.j0(memoryInfo.availMem, false, false));
                sb2.append(", low?=");
                sb2.append(memoryInfo.lowMemory);
                sb2.append(" (threshold=");
                sb2.append(gl.j0(memoryInfo.threshold, false, false));
                sb2.append(")\nCurrent class: ");
                sb2.append(kha.w(kha.o()));
                sb2.append(", measured: ");
                sb2.append(kha.w(kha.u()));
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
                b0("video/avc", sb2);
                b0("video/hevc", sb2);
                b0("video/x-vnd.on2.vp8", sb2);
                b0("video/x-vnd.on2.vp9", sb2);
                showDialog(new s93(this, getParentActivity(), sb2.toString()));
                z = true;
                break;
            case 21:
                String str8 = "";
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = kha.o();
                int u = kha.u();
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
                SpannableStringBuilder T2 = gl.T2(str2.concat(str3));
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
                SpannableStringBuilder T22 = gl.T2(str4.concat(str5));
                if (o == 0) {
                    str6 = "**LOW**";
                } else {
                    str6 = "LOW";
                }
                if (u == 0) {
                    str8 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{T2, T22, gl.T2(str6.concat(str8))}, new r93(u, (byte) 0));
                km8.y(null, 2131752562, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 40:
            default:
                return;
            case 23:
                boolean g0 = ks3.g0(getParentActivity());
                ce7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751590;
                    } else {
                        i2 = 2131751592;
                    }
                    Toast.makeText(parentActivity3, sc6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                kha.M();
                while (i3 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i3)).clearSheets();
                    i3++;
                }
                z = true;
                break;
            case 25:
                kha.L();
                z = true;
                break;
            case 26:
                kha.K();
                z = true;
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                break;
            case 29:
                uo0.a();
                tq0.b();
                mp0.a();
                bfa.c();
                z = true;
                break;
            case 30:
                q40.a();
                z = true;
                break;
            case 31:
                kha.O();
                z = true;
                break;
            case 32:
                kha.I();
                z = true;
                break;
            case 33:
                kha.N0 = !kha.N0;
                SharedPreferences.Editor edit4 = ce7.e1().edit();
                edit4.putBoolean("debugVideoQualities", kha.N0);
                edit4.apply();
                z = true;
                break;
            case 34:
                kha.R0 = !kha.R0;
                gl.a = null;
                SharedPreferences.Editor edit5 = ce7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", kha.R0);
                edit5.apply();
                z = true;
                break;
            case 35:
                ce7.s1(this.currentAccount).a3(true);
                z = true;
                break;
            case 36:
                kha.m = !kha.m;
                SharedPreferences.Editor edit6 = ce7.e1().edit();
                edit6.putBoolean("forceForumTabs", kha.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                yc4.j();
                yc4.c(true);
                z = true;
                break;
            case 38:
                kha.n = !kha.n;
                SharedPreferences.Editor edit7 = ce7.e1().edit();
                edit7.putBoolean("fastWallpaperDisabled", kha.n);
                edit7.apply();
                z = true;
                break;
            case 39:
                kha.o = !kha.o;
                SharedPreferences.Editor edit8 = ce7.e1().edit();
                edit8.putBoolean("frameMetricsEnabled", kha.o);
                edit8.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit9 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !kha.c1;
                kha.c1 = z2;
                edit9.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 42:
                im0 im0Var = mkd.a;
                synchronized (im0Var) {
                    if (!im0Var.b) {
                        SharedPreferences sharedPreferences = mea.a;
                        im0Var.c = sharedPreferences.contains("experimental_settings_allowed");
                        im0Var.d = sharedPreferences.getBoolean("experimental_settings_allowed", true);
                        im0Var.b = true;
                    }
                    boolean z3 = !im0Var.d;
                    im0Var.d = z3;
                    im0Var.c = true;
                    im0Var.b = true;
                    mea.a.edit().putBoolean("experimental_settings_allowed", z3).apply();
                }
                z = true;
                break;
            case 43:
                while (i3 < 4) {
                    if (pdc.h(i3).o()) {
                        rg7 a0 = rg7.a0(i3);
                        a0.a.c(new pe7(a0, (byte) 4));
                    }
                    i3++;
                }
                e31.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                kha.G0 = !kha.G0;
                ce7.e1().edit().putBoolean("widgetStaticLayers", kha.G0).apply();
                z = true;
                break;
            case 45:
                kha.C(false);
                uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(ce7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                fre.a();
                DictationLid.b();
                t1f.a(this.currentAccount);
                ce7.s1(this.currentAccount).Z3.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                ce7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                kha.I = 0;
                kha.N = 0;
                kha.Q = false;
                kha.O = false;
                kha.P = false;
                kha.Y0 = 3;
                kha.Z0 = 3;
                kha.a1 = 3;
                kha.r1 = 3;
                kha.b0 = 2;
                kha.Q(2);
                kha.G(false);
                kha.F(false);
                kha.B(false);
                getNotificationCenter().k(ep7.s1, new Object[0]);
                og9.Y();
                y88.e(this.currentAccount).a();
                SharedPreferences sharedPreferences2 = getMessagesController().Y3;
                SharedPreferences.Editor edit10 = sharedPreferences2.edit();
                edit10.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str9 : sharedPreferences2.getAll().keySet()) {
                    if (str9.contains("show_gift_for_") || str9.contains("bdayhint_") || str9.contains("bdayanim_") || str9.startsWith("ask_paid_message_") || str9.startsWith("topicssidetabs")) {
                        edit10.remove(str9);
                    }
                }
                edit10.apply();
                SharedPreferences.Editor edit11 = ce7.s1(this.currentAccount).X3.edit();
                for (String str10 : ce7.s1(this.currentAccount).X3.getAll().keySet()) {
                    if (str10.startsWith("dialog_bar_botver")) {
                        edit11.remove(str10);
                    }
                }
                edit11.apply();
                z = true;
                break;
            case 46:
                kha.D0 = !kha.D0;
                SharedPreferences.Editor edit12 = ce7.e1().edit();
                edit12.putBoolean("compactMode", kha.D0);
                edit12.apply();
                pqb.j(false, false);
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
                gl.d3(new pe7(rg7.a0(this.currentAccount), (byte) 1));
                e31.b0(this).Q(2131624068, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
        }
        if (tacVar.a == 4) {
            this.a.g3.O(z);
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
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
