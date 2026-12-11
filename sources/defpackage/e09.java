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
public class e09 extends xe9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public d09[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public iz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public e09(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (li7.s1(i).N3() && !djc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && li7.s1(i).G0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.H(i)) {
                if (i2 == 1006 && !DictationAsr.m()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static d09[] I(final e eVar) {
        d09 d09Var;
        d09 d09Var2;
        d09 d09Var3;
        d09 d09Var4;
        d09 d09Var5;
        d09 d09Var6;
        d09 d09Var7;
        d09 d09Var8;
        d09 d09Var9;
        d09 d09Var10;
        int i;
        d09 d09Var11;
        int i2;
        d09 d09Var12;
        d09 d09Var13;
        d09 d09Var14;
        d09 d09Var15;
        d09 d09Var16;
        d09 d09Var17;
        d09 d09Var18;
        d09 d09Var19;
        d09 d09Var20;
        d09 d09Var21;
        d09 d09Var22;
        d09 d09Var23;
        final int currentAccount = eVar.getCurrentAccount();
        d09 d09Var24 = new d09(500, jh6.L0(2131751223), 0, new iz8(eVar, eVar.getResourceProvider(), (byte) 1));
        d09 d09Var25 = new d09(501, jh6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var25.h = "tg://settings/edit/change-number";
        d09 d09Var26 = new d09(502, jh6.L0(2131754461), 0, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var26.h = "tg://settings/edit/add-account";
        d09 d09Var27 = new d09(1, jh6.L0(2131747580), 2131232272, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var27.h = "tg://settings/notifications";
        d09 d09Var28 = new d09(2, jh6.L0(2131747536), jh6.L0(2131747580), 2131232272, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var28.h = "tg://settings/notifications/private-chats";
        d09 d09Var29 = new d09(3, jh6.L0(2131747565), jh6.L0(2131747580), 2131232272, new hh0(eVar, (byte) 11));
        d09Var29.h = "tg://settings/notifications/groups";
        d09 d09Var30 = new d09(4, jh6.L0(2131747579), jh6.L0(2131747580), 2131232272, new hh0(eVar, (byte) 23));
        d09Var30.h = "tg://settings/notifications/channels";
        d09 d09Var31 = new d09(5, jh6.L0(2131742850), "callsSectionRow", jh6.L0(2131747580), 2131232272, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var32 = new d09(6, jh6.L0(2131753719), "badgeNumberSection", jh6.L0(2131747580), 2131232272, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var33 = new d09(7, jh6.L0(2131748949), "inappSectionRow", jh6.L0(2131747580), 2131232272, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var34 = new d09(8, jh6.L0(2131751749), "contactJoinedRow", jh6.L0(2131747580), 2131232272, new hh0(eVar, (byte) 28));
        d09Var34.h = "tg://settings/notifications/new-contacts";
        d09 d09Var35 = new d09(9, jh6.L0(2131746886), "pinnedMessageRow", jh6.L0(2131747580), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var35.h = "tg://settings/notifications/pinned-messages";
        d09 d09Var36 = new d09(10, jh6.L0(2131745767), "resetNotificationsRow", jh6.L0(2131747580), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var36.h = "tg://settings/notifications/reset";
        d09 d09Var37 = new d09(11, jh6.L0(2131747534), "notificationsServiceRow", jh6.L0(2131747580), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09 d09Var38 = new d09(12, jh6.L0(2131747533), "notificationsServiceConnectionRow", jh6.L0(2131747580), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09 d09Var39 = new d09(13, jh6.L0(2131745931), "repeatRow", jh6.L0(2131747580), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09 d09Var40 = new d09(100, jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var40.h = "tg://settings/privacy";
        d09 d09Var41 = new d09(109, jh6.L0(2131743512), jh6.L0(2131746431), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var41.h = "tg://settings/privacy/2sv";
        d09 d09Var42 = new d09(124, jh6.L0(2131753836), jh6.L0(2131746431), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (djc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new e80());
                            return;
                        }
                        return;
                    default:
                        if (!djc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = jh6.M0(2131746415, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new j41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            l31Var.b.setText(spannableStringBuilder);
                            l31Var.b.setSingleLine(false);
                            l31Var.b.setMaxLines(2);
                            b0.b(l31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        d09Var42.h = "tg://settings/privacy/auto-delete";
        d09 d09Var43 = new d09(108, jh6.L0(2131747315), jh6.L0(2131746431), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var43.h = "tg://settings/privacy/passcode";
        d09 d09Var44 = null;
        if (uma.h1) {
            d09Var = d09Var41;
            d09Var2 = new d09(125, jh6.L0(2131751161), "emailLoginRow", jh6.L0(2131746431), 2131232045, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.c0(360928);
                            ie6Var.b0(256);
                            return;
                        case 1:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(360928);
                            ie6Var2.b0(32768);
                            return;
                        case 2:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(1024);
                            return;
                        case 5:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.b0(2048);
                            return;
                        case 6:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            while (true) {
                                ArrayList arrayList = ie6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ce6) arrayList.get(i3)).f) {
                                        ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                            eVar2.showDialog(ck.R(eVar2, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                            eVar2.presentFragment(PasscodeActivity.o0());
                            return;
                        case 19:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(3);
                            ie6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            ov8 ov8Var = new ov8();
                            ov8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ov8Var);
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
            d09Var2.h = "tg://settings/privacy/login-email";
        } else {
            d09Var = d09Var41;
            d09Var2 = null;
        }
        d09 d09Var45 = new d09(101, jh6.L0(2131753667), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var45.h = "tg://settings/privacy/blocked";
        d09 d09Var46 = new d09(110, jh6.L0(2131745201), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var46.h = "tg://settings/devices";
        d09 d09Var47 = new d09(105, jh6.L0(2131746450), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var47.h = "tg://settings/privacy/phone-number/";
        d09 d09Var48 = new d09(102, jh6.L0(2131746475), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var48.h = "tg://settings/privacy/last-seen";
        d09 d09Var49 = new d09(103, jh6.L0(2131746437), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var49.h = "tg://settings/privacy/profile-photos";
        d09 d09Var50 = new d09(104, jh6.L0(2131746497), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var50.h = "tg://settings/privacy/forwards";
        d09 d09Var51 = new d09(122, jh6.L0(2131746460), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var51.h = "tg://settings/privacy/calls/p2p";
        d09 d09Var52 = new d09(106, jh6.L0(2131752571), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var52.h = "tg://settings/privacy/calls";
        d09 d09Var53 = new d09(107, jh6.L0(2131746477), jh6.L0(2131746431), 2131232365, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var53.h = "tg://settings/privacy/invites";
        d09 d09Var54 = new d09(123, jh6.L0(2131746418), jh6.L0(2131746431), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (djc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new e80());
                            return;
                        }
                        return;
                    default:
                        if (!djc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = jh6.M0(2131746415, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new j41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            l31Var.b.setText(spannableStringBuilder);
                            l31Var.b.setSingleLine(false);
                            l31Var.b.setMaxLines(2);
                            b0.b(l31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        d09Var54.h = "tg://settings/privacy/voice";
        if (li7.s1(currentAccount).n4.V0.f()) {
            d09Var3 = d09Var54;
            d09Var4 = new d09(121, jh6.L0(2131754156), "newChatsRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 19:
                            eVar2.presentFragment(new i81());
                            return;
                        case 20:
                            eVar2.presentFragment(new i81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new i81());
                            return;
                        case 23:
                            eVar2.presentFragment(new i81());
                            return;
                        case 24:
                            eVar2.presentFragment(new hb3());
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
                            if (djc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new nn6(i3));
                    }
                }
            });
            d09Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            d09Var3 = d09Var54;
            d09Var4 = null;
        }
        d09 d09Var55 = new d09(112, jh6.L0(2131751555), "deleteAccountRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var55.h = "tg://settings/privacy/self-destruct";
        d09 d09Var56 = new d09(113, jh6.L0(2131746457), "paymentsClearRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        d09 d09Var57 = new d09(114, jh6.L0(2131742388), jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var57.h = "tg://settings/privacy/active-websites";
        d09 d09Var58 = new d09(115, jh6.L0(2131743868), "contactsDeleteRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        d09 d09Var59 = new d09(116, jh6.L0(2131743870), "contactsSyncRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        d09 d09Var60 = new d09(117, jh6.L0(2131743984), "contactsSuggestRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        d09 d09Var61 = new d09(118, jh6.L0(2131748416), "secretMapRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var61.h = "tg://settings/privacy/data-settings/map-provider";
        d09 d09Var62 = new d09(119, jh6.L0(2131745340), "secretWebpageRow", jh6.L0(2131746431), 2131232045, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var62.h = "tg://settings/privacy/data-settings/link-previews";
        d09 d09Var63 = new d09(120, jh6.L0(2131751414), 2131232033, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var63.h = "tg://settings/devices";
        d09 d09Var64 = new d09(121, jh6.L0(2131743780), "terminateAllSessionsRow", jh6.L0(2131751414), 2131232033, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var64.h = "tg://settings/devices/terminate-sessions";
        d09 d09Var65 = new d09(122, jh6.L0(2131748644), jh6.L0(2131751414), 2131232033, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var65.h = "tg://settings/devices/link-desktop";
        d09 d09Var66 = new d09(200, jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var66.h = "tg://settings/privacy/data-settings";
        d09 d09Var67 = new d09(201, jh6.L0(2131751635), "usageSectionRow", jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var68 = new d09(202, jh6.L0(2131744392), jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var68.h = "tg://settings/data/storage";
        d09 d09Var69 = new d09(203, jh6.L0(2131748790), "keepMediaRow", jh6.L0(2131751636), jh6.L0(2131744392), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var70 = new d09(204, jh6.L0(2131752034), "cacheRow", jh6.L0(2131751636), jh6.L0(2131744392), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var71 = new d09(205, jh6.L0(2131748501), "databaseRow", jh6.L0(2131751636), jh6.L0(2131744392), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var72 = new d09(206, jh6.L0(2131748025), jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var72.h = "tg://settings/data/usage";
        d09 d09Var73 = new d09(207, jh6.L0(2131753753), "mediaDownloadSectionRow", jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var74 = new d09(208, jh6.L0(2131742361), jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var75 = new d09(209, jh6.L0(2131742363), jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var76 = new d09(210, jh6.L0(2131742362), jh6.L0(2131751636), 2131232032, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var77 = new d09(211, jh6.L0(2131745766), "resetDownloadRow", jh6.L0(2131751636), 2131232032, new c09(eVar, (byte) 0));
        d09Var77.h = "tg://settings/data/auto-download/reset";
        d09 d09Var78 = new d09(215, jh6.L0(2131744010), "streamSectionRow", jh6.L0(2131751636), 2131232032, new c09(eVar, (byte) 1));
        d09 d09Var79 = new d09(216, jh6.L0(2131751103), "enableStreamRow", jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 7));
        d09 d09Var80 = new d09(217, jh6.L0(2131752571), "callsSectionRow", jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 8));
        d09 d09Var81 = new d09(218, jh6.L0(2131742800), "useLessDataForCallsRow", jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 9));
        d09Var81.h = "tg://settings/data/use-less-data";
        d09 d09Var82 = new d09(219, jh6.L0(2131742829), "quickRepliesRow", jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 10));
        d09 d09Var83 = new d09(220, jh6.L0(2131746259), jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 12));
        d09Var83.h = "tg://settings/data/proxy";
        d09 d09Var84 = new d09(111, jh6.L0(2131746501), "clearDraftsRow", jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 13));
        d09Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        d09 d09Var85 = new d09(222, jh6.L0(2131745585), "saveToGallerySectionRow", jh6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 14));
        d09 d09Var86 = new d09(223, jh6.L0(2131745575), "saveToGalleryPeerRow", jh6.L0(2131751636), jh6.L0(2131745585), 2131232032, new hh0(eVar, (byte) 15));
        d09Var86.h = "tg://settings/data/save-to-photos/chats";
        d09 d09Var87 = new d09(224, jh6.L0(2131745582), "saveToGalleryGroupsRow", jh6.L0(2131751636), jh6.L0(2131745585), 2131232032, new hh0(eVar, (byte) 16));
        d09Var87.h = "tg://settings/data/save-to-photos/groups";
        d09 d09Var88 = new d09(225, jh6.L0(2131745584), "saveToGalleryChannelsRow", jh6.L0(2131751636), jh6.L0(2131745585), 2131232032, new hh0(eVar, (byte) 18));
        d09Var88.h = "tg://settings/data/save-to-photos/channels";
        d09 d09Var89 = new d09(300, jh6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 19));
        d09Var89.h = "tg://settings/appearance/themes";
        d09 d09Var90 = new d09(301, jh6.L0(2131743763), "textSizeHeaderRow", jh6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 20));
        d09Var90.h = "tg://settings/appearance/text-size";
        d09 d09Var91 = new d09(302, jh6.L0(2131752525), jh6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 21));
        d09Var91.h = "tg://settings/appearance/wallpapers";
        d09 d09Var92 = new d09(303, jh6.L0(2131745188), null, jh6.L0(2131752169), jh6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 22));
        d09 d09Var93 = new d09(304, jh6.L0(2131745763), "resetRow", jh6.L0(2131752169), jh6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 24));
        d09 d09Var94 = new d09(306, jh6.L0(2131751970), "themeHeaderRow", jh6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 25));
        d09 d09Var95 = new d09(319, jh6.L0(2131752853), null, jh6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 26));
        d09 d09Var96 = new d09(320, jh6.L0(2131751671), "createNewThemeRow", jh6.L0(2131752169), jh6.L0(2131752853), 2131232034, new hh0(eVar, (byte) 27));
        d09Var96.h = "tg://settings/appearance/themes/create";
        d09 d09Var97 = new d09(321, jh6.L0(2131752815), "bubbleRadiusHeaderRow", jh6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 29));
        d09Var97.h = "tg://settings/appearance/message-corners";
        d09 d09Var98 = new d09(322, jh6.L0(2131752184), "chatListHeaderRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var99 = new d09(323, jh6.L0(2131752181), "swipeGestureHeaderRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var100 = new d09(324, jh6.L0(2131754225), "appIconHeaderRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var100.h = "tg://settings/appearance/app-icon";
        d09 d09Var101 = new d09(305, jh6.L0(2131753770), jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var102 = new d09(328, jh6.L0(2131747911), "nextMediaTapRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var102.h = "tg://settings/appearance/tap-for-next-media";
        d09 d09Var103 = new d09(327, jh6.L0(2131746085), "raiseToListenRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var103.h = "tg://settings/data/raise-to-listen";
        d09 d09Var104 = new d09(310, jh6.L0(2131746083), "raiseToSpeakRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var104.h = "tg://settings/data/raise-to-speak";
        d09 d09Var105 = new d09(326, jh6.L0(2131747090), "pauseOnMediaRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var105.h = "tg://settings/data/pause-music";
        d09 d09Var106 = new d09(325, jh6.L0(2131748166), "bluetoothScoRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var107 = new d09(308, jh6.L0(2131751397), "directShareRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var108 = new d09(311, jh6.L0(2131745282), "sendByEnterRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var109 = new d09(318, jh6.L0(2131751326), "distanceRow", jh6.L0(2131752169), 2131232034, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var110 = new d09(1000, jh6.L0(2131744880), jh6.L0(2131752169), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var111 = new d09(1001, jh6.L0(2131744877), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var112 = new d09(1002, jh6.L0(2131744911), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var113 = new d09(1003, jh6.L0(2131744885), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var114 = new d09(1004, jh6.L0(2131744893), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var115 = new d09(1005, jh6.L0(2131744912), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var116 = new d09(1006, jh6.L0(2131744910), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var117 = new d09(1007, jh6.L0(2131744854), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var118 = new d09(1008, jh6.L0(2131744852), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var119 = new d09(1009, jh6.L0(2131744856), null, jh6.L0(2131752169), jh6.L0(2131744880), 2131232047, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var120 = new d09(600, jh6.L0(2131744433), 2131232048, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var120.h = "tg://settings/appearance/stickers-and-emoji";
        d09 d09Var121 = new d09(601, jh6.L0(2131743974), "suggestRow", jh6.L0(2131744433), 2131232048, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var122 = new d09(602, jh6.L0(2131750792), "featuredStickersHeaderRow", jh6.L0(2131744433), 2131232048, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09 d09Var123 = new d09(603, jh6.L0(2131748406), null, jh6.L0(2131744433), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var124 = new d09(604, jh6.L0(2131754113), null, jh6.L0(2131744433), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        d09 d09Var125 = new d09(605, jh6.L0(2131754118), null, jh6.L0(2131744433), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var126 = new d09(606, jh6.L0(2131748761), "largeEmojiRow", jh6.L0(2131744433), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        d09 d09Var127 = new d09(607, jh6.L0(2131748449), null, jh6.L0(2131746726), jh6.L0(2131748577), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09 d09Var128 = new d09(608, jh6.L0(2131751155), null, jh6.L0(2131744433), 2131231519, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        d09 d09Var129 = new d09(609, jh6.L0(2131743988), "suggestAnimatedEmojiRow", jh6.L0(2131744433), jh6.L0(2131751155), 2131231519, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        d09 d09Var130 = new d09(610, jh6.L0(2131750794), "featuredStickersHeaderRow", jh6.L0(2131744433), jh6.L0(2131751155), 2131231519, new Runnable() {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new i81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new i81());
                        return;
                    case 24:
                        eVar2.presentFragment(new hb3());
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
                        if (djc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new nn6(i3));
                }
            }
        });
        d09 d09Var131 = new d09(611, jh6.L0(2131751309), null, jh6.L0(2131744433), 2131232048, new c09(eVar, (byte) 2));
        d09Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        d09 d09Var132 = new d09(700, jh6.L0(2131750650), null, 2131232036, new hh0(eVar, (byte) 17));
        d09Var132.h = "tg://settings/folders";
        d09 d09Var133 = new d09(701, jh6.L0(2131751675), "createFilterRow", jh6.L0(2131750650), 2131232036, new Runnable() {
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
                        gp9.o(0, eVar2);
                        return;
                    case 3:
                        gp9.o(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new zwa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        zwa zwaVar = new zwa();
                        zwaVar.s = (byte) 6;
                        zwaVar.h0();
                        eVar2.presentFragment(zwaVar);
                        return;
                    case 19:
                        zwa zwaVar2 = new zwa();
                        zwaVar2.s = (byte) 2;
                        zwaVar2.h0();
                        eVar2.presentFragment(zwaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        zwa zwaVar3 = new zwa();
                        zwaVar3.s = (byte) 1;
                        zwaVar3.h0();
                        eVar2.presentFragment(zwaVar3);
                        return;
                    case 22:
                        zwa zwaVar4 = new zwa();
                        zwaVar4.s = (byte) 4;
                        zwaVar4.h0();
                        eVar2.presentFragment(zwaVar4);
                        return;
                    case 23:
                        zwa zwaVar5 = new zwa();
                        zwaVar5.s = (byte) 3;
                        zwaVar5.h0();
                        eVar2.presentFragment(zwaVar5);
                        return;
                    case 24:
                        zwa zwaVar6 = new zwa();
                        zwaVar6.s = (byte) 10;
                        zwaVar6.h0();
                        eVar2.presentFragment(zwaVar6);
                        return;
                    case 25:
                        zwa zwaVar7 = new zwa();
                        zwaVar7.s = (byte) 11;
                        zwaVar7.h0();
                        eVar2.presentFragment(zwaVar7);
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
        d09Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            d09Var5 = d09Var133;
            d09Var6 = d09Var124;
            d09Var7 = d09Var126;
            d09Var8 = d09Var128;
            d09Var9 = new d09(800, jh6.L0(2131743803), 2131232372, new Runnable() {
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
                            gp9.o(0, eVar2);
                            return;
                        case 3:
                            gp9.o(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new zwa());
                            return;
                        case 15:
                            eVar2.presentFragment(new zwa());
                            return;
                        case 16:
                            eVar2.presentFragment(new zwa());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            zwa zwaVar = new zwa();
                            zwaVar.s = (byte) 6;
                            zwaVar.h0();
                            eVar2.presentFragment(zwaVar);
                            return;
                        case 19:
                            zwa zwaVar2 = new zwa();
                            zwaVar2.s = (byte) 2;
                            zwaVar2.h0();
                            eVar2.presentFragment(zwaVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            zwa zwaVar3 = new zwa();
                            zwaVar3.s = (byte) 1;
                            zwaVar3.h0();
                            eVar2.presentFragment(zwaVar3);
                            return;
                        case 22:
                            zwa zwaVar4 = new zwa();
                            zwaVar4.s = (byte) 4;
                            zwaVar4.h0();
                            eVar2.presentFragment(zwaVar4);
                            return;
                        case 23:
                            zwa zwaVar5 = new zwa();
                            zwaVar5.s = (byte) 3;
                            zwaVar5.h0();
                            eVar2.presentFragment(zwaVar5);
                            return;
                        case 24:
                            zwa zwaVar6 = new zwa();
                            zwaVar6.s = (byte) 10;
                            zwaVar6.h0();
                            eVar2.presentFragment(zwaVar6);
                            return;
                        case 25:
                            zwa zwaVar7 = new zwa();
                            zwaVar7.s = (byte) 11;
                            zwaVar7.h0();
                            eVar2.presentFragment(zwaVar7);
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
            d09Var5 = d09Var133;
            d09Var6 = d09Var124;
            d09Var7 = d09Var126;
            d09Var8 = d09Var128;
            d09Var9 = null;
        }
        if (F(currentAccount, 0)) {
            d09Var10 = new d09(801, jh6.L0(2131746658), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            d09Var11 = new d09(802, jh6.L0(2131746667), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            d09Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            d09Var12 = new d09(803, jh6.L0(2131746624), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            d09Var12 = null;
        }
        if (F(currentAccount, i2)) {
            d09Var13 = new d09(804, jh6.L0(2131746672), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var13 = null;
        }
        if (F(currentAccount, 8)) {
            d09Var14 = new d09(805, jh6.L0(2131746622), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var14 = null;
        }
        if (F(currentAccount, 3)) {
            d09Var15 = new d09(806, jh6.L0(2131746652), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var15 = null;
        }
        if (F(currentAccount, 4)) {
            d09Var16 = new d09(807, jh6.L0(2131746643), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var16 = null;
        }
        if (F(currentAccount, 5)) {
            d09Var17 = new d09(808, jh6.L0(2131746636), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var17 = null;
        }
        if (F(currentAccount, 9)) {
            d09Var18 = new d09(809, jh6.L0(2131746685), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var18 = null;
        }
        if (F(currentAccount, 6)) {
            d09Var19 = new d09(810, jh6.L0(2131746647), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var19 = null;
        }
        if (F(currentAccount, 7)) {
            d09Var20 = new d09(811, jh6.L0(2131746682), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var20 = null;
        }
        if (F(currentAccount, 10)) {
            d09Var21 = new d09(812, jh6.L0(2131746680), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var21 = null;
        }
        if (F(currentAccount, 12)) {
            d09Var22 = new d09(813, jh6.L0(2131746664), jh6.L0(2131743803), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            os8 os8Var = new os8(eVar2, 0, false);
                            os8Var.A0();
                            eVar2.showDialog(os8Var);
                            return;
                        case 1:
                            os8 os8Var2 = new os8(eVar2, 11, false);
                            os8Var2.A0();
                            eVar2.showDialog(os8Var2);
                            return;
                        case 2:
                            os8 os8Var3 = new os8(eVar2, 1, false);
                            os8Var3.A0();
                            eVar2.showDialog(os8Var3);
                            return;
                        case 3:
                            os8 os8Var4 = new os8(eVar2, 2, false);
                            os8Var4.A0();
                            eVar2.showDialog(os8Var4);
                            return;
                        case 4:
                            os8 os8Var5 = new os8(eVar2, 8, false);
                            os8Var5.A0();
                            eVar2.showDialog(os8Var5);
                            return;
                        case 5:
                            os8 os8Var6 = new os8(eVar2, 3, false);
                            os8Var6.A0();
                            eVar2.showDialog(os8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            os8 os8Var7 = new os8(eVar2, 4, false);
                            os8Var7.A0();
                            eVar2.showDialog(os8Var7);
                            return;
                        case 8:
                            os8 os8Var8 = new os8(eVar2, 5, false);
                            os8Var8.A0();
                            eVar2.showDialog(os8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            os8 os8Var9 = new os8(eVar2, 9, false);
                            os8Var9.A0();
                            eVar2.showDialog(os8Var9);
                            return;
                        case 11:
                            os8 os8Var10 = new os8(eVar2, 6, false);
                            os8Var10.A0();
                            eVar2.showDialog(os8Var10);
                            return;
                        case 12:
                            os8 os8Var11 = new os8(eVar2, 7, false);
                            os8Var11.A0();
                            eVar2.showDialog(os8Var11);
                            return;
                        case 13:
                            os8 os8Var12 = new os8(eVar2, 10, false);
                            os8Var12.A0();
                            eVar2.showDialog(os8Var12);
                            return;
                        case 14:
                            os8 os8Var13 = new os8(eVar2, 12, false);
                            os8Var13.A0();
                            eVar2.showDialog(os8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ie6());
                            return;
                        case 16:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new ft(0));
                            return;
                        case 18:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(3);
                            ie6Var2.b0(1);
                            return;
                        case 19:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.c0(3);
                            ie6Var3.b0(2);
                            return;
                        case 20:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.c0(28700);
                            ie6Var5.b0(16388);
                            return;
                        case 23:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            ie6Var6.c0(28700);
                            ie6Var6.b0(8200);
                            return;
                        case 24:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(28700);
                            ie6Var7.b0(4112);
                            return;
                        case 25:
                            ie6 ie6Var8 = new ie6();
                            eVar2.presentFragment(ie6Var8);
                            ie6Var8.b0(360928);
                            return;
                        case 26:
                            ie6 ie6Var9 = new ie6();
                            eVar2.presentFragment(ie6Var9);
                            ie6Var9.c0(360928);
                            ie6Var9.b0(32);
                            return;
                        case 27:
                            ie6 ie6Var10 = new ie6();
                            eVar2.presentFragment(ie6Var10);
                            ie6Var10.c0(360928);
                            ie6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new ft(1));
                            return;
                        default:
                            ie6 ie6Var11 = new ie6();
                            eVar2.presentFragment(ie6Var11);
                            ie6Var11.c0(360928);
                            ie6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            d09Var22 = null;
        }
        d09 d09Var134 = new d09(900, jh6.L0(2131746726), null, 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var134.h = "tg://settings/power-saving";
        d09 d09Var135 = new d09(901, jh6.L0(2131748577), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var135.h = "tg://settings/power-saving/stickers";
        d09 d09Var136 = new d09(902, jh6.L0(2131748589), null, jh6.L0(2131746726), jh6.L0(2131748577), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var137 = new d09(903, jh6.L0(2131748591), null, jh6.L0(2131746726), jh6.L0(2131748577), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var138 = new d09(904, jh6.L0(2131748582), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var138.h = "tg://settings/power-saving/emoji";
        d09 d09Var139 = new d09(905, jh6.L0(2131748589), null, jh6.L0(2131746726), jh6.L0(2131748582), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var140 = new d09(906, jh6.L0(2131748588), null, jh6.L0(2131746726), jh6.L0(2131748582), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var141 = new d09(907, jh6.L0(2131748591), null, jh6.L0(2131746726), jh6.L0(2131748582), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var142 = new d09(908, jh6.L0(2131748583), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var142.h = "tg://settings/power-saving/effects";
        d09 d09Var143 = new d09(909, jh6.L0(2131748586), null, jh6.L0(2131746726), jh6.L0(2131748583), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09Var143.h = "tg://settings/power-saving/background";
        d09 d09Var144 = new d09(910, jh6.L0(2131748574), null, jh6.L0(2131746726), jh6.L0(2131748583), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        d09 d09Var145 = new d09(911, jh6.L0(2131748578), null, jh6.L0(2131746726), jh6.L0(2131748583), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        os8 os8Var = new os8(eVar2, 0, false);
                        os8Var.A0();
                        eVar2.showDialog(os8Var);
                        return;
                    case 1:
                        os8 os8Var2 = new os8(eVar2, 11, false);
                        os8Var2.A0();
                        eVar2.showDialog(os8Var2);
                        return;
                    case 2:
                        os8 os8Var3 = new os8(eVar2, 1, false);
                        os8Var3.A0();
                        eVar2.showDialog(os8Var3);
                        return;
                    case 3:
                        os8 os8Var4 = new os8(eVar2, 2, false);
                        os8Var4.A0();
                        eVar2.showDialog(os8Var4);
                        return;
                    case 4:
                        os8 os8Var5 = new os8(eVar2, 8, false);
                        os8Var5.A0();
                        eVar2.showDialog(os8Var5);
                        return;
                    case 5:
                        os8 os8Var6 = new os8(eVar2, 3, false);
                        os8Var6.A0();
                        eVar2.showDialog(os8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        os8 os8Var7 = new os8(eVar2, 4, false);
                        os8Var7.A0();
                        eVar2.showDialog(os8Var7);
                        return;
                    case 8:
                        os8 os8Var8 = new os8(eVar2, 5, false);
                        os8Var8.A0();
                        eVar2.showDialog(os8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        os8 os8Var9 = new os8(eVar2, 9, false);
                        os8Var9.A0();
                        eVar2.showDialog(os8Var9);
                        return;
                    case 11:
                        os8 os8Var10 = new os8(eVar2, 6, false);
                        os8Var10.A0();
                        eVar2.showDialog(os8Var10);
                        return;
                    case 12:
                        os8 os8Var11 = new os8(eVar2, 7, false);
                        os8Var11.A0();
                        eVar2.showDialog(os8Var11);
                        return;
                    case 13:
                        os8 os8Var12 = new os8(eVar2, 10, false);
                        os8Var12.A0();
                        eVar2.showDialog(os8Var12);
                        return;
                    case 14:
                        os8 os8Var13 = new os8(eVar2, 12, false);
                        os8Var13.A0();
                        eVar2.showDialog(os8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ie6());
                        return;
                    case 16:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new ft(0));
                        return;
                    case 18:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(3);
                        ie6Var2.b0(1);
                        return;
                    case 19:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.c0(3);
                        ie6Var3.b0(2);
                        return;
                    case 20:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.c0(28700);
                        ie6Var5.b0(16388);
                        return;
                    case 23:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        ie6Var6.c0(28700);
                        ie6Var6.b0(8200);
                        return;
                    case 24:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(28700);
                        ie6Var7.b0(4112);
                        return;
                    case 25:
                        ie6 ie6Var8 = new ie6();
                        eVar2.presentFragment(ie6Var8);
                        ie6Var8.b0(360928);
                        return;
                    case 26:
                        ie6 ie6Var9 = new ie6();
                        eVar2.presentFragment(ie6Var9);
                        ie6Var9.c0(360928);
                        ie6Var9.b0(32);
                        return;
                    case 27:
                        ie6 ie6Var10 = new ie6();
                        eVar2.presentFragment(ie6Var10);
                        ie6Var10.c0(360928);
                        ie6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new ft(1));
                        return;
                    default:
                        ie6 ie6Var11 = new ie6();
                        eVar2.presentFragment(ie6Var11);
                        ie6Var11.c0(360928);
                        ie6Var11.b0(128);
                        return;
                }
            }
        });
        if (uma.e()) {
            d09Var23 = new d09(326, jh6.L0(2131748585), null, jh6.L0(2131746726), jh6.L0(2131748583), 2131232028, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.c0(360928);
                            ie6Var.b0(256);
                            return;
                        case 1:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(360928);
                            ie6Var2.b0(32768);
                            return;
                        case 2:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(1024);
                            return;
                        case 5:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.b0(2048);
                            return;
                        case 6:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            while (true) {
                                ArrayList arrayList = ie6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ce6) arrayList.get(i3)).f) {
                                        ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                            eVar2.showDialog(ck.R(eVar2, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                            eVar2.presentFragment(PasscodeActivity.o0());
                            return;
                        case 19:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(3);
                            ie6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            ov8 ov8Var = new ov8();
                            ov8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ov8Var);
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
            d09Var23 = null;
        }
        d09 d09Var146 = new d09(912, jh6.L0(2131748579), null, jh6.L0(2131746726), jh6.L0(2131748583), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09 d09Var147 = new d09(913, jh6.L0(2131748584), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var147.h = "tg://settings/power-saving/call-animations";
        d09 d09Var148 = new d09(214, jh6.L0(2131748587), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var148.h = "tg://settings/power-saving/videos";
        d09 d09Var149 = new d09(213, jh6.L0(2131748590), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var149.h = "tg://settings/power-saving/gifs";
        d09 d09Var150 = new d09(914, jh6.L0(2131748573), jh6.L0(2131746726), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var150.h = "tg://settings/power-saving/transitions";
        d09 d09Var151 = new d09(400, jh6.L0(2131748784), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var151.h = "tg://settings/language";
        d09 d09Var152 = new d09(405, jh6.L0(2131744977), jh6.L0(2131748784), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var152.h = "tg://settings/language/show-button";
        if (li7.s1(currentAccount).l4.s()) {
            d09 d09Var153 = new d09(406, jh6.L0(2131751317), jh6.L0(2131748784), 2131232039, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ie6 ie6Var = new ie6();
                            eVar2.presentFragment(ie6Var);
                            ie6Var.c0(360928);
                            ie6Var.b0(256);
                            return;
                        case 1:
                            ie6 ie6Var2 = new ie6();
                            eVar2.presentFragment(ie6Var2);
                            ie6Var2.c0(360928);
                            ie6Var2.b0(32768);
                            return;
                        case 2:
                            ie6 ie6Var3 = new ie6();
                            eVar2.presentFragment(ie6Var3);
                            ie6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ie6 ie6Var4 = new ie6();
                            eVar2.presentFragment(ie6Var4);
                            ie6Var4.b0(1024);
                            return;
                        case 5:
                            ie6 ie6Var5 = new ie6();
                            eVar2.presentFragment(ie6Var5);
                            ie6Var5.b0(2048);
                            return;
                        case 6:
                            ie6 ie6Var6 = new ie6();
                            eVar2.presentFragment(ie6Var6);
                            while (true) {
                                ArrayList arrayList = ie6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ce6) arrayList.get(i3)).f) {
                                        ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                            eVar2.showDialog(ck.R(eVar2, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                            eVar2.presentFragment(PasscodeActivity.o0());
                            return;
                        case 19:
                            ie6 ie6Var7 = new ie6();
                            eVar2.presentFragment(ie6Var7);
                            ie6Var7.c0(3);
                            ie6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            ov8 ov8Var = new ov8();
                            ov8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ov8Var);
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
            d09Var153.h = "tg://settings/language/do-not-translate";
            d09Var44 = d09Var153;
        }
        d09 d09Var154 = new d09(402, jh6.L0(2131753971), jh6.L0(2131745129), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var154.h = "tg://settings/ask-question";
        d09 d09Var155 = new d09(403, jh6.L0(2131743814), jh6.L0(2131745129), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var155.h = "tg://settings/faq";
        d09 d09Var156 = new d09(404, jh6.L0(2131746443), jh6.L0(2131745129), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ie6 ie6Var = new ie6();
                        eVar2.presentFragment(ie6Var);
                        ie6Var.c0(360928);
                        ie6Var.b0(256);
                        return;
                    case 1:
                        ie6 ie6Var2 = new ie6();
                        eVar2.presentFragment(ie6Var2);
                        ie6Var2.c0(360928);
                        ie6Var2.b0(32768);
                        return;
                    case 2:
                        ie6 ie6Var3 = new ie6();
                        eVar2.presentFragment(ie6Var3);
                        ie6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ie6 ie6Var4 = new ie6();
                        eVar2.presentFragment(ie6Var4);
                        ie6Var4.b0(1024);
                        return;
                    case 5:
                        ie6 ie6Var5 = new ie6();
                        eVar2.presentFragment(ie6Var5);
                        ie6Var5.b0(2048);
                        return;
                    case 6:
                        ie6 ie6Var6 = new ie6();
                        eVar2.presentFragment(ie6Var6);
                        while (true) {
                            ArrayList arrayList = ie6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ce6) arrayList.get(i3)).f) {
                                    ie6Var6.b.j1(new ph(ie6Var6, i3, (byte) 11));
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
                        eVar2.showDialog(ck.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131743812, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), jh6.M0(2131746441, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        return;
                    case 19:
                        ie6 ie6Var7 = new ie6();
                        eVar2.presentFragment(ie6Var7);
                        ie6Var7.c0(3);
                        ie6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        ov8 ov8Var = new ov8();
                        ov8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ov8Var);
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
        d09Var156.h = "tg://settings/privacy-policy";
        return new d09[]{d09Var24, d09Var25, d09Var26, d09Var27, d09Var28, d09Var29, d09Var30, d09Var31, d09Var32, d09Var33, d09Var34, d09Var35, d09Var36, d09Var37, d09Var38, d09Var39, d09Var40, d09Var, d09Var42, d09Var43, d09Var2, d09Var45, d09Var46, d09Var47, d09Var48, d09Var49, d09Var50, d09Var51, d09Var52, d09Var53, d09Var3, d09Var4, d09Var55, d09Var56, d09Var57, d09Var58, d09Var59, d09Var60, d09Var61, d09Var62, d09Var63, d09Var64, d09Var65, d09Var66, d09Var67, d09Var68, d09Var69, d09Var70, d09Var71, d09Var72, d09Var73, d09Var74, d09Var75, d09Var76, d09Var77, d09Var78, d09Var79, d09Var80, d09Var81, d09Var82, d09Var83, d09Var84, d09Var85, d09Var86, d09Var87, d09Var88, d09Var89, d09Var90, d09Var91, d09Var92, d09Var93, d09Var94, d09Var95, d09Var96, d09Var97, d09Var98, d09Var99, d09Var100, d09Var101, d09Var102, d09Var103, d09Var104, d09Var105, d09Var106, d09Var107, d09Var108, d09Var109, d09Var110, d09Var111, d09Var112, d09Var113, d09Var114, d09Var115, d09Var116, d09Var117, d09Var118, d09Var119, d09Var120, d09Var121, d09Var122, d09Var123, d09Var6, d09Var125, d09Var7, d09Var127, d09Var8, d09Var129, d09Var130, d09Var131, d09Var132, d09Var5, d09Var9, d09Var10, d09Var11, d09Var12, d09Var13, d09Var14, d09Var15, d09Var16, d09Var17, d09Var18, d09Var19, d09Var20, d09Var21, d09Var22, d09Var134, d09Var135, d09Var136, d09Var137, d09Var138, d09Var139, d09Var140, d09Var141, d09Var142, d09Var143, d09Var144, d09Var145, d09Var23, d09Var146, d09Var147, d09Var148, d09Var149, d09Var150, d09Var151, d09Var152, d09Var44, d09Var154, d09Var155, d09Var156};
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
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
            ah4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof d09) {
                ((d09) obj2).g = i;
            } else if (obj2 instanceof xh7) {
                ((xh7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        li7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = li7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(li7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = jh6.M0(2131743812, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new z65(this, (byte) 23));
        }
    }

    public final void J(String str) {
        this.E = str;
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
                    ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                    ((ProfileActivity) this.e).P.d.setText(jh6.M0(2131745127, null));
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            f();
            return;
        }
        cr3 cr3Var = Utilities.g;
        iz8 iz8Var = new iz8(this, str, (byte) 3);
        this.y = iz8Var;
        cr3Var.c(iz8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        d09 d09Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            d09[] d09VarArr = this.c;
            if (i >= d09VarArr.length) {
                break;
            }
            d09 d09Var2 = d09VarArr[i];
            if (d09Var2 != null) {
                hashMap.put(Integer.valueOf(d09Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = li7.e1().getStringSet("settingsSearchRecent2", null);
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
                        xh7 xh7Var = new xh7(readString, strArr, serializedData.readString(false));
                        xh7Var.d = readInt32;
                        arrayList.add(xh7Var);
                    } else if (readInt322 == 1 && (d09Var = (d09) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, d09Var.f)) {
                        d09Var.g = readInt32;
                        arrayList.add(d09Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new or7(this, (byte) 11));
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        d09 d09Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((yk5) view).setText(jh6.M0(2131745119, null));
                    return;
                }
                return;
            }
            ((ab5) view).setText(jh6.M0(2131745132, null));
            return;
        }
        xja xjaVar = (xja) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                d09 d09Var2 = (d09) arrayList.get(i);
                if (i > 0) {
                    d09Var = (d09) this.r.get(i - 1);
                }
                if (d09Var != null && d09Var.e == d09Var2.e) {
                    i2 = 0;
                } else {
                    i2 = d09Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = d09Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                xjaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int j = ku2.j(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + j);
            String[] strArr2 = ((xh7) this.s.get(j)).b;
            if (j < this.r.size() - 1) {
                z2 = true;
            }
            xjaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof d09) {
                d09 d09Var3 = (d09) obj;
                String str = d09Var3.a;
                String[] strArr3 = d09Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                xjaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof xh7) {
                xh7 xh7Var = (xh7) obj;
                String str2 = xh7Var.a;
                String[] strArr4 = xh7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                xjaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int j2 = ku2.j(1, i, arrayList2);
        xh7 xh7Var2 = (xh7) this.d.get(j2);
        String str3 = xh7Var2.a;
        String[] strArr5 = xh7Var2.b;
        if (j2 < arrayList2.size() - 1) {
            z2 = true;
        }
        xjaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View xjaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                xjaVar = new yk5(context, 16);
            } else {
                xjaVar = new ab5(context, null);
            }
        } else {
            xjaVar = new xja(context);
        }
        xjaVar.setLayoutParams(new lf9(-1, -2));
        return new zf9(xjaVar);
    }
}
