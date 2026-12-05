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
public final class jb3 extends chc {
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
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        arrayList.add(rfc.v("Contacts and chats"));
        arrayList.add(rfc.e(1, ag6.M0(2131751586, null)));
        arrayList.add(rfc.e(2, ag6.M0(2131751580, null)));
        arrayList.add(rfc.e(3, ag6.M0(2131751579, null)));
        arrayList.add(rfc.e(4, ag6.M0(2131751578, null)));
        arrayList.add(rfc.e(5, ag6.M0(2131751581, null)));
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v("Data"));
        arrayList.add(rfc.e(8, ag6.M0(2131751600, null)));
        arrayList.add(rfc.e(45, "Forget all hints"));
        arrayList.add(rfc.e(35, "Reload app config"));
        boolean z = e21.a;
        arrayList.add(rfc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v("App"));
        a.t();
        a.m();
        arrayList.add(rfc.e(10, ag6.M0(2131751601, null)));
        arrayList.add(rfc.e(37, "Make Memory Dump"));
        rfc i = rfc.i(42, "Experimental settings");
        gn0 gn0Var = aqd.a;
        gn0Var.a();
        i.M(gn0Var.d);
        arrayList.add(i);
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v("Interface"));
        pl.R1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            rfc i3 = rfc.i(34, ag6.M0(2131751577, null));
            i3.M(tla.Q0);
            arrayList.add(i3);
        }
        if (tla.e() && i2 >= 31) {
            rfc i4 = rfc.i(31, "New GPU blur");
            i4.M(tla.W);
            arrayList.add(i4);
        }
        rfc i5 = rfc.i(36, "Force Forum Tabs");
        i5.M(tla.m);
        arrayList.add(i5);
        rfc i6 = rfc.i(39, "Frame metrics");
        i6.M(tla.n);
        arrayList.add(i6);
        rfc i7 = rfc.i(46, ag6.M0(2131751789, null));
        i7.M(tla.C0);
        arrayList.add(i7);
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v("Camera and media"));
        rfc i8 = rfc.i(7, ag6.M0(2131751589, null));
        i8.M(tla.u0);
        arrayList.add(i8);
        rfc i9 = rfc.i(23, ag6.M0(2131751591, null));
        i9.M(eu3.g0(getParentActivity()));
        arrayList.add(i9);
        rfc i10 = rfc.i(24, "SurfaceView in stories");
        i10.M(tla.X);
        arrayList.add(i10);
        rfc i11 = rfc.i(33, "Video qualities debug");
        i11.M(tla.M0);
        arrayList.add(i11);
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v("Calls"));
        arrayList.add(rfc.e(9, ag6.M0(2131751602, null)));
        arrayList.add(rfc.D(null));
        arrayList.add(rfc.v("WebView"));
        arrayList.add(rfc.e(15, ag6.M0(2131751598, null)));
        rfc i12 = rfc.i(16, ag6.M0(2131751587, null));
        i12.M(tla.E0);
        arrayList.add(i12);
        rfc i13 = rfc.i(32, "Adaptive browser colors");
        i13.M(tla.r0);
        arrayList.add(i13);
        rfc i14 = rfc.i(26, "Invoice Payment");
        i14.M(tla.Z);
        arrayList.add(i14);
        arrayList.add(rfc.D(null));
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131751603, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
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
        switch (rfcVar.d) {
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
                ak7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ph7(messagesStorage, -1, (byte) 3));
                z = true;
                break;
            case 6:
                e21.a = !e21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e21.a).commit();
                if (e21.a) {
                    xq8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        ef4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        ef4.g(e, true);
                        break;
                    }
                }
                z = true;
                break;
            case 7:
                tla.u0 = !tla.u0;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("inappCamera", tla.u0);
                edit.apply();
                z = true;
                break;
            case 8:
                ak7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new xh7(messagesStorage2, (byte) 14));
                qg2 e2 = qg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().a4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                y2f.a();
                z = true;
                break;
            case 9:
                psc.i(getParentActivity());
                z = true;
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                break;
            case 11:
                z = true;
                tla.T = !tla.T;
                SharedPreferences.Editor edit2 = kh7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", tla.T);
                edit2.apply();
                break;
            case 12:
                tla.e1 = null;
                tla.x();
                rt7.e().k(rt7.V4, new Object[0]);
                z = true;
                break;
            case 13:
                Set set = getMessagesController().x3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(rt7.u1, new Object[0]);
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
                tla.J();
                Activity parentActivity = getParentActivity();
                if (tla.E0) {
                    i = 2131751575;
                } else {
                    i = 2131751576;
                }
                Toast.makeText(parentActivity, ag6.M0(i, null), 0).show();
                z = true;
                break;
            case 17:
                tla.U = !tla.U;
                SharedPreferences.Editor edit3 = kh7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", tla.U);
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
                hue.a((LaunchActivity) getParentActivity(), !tla.s1, true);
                z = true;
                break;
            case 19:
                getMessagesController().a3(true);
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
                    Long j1 = pl.j1(str7 + i5 + "/cpufreq/cpuinfo_min_freq");
                    Long j12 = pl.j1(str7 + i5 + "/cpufreq/cpuinfo_cur_freq");
                    Long j13 = pl.j1(str7 + i5 + "/cpufreq/cpuinfo_max_freq");
                    Long j14 = pl.j1(str7 + i5 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i5);
                    sb.append(" ");
                    if (j1 != null) {
                        sb.append("min=");
                        str = str7;
                        sb.append(j1.longValue() / 1000);
                        sb.append(" ");
                        j = (j1.longValue() / 1000) + j;
                        j2++;
                    } else {
                        str = str7;
                    }
                    if (j12 != null) {
                        sb.append("cur=");
                        sb.append(j12.longValue() / 1000);
                        sb.append(" ");
                        j3 = (j12.longValue() / 1000) + j3;
                        j4++;
                    }
                    if (j13 != null) {
                        sb.append("max=");
                        sb.append(j13.longValue() / 1000);
                        sb.append(" ");
                        j5 = (j13.longValue() / 1000) + j5;
                        j6++;
                    }
                    if (j14 != null) {
                        sb.append("cpc=");
                        sb.append(j14);
                        sb.append(" ");
                        j7 = j14.longValue() + j7;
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
                String k1 = pl.k1("/sys/kernel/gpu/gpu_model");
                if (k1 != null) {
                    sb2.append("GPU: ");
                    sb2.append(k1);
                    Long j15 = pl.j1("/sys/kernel/gpu/gpu_min_clock");
                    Long j16 = pl.j1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long j17 = pl.j1("/sys/kernel/gpu/gpu_max_clock");
                    if (j15 != null) {
                        sb2.append(", min=");
                        sb2.append(j15.longValue() / 1000);
                    }
                    if (j16 != null) {
                        sb2.append(", mmin=");
                        sb2.append(j16.longValue() / 1000);
                    }
                    if (j17 != null) {
                        sb2.append(", max=");
                        sb2.append(j17.longValue() / 1000);
                    }
                    sb2.append("\n");
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb2.append("GLES Version: ");
                sb2.append(deviceConfigurationInfo.getGlEsVersion());
                sb2.append("\nMemory: class=");
                sb2.append(pl.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb2.append(", total=");
                sb2.append(pl.j0(memoryInfo.totalMem, false, false));
                sb2.append(", avail=");
                sb2.append(pl.j0(memoryInfo.availMem, false, false));
                sb2.append(", low?=");
                sb2.append(memoryInfo.lowMemory);
                sb2.append(" (threshold=");
                sb2.append(pl.j0(memoryInfo.threshold, false, false));
                sb2.append(")\nCurrent class: ");
                sb2.append(tla.w(tla.o()));
                sb2.append(", measured: ");
                sb2.append(tla.w(tla.u()));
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
                int o = tla.o();
                int u = tla.u();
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
                SpannableStringBuilder U2 = pl.U2(str2.concat(str3));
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
                SpannableStringBuilder U22 = pl.U2(str4.concat(str5));
                if (o == 0) {
                    str6 = "**LOW**";
                } else {
                    str6 = "LOW";
                }
                if (u == 0) {
                    str8 = " (measured)";
                }
                alertDialog$Builder.e(new CharSequence[]{U2, U22, pl.U2(str6.concat(str8))}, new hb3(u, (byte) 0));
                xq8.y(null, 2131752562, alertDialog$Builder, null);
                z = true;
                break;
            case 22:
            case 28:
            case 38:
            case 40:
            default:
                return;
            case 23:
                boolean g0 = eu3.g0(getParentActivity());
                kh7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Activity parentActivity3 = getParentActivity();
                    if (!g0) {
                        i2 = 2131751590;
                    } else {
                        i2 = 2131751592;
                    }
                    Toast.makeText(parentActivity3, ag6.M0(i2, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                break;
            case 24:
                tla.M();
                while (i3 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i3)).clearSheets();
                    i3++;
                }
                z = true;
                break;
            case 25:
                tla.L();
                z = true;
                break;
            case 26:
                tla.K();
                z = true;
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                break;
            case 29:
                sp0.a();
                rr0.b();
                kq0.a();
                ija.c();
                z = true;
                break;
            case 30:
                o50.a();
                z = true;
                break;
            case 31:
                tla.O();
                z = true;
                break;
            case 32:
                tla.I();
                z = true;
                break;
            case 33:
                tla.M0 = !tla.M0;
                SharedPreferences.Editor edit4 = kh7.e1().edit();
                edit4.putBoolean("debugVideoQualities", tla.M0);
                edit4.apply();
                z = true;
                break;
            case 34:
                tla.Q0 = !tla.Q0;
                pl.a = null;
                SharedPreferences.Editor edit5 = kh7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", tla.Q0);
                edit5.apply();
                z = true;
                break;
            case 35:
                kh7.s1(this.currentAccount).a3(true);
                z = true;
                break;
            case 36:
                tla.m = !tla.m;
                SharedPreferences.Editor edit6 = kh7.e1().edit();
                edit6.putBoolean("forceForumTabs", tla.m);
                edit6.apply();
                z = true;
                break;
            case 37:
                ef4.j();
                ef4.c(true);
                z = true;
                break;
            case 39:
                tla.n = !tla.n;
                SharedPreferences.Editor edit7 = kh7.e1().edit();
                edit7.putBoolean("frameMetricsEnabled", tla.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !tla.b1;
                tla.b1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                break;
            case 42:
                gn0 gn0Var = aqd.a;
                synchronized (gn0Var) {
                    if (!gn0Var.b) {
                        SharedPreferences sharedPreferences = tia.a;
                        gn0Var.c = sharedPreferences.contains("experimental_settings_allowed");
                        gn0Var.d = sharedPreferences.getBoolean("experimental_settings_allowed", true);
                        gn0Var.b = true;
                    }
                    boolean z3 = !gn0Var.d;
                    gn0Var.d = z3;
                    gn0Var.c = true;
                    gn0Var.b = true;
                    tia.a.edit().putBoolean("experimental_settings_allowed", z3).apply();
                }
                z = true;
                break;
            case 43:
                while (i3 < 4) {
                    if (nic.h(i3).o()) {
                        ak7 a0 = ak7.a0(i3);
                        a0.a.b(new xh7(a0, (byte) 4));
                    }
                    i3++;
                }
                c41.b0(this).Q(2131624000, 36, "Widget heights cleared").j();
                z = true;
                break;
            case 44:
                tla.F0 = !tla.F0;
                kh7.e1().edit().putBoolean("widgetStaticLayers", tla.F0).apply();
                z = true;
                break;
            case 45:
                tla.C(false);
                wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(kh7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                xwe.a();
                DictationLid.b();
                y2f.a();
                j7f.a(this.currentAccount);
                kh7.s1(this.currentAccount).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                kh7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                tla.H = 0;
                tla.M = 0;
                tla.P = false;
                tla.N = false;
                tla.O = false;
                tla.X0 = 3;
                tla.Y0 = 3;
                tla.Z0 = 3;
                tla.q1 = 3;
                tla.a0 = 2;
                tla.Q(2);
                tla.G(false);
                tla.F(false);
                tla.B(false);
                getNotificationCenter().k(rt7.u1, new Object[0]);
                vk9.a0();
                id8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences2 = getMessagesController().a4;
                SharedPreferences.Editor edit9 = sharedPreferences2.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str9 : sharedPreferences2.getAll().keySet()) {
                    if (str9.contains("show_gift_for_") || str9.contains("bdayhint_") || str9.contains("bdayanim_") || str9.startsWith("ask_paid_message_") || str9.startsWith("topicssidetabs")) {
                        edit9.remove(str9);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = kh7.s1(this.currentAccount).Z3.edit();
                for (String str10 : kh7.s1(this.currentAccount).Z3.getAll().keySet()) {
                    if (str10.startsWith("dialog_bar_botver")) {
                        edit10.remove(str10);
                    }
                }
                edit10.apply();
                z = true;
                break;
            case 46:
                tla.C0 = !tla.C0;
                SharedPreferences.Editor edit11 = kh7.e1().edit();
                edit11.putBoolean("compactMode", tla.C0);
                edit11.apply();
                lvb.j(false, false);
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
                pl.e3(new xh7(ak7.a0(this.currentAccount), (byte) 1));
                c41.b0(this).Q(2131624068, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                break;
        }
        if (rfcVar.a == 4) {
            this.a.g3.O(z);
        }
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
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
