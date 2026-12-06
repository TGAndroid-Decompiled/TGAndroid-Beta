package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.graphics.RectF;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class cx8 implements sd9 {
    public int a = 0;
    public final Context b;
    public final ProfileActivity c;

    public cx8(ProfileActivity profileActivity, Context context) {
        this.c = profileActivity;
        this.b = context;
    }

    public final void a(Context context, int i) {
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        long j;
        Long l;
        int i4;
        long j2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = yt7.u1;
        if (i == 0) {
            this.c.getUserConfig().V = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.s7;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.s7;
            profileActivity2.getContactsController().A(0L, false);
        } else if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.s7;
            profileActivity3.getContactsController().K();
        } else if (i == 3) {
            this.c.getMessagesController().A0();
        } else if (i == 4) {
            j21.a = !j21.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", j21.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.s7;
            profileActivity4.p4();
            this.c.d.f();
            if (j21.a) {
                er8.q(a.s, new StringBuilder("app start time = "));
                try {
                    if4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        } else if (i == 5) {
            fma.u0 = !fma.u0;
            SharedPreferences.Editor edit = qh7.e1().edit();
            edit.putBoolean("inappCamera", fma.u0);
            edit.apply();
        } else if (i == 6) {
            gk7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.b(new di7(messagesStorage, (byte) 14));
            DictationLid.b();
            c3f.a();
            fma.C(false);
            ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(ez6.i(qh7.e1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            bxe.a();
            i6 = ((e) this.c).currentAccount;
            qh7.s1(i6).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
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
            i7 = ((e) this.c).currentAccount;
            vg2 e2 = vg2.e(i7);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i11, new Object[0]);
            gl9.a0();
            i8 = ((e) this.c).currentAccount;
            pd8.e(i8).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().a4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            ez6.i(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str6 : sharedPreferences.getAll().keySet()) {
                if (str6.contains("show_gift_for_") || str6.contains("bdayhint_") || str6.contains("bdayanim_") || str6.startsWith("ask_paid_message_") || str6.startsWith("topicssidetabs")) {
                    edit2.remove(str6);
                }
            }
            edit2.apply();
            i9 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = qh7.s1(i9).Z3.edit();
            i10 = ((e) this.c).currentAccount;
            for (String str7 : qh7.s1(i10).Z3.getAll().keySet()) {
                if (str7.startsWith("dialog_bar_botver")) {
                    edit3.remove(str7);
                }
            }
            edit3.apply();
        } else if (i == 7) {
            xsc.i(this.c.getParentActivity());
        } else if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
        } else if (i == 10) {
            gk7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.b(new vh7(messagesStorage2, -1, (byte) 3));
        } else if (i == 11) {
            fma.U = !fma.U;
            SharedPreferences.Editor edit4 = qh7.e1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", fma.U);
            edit4.apply();
        } else if (i == 12) {
            fma.e1 = null;
            fma.x();
            yt7.e().k(yt7.V4, new Object[0]);
        } else if (i == 13) {
            Set set = this.c.getMessagesController().x3;
            set.add("VALIDATE_PHONE_NUMBER");
            set.add("VALIDATE_PASSWORD");
            this.c.getNotificationCenter().k(i11, new Object[0]);
        } else {
            try {
                if (i == 14) {
                    a.b.deleteDatabase("webview.db");
                    a.b.deleteDatabase("webviewCache.db");
                    WebStorage.getInstance().deleteAllData();
                    WebView webView = new WebView(a.b);
                    webView.clearHistory();
                    webView.destroy();
                } else if (i == 15) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.removeAllCookies(null);
                    cookieManager.flush();
                } else if (i == 16) {
                    fma.J();
                    Activity parentActivity = this.c.getParentActivity();
                    if (fma.E0) {
                        i5 = 2131751576;
                    } else {
                        i5 = 2131751577;
                    }
                    Toast.makeText(parentActivity, fg6.M0(i5, null), 0).show();
                } else if (i == 17) {
                    fma.V = !fma.V;
                    SharedPreferences.Editor edit5 = qh7.e1().edit();
                    edit5.putBoolean("forceDisableTabletMode", fma.V);
                    edit5.apply();
                    Activity X = ul.X(context);
                    Intent launchIntentForPackage = X.getPackageManager().getLaunchIntentForPackage(X.getPackageName());
                    X.finishAffinity();
                    X.startActivity(launchIntentForPackage);
                    System.exit(0);
                } else if (i == 18) {
                    mue.a((LaunchActivity) this.c.getParentActivity(), !fma.s1, true);
                } else if (i == 19) {
                    this.c.getMessagesController().a3(true);
                    TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                    tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                    tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                    this.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new ax8(this, (byte) 0));
                } else if (i == 20) {
                    int i12 = ConnectionsManager.CPU_COUNT;
                    int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                    StringBuilder sb = new StringBuilder();
                    int i13 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    long j6 = 0;
                    long j7 = 0;
                    long j8 = 0;
                    long j9 = 0;
                    long j10 = 0;
                    long j11 = 0;
                    while (true) {
                        j = j3;
                        if (i13 >= i12) {
                            break;
                        }
                        Long j1 = ul.j1("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_min_freq");
                        Long j12 = ul.j1("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_cur_freq");
                        Long j13 = ul.j1("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_max_freq");
                        Long j14 = ul.j1("/sys/devices/system/cpu/cpu" + i13 + "/cpu_capacity");
                        sb.append("#");
                        sb.append(i13);
                        sb.append(" ");
                        if (j1 != null) {
                            sb.append("min=");
                            long longValue = j1.longValue();
                            i4 = i13;
                            sb.append(longValue / 1000);
                            sb.append(" ");
                            j5++;
                            j4 = (j1.longValue() / 1000) + j4;
                        } else {
                            i4 = i13;
                        }
                        if (j12 != null) {
                            sb.append("cur=");
                            j2 = j4;
                            sb.append(j12.longValue() / 1000);
                            sb.append(" ");
                            j6 += j12.longValue() / 1000;
                            j7++;
                        } else {
                            j2 = j4;
                        }
                        if (j13 != null) {
                            sb.append("max=");
                            sb.append(j13.longValue() / 1000);
                            sb.append(" ");
                            j8 = (j13.longValue() / 1000) + j8;
                            j9++;
                        }
                        if (j14 != null) {
                            sb.append("cpc=");
                            sb.append(j14);
                            sb.append(" ");
                            j10 = j14.longValue() + j10;
                            j11++;
                        }
                        sb.append("\n");
                        i13 = i4 + 1;
                        j3 = j;
                        j4 = j2;
                    }
                    long j15 = j4;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Build.MANUFACTURER);
                    sb2.append(", ");
                    sb2.append(Build.MODEL);
                    sb2.append(" (");
                    sb2.append(Build.PRODUCT);
                    sb2.append(", ");
                    sb2.append(Build.DEVICE);
                    sb2.append(")  (android ");
                    int i14 = Build.VERSION.SDK_INT;
                    sb2.append(i14);
                    sb2.append(")\n");
                    if (i14 >= 31) {
                        sb2.append("SoC: ");
                        sb2.append(Build.SOC_MANUFACTURER);
                        sb2.append(", ");
                        sb2.append(Build.SOC_MODEL);
                        sb2.append("\n");
                    }
                    String k1 = ul.k1("/sys/kernel/gpu/gpu_model");
                    if (k1 != null) {
                        sb2.append("GPU: ");
                        sb2.append(k1);
                        Long j16 = ul.j1("/sys/kernel/gpu/gpu_min_clock");
                        Long j17 = ul.j1("/sys/kernel/gpu/gpu_mm_min_clock");
                        Long j18 = ul.j1("/sys/kernel/gpu/gpu_max_clock");
                        if (j16 != null) {
                            sb2.append(", min=");
                            long longValue2 = j16.longValue();
                            l = j17;
                            sb2.append(longValue2 / 1000);
                        } else {
                            l = j17;
                        }
                        if (l != null) {
                            sb2.append(", mmin=");
                            sb2.append(l.longValue() / 1000);
                        }
                        if (j18 != null) {
                            sb2.append(", max=");
                            sb2.append(j18.longValue() / 1000);
                        }
                        sb2.append("\n");
                    }
                    ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                    sb2.append("GLES Version: ");
                    sb2.append(deviceConfigurationInfo.getGlEsVersion());
                    sb2.append("\nMemory: class=");
                    sb2.append(ul.j0(memoryClass << 20, false, false));
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                    sb2.append(", total=");
                    sb2.append(ul.j0(memoryInfo.totalMem, false, false));
                    sb2.append(", avail=");
                    sb2.append(ul.j0(memoryInfo.availMem, false, false));
                    sb2.append(", low?=");
                    sb2.append(memoryInfo.lowMemory);
                    sb2.append(" (threshold=");
                    sb2.append(ul.j0(memoryInfo.threshold, false, false));
                    sb2.append(")\nCurrent class: ");
                    sb2.append(fma.w(fma.o()));
                    sb2.append(", measured: ");
                    sb2.append(fma.w(fma.u()));
                    if (i14 >= 31) {
                        sb2.append(", suggest=");
                        sb2.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                    }
                    sb2.append("\n");
                    sb2.append(i12);
                    sb2.append(" CPUs");
                    if (j5 > j) {
                        sb2.append(", avgMinFreq=");
                        sb2.append(j15 / j5);
                    }
                    if (j7 > j) {
                        sb2.append(", avgCurFreq=");
                        sb2.append(j6 / j7);
                    }
                    if (j9 > j) {
                        sb2.append(", avgMaxFreq=");
                        sb2.append(j8 / j9);
                    }
                    if (j11 > j) {
                        sb2.append(", avgCapacity=");
                        sb2.append(j10 / j11);
                    }
                    sb2.append("\n");
                    sb2.append((CharSequence) sb);
                    ProfileActivity.W2("video/avc", sb2);
                    ProfileActivity.W2("video/hevc", sb2);
                    ProfileActivity.W2("video/x-vnd.on2.vp8", sb2);
                    ProfileActivity.W2("video/x-vnd.on2.vp9", sb2);
                    this.c.showDialog(new bx8(this, this.c.getParentActivity(), sb2.toString()));
                } else if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.A0, this.c.getParentActivity());
                    alertDialog$Builder.a.S = "Force performance class";
                    int o = fma.o();
                    int u = fma.u();
                    if (o == 2) {
                        str = "**HIGH**";
                    } else {
                        str = "HIGH";
                    }
                    String str8 = "";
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
                        str8 = " (measured)";
                    }
                    alertDialog$Builder.e(new CharSequence[]{U2, U22, ul.U2(str5.concat(str8))}, new mb3(u, (byte) 1));
                    er8.y("Cancel", 2131752563, alertDialog$Builder, null);
                } else if (i == 23) {
                    boolean g0 = iu3.g0(this.c.getParentActivity());
                    qh7.e1().edit().putBoolean("dual_available", !g0).apply();
                    Activity parentActivity2 = this.c.getParentActivity();
                    if (!g0) {
                        i3 = 2131751591;
                    } else {
                        i3 = 2131751593;
                    }
                    Toast.makeText(parentActivity2, fg6.M0(i3, null), 0).show();
                } else if (i == 24) {
                    fma.M();
                    for (int i15 = 0; i15 < this.c.getParentLayout().getFragmentStack().size(); i15++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i15)).clearSheets();
                    }
                } else if (i == 25) {
                    fma.L();
                } else if (i == 26) {
                    fma.K();
                } else if (i == 27) {
                    this.c.getMediaDataController().H0(false, true, null);
                } else if (i == 29) {
                    xp0.a();
                    wr0.b();
                    pq0.a();
                    tja.c();
                } else if (i == 30) {
                    t50.a();
                } else if (i == 32) {
                    fma.I();
                } else if (i == 33) {
                    fma.M0 = !fma.M0;
                    SharedPreferences.Editor edit6 = qh7.e1().edit();
                    edit6.putBoolean("debugVideoQualities", fma.M0);
                    edit6.apply();
                } else if (i == 34) {
                    fma.Q0 = !fma.Q0;
                    ul.a = null;
                    SharedPreferences.Editor edit7 = qh7.e1().edit();
                    edit7.putBoolean("useSystemBoldFont", fma.Q0);
                    edit7.apply();
                } else if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    qh7.s1(i2).a3(true);
                } else if (i == 36) {
                    fma.m = !fma.m;
                    SharedPreferences.Editor edit8 = qh7.e1().edit();
                    edit8.putBoolean("forceForumTabs", fma.m);
                    edit8.apply();
                } else if (i == 37) {
                    if4.j();
                    if4.c(true);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.ChatParticipant chatParticipant;
        String str;
        int i2;
        int i3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        char c;
        String str7;
        String str8;
        int i4;
        ProfileActivity profileActivity = this.c;
        if (i == profileActivity.A3) {
            int i5 = this.a + 1;
            this.a = i5;
            if (i5 < 2) {
                boolean z = j21.a;
                try {
                    Toast.makeText(profileActivity.getParentActivity(), fg6.M0(2131751583, "DebugMenuLongPress"), 0).show();
                    return true;
                } catch (Exception e) {
                    if4.g(e, true);
                    return true;
                }
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
            String M0 = fg6.M0(2131751604, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            String M02 = fg6.M0(2131751587, null);
            String M03 = fg6.M0(2131751581, null);
            String M04 = fg6.M0(2131751580, null);
            String M05 = fg6.M0(2131751579, null);
            boolean z2 = j21.a;
            if (fma.u0) {
                str = "DebugMenuDisableCamera";
                i2 = 2131751598;
            } else {
                str = "DebugMenuEnableCamera";
                i2 = 2131751590;
            }
            String M06 = fg6.M0(i2, str);
            String M07 = fg6.M0(2131751601, "DebugMenuClearMediaCache");
            String M08 = fg6.M0(2131751603, null);
            a.t();
            a.m();
            String M09 = fg6.M0(2131751602, "DebugMenuCheckAppUpdate");
            String M010 = fg6.M0(2131751582, "DebugMenuReadAllDialogs");
            String M011 = fg6.M0(2131751599, null);
            if (fma.E0) {
                i3 = 2131751596;
            } else {
                i3 = 2131751588;
            }
            String M012 = fg6.M0(i3, null);
            ul.R1();
            if (iu3.g0(profileActivity.getParentActivity())) {
                str2 = "DebugMenuDualOff";
            } else {
                str2 = "DebugMenuDualOn";
            }
            String N0 = fg6.N0(str2);
            if (fma.X) {
                str3 = "back to TextureView in stories";
            } else {
                str3 = "use SurfaceView in stories";
            }
            if (!fma.Z) {
                str4 = "Enable Invoice Payment";
            } else {
                str4 = "Disable Invoice Payment";
            }
            if (fma.r0) {
                str5 = "Disabled adaptive browser colors";
            } else {
                str5 = "Enable adaptive browser colors";
            }
            if (fma.M0) {
                str6 = "Disable video qualities debug";
            } else {
                str6 = "Enable video qualities debug";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                if (fma.Q0) {
                    i4 = 2131751595;
                } else {
                    i4 = 2131751578;
                }
                c = 28;
                str7 = fg6.M0(i4, null);
            } else {
                c = 28;
                str7 = null;
            }
            if (!fma.m) {
                str8 = "Force Forum Tabs";
            } else {
                str8 = "Do Not Force Forum Tabs";
            }
            String str9 = str8;
            CharSequence[] charSequenceArr = new CharSequence[38];
            charSequenceArr[0] = M02;
            charSequenceArr[1] = M03;
            charSequenceArr[2] = M04;
            charSequenceArr[3] = M05;
            charSequenceArr[4] = null;
            charSequenceArr[5] = M06;
            charSequenceArr[6] = M07;
            charSequenceArr[7] = M08;
            charSequenceArr[8] = null;
            charSequenceArr[9] = M09;
            charSequenceArr[10] = M010;
            charSequenceArr[11] = null;
            charSequenceArr[12] = null;
            charSequenceArr[13] = null;
            charSequenceArr[14] = null;
            charSequenceArr[15] = M011;
            charSequenceArr[16] = M012;
            charSequenceArr[17] = null;
            charSequenceArr[18] = null;
            charSequenceArr[19] = null;
            charSequenceArr[20] = null;
            charSequenceArr[21] = null;
            charSequenceArr[22] = null;
            charSequenceArr[23] = N0;
            charSequenceArr[24] = str3;
            charSequenceArr[25] = null;
            charSequenceArr[26] = str4;
            charSequenceArr[27] = null;
            charSequenceArr[c] = null;
            charSequenceArr[29] = "Clear Mini Apps Permissions and Files";
            charSequenceArr[30] = null;
            charSequenceArr[31] = null;
            charSequenceArr[32] = str5;
            charSequenceArr[33] = str6;
            charSequenceArr[34] = str7;
            charSequenceArr[35] = "Reload app config";
            charSequenceArr[36] = str9;
            charSequenceArr[37] = "Make Memory Dump";
            alertDialog$Builder.e(charSequenceArr, new ci(this, this.b, (byte) 9));
            alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
            profileActivity.showDialog(wdVar);
            return true;
        } else if (i >= profileActivity.x4 && i < profileActivity.y4) {
            boolean isEmpty = profileActivity.D2.isEmpty();
            ArrayList arrayList = profileActivity.U4;
            if (!isEmpty) {
                chatParticipant = (TLRPC.ChatParticipant) arrayList.get(((Integer) profileActivity.D2.get(i - profileActivity.x4)).intValue());
            } else {
                chatParticipant = (TLRPC.ChatParticipant) arrayList.get(i - profileActivity.x4);
            }
            return profileActivity.g(chatParticipant, true, false, view);
        } else if (i == profileActivity.V2) {
            if (profileActivity.Y1(i, view)) {
                return true;
            }
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull == null) {
                return false;
            }
            try {
                ul.g(UserInfoActivity.d0(userFull.birthday));
                h41.b0(profileActivity).i(fg6.M0(2131753701, null)).j();
                return true;
            } catch (Exception e2) {
                if4.g(e2, true);
                return true;
            }
        } else if (i == profileActivity.I3) {
            profileActivity.X1(i, view);
            return true;
        } else if (profileActivity.Y1(i, view)) {
            return true;
        } else {
            return profileActivity.q3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
        }
    }
}
