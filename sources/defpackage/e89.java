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
public class e89 extends an9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public d89[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public k39 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public e89(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (ep7.s1(i).N3() && !ztc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && ep7.s1(i).J0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.K(i)) {
                if (i2 == 1006 && !DictationAsr.m()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static d89[] I(final e eVar) {
        d89 d89Var;
        d89 d89Var2;
        d89 d89Var3;
        d89 d89Var4;
        d89 d89Var5;
        d89 d89Var6;
        d89 d89Var7;
        d89 d89Var8;
        d89 d89Var9;
        d89 d89Var10;
        int i;
        d89 d89Var11;
        int i2;
        d89 d89Var12;
        d89 d89Var13;
        d89 d89Var14;
        d89 d89Var15;
        d89 d89Var16;
        d89 d89Var17;
        d89 d89Var18;
        d89 d89Var19;
        d89 d89Var20;
        d89 d89Var21;
        d89 d89Var22;
        d89 d89Var23;
        final int currentAccount = eVar.getCurrentAccount();
        d89 d89Var24 = new d89(500, on6.L0(2131751223), 0, new k39(eVar, eVar.getResourceProvider(), (byte) 15));
        d89 d89Var25 = new d89(501, on6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var25.h = "tg://settings/edit/change-number";
        d89 d89Var26 = new d89(502, on6.L0(2131754461), 0, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var26.h = "tg://settings/edit/add-account";
        d89 d89Var27 = new d89(1, on6.L0(2131747528), 2131232276, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var27.h = "tg://settings/notifications";
        d89 d89Var28 = new d89(2, on6.L0(2131747484), on6.L0(2131747528), 2131232276, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var28.h = "tg://settings/notifications/private-chats";
        d89 d89Var29 = new d89(3, on6.L0(2131747513), on6.L0(2131747528), 2131232276, new sh0(eVar, (byte) 11));
        d89Var29.h = "tg://settings/notifications/groups";
        d89 d89Var30 = new d89(4, on6.L0(2131747527), on6.L0(2131747528), 2131232276, new sh0(eVar, (byte) 23));
        d89Var30.h = "tg://settings/notifications/channels";
        d89 d89Var31 = new d89(5, on6.L0(2131742797), "callsSectionRow", on6.L0(2131747528), 2131232276, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var32 = new d89(6, on6.L0(2131753719), "badgeNumberSection", on6.L0(2131747528), 2131232276, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var33 = new d89(7, on6.L0(2131748904), "inappSectionRow", on6.L0(2131747528), 2131232276, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var34 = new d89(8, on6.L0(2131751749), "contactJoinedRow", on6.L0(2131747528), 2131232276, new sh0(eVar, (byte) 28));
        d89Var34.h = "tg://settings/notifications/new-contacts";
        d89 d89Var35 = new d89(9, on6.L0(2131746834), "pinnedMessageRow", on6.L0(2131747528), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var35.h = "tg://settings/notifications/pinned-messages";
        d89 d89Var36 = new d89(10, on6.L0(2131745715), "resetNotificationsRow", on6.L0(2131747528), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var36.h = "tg://settings/notifications/reset";
        d89 d89Var37 = new d89(11, on6.L0(2131747482), "notificationsServiceRow", on6.L0(2131747528), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var38 = new d89(12, on6.L0(2131747481), "notificationsServiceConnectionRow", on6.L0(2131747528), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var39 = new d89(13, on6.L0(2131745879), "repeatRow", on6.L0(2131747528), 2131232276, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var40 = new d89(100, on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var40.h = "tg://settings/privacy";
        d89 d89Var41 = new d89(109, on6.L0(2131743460), on6.L0(2131746379), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var41.h = "tg://settings/privacy/2sv";
        d89 d89Var42 = new d89(124, on6.L0(2131753836), on6.L0(2131746379), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (ztc.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new q80());
                            return;
                        }
                        return;
                    default:
                        if (!ztc.h(i3).p()) {
                            d51 b0 = d51.b0(eVar2);
                            b0.getClass();
                            d41 d41Var = new d41(b0.X(), null);
                            d41Var.h(2131624361, new String[0]);
                            String M0 = on6.M0(2131746363, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a51(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            d41Var.b.setText(spannableStringBuilder);
                            d41Var.b.setSingleLine(false);
                            d41Var.b.setMaxLines(2);
                            b0.b(d41Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        d89Var42.h = "tg://settings/privacy/auto-delete";
        d89 d89Var43 = new d89(108, on6.L0(2131747263), on6.L0(2131746379), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var43.h = "tg://settings/privacy/passcode";
        d89 d89Var44 = null;
        if (hwa.i1) {
            d89Var = d89Var41;
            d89Var2 = new d89(125, on6.L0(2131751161), "emailLoginRow", on6.L0(2131746379), 2131232049, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.i0(360928);
                            nk6Var.h0(256);
                            return;
                        case 1:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(360928);
                            nk6Var2.h0(32768);
                            return;
                        case 2:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(1024);
                            return;
                        case 5:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.h0(2048);
                            return;
                        case 6:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            while (true) {
                                ArrayList arrayList = nk6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((hk6) arrayList.get(i3)).f) {
                                        nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                            eVar2.showDialog(ek.R(eVar2, null));
                            return;
                        case 12:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                            return;
                        case 13:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(3);
                            nk6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            m39 m39Var = new m39();
                            m39Var.getMessagesController().F0(true);
                            eVar2.presentFragment(m39Var);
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
            d89Var2.h = "tg://settings/privacy/login-email";
        } else {
            d89Var = d89Var41;
            d89Var2 = null;
        }
        d89 d89Var45 = new d89(101, on6.L0(2131753667), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var45.h = "tg://settings/privacy/blocked";
        d89 d89Var46 = new d89(110, on6.L0(2131745149), 2131232049, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var46.h = "tg://settings/devices";
        d89 d89Var47 = new d89(105, on6.L0(2131746398), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var47.h = "tg://settings/privacy/phone-number/";
        d89 d89Var48 = new d89(102, on6.L0(2131746423), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var48.h = "tg://settings/privacy/last-seen";
        d89 d89Var49 = new d89(103, on6.L0(2131746385), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var49.h = "tg://settings/privacy/profile-photos";
        d89 d89Var50 = new d89(104, on6.L0(2131746445), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var50.h = "tg://settings/privacy/forwards";
        d89 d89Var51 = new d89(122, on6.L0(2131746408), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var51.h = "tg://settings/privacy/calls/p2p";
        d89 d89Var52 = new d89(106, on6.L0(2131752571), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var52.h = "tg://settings/privacy/calls";
        d89 d89Var53 = new d89(107, on6.L0(2131746425), on6.L0(2131746379), 2131232369, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var53.h = "tg://settings/privacy/invites";
        d89 d89Var54 = new d89(123, on6.L0(2131746366), on6.L0(2131746379), 2131232369, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (ztc.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new q80());
                            return;
                        }
                        return;
                    default:
                        if (!ztc.h(i3).p()) {
                            d51 b0 = d51.b0(eVar2);
                            b0.getClass();
                            d41 d41Var = new d41(b0.X(), null);
                            d41Var.h(2131624361, new String[0]);
                            String M0 = on6.M0(2131746363, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a51(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            d41Var.b.setText(spannableStringBuilder);
                            d41Var.b.setSingleLine(false);
                            d41Var.b.setMaxLines(2);
                            b0.b(d41Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        d89Var54.h = "tg://settings/privacy/voice";
        if (ep7.s1(currentAccount).q4.V0.f()) {
            d89Var3 = d89Var54;
            d89Var4 = new d89(121, on6.L0(2131754156), "newChatsRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                            eVar2.presentFragment(new c91());
                            return;
                        case 20:
                            eVar2.presentFragment(new c91());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new c91());
                            return;
                        case 23:
                            eVar2.presentFragment(new c91());
                            return;
                        case 24:
                            eVar2.presentFragment(new bd3());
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
                            if (ztc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new ut6(i3));
                    }
                }
            });
            d89Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            d89Var3 = d89Var54;
            d89Var4 = null;
        }
        d89 d89Var55 = new d89(112, on6.L0(2131751555), "deleteAccountRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var55.h = "tg://settings/privacy/self-destruct";
        d89 d89Var56 = new d89(113, on6.L0(2131746405), "paymentsClearRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        d89 d89Var57 = new d89(114, on6.L0(2131742330), on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var57.h = "tg://settings/privacy/active-websites";
        d89 d89Var58 = new d89(115, on6.L0(2131743816), "contactsDeleteRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        d89 d89Var59 = new d89(116, on6.L0(2131743818), "contactsSyncRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        d89 d89Var60 = new d89(117, on6.L0(2131743932), "contactsSuggestRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        d89 d89Var61 = new d89(118, on6.L0(2131748371), "secretMapRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var61.h = "tg://settings/privacy/data-settings/map-provider";
        d89 d89Var62 = new d89(119, on6.L0(2131745288), "secretWebpageRow", on6.L0(2131746379), 2131232049, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var62.h = "tg://settings/privacy/data-settings/link-previews";
        d89 d89Var63 = new d89(120, on6.L0(2131751414), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var63.h = "tg://settings/devices";
        d89 d89Var64 = new d89(121, on6.L0(2131743728), "terminateAllSessionsRow", on6.L0(2131751414), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var64.h = "tg://settings/devices/terminate-sessions";
        d89 d89Var65 = new d89(122, on6.L0(2131748599), on6.L0(2131751414), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var65.h = "tg://settings/devices/link-desktop";
        d89 d89Var66 = new d89(200, on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var66.h = "tg://settings/privacy/data-settings";
        d89 d89Var67 = new d89(201, on6.L0(2131751635), "usageSectionRow", on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var68 = new d89(202, on6.L0(2131744340), on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var68.h = "tg://settings/data/storage";
        d89 d89Var69 = new d89(203, on6.L0(2131748745), "keepMediaRow", on6.L0(2131751636), on6.L0(2131744340), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var70 = new d89(204, on6.L0(2131752034), "cacheRow", on6.L0(2131751636), on6.L0(2131744340), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var71 = new d89(205, on6.L0(2131748456), "databaseRow", on6.L0(2131751636), on6.L0(2131744340), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var72 = new d89(206, on6.L0(2131747973), on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var72.h = "tg://settings/data/usage";
        d89 d89Var73 = new d89(207, on6.L0(2131753753), "mediaDownloadSectionRow", on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var74 = new d89(208, on6.L0(2131742303), on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var75 = new d89(209, on6.L0(2131742305), on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var76 = new d89(210, on6.L0(2131742304), on6.L0(2131751636), 2131232036, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var77 = new d89(211, on6.L0(2131745714), "resetDownloadRow", on6.L0(2131751636), 2131232036, new c89(eVar, (byte) 0));
        d89Var77.h = "tg://settings/data/auto-download/reset";
        d89 d89Var78 = new d89(215, on6.L0(2131743958), "streamSectionRow", on6.L0(2131751636), 2131232036, new c89(eVar, (byte) 1));
        d89 d89Var79 = new d89(216, on6.L0(2131751103), "enableStreamRow", on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 7));
        d89 d89Var80 = new d89(217, on6.L0(2131752571), "callsSectionRow", on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 8));
        d89 d89Var81 = new d89(218, on6.L0(2131742747), "useLessDataForCallsRow", on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 9));
        d89Var81.h = "tg://settings/data/use-less-data";
        d89 d89Var82 = new d89(219, on6.L0(2131742776), "quickRepliesRow", on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 10));
        d89 d89Var83 = new d89(220, on6.L0(2131746207), on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 12));
        d89Var83.h = "tg://settings/data/proxy";
        d89 d89Var84 = new d89(111, on6.L0(2131746449), "clearDraftsRow", on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 13));
        d89Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        d89 d89Var85 = new d89(222, on6.L0(2131745533), "saveToGallerySectionRow", on6.L0(2131751636), 2131232036, new sh0(eVar, (byte) 14));
        d89 d89Var86 = new d89(223, on6.L0(2131745523), "saveToGalleryPeerRow", on6.L0(2131751636), on6.L0(2131745533), 2131232036, new sh0(eVar, (byte) 15));
        d89Var86.h = "tg://settings/data/save-to-photos/chats";
        d89 d89Var87 = new d89(224, on6.L0(2131745530), "saveToGalleryGroupsRow", on6.L0(2131751636), on6.L0(2131745533), 2131232036, new sh0(eVar, (byte) 16));
        d89Var87.h = "tg://settings/data/save-to-photos/groups";
        d89 d89Var88 = new d89(225, on6.L0(2131745532), "saveToGalleryChannelsRow", on6.L0(2131751636), on6.L0(2131745533), 2131232036, new sh0(eVar, (byte) 18));
        d89Var88.h = "tg://settings/data/save-to-photos/channels";
        d89 d89Var89 = new d89(300, on6.L0(2131752169), 2131232038, new sh0(eVar, (byte) 19));
        d89Var89.h = "tg://settings/appearance/themes";
        d89 d89Var90 = new d89(301, on6.L0(2131743711), "textSizeHeaderRow", on6.L0(2131752169), 2131232038, new sh0(eVar, (byte) 20));
        d89Var90.h = "tg://settings/appearance/text-size";
        d89 d89Var91 = new d89(302, on6.L0(2131752525), on6.L0(2131752169), 2131232038, new sh0(eVar, (byte) 21));
        d89Var91.h = "tg://settings/appearance/wallpapers";
        d89 d89Var92 = new d89(303, on6.L0(2131745136), null, on6.L0(2131752169), on6.L0(2131752203), 2131232038, new sh0(eVar, (byte) 22));
        d89 d89Var93 = new d89(304, on6.L0(2131745711), "resetRow", on6.L0(2131752169), on6.L0(2131752203), 2131232038, new sh0(eVar, (byte) 24));
        d89 d89Var94 = new d89(306, on6.L0(2131751970), "themeHeaderRow", on6.L0(2131752169), 2131232038, new sh0(eVar, (byte) 25));
        d89 d89Var95 = new d89(319, on6.L0(2131752853), null, on6.L0(2131752169), 2131232038, new sh0(eVar, (byte) 26));
        d89 d89Var96 = new d89(320, on6.L0(2131751671), "createNewThemeRow", on6.L0(2131752169), on6.L0(2131752853), 2131232038, new sh0(eVar, (byte) 27));
        d89Var96.h = "tg://settings/appearance/themes/create";
        d89 d89Var97 = new d89(321, on6.L0(2131752815), "bubbleRadiusHeaderRow", on6.L0(2131752169), 2131232038, new sh0(eVar, (byte) 29));
        d89Var97.h = "tg://settings/appearance/message-corners";
        d89 d89Var98 = new d89(322, on6.L0(2131752184), "chatListHeaderRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var99 = new d89(323, on6.L0(2131752181), "swipeGestureHeaderRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var100 = new d89(324, on6.L0(2131754225), "appIconHeaderRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var100.h = "tg://settings/appearance/app-icon";
        d89 d89Var101 = new d89(305, on6.L0(2131753770), on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var102 = new d89(328, on6.L0(2131747859), "nextMediaTapRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var102.h = "tg://settings/appearance/tap-for-next-media";
        d89 d89Var103 = new d89(327, on6.L0(2131746033), "raiseToListenRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var103.h = "tg://settings/data/raise-to-listen";
        d89 d89Var104 = new d89(310, on6.L0(2131746031), "raiseToSpeakRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var104.h = "tg://settings/data/raise-to-speak";
        d89 d89Var105 = new d89(326, on6.L0(2131747038), "pauseOnMediaRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var105.h = "tg://settings/data/pause-music";
        d89 d89Var106 = new d89(325, on6.L0(2131748114), "bluetoothScoRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var107 = new d89(308, on6.L0(2131751397), "directShareRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var108 = new d89(311, on6.L0(2131745230), "sendByEnterRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var109 = new d89(318, on6.L0(2131751326), "distanceRow", on6.L0(2131752169), 2131232038, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var110 = new d89(1000, on6.L0(2131744828), on6.L0(2131752169), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var111 = new d89(1001, on6.L0(2131744825), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var112 = new d89(1002, on6.L0(2131744859), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var113 = new d89(1003, on6.L0(2131744833), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var114 = new d89(1004, on6.L0(2131744841), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var115 = new d89(1005, on6.L0(2131744860), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var116 = new d89(1006, on6.L0(2131744858), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var117 = new d89(1007, on6.L0(2131744802), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var118 = new d89(1008, on6.L0(2131744800), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var119 = new d89(1009, on6.L0(2131744804), null, on6.L0(2131752169), on6.L0(2131744828), 2131232051, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var120 = new d89(600, on6.L0(2131744381), 2131232052, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var120.h = "tg://settings/appearance/stickers-and-emoji";
        d89 d89Var121 = new d89(601, on6.L0(2131743922), "suggestRow", on6.L0(2131744381), 2131232052, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var122 = new d89(602, on6.L0(2131750792), "featuredStickersHeaderRow", on6.L0(2131744381), 2131232052, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var123 = new d89(603, on6.L0(2131748361), null, on6.L0(2131744381), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var124 = new d89(604, on6.L0(2131754113), null, on6.L0(2131744381), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        d89 d89Var125 = new d89(605, on6.L0(2131754118), null, on6.L0(2131744381), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var126 = new d89(606, on6.L0(2131748716), "largeEmojiRow", on6.L0(2131744381), 2131232052, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        d89 d89Var127 = new d89(607, on6.L0(2131748404), null, on6.L0(2131746674), on6.L0(2131748532), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var128 = new d89(608, on6.L0(2131751155), null, on6.L0(2131744381), 2131231521, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        d89 d89Var129 = new d89(609, on6.L0(2131743936), "suggestAnimatedEmojiRow", on6.L0(2131744381), on6.L0(2131751155), 2131231521, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        d89 d89Var130 = new d89(610, on6.L0(2131750794), "featuredStickersHeaderRow", on6.L0(2131744381), on6.L0(2131751155), 2131231521, new Runnable() {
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                        if (ztc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ut6(i3));
                }
            }
        });
        d89 d89Var131 = new d89(611, on6.L0(2131751309), null, on6.L0(2131744381), 2131232052, new c89(eVar, (byte) 2));
        d89Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        d89 d89Var132 = new d89(700, on6.L0(2131750650), null, 2131232040, new sh0(eVar, (byte) 17));
        d89Var132.h = "tg://settings/folders";
        d89 d89Var133 = new d89(701, on6.L0(2131751675), "createFilterRow", on6.L0(2131750650), 2131232040, new Runnable() {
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
                        cyb.s(0, eVar2);
                        return;
                    case 3:
                        cyb.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        return;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        return;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        return;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        return;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        return;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            d89Var5 = d89Var133;
            d89Var6 = d89Var124;
            d89Var7 = d89Var126;
            d89Var8 = d89Var128;
            d89Var9 = new d89(800, on6.L0(2131743751), 2131232376, new Runnable() {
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
                            cyb.s(0, eVar2);
                            return;
                        case 3:
                            cyb.s(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new k6b());
                            return;
                        case 15:
                            eVar2.presentFragment(new k6b());
                            return;
                        case 16:
                            eVar2.presentFragment(new k6b());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            k6b k6bVar = new k6b();
                            k6bVar.w = (byte) 6;
                            k6bVar.o0();
                            eVar2.presentFragment(k6bVar);
                            return;
                        case 19:
                            k6b k6bVar2 = new k6b();
                            k6bVar2.w = (byte) 2;
                            k6bVar2.o0();
                            eVar2.presentFragment(k6bVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            k6b k6bVar3 = new k6b();
                            k6bVar3.w = (byte) 1;
                            k6bVar3.o0();
                            eVar2.presentFragment(k6bVar3);
                            return;
                        case 22:
                            k6b k6bVar4 = new k6b();
                            k6bVar4.w = (byte) 4;
                            k6bVar4.o0();
                            eVar2.presentFragment(k6bVar4);
                            return;
                        case 23:
                            k6b k6bVar5 = new k6b();
                            k6bVar5.w = (byte) 3;
                            k6bVar5.o0();
                            eVar2.presentFragment(k6bVar5);
                            return;
                        case 24:
                            k6b k6bVar6 = new k6b();
                            k6bVar6.w = (byte) 10;
                            k6bVar6.o0();
                            eVar2.presentFragment(k6bVar6);
                            return;
                        case 25:
                            k6b k6bVar7 = new k6b();
                            k6bVar7.w = (byte) 11;
                            k6bVar7.o0();
                            eVar2.presentFragment(k6bVar7);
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
            d89Var5 = d89Var133;
            d89Var6 = d89Var124;
            d89Var7 = d89Var126;
            d89Var8 = d89Var128;
            d89Var9 = null;
        }
        if (F(currentAccount, 0)) {
            d89Var10 = new d89(801, on6.L0(2131746606), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            d89Var11 = new d89(802, on6.L0(2131746615), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            d89Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            d89Var12 = new d89(803, on6.L0(2131746572), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            d89Var12 = null;
        }
        if (F(currentAccount, i2)) {
            d89Var13 = new d89(804, on6.L0(2131746620), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var13 = null;
        }
        if (F(currentAccount, 8)) {
            d89Var14 = new d89(805, on6.L0(2131746570), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var14 = null;
        }
        if (F(currentAccount, 3)) {
            d89Var15 = new d89(806, on6.L0(2131746600), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var15 = null;
        }
        if (F(currentAccount, 4)) {
            d89Var16 = new d89(807, on6.L0(2131746591), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var16 = null;
        }
        if (F(currentAccount, 5)) {
            d89Var17 = new d89(808, on6.L0(2131746584), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var17 = null;
        }
        if (F(currentAccount, 9)) {
            d89Var18 = new d89(809, on6.L0(2131746633), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var18 = null;
        }
        if (F(currentAccount, 6)) {
            d89Var19 = new d89(810, on6.L0(2131746595), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var19 = null;
        }
        if (F(currentAccount, 7)) {
            d89Var20 = new d89(811, on6.L0(2131746630), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var20 = null;
        }
        if (F(currentAccount, 10)) {
            d89Var21 = new d89(812, on6.L0(2131746628), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var21 = null;
        }
        if (F(currentAccount, 12)) {
            d89Var22 = new d89(813, on6.L0(2131746612), on6.L0(2131743751), 2131232376, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            return;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            return;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            return;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            return;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            return;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            return;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            return;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            return;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            return;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            return;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            return;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            return;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            return;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            return;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            return;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            return;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            return;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            return;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            return;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            return;
                    }
                }
            });
        } else {
            d89Var22 = null;
        }
        d89 d89Var134 = new d89(900, on6.L0(2131746674), null, 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var134.h = "tg://settings/power-saving";
        d89 d89Var135 = new d89(901, on6.L0(2131748532), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var135.h = "tg://settings/power-saving/stickers";
        d89 d89Var136 = new d89(902, on6.L0(2131748544), null, on6.L0(2131746674), on6.L0(2131748532), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var137 = new d89(903, on6.L0(2131748546), null, on6.L0(2131746674), on6.L0(2131748532), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var138 = new d89(904, on6.L0(2131748537), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var138.h = "tg://settings/power-saving/emoji";
        d89 d89Var139 = new d89(905, on6.L0(2131748544), null, on6.L0(2131746674), on6.L0(2131748537), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var140 = new d89(906, on6.L0(2131748543), null, on6.L0(2131746674), on6.L0(2131748537), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var141 = new d89(907, on6.L0(2131748546), null, on6.L0(2131746674), on6.L0(2131748537), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var142 = new d89(908, on6.L0(2131748538), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var142.h = "tg://settings/power-saving/effects";
        d89 d89Var143 = new d89(909, on6.L0(2131748541), null, on6.L0(2131746674), on6.L0(2131748538), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89Var143.h = "tg://settings/power-saving/background";
        d89 d89Var144 = new d89(910, on6.L0(2131748529), null, on6.L0(2131746674), on6.L0(2131748538), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        d89 d89Var145 = new d89(911, on6.L0(2131748533), null, on6.L0(2131746674), on6.L0(2131748538), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        return;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        return;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        return;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        return;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        return;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        return;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        return;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        return;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        return;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        return;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        return;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        return;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        return;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        return;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        return;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        return;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        return;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        return;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        return;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        return;
                }
            }
        });
        if (hwa.e()) {
            d89Var23 = new d89(326, on6.L0(2131748540), null, on6.L0(2131746674), on6.L0(2131748538), 2131232032, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.i0(360928);
                            nk6Var.h0(256);
                            return;
                        case 1:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(360928);
                            nk6Var2.h0(32768);
                            return;
                        case 2:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(1024);
                            return;
                        case 5:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.h0(2048);
                            return;
                        case 6:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            while (true) {
                                ArrayList arrayList = nk6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((hk6) arrayList.get(i3)).f) {
                                        nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                            eVar2.showDialog(ek.R(eVar2, null));
                            return;
                        case 12:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                            return;
                        case 13:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(3);
                            nk6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            m39 m39Var = new m39();
                            m39Var.getMessagesController().F0(true);
                            eVar2.presentFragment(m39Var);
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
            d89Var23 = null;
        }
        d89 d89Var146 = new d89(912, on6.L0(2131748534), null, on6.L0(2131746674), on6.L0(2131748538), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var147 = new d89(913, on6.L0(2131748539), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var147.h = "tg://settings/power-saving/call-animations";
        d89 d89Var148 = new d89(214, on6.L0(2131748542), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var148.h = "tg://settings/power-saving/videos";
        d89 d89Var149 = new d89(213, on6.L0(2131748545), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var149.h = "tg://settings/power-saving/gifs";
        d89 d89Var150 = new d89(914, on6.L0(2131748528), on6.L0(2131746674), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var150.h = "tg://settings/power-saving/transitions";
        d89 d89Var151 = new d89(400, on6.L0(2131748739), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var151.h = "tg://settings/language";
        d89 d89Var152 = new d89(405, on6.L0(2131744925), on6.L0(2131748739), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var152.h = "tg://settings/language/show-button";
        if (ep7.s1(currentAccount).o4.s()) {
            d89 d89Var153 = new d89(406, on6.L0(2131751317), on6.L0(2131748739), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.i0(360928);
                            nk6Var.h0(256);
                            return;
                        case 1:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(360928);
                            nk6Var2.h0(32768);
                            return;
                        case 2:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.h0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(1024);
                            return;
                        case 5:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.h0(2048);
                            return;
                        case 6:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            while (true) {
                                ArrayList arrayList = nk6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((hk6) arrayList.get(i3)).f) {
                                        nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                            eVar2.showDialog(ek.R(eVar2, null));
                            return;
                        case 12:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                            return;
                        case 13:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(3);
                            nk6Var7.h0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            m39 m39Var = new m39();
                            m39Var.getMessagesController().F0(true);
                            eVar2.presentFragment(m39Var);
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
            d89Var153.h = "tg://settings/language/do-not-translate";
            d89Var44 = d89Var153;
        }
        d89 d89Var154 = new d89(402, on6.L0(2131753971), on6.L0(2131745077), 2131232042, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var154.h = "tg://settings/ask-question";
        d89 d89Var155 = new d89(403, on6.L0(2131743762), on6.L0(2131745077), 2131232042, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var155.h = "tg://settings/faq";
        d89 d89Var156 = new d89(404, on6.L0(2131746391), on6.L0(2131745077), 2131232042, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        return;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        return;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        return;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        return;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((hk6) arrayList.get(i3)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i3, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        return;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        return;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var156.h = "tg://settings/privacy-policy";
        return new d89[]{d89Var24, d89Var25, d89Var26, d89Var27, d89Var28, d89Var29, d89Var30, d89Var31, d89Var32, d89Var33, d89Var34, d89Var35, d89Var36, d89Var37, d89Var38, d89Var39, d89Var40, d89Var, d89Var42, d89Var43, d89Var2, d89Var45, d89Var46, d89Var47, d89Var48, d89Var49, d89Var50, d89Var51, d89Var52, d89Var53, d89Var3, d89Var4, d89Var55, d89Var56, d89Var57, d89Var58, d89Var59, d89Var60, d89Var61, d89Var62, d89Var63, d89Var64, d89Var65, d89Var66, d89Var67, d89Var68, d89Var69, d89Var70, d89Var71, d89Var72, d89Var73, d89Var74, d89Var75, d89Var76, d89Var77, d89Var78, d89Var79, d89Var80, d89Var81, d89Var82, d89Var83, d89Var84, d89Var85, d89Var86, d89Var87, d89Var88, d89Var89, d89Var90, d89Var91, d89Var92, d89Var93, d89Var94, d89Var95, d89Var96, d89Var97, d89Var98, d89Var99, d89Var100, d89Var101, d89Var102, d89Var103, d89Var104, d89Var105, d89Var106, d89Var107, d89Var108, d89Var109, d89Var110, d89Var111, d89Var112, d89Var113, d89Var114, d89Var115, d89Var116, d89Var117, d89Var118, d89Var119, d89Var120, d89Var121, d89Var122, d89Var123, d89Var6, d89Var125, d89Var7, d89Var127, d89Var8, d89Var129, d89Var130, d89Var131, d89Var132, d89Var5, d89Var9, d89Var10, d89Var11, d89Var12, d89Var13, d89Var14, d89Var15, d89Var16, d89Var17, d89Var18, d89Var19, d89Var20, d89Var21, d89Var22, d89Var134, d89Var135, d89Var136, d89Var137, d89Var138, d89Var139, d89Var140, d89Var141, d89Var142, d89Var143, d89Var144, d89Var145, d89Var23, d89Var146, d89Var147, d89Var148, d89Var149, d89Var150, d89Var151, d89Var152, d89Var44, d89Var154, d89Var155, d89Var156};
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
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
            nk4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof d89) {
                ((d89) obj2).g = i;
            } else if (obj2 instanceof ro7) {
                ((ro7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ep7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = ep7.s1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(ep7.s1(i).n2);
        }
        if (this.I == null && !this.J) {
            this.J = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = on6.M0(2131743760, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new ic5(this, (byte) 23));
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
                    ((ProfileActivity) this.e).S.d.setText(on6.M0(2131745075, null));
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            f();
            return;
        }
        iu3 iu3Var = Utilities.g;
        k39 k39Var = new k39(this, str, (byte) 17);
        this.y = k39Var;
        iu3Var.c(k39Var, 300L);
    }

    public final void K() {
        String[] strArr;
        d89 d89Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            d89[] d89VarArr = this.c;
            if (i >= d89VarArr.length) {
                break;
            }
            d89 d89Var2 = d89VarArr[i];
            if (d89Var2 != null) {
                hashMap.put(Integer.valueOf(d89Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ep7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ro7 ro7Var = new ro7(readString, strArr, serializedData.readString(false));
                        ro7Var.d = readInt32;
                        arrayList.add(ro7Var);
                    } else if (readInt322 == 1 && (d89Var = (d89) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, d89Var.f)) {
                        d89Var.g = readInt32;
                        arrayList.add(d89Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ku7(this, (byte) 12));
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
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        d89 d89Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((qq5) view).setText(on6.M0(2131745067, null));
                    return;
                }
                return;
            }
            ((og5) view).setText(on6.M0(2131745080, null));
            return;
        }
        lta ltaVar = (lta) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                d89 d89Var2 = (d89) arrayList.get(i);
                if (i > 0) {
                    d89Var = (d89) this.r.get(i - 1);
                }
                if (d89Var != null && d89Var.e == d89Var2.e) {
                    i2 = 0;
                } else {
                    i2 = d89Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = d89Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                ltaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int l = xv2.l(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + l);
            String[] strArr2 = ((ro7) this.s.get(l)).b;
            if (l < this.r.size() - 1) {
                z2 = true;
            }
            ltaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof d89) {
                d89 d89Var3 = (d89) obj;
                String str = d89Var3.a;
                String[] strArr3 = d89Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                ltaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof ro7) {
                ro7 ro7Var = (ro7) obj;
                String str2 = ro7Var.a;
                String[] strArr4 = ro7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                ltaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int l2 = xv2.l(1, i, arrayList2);
        ro7 ro7Var2 = (ro7) this.d.get(l2);
        String str3 = ro7Var2.a;
        String[] strArr5 = ro7Var2.b;
        if (l2 < arrayList2.size() - 1) {
            z2 = true;
        }
        ltaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View ltaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                ltaVar = new qq5(context, 16);
            } else {
                ltaVar = new og5(context, null);
            }
        } else {
            ltaVar = new lta(context);
        }
        ltaVar.setLayoutParams(new on9(-1, -2));
        return new co9(ltaVar);
    }
}
