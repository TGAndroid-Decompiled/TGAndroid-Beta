package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public class q99 extends to9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public p99[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public l49 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public q99(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (pq7.v1(i).R3() && !hwc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && pq7.v1(i).J0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.U(i)) {
                if (i2 == 1006 && !DictationAsr.s()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static p99[] I(final e eVar) {
        p99 p99Var;
        p99 p99Var2;
        p99 p99Var3;
        p99 p99Var4;
        p99 p99Var5;
        p99 p99Var6;
        p99 p99Var7;
        p99 p99Var8;
        p99 p99Var9;
        p99 p99Var10;
        int i;
        p99 p99Var11;
        int i2;
        p99 p99Var12;
        p99 p99Var13;
        p99 p99Var14;
        p99 p99Var15;
        p99 p99Var16;
        p99 p99Var17;
        p99 p99Var18;
        p99 p99Var19;
        p99 p99Var20;
        p99 p99Var21;
        p99 p99Var22;
        p99 p99Var23;
        final int currentAccount = eVar.getCurrentAccount();
        p99 p99Var24 = new p99(500, xo6.L0(2131751187), 0, new l49(eVar, eVar.getResourceProvider(), (byte) 19));
        p99 p99Var25 = new p99(501, xo6.L0(2131752480), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var25.h = "tg://settings/edit/change-number";
        p99 p99Var26 = new p99(502, xo6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var26.h = "tg://settings/edit/add-account";
        p99 p99Var27 = new p99(1, xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var27.h = "tg://settings/notifications";
        p99 p99Var28 = new p99(2, xo6.L0(2131747440), xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var28.h = "tg://settings/notifications/private-chats";
        p99 p99Var29 = new p99(3, xo6.L0(2131747469), xo6.L0(2131747484), 2131232277, new ti0(eVar, (byte) 11));
        p99Var29.h = "tg://settings/notifications/groups";
        p99 p99Var30 = new p99(4, xo6.L0(2131747483), xo6.L0(2131747484), 2131232277, new ti0(eVar, (byte) 23));
        p99Var30.h = "tg://settings/notifications/channels";
        p99 p99Var31 = new p99(5, xo6.L0(2131742721), "callsSectionRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var32 = new p99(6, xo6.L0(2131753687), "badgeNumberSection", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var33 = new p99(7, xo6.L0(2131748858), "inappSectionRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var34 = new p99(8, xo6.L0(2131751713), "contactJoinedRow", xo6.L0(2131747484), 2131232277, new ti0(eVar, (byte) 28));
        p99Var34.h = "tg://settings/notifications/new-contacts";
        p99 p99Var35 = new p99(9, xo6.L0(2131746789), "pinnedMessageRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var35.h = "tg://settings/notifications/pinned-messages";
        p99 p99Var36 = new p99(10, xo6.L0(2131745670), "resetNotificationsRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var36.h = "tg://settings/notifications/reset";
        p99 p99Var37 = new p99(11, xo6.L0(2131747438), "notificationsServiceRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99 p99Var38 = new p99(12, xo6.L0(2131747437), "notificationsServiceConnectionRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99 p99Var39 = new p99(13, xo6.L0(2131745834), "repeatRow", xo6.L0(2131747484), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99 p99Var40 = new p99(100, xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var40.h = "tg://settings/privacy";
        p99 p99Var41 = new p99(109, xo6.L0(2131743384), xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var41.h = "tg://settings/privacy/2sv";
        p99 p99Var42 = new p99(124, xo6.L0(2131753804), xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (hwc.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new q90());
                            return;
                        }
                        return;
                    default:
                        if (!hwc.h(i3).p()) {
                            d61 b0 = d61.b0(eVar2);
                            b0.getClass();
                            d51 d51Var = new d51(b0.X(), null);
                            d51Var.h(2131624362, new String[0]);
                            String M0 = xo6.M0(2131746318, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a61(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            d51Var.b.setText(spannableStringBuilder);
                            d51Var.b.setSingleLine(false);
                            d51Var.b.setMaxLines(2);
                            b0.b(d51Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        p99Var42.h = "tg://settings/privacy/auto-delete";
        p99 p99Var43 = new p99(108, xo6.L0(2131747219), xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var43.h = "tg://settings/privacy/passcode";
        p99 p99Var44 = null;
        if (yxa.i1) {
            p99Var = p99Var41;
            p99Var2 = new p99(125, xo6.L0(2131751125), "emailLoginRow", xo6.L0(2131746334), 2131232050, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.i0(360928);
                            wl6Var.h0(256);
                            return;
                        case 1:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(360928);
                            wl6Var2.h0(32768);
                            return;
                        case 2:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(1024);
                            return;
                        case 5:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.h0(2048);
                            return;
                        case 6:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            while (true) {
                                ArrayList arrayList = wl6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ql6) arrayList.get(i3)).f) {
                                        wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(el.R(eVar2, null));
                            return;
                        case 12:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                            return;
                        case 13:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.u0());
                            return;
                        case 19:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(3);
                            wl6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            z49 z49Var = new z49();
                            z49Var.getMessagesController().G0(true);
                            eVar2.presentFragment(z49Var);
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                    }
                }
            });
            p99Var2.h = "tg://settings/privacy/login-email";
        } else {
            p99Var = p99Var41;
            p99Var2 = null;
        }
        p99 p99Var45 = new p99(101, xo6.L0(2131753635), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var45.h = "tg://settings/privacy/blocked";
        p99 p99Var46 = new p99(110, xo6.L0(2131745104), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var46.h = "tg://settings/devices";
        p99 p99Var47 = new p99(105, xo6.L0(2131746353), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var47.h = "tg://settings/privacy/phone-number/";
        p99 p99Var48 = new p99(102, xo6.L0(2131746378), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var48.h = "tg://settings/privacy/last-seen";
        p99 p99Var49 = new p99(103, xo6.L0(2131746340), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var49.h = "tg://settings/privacy/profile-photos";
        p99 p99Var50 = new p99(104, xo6.L0(2131746400), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var50.h = "tg://settings/privacy/forwards";
        p99 p99Var51 = new p99(122, xo6.L0(2131746363), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var51.h = "tg://settings/privacy/calls/p2p";
        p99 p99Var52 = new p99(106, xo6.L0(2131752539), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var52.h = "tg://settings/privacy/calls";
        p99 p99Var53 = new p99(107, xo6.L0(2131746380), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var53.h = "tg://settings/privacy/invites";
        p99 p99Var54 = new p99(123, xo6.L0(2131746321), xo6.L0(2131746334), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (hwc.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new q90());
                            return;
                        }
                        return;
                    default:
                        if (!hwc.h(i3).p()) {
                            d61 b0 = d61.b0(eVar2);
                            b0.getClass();
                            d51 d51Var = new d51(b0.X(), null);
                            d51Var.h(2131624362, new String[0]);
                            String M0 = xo6.M0(2131746318, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a61(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            d51Var.b.setText(spannableStringBuilder);
                            d51Var.b.setSingleLine(false);
                            d51Var.b.setMaxLines(2);
                            b0.b(d51Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        p99Var54.h = "tg://settings/privacy/voice";
        if (pq7.v1(currentAccount).r4.a1.f()) {
            p99Var3 = p99Var54;
            p99Var4 = new p99(121, xo6.L0(2131754124), "newChatsRow", xo6.L0(2131746334), 2131232050, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 1:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 2:
                            break;
                        case 3:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 15:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 16:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.Z = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 19:
                            eVar2.presentFragment(new da1());
                            return;
                        case 20:
                            eVar2.presentFragment(new da1());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new da1());
                            return;
                        case 23:
                            eVar2.presentFragment(new da1());
                            return;
                        case 24:
                            eVar2.presentFragment(new fe3());
                            return;
                        case 25:
                            eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new DataAutoDownloadActivity(0));
                            return;
                        case 28:
                            eVar2.presentFragment(new DataAutoDownloadActivity(1));
                            return;
                        default:
                            eVar2.presentFragment(new DataAutoDownloadActivity(2));
                            return;
                    }
                    while (true) {
                        if (i3 < 4) {
                            if (hwc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new ev6(i3));
                    }
                }
            });
            p99Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            p99Var3 = p99Var54;
            p99Var4 = null;
        }
        p99 p99Var55 = new p99(112, xo6.L0(2131751519), "deleteAccountRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var55.h = "tg://settings/privacy/self-destruct";
        p99 p99Var56 = new p99(113, xo6.L0(2131746360), "paymentsClearRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        p99 p99Var57 = new p99(114, xo6.L0(2131742254), xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var57.h = "tg://settings/privacy/active-websites";
        p99 p99Var58 = new p99(115, xo6.L0(2131743742), "contactsDeleteRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        p99 p99Var59 = new p99(116, xo6.L0(2131743744), "contactsSyncRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        p99 p99Var60 = new p99(117, xo6.L0(2131743858), "contactsSuggestRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        p99 p99Var61 = new p99(118, xo6.L0(2131748325), "secretMapRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var61.h = "tg://settings/privacy/data-settings/map-provider";
        p99 p99Var62 = new p99(119, xo6.L0(2131745243), "secretWebpageRow", xo6.L0(2131746334), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var62.h = "tg://settings/privacy/data-settings/link-previews";
        p99 p99Var63 = new p99(120, xo6.L0(2131751378), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var63.h = "tg://settings/devices";
        p99 p99Var64 = new p99(121, xo6.L0(2131743654), "terminateAllSessionsRow", xo6.L0(2131751378), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var64.h = "tg://settings/devices/terminate-sessions";
        p99 p99Var65 = new p99(122, xo6.L0(2131748553), xo6.L0(2131751378), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var65.h = "tg://settings/devices/link-desktop";
        p99 p99Var66 = new p99(200, xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var66.h = "tg://settings/privacy/data-settings";
        p99 p99Var67 = new p99(201, xo6.L0(2131751599), "usageSectionRow", xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var68 = new p99(202, xo6.L0(2131744266), xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var68.h = "tg://settings/data/storage";
        p99 p99Var69 = new p99(203, xo6.L0(2131748699), "keepMediaRow", xo6.L0(2131751600), xo6.L0(2131744266), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var70 = new p99(204, xo6.L0(2131751998), "cacheRow", xo6.L0(2131751600), xo6.L0(2131744266), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var71 = new p99(205, xo6.L0(2131748410), "databaseRow", xo6.L0(2131751600), xo6.L0(2131744266), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var72 = new p99(206, xo6.L0(2131747929), xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var72.h = "tg://settings/data/usage";
        p99 p99Var73 = new p99(207, xo6.L0(2131753721), "mediaDownloadSectionRow", xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var74 = new p99(208, xo6.L0(2131742227), xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var75 = new p99(209, xo6.L0(2131742229), xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var76 = new p99(210, xo6.L0(2131742228), xo6.L0(2131751600), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var77 = new p99(211, xo6.L0(2131745669), "resetDownloadRow", xo6.L0(2131751600), 2131232037, new o99(eVar, (byte) 0));
        p99Var77.h = "tg://settings/data/auto-download/reset";
        p99 p99Var78 = new p99(215, xo6.L0(2131743884), "streamSectionRow", xo6.L0(2131751600), 2131232037, new o99(eVar, (byte) 1));
        p99 p99Var79 = new p99(216, xo6.L0(2131751067), "enableStreamRow", xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 7));
        p99 p99Var80 = new p99(217, xo6.L0(2131752539), "callsSectionRow", xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 8));
        p99 p99Var81 = new p99(218, xo6.L0(2131742671), "useLessDataForCallsRow", xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 9));
        p99Var81.h = "tg://settings/data/use-less-data";
        p99 p99Var82 = new p99(219, xo6.L0(2131742700), "quickRepliesRow", xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 10));
        p99 p99Var83 = new p99(220, xo6.L0(2131746162), xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 12));
        p99Var83.h = "tg://settings/data/proxy";
        p99 p99Var84 = new p99(111, xo6.L0(2131746404), "clearDraftsRow", xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 13));
        p99Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        p99 p99Var85 = new p99(222, xo6.L0(2131745488), "saveToGallerySectionRow", xo6.L0(2131751600), 2131232037, new ti0(eVar, (byte) 14));
        p99 p99Var86 = new p99(223, xo6.L0(2131745478), "saveToGalleryPeerRow", xo6.L0(2131751600), xo6.L0(2131745488), 2131232037, new ti0(eVar, (byte) 15));
        p99Var86.h = "tg://settings/data/save-to-photos/chats";
        p99 p99Var87 = new p99(224, xo6.L0(2131745485), "saveToGalleryGroupsRow", xo6.L0(2131751600), xo6.L0(2131745488), 2131232037, new ti0(eVar, (byte) 16));
        p99Var87.h = "tg://settings/data/save-to-photos/groups";
        p99 p99Var88 = new p99(225, xo6.L0(2131745487), "saveToGalleryChannelsRow", xo6.L0(2131751600), xo6.L0(2131745488), 2131232037, new ti0(eVar, (byte) 18));
        p99Var88.h = "tg://settings/data/save-to-photos/channels";
        p99 p99Var89 = new p99(300, xo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 19));
        p99Var89.h = "tg://settings/appearance/themes";
        p99 p99Var90 = new p99(301, xo6.L0(2131743637), "textSizeHeaderRow", xo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 20));
        p99Var90.h = "tg://settings/appearance/text-size";
        p99 p99Var91 = new p99(302, xo6.L0(2131752493), xo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 21));
        p99Var91.h = "tg://settings/appearance/wallpapers";
        p99 p99Var92 = new p99(303, xo6.L0(2131745091), null, xo6.L0(2131752134), xo6.L0(2131752168), 2131232039, new ti0(eVar, (byte) 22));
        p99 p99Var93 = new p99(304, xo6.L0(2131745666), "resetRow", xo6.L0(2131752134), xo6.L0(2131752168), 2131232039, new ti0(eVar, (byte) 24));
        p99 p99Var94 = new p99(306, xo6.L0(2131751934), "themeHeaderRow", xo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 25));
        p99 p99Var95 = new p99(319, xo6.L0(2131752821), null, xo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 26));
        p99 p99Var96 = new p99(320, xo6.L0(2131751635), "createNewThemeRow", xo6.L0(2131752134), xo6.L0(2131752821), 2131232039, new ti0(eVar, (byte) 27));
        p99Var96.h = "tg://settings/appearance/themes/create";
        p99 p99Var97 = new p99(321, xo6.L0(2131752783), "bubbleRadiusHeaderRow", xo6.L0(2131752134), 2131232039, new ti0(eVar, (byte) 29));
        p99Var97.h = "tg://settings/appearance/message-corners";
        p99 p99Var98 = new p99(322, xo6.L0(2131752149), "chatListHeaderRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var99 = new p99(323, xo6.L0(2131752146), "swipeGestureHeaderRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var100 = new p99(324, xo6.L0(2131754193), "appIconHeaderRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var100.h = "tg://settings/appearance/app-icon";
        p99 p99Var101 = new p99(305, xo6.L0(2131753738), xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var102 = new p99(328, xo6.L0(2131747815), "nextMediaTapRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var102.h = "tg://settings/appearance/tap-for-next-media";
        p99 p99Var103 = new p99(327, xo6.L0(2131745988), "raiseToListenRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var103.h = "tg://settings/data/raise-to-listen";
        p99 p99Var104 = new p99(310, xo6.L0(2131745986), "raiseToSpeakRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var104.h = "tg://settings/data/raise-to-speak";
        p99 p99Var105 = new p99(326, xo6.L0(2131746994), "pauseOnMediaRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var105.h = "tg://settings/data/pause-music";
        p99 p99Var106 = new p99(325, xo6.L0(2131748070), "bluetoothScoRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var107 = new p99(308, xo6.L0(2131751361), "directShareRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var108 = new p99(311, xo6.L0(2131745185), "sendByEnterRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var109 = new p99(318, xo6.L0(2131751290), "distanceRow", xo6.L0(2131752134), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var110 = new p99(1000, xo6.L0(2131744754), xo6.L0(2131752134), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var111 = new p99(1001, xo6.L0(2131744751), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var112 = new p99(1002, xo6.L0(2131744785), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var113 = new p99(1003, xo6.L0(2131744759), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var114 = new p99(1004, xo6.L0(2131744767), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var115 = new p99(1005, xo6.L0(2131744786), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var116 = new p99(1006, xo6.L0(2131744784), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var117 = new p99(1007, xo6.L0(2131744728), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var118 = new p99(1008, xo6.L0(2131744726), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var119 = new p99(1009, xo6.L0(2131744730), null, xo6.L0(2131752134), xo6.L0(2131744754), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var120 = new p99(600, xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var120.h = "tg://settings/appearance/stickers-and-emoji";
        p99 p99Var121 = new p99(601, xo6.L0(2131743848), "suggestRow", xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var122 = new p99(602, xo6.L0(2131750756), "featuredStickersHeaderRow", xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99 p99Var123 = new p99(603, xo6.L0(2131748315), null, xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var124 = new p99(604, xo6.L0(2131754081), null, xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        p99 p99Var125 = new p99(605, xo6.L0(2131754086), null, xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var126 = new p99(606, xo6.L0(2131748670), "largeEmojiRow", xo6.L0(2131744307), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        p99 p99Var127 = new p99(607, xo6.L0(2131748358), null, xo6.L0(2131746629), xo6.L0(2131748486), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99 p99Var128 = new p99(608, xo6.L0(2131751119), null, xo6.L0(2131744307), 2131231522, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        p99 p99Var129 = new p99(609, xo6.L0(2131743862), "suggestAnimatedEmojiRow", xo6.L0(2131744307), xo6.L0(2131751119), 2131231522, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        p99 p99Var130 = new p99(610, xo6.L0(2131750758), "featuredStickersHeaderRow", xo6.L0(2131744307), xo6.L0(2131751119), 2131231522, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (hwc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ev6(i3));
                }
            }
        });
        p99 p99Var131 = new p99(611, xo6.L0(2131751273), null, xo6.L0(2131744307), 2131232053, new o99(eVar, (byte) 2));
        p99Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        p99 p99Var132 = new p99(700, xo6.L0(2131750614), null, 2131232041, new ti0(eVar, (byte) 17));
        p99Var132.h = "tg://settings/folders";
        p99 p99Var133 = new p99(701, xo6.L0(2131751639), "createFilterRow", xo6.L0(2131750614), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        xyb.s(0, eVar2);
                        return;
                    case 3:
                        xyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        return;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        return;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        return;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        return;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        return;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                }
            }
        });
        p99Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            p99Var5 = p99Var133;
            p99Var6 = p99Var124;
            p99Var7 = p99Var126;
            p99Var8 = p99Var128;
            p99Var9 = new p99(800, xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            xyb.s(0, eVar2);
                            return;
                        case 3:
                            xyb.s(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new g8b());
                            return;
                        case 15:
                            eVar2.presentFragment(new g8b());
                            return;
                        case 16:
                            eVar2.presentFragment(new g8b());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            g8b g8bVar = new g8b();
                            g8bVar.w = (byte) 6;
                            g8bVar.o0();
                            eVar2.presentFragment(g8bVar);
                            return;
                        case 19:
                            g8b g8bVar2 = new g8b();
                            g8bVar2.w = (byte) 2;
                            g8bVar2.o0();
                            eVar2.presentFragment(g8bVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            g8b g8bVar3 = new g8b();
                            g8bVar3.w = (byte) 1;
                            g8bVar3.o0();
                            eVar2.presentFragment(g8bVar3);
                            return;
                        case 22:
                            g8b g8bVar4 = new g8b();
                            g8bVar4.w = (byte) 4;
                            g8bVar4.o0();
                            eVar2.presentFragment(g8bVar4);
                            return;
                        case 23:
                            g8b g8bVar5 = new g8b();
                            g8bVar5.w = (byte) 3;
                            g8bVar5.o0();
                            eVar2.presentFragment(g8bVar5);
                            return;
                        case 24:
                            g8b g8bVar6 = new g8b();
                            g8bVar6.w = (byte) 10;
                            g8bVar6.o0();
                            eVar2.presentFragment(g8bVar6);
                            return;
                        case 25:
                            g8b g8bVar7 = new g8b();
                            g8bVar7.w = (byte) 11;
                            g8bVar7.o0();
                            eVar2.presentFragment(g8bVar7);
                            return;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 28:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        default:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                    }
                }
            });
        } else {
            p99Var5 = p99Var133;
            p99Var6 = p99Var124;
            p99Var7 = p99Var126;
            p99Var8 = p99Var128;
            p99Var9 = null;
        }
        if (F(currentAccount, 0)) {
            p99Var10 = new p99(801, xo6.L0(2131746561), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            p99Var11 = new p99(802, xo6.L0(2131746570), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            p99Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            p99Var12 = new p99(803, xo6.L0(2131746527), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            p99Var12 = null;
        }
        if (F(currentAccount, i2)) {
            p99Var13 = new p99(804, xo6.L0(2131746575), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var13 = null;
        }
        if (F(currentAccount, 8)) {
            p99Var14 = new p99(805, xo6.L0(2131746525), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var14 = null;
        }
        if (F(currentAccount, 3)) {
            p99Var15 = new p99(806, xo6.L0(2131746555), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var15 = null;
        }
        if (F(currentAccount, 4)) {
            p99Var16 = new p99(807, xo6.L0(2131746546), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var16 = null;
        }
        if (F(currentAccount, 5)) {
            p99Var17 = new p99(808, xo6.L0(2131746539), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var17 = null;
        }
        if (F(currentAccount, 9)) {
            p99Var18 = new p99(809, xo6.L0(2131746588), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var18 = null;
        }
        if (F(currentAccount, 6)) {
            p99Var19 = new p99(810, xo6.L0(2131746550), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var19 = null;
        }
        if (F(currentAccount, 7)) {
            p99Var20 = new p99(811, xo6.L0(2131746585), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var20 = null;
        }
        if (F(currentAccount, 10)) {
            p99Var21 = new p99(812, xo6.L0(2131746583), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var21 = null;
        }
        if (F(currentAccount, 12)) {
            p99Var22 = new p99(813, xo6.L0(2131746567), xo6.L0(2131743677), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            return;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            return;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            return;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            return;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            return;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            return;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            return;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            return;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            return;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            return;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            return;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            return;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            return;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            return;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            return;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            return;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            return;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            return;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            return;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            return;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            p99Var22 = null;
        }
        p99 p99Var134 = new p99(900, xo6.L0(2131746629), null, 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var134.h = "tg://settings/power-saving";
        p99 p99Var135 = new p99(901, xo6.L0(2131748486), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var135.h = "tg://settings/power-saving/stickers";
        p99 p99Var136 = new p99(902, xo6.L0(2131748498), null, xo6.L0(2131746629), xo6.L0(2131748486), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var137 = new p99(903, xo6.L0(2131748500), null, xo6.L0(2131746629), xo6.L0(2131748486), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var138 = new p99(904, xo6.L0(2131748491), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var138.h = "tg://settings/power-saving/emoji";
        p99 p99Var139 = new p99(905, xo6.L0(2131748498), null, xo6.L0(2131746629), xo6.L0(2131748491), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var140 = new p99(906, xo6.L0(2131748497), null, xo6.L0(2131746629), xo6.L0(2131748491), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var141 = new p99(907, xo6.L0(2131748500), null, xo6.L0(2131746629), xo6.L0(2131748491), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var142 = new p99(908, xo6.L0(2131748492), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var142.h = "tg://settings/power-saving/effects";
        p99 p99Var143 = new p99(909, xo6.L0(2131748495), null, xo6.L0(2131746629), xo6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99Var143.h = "tg://settings/power-saving/background";
        p99 p99Var144 = new p99(910, xo6.L0(2131748483), null, xo6.L0(2131746629), xo6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        p99 p99Var145 = new p99(911, xo6.L0(2131748487), null, xo6.L0(2131746629), xo6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        return;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        return;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        return;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        return;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        return;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        return;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        return;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        return;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        return;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        return;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        return;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        return;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        return;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        return;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        return;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        return;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        return;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        return;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        return;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        return;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        return;
                }
            }
        });
        if (yxa.e()) {
            p99Var23 = new p99(326, xo6.L0(2131748494), null, xo6.L0(2131746629), xo6.L0(2131748492), 2131232033, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.i0(360928);
                            wl6Var.h0(256);
                            return;
                        case 1:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(360928);
                            wl6Var2.h0(32768);
                            return;
                        case 2:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(1024);
                            return;
                        case 5:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.h0(2048);
                            return;
                        case 6:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            while (true) {
                                ArrayList arrayList = wl6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ql6) arrayList.get(i3)).f) {
                                        wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(el.R(eVar2, null));
                            return;
                        case 12:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                            return;
                        case 13:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.u0());
                            return;
                        case 19:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(3);
                            wl6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            z49 z49Var = new z49();
                            z49Var.getMessagesController().G0(true);
                            eVar2.presentFragment(z49Var);
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                    }
                }
            });
        } else {
            p99Var23 = null;
        }
        p99 p99Var146 = new p99(912, xo6.L0(2131748488), null, xo6.L0(2131746629), xo6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99 p99Var147 = new p99(913, xo6.L0(2131748493), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var147.h = "tg://settings/power-saving/call-animations";
        p99 p99Var148 = new p99(214, xo6.L0(2131748496), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var148.h = "tg://settings/power-saving/videos";
        p99 p99Var149 = new p99(213, xo6.L0(2131748499), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var149.h = "tg://settings/power-saving/gifs";
        p99 p99Var150 = new p99(914, xo6.L0(2131748482), xo6.L0(2131746629), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var150.h = "tg://settings/power-saving/transitions";
        p99 p99Var151 = new p99(400, xo6.L0(2131748693), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var151.h = "tg://settings/language";
        p99 p99Var152 = new p99(405, xo6.L0(2131744880), xo6.L0(2131748693), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var152.h = "tg://settings/language/show-button";
        if (pq7.v1(currentAccount).o4.s()) {
            p99 p99Var153 = new p99(406, xo6.L0(2131751281), xo6.L0(2131748693), 2131232044, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.i0(360928);
                            wl6Var.h0(256);
                            return;
                        case 1:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(360928);
                            wl6Var2.h0(32768);
                            return;
                        case 2:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(1024);
                            return;
                        case 5:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.h0(2048);
                            return;
                        case 6:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            while (true) {
                                ArrayList arrayList = wl6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ql6) arrayList.get(i3)).f) {
                                        wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(el.R(eVar2, null));
                            return;
                        case 12:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                            return;
                        case 13:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.u0());
                            return;
                        case 19:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(3);
                            wl6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            z49 z49Var = new z49();
                            z49Var.getMessagesController().G0(true);
                            eVar2.presentFragment(z49Var);
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                    }
                }
            });
            p99Var153.h = "tg://settings/language/do-not-translate";
            p99Var44 = p99Var153;
        }
        p99 p99Var154 = new p99(402, xo6.L0(2131753939), xo6.L0(2131745032), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var154.h = "tg://settings/ask-question";
        p99 p99Var155 = new p99(403, xo6.L0(2131743688), xo6.L0(2131745032), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var155.h = "tg://settings/faq";
        p99 p99Var156 = new p99(404, xo6.L0(2131746346), xo6.L0(2131745032), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        return;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        return;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        return;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        return;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ql6) arrayList.get(i3)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(el.R(eVar2, null));
                        return;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        return;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.u0());
                        return;
                    case 19:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                }
            }
        });
        p99Var156.h = "tg://settings/privacy-policy";
        return new p99[]{p99Var24, p99Var25, p99Var26, p99Var27, p99Var28, p99Var29, p99Var30, p99Var31, p99Var32, p99Var33, p99Var34, p99Var35, p99Var36, p99Var37, p99Var38, p99Var39, p99Var40, p99Var, p99Var42, p99Var43, p99Var2, p99Var45, p99Var46, p99Var47, p99Var48, p99Var49, p99Var50, p99Var51, p99Var52, p99Var53, p99Var3, p99Var4, p99Var55, p99Var56, p99Var57, p99Var58, p99Var59, p99Var60, p99Var61, p99Var62, p99Var63, p99Var64, p99Var65, p99Var66, p99Var67, p99Var68, p99Var69, p99Var70, p99Var71, p99Var72, p99Var73, p99Var74, p99Var75, p99Var76, p99Var77, p99Var78, p99Var79, p99Var80, p99Var81, p99Var82, p99Var83, p99Var84, p99Var85, p99Var86, p99Var87, p99Var88, p99Var89, p99Var90, p99Var91, p99Var92, p99Var93, p99Var94, p99Var95, p99Var96, p99Var97, p99Var98, p99Var99, p99Var100, p99Var101, p99Var102, p99Var103, p99Var104, p99Var105, p99Var106, p99Var107, p99Var108, p99Var109, p99Var110, p99Var111, p99Var112, p99Var113, p99Var114, p99Var115, p99Var116, p99Var117, p99Var118, p99Var119, p99Var120, p99Var121, p99Var122, p99Var123, p99Var6, p99Var125, p99Var7, p99Var127, p99Var8, p99Var129, p99Var130, p99Var131, p99Var132, p99Var5, p99Var9, p99Var10, p99Var11, p99Var12, p99Var13, p99Var14, p99Var15, p99Var16, p99Var17, p99Var18, p99Var19, p99Var20, p99Var21, p99Var22, p99Var134, p99Var135, p99Var136, p99Var137, p99Var138, p99Var139, p99Var140, p99Var141, p99Var142, p99Var143, p99Var144, p99Var145, p99Var23, p99Var146, p99Var147, p99Var148, p99Var149, p99Var150, p99Var151, p99Var152, p99Var44, p99Var154, p99Var155, p99Var156};
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(Object obj) {
        ArrayList arrayList = this.w;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        arrayList.add(0, obj);
        if (!this.x) {
            f();
        }
        if (arrayList.size() > 20) {
            rl4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof p99) {
                ((p99) obj2).g = i;
            } else if (obj2 instanceof cq7) {
                ((cq7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        pq7.f1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = pq7.v1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(pq7.v1(i).n2);
        }
        if (this.I == null && !this.J) {
            this.J = true;
            TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
            tLMethod_messages_getWebPage.url = xo6.M0(2131743686, null);
            tLMethod_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getWebPage, new uk5(this, (byte) 21));
        }
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.x = false;
            this.r.clear();
            this.s.clear();
            this.n.clear();
            e eVar = this.e;
            if (eVar instanceof ProfileActivity) {
                try {
                    ((ProfileActivity) eVar).S.b.getImageReceiver().v0(false);
                    ((ProfileActivity) this.e).S.d.setText(xo6.M0(2131745030, null));
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            f();
            return;
        }
        pv3 pv3Var = Utilities.g;
        l49 l49Var = new l49(this, str, (byte) 21);
        this.y = l49Var;
        pv3Var.c(l49Var, 300L);
    }

    public final void K() {
        String[] strArr;
        p99 p99Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            p99[] p99VarArr = this.c;
            if (i >= p99VarArr.length) {
                break;
            }
            p99 p99Var2 = p99VarArr[i];
            if (p99Var2 != null) {
                hashMap.put(Integer.valueOf(p99Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = pq7.f1().getStringSet("settingsSearchRecent2", null);
        ArrayList arrayList = this.w;
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(str));
                    int readInt32 = serializedData.readInt32(false);
                    int readInt322 = serializedData.readInt32(false);
                    if (readInt322 == 0) {
                        String readString = serializedData.readString(false);
                        int readInt323 = serializedData.readInt32(false);
                        if (readInt323 > 0) {
                            strArr = new String[readInt323];
                            for (int i2 = 0; i2 < readInt323; i2++) {
                                strArr[i2] = serializedData.readString(false);
                            }
                        } else {
                            strArr = null;
                        }
                        cq7 cq7Var = new cq7(readString, strArr, serializedData.readString(false));
                        cq7Var.d = readInt32;
                        arrayList.add(cq7Var);
                    } else if (readInt322 == 1 && (p99Var = (p99) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, p99Var.f)) {
                        p99Var.g = readInt32;
                        arrayList.add(p99Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new wv7(this, (byte) 12));
    }

    @Override
    public final int b() {
        int size;
        int size2;
        int i = 0;
        if (this.x) {
            size = this.r.size();
            if (!this.s.isEmpty()) {
                size2 = this.s.size();
                i = size2 + 1;
            }
        } else {
            ArrayList arrayList = this.w;
            if (arrayList.isEmpty()) {
                size = 0;
            } else {
                size = arrayList.size() + 1;
            }
            ArrayList arrayList2 = this.d;
            if (!arrayList2.isEmpty()) {
                size2 = arrayList2.size();
                i = size2 + 1;
            }
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        if (this.x) {
            if (i < this.r.size() || i != this.r.size()) {
                return 0;
            }
        } else {
            ArrayList arrayList = this.w;
            if (i == 0) {
                if (!arrayList.isEmpty()) {
                    return 2;
                }
            } else if (arrayList.isEmpty() || i != arrayList.size() + 1) {
                return 0;
            }
        }
        return 1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        p99 p99Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((xr5) view).setText(xo6.M0(2131745022, null));
                    return;
                }
                return;
            }
            ((vh5) view).setText(xo6.M0(2131745035, null));
            return;
        }
        cva cvaVar = (cva) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                p99 p99Var2 = (p99) arrayList.get(i);
                if (i > 0) {
                    p99Var = (p99) this.r.get(i - 1);
                }
                if (p99Var != null && p99Var.e == p99Var2.e) {
                    i2 = 0;
                } else {
                    i2 = p99Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = p99Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                cvaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int l = ax2.l(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + l);
            String[] strArr2 = ((cq7) this.s.get(l)).b;
            if (l < this.r.size() - 1) {
                z2 = true;
            }
            cvaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof p99) {
                p99 p99Var3 = (p99) obj;
                String str = p99Var3.a;
                String[] strArr3 = p99Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                cvaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof cq7) {
                cq7 cq7Var = (cq7) obj;
                String str2 = cq7Var.a;
                String[] strArr4 = cq7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                cvaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int l2 = ax2.l(1, i, arrayList2);
        cq7 cq7Var2 = (cq7) this.d.get(l2);
        String str3 = cq7Var2.a;
        String[] strArr5 = cq7Var2.b;
        if (l2 < arrayList2.size() - 1) {
            z2 = true;
        }
        cvaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View cvaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                cvaVar = new xr5(context, 16);
            } else {
                cvaVar = new vh5(context, null);
            }
        } else {
            cvaVar = new cva(context);
        }
        cvaVar.setLayoutParams(new hp9(-1, -2));
        return new vp9(cvaVar);
    }
}
