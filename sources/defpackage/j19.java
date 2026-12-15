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
public class j19 extends cg9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public i19[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public wz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public j19(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (lj7.s1(i).N3() && !dlc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && lj7.s1(i).G0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.J(i)) {
                if (i2 == 1006 && !DictationAsr.m()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static i19[] I(final e eVar) {
        i19 i19Var;
        i19 i19Var2;
        i19 i19Var3;
        i19 i19Var4;
        i19 i19Var5;
        i19 i19Var6;
        i19 i19Var7;
        i19 i19Var8;
        i19 i19Var9;
        i19 i19Var10;
        int i;
        i19 i19Var11;
        int i2;
        i19 i19Var12;
        i19 i19Var13;
        i19 i19Var14;
        i19 i19Var15;
        i19 i19Var16;
        i19 i19Var17;
        i19 i19Var18;
        i19 i19Var19;
        i19 i19Var20;
        i19 i19Var21;
        i19 i19Var22;
        i19 i19Var23;
        final int currentAccount = eVar.getCurrentAccount();
        i19 i19Var24 = new i19(500, hi6.L0(2131751223), 0, new wz8(eVar, eVar.getResourceProvider(), (byte) 2));
        i19 i19Var25 = new i19(501, hi6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var25.h = "tg://settings/edit/change-number";
        i19 i19Var26 = new i19(502, hi6.L0(2131754461), 0, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var26.h = "tg://settings/edit/add-account";
        i19 i19Var27 = new i19(1, hi6.L0(2131747564), 2131232272, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var27.h = "tg://settings/notifications";
        i19 i19Var28 = new i19(2, hi6.L0(2131747520), hi6.L0(2131747564), 2131232272, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var28.h = "tg://settings/notifications/private-chats";
        i19 i19Var29 = new i19(3, hi6.L0(2131747549), hi6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 11));
        i19Var29.h = "tg://settings/notifications/groups";
        i19 i19Var30 = new i19(4, hi6.L0(2131747563), hi6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 23));
        i19Var30.h = "tg://settings/notifications/channels";
        i19 i19Var31 = new i19(5, hi6.L0(2131742833), "callsSectionRow", hi6.L0(2131747564), 2131232272, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var32 = new i19(6, hi6.L0(2131753719), "badgeNumberSection", hi6.L0(2131747564), 2131232272, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var33 = new i19(7, hi6.L0(2131748940), "inappSectionRow", hi6.L0(2131747564), 2131232272, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var34 = new i19(8, hi6.L0(2131751749), "contactJoinedRow", hi6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 28));
        i19Var34.h = "tg://settings/notifications/new-contacts";
        i19 i19Var35 = new i19(9, hi6.L0(2131746870), "pinnedMessageRow", hi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var35.h = "tg://settings/notifications/pinned-messages";
        i19 i19Var36 = new i19(10, hi6.L0(2131745751), "resetNotificationsRow", hi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var36.h = "tg://settings/notifications/reset";
        i19 i19Var37 = new i19(11, hi6.L0(2131747518), "notificationsServiceRow", hi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var38 = new i19(12, hi6.L0(2131747517), "notificationsServiceConnectionRow", hi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var39 = new i19(13, hi6.L0(2131745915), "repeatRow", hi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var40 = new i19(100, hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var40.h = "tg://settings/privacy";
        i19 i19Var41 = new i19(109, hi6.L0(2131743496), hi6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var41.h = "tg://settings/privacy/2sv";
        i19 i19Var42 = new i19(124, hi6.L0(2131753836), hi6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (dlc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!dlc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = hi6.M0(2131746399, null);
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
        i19Var42.h = "tg://settings/privacy/auto-delete";
        i19 i19Var43 = new i19(108, hi6.L0(2131747299), hi6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var43.h = "tg://settings/privacy/passcode";
        i19 i19Var44 = null;
        if (goa.i1) {
            i19Var = i19Var41;
            i19Var2 = new i19(125, hi6.L0(2131751161), "emailLoginRow", hi6.L0(2131746415), 2131232045, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.c0(360928);
                            gf6Var.b0(256);
                            return;
                        case 1:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(360928);
                            gf6Var2.b0(32768);
                            return;
                        case 2:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(1024);
                            return;
                        case 5:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.b0(2048);
                            return;
                        case 6:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            while (true) {
                                ArrayList arrayList = gf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((af6) arrayList.get(i3)).f) {
                                        gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(3);
                            gf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            qw8 qw8Var = new qw8();
                            qw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(qw8Var);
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
            i19Var2.h = "tg://settings/privacy/login-email";
        } else {
            i19Var = i19Var41;
            i19Var2 = null;
        }
        i19 i19Var45 = new i19(101, hi6.L0(2131753667), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var45.h = "tg://settings/privacy/blocked";
        i19 i19Var46 = new i19(110, hi6.L0(2131745185), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var46.h = "tg://settings/devices";
        i19 i19Var47 = new i19(105, hi6.L0(2131746434), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var47.h = "tg://settings/privacy/phone-number/";
        i19 i19Var48 = new i19(102, hi6.L0(2131746459), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var48.h = "tg://settings/privacy/last-seen";
        i19 i19Var49 = new i19(103, hi6.L0(2131746421), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var49.h = "tg://settings/privacy/profile-photos";
        i19 i19Var50 = new i19(104, hi6.L0(2131746481), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var50.h = "tg://settings/privacy/forwards";
        i19 i19Var51 = new i19(122, hi6.L0(2131746444), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var51.h = "tg://settings/privacy/calls/p2p";
        i19 i19Var52 = new i19(106, hi6.L0(2131752571), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var52.h = "tg://settings/privacy/calls";
        i19 i19Var53 = new i19(107, hi6.L0(2131746461), hi6.L0(2131746415), 2131232365, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var53.h = "tg://settings/privacy/invites";
        i19 i19Var54 = new i19(123, hi6.L0(2131746402), hi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (dlc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!dlc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = hi6.M0(2131746399, null);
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
        i19Var54.h = "tg://settings/privacy/voice";
        if (lj7.s1(currentAccount).n4.U0.f()) {
            i19Var3 = i19Var54;
            i19Var4 = new i19(121, hi6.L0(2131754156), "newChatsRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                            eVar2.presentFragment(new l81());
                            return;
                        case 20:
                            eVar2.presentFragment(new l81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new l81());
                            return;
                        case 23:
                            eVar2.presentFragment(new l81());
                            return;
                        case 24:
                            eVar2.presentFragment(new vb3());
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
                            if (dlc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new ko6(i3));
                    }
                }
            });
            i19Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            i19Var3 = i19Var54;
            i19Var4 = null;
        }
        i19 i19Var55 = new i19(112, hi6.L0(2131751555), "deleteAccountRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var55.h = "tg://settings/privacy/self-destruct";
        i19 i19Var56 = new i19(113, hi6.L0(2131746441), "paymentsClearRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        i19 i19Var57 = new i19(114, hi6.L0(2131742368), hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var57.h = "tg://settings/privacy/active-websites";
        i19 i19Var58 = new i19(115, hi6.L0(2131743852), "contactsDeleteRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        i19 i19Var59 = new i19(116, hi6.L0(2131743854), "contactsSyncRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        i19 i19Var60 = new i19(117, hi6.L0(2131743968), "contactsSuggestRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        i19 i19Var61 = new i19(118, hi6.L0(2131748407), "secretMapRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var61.h = "tg://settings/privacy/data-settings/map-provider";
        i19 i19Var62 = new i19(119, hi6.L0(2131745324), "secretWebpageRow", hi6.L0(2131746415), 2131232045, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var62.h = "tg://settings/privacy/data-settings/link-previews";
        i19 i19Var63 = new i19(120, hi6.L0(2131751414), 2131232033, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var63.h = "tg://settings/devices";
        i19 i19Var64 = new i19(121, hi6.L0(2131743764), "terminateAllSessionsRow", hi6.L0(2131751414), 2131232033, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var64.h = "tg://settings/devices/terminate-sessions";
        i19 i19Var65 = new i19(122, hi6.L0(2131748635), hi6.L0(2131751414), 2131232033, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var65.h = "tg://settings/devices/link-desktop";
        i19 i19Var66 = new i19(200, hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var66.h = "tg://settings/privacy/data-settings";
        i19 i19Var67 = new i19(201, hi6.L0(2131751635), "usageSectionRow", hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var68 = new i19(202, hi6.L0(2131744376), hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var68.h = "tg://settings/data/storage";
        i19 i19Var69 = new i19(203, hi6.L0(2131748781), "keepMediaRow", hi6.L0(2131751636), hi6.L0(2131744376), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var70 = new i19(204, hi6.L0(2131752034), "cacheRow", hi6.L0(2131751636), hi6.L0(2131744376), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var71 = new i19(205, hi6.L0(2131748492), "databaseRow", hi6.L0(2131751636), hi6.L0(2131744376), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var72 = new i19(206, hi6.L0(2131748009), hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var72.h = "tg://settings/data/usage";
        i19 i19Var73 = new i19(207, hi6.L0(2131753753), "mediaDownloadSectionRow", hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var74 = new i19(208, hi6.L0(2131742341), hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var75 = new i19(209, hi6.L0(2131742343), hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var76 = new i19(210, hi6.L0(2131742342), hi6.L0(2131751636), 2131232032, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var77 = new i19(211, hi6.L0(2131745750), "resetDownloadRow", hi6.L0(2131751636), 2131232032, new h19(eVar, (byte) 0));
        i19Var77.h = "tg://settings/data/auto-download/reset";
        i19 i19Var78 = new i19(215, hi6.L0(2131743994), "streamSectionRow", hi6.L0(2131751636), 2131232032, new h19(eVar, (byte) 1));
        i19 i19Var79 = new i19(216, hi6.L0(2131751103), "enableStreamRow", hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 7));
        i19 i19Var80 = new i19(217, hi6.L0(2131752571), "callsSectionRow", hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 8));
        i19 i19Var81 = new i19(218, hi6.L0(2131742783), "useLessDataForCallsRow", hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 9));
        i19Var81.h = "tg://settings/data/use-less-data";
        i19 i19Var82 = new i19(219, hi6.L0(2131742812), "quickRepliesRow", hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 10));
        i19 i19Var83 = new i19(220, hi6.L0(2131746243), hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 12));
        i19Var83.h = "tg://settings/data/proxy";
        i19 i19Var84 = new i19(111, hi6.L0(2131746485), "clearDraftsRow", hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 13));
        i19Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        i19 i19Var85 = new i19(222, hi6.L0(2131745569), "saveToGallerySectionRow", hi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 14));
        i19 i19Var86 = new i19(223, hi6.L0(2131745559), "saveToGalleryPeerRow", hi6.L0(2131751636), hi6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 15));
        i19Var86.h = "tg://settings/data/save-to-photos/chats";
        i19 i19Var87 = new i19(224, hi6.L0(2131745566), "saveToGalleryGroupsRow", hi6.L0(2131751636), hi6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 16));
        i19Var87.h = "tg://settings/data/save-to-photos/groups";
        i19 i19Var88 = new i19(225, hi6.L0(2131745568), "saveToGalleryChannelsRow", hi6.L0(2131751636), hi6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 18));
        i19Var88.h = "tg://settings/data/save-to-photos/channels";
        i19 i19Var89 = new i19(300, hi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 19));
        i19Var89.h = "tg://settings/appearance/themes";
        i19 i19Var90 = new i19(301, hi6.L0(2131743747), "textSizeHeaderRow", hi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 20));
        i19Var90.h = "tg://settings/appearance/text-size";
        i19 i19Var91 = new i19(302, hi6.L0(2131752525), hi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 21));
        i19Var91.h = "tg://settings/appearance/wallpapers";
        i19 i19Var92 = new i19(303, hi6.L0(2131745172), null, hi6.L0(2131752169), hi6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 22));
        i19 i19Var93 = new i19(304, hi6.L0(2131745747), "resetRow", hi6.L0(2131752169), hi6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 24));
        i19 i19Var94 = new i19(306, hi6.L0(2131751970), "themeHeaderRow", hi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 25));
        i19 i19Var95 = new i19(319, hi6.L0(2131752853), null, hi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 26));
        i19 i19Var96 = new i19(320, hi6.L0(2131751671), "createNewThemeRow", hi6.L0(2131752169), hi6.L0(2131752853), 2131232034, new hh0(eVar, (byte) 27));
        i19Var96.h = "tg://settings/appearance/themes/create";
        i19 i19Var97 = new i19(321, hi6.L0(2131752815), "bubbleRadiusHeaderRow", hi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 29));
        i19Var97.h = "tg://settings/appearance/message-corners";
        i19 i19Var98 = new i19(322, hi6.L0(2131752184), "chatListHeaderRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var99 = new i19(323, hi6.L0(2131752181), "swipeGestureHeaderRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var100 = new i19(324, hi6.L0(2131754225), "appIconHeaderRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var100.h = "tg://settings/appearance/app-icon";
        i19 i19Var101 = new i19(305, hi6.L0(2131753770), hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var102 = new i19(328, hi6.L0(2131747895), "nextMediaTapRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var102.h = "tg://settings/appearance/tap-for-next-media";
        i19 i19Var103 = new i19(327, hi6.L0(2131746069), "raiseToListenRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var103.h = "tg://settings/data/raise-to-listen";
        i19 i19Var104 = new i19(310, hi6.L0(2131746067), "raiseToSpeakRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var104.h = "tg://settings/data/raise-to-speak";
        i19 i19Var105 = new i19(326, hi6.L0(2131747074), "pauseOnMediaRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var105.h = "tg://settings/data/pause-music";
        i19 i19Var106 = new i19(325, hi6.L0(2131748150), "bluetoothScoRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var107 = new i19(308, hi6.L0(2131751397), "directShareRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var108 = new i19(311, hi6.L0(2131745266), "sendByEnterRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var109 = new i19(318, hi6.L0(2131751326), "distanceRow", hi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var110 = new i19(1000, hi6.L0(2131744864), hi6.L0(2131752169), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var111 = new i19(1001, hi6.L0(2131744861), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var112 = new i19(1002, hi6.L0(2131744895), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var113 = new i19(1003, hi6.L0(2131744869), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var114 = new i19(1004, hi6.L0(2131744877), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var115 = new i19(1005, hi6.L0(2131744896), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var116 = new i19(1006, hi6.L0(2131744894), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var117 = new i19(1007, hi6.L0(2131744838), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var118 = new i19(1008, hi6.L0(2131744836), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var119 = new i19(1009, hi6.L0(2131744840), null, hi6.L0(2131752169), hi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var120 = new i19(600, hi6.L0(2131744417), 2131232048, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var120.h = "tg://settings/appearance/stickers-and-emoji";
        i19 i19Var121 = new i19(601, hi6.L0(2131743958), "suggestRow", hi6.L0(2131744417), 2131232048, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var122 = new i19(602, hi6.L0(2131750792), "featuredStickersHeaderRow", hi6.L0(2131744417), 2131232048, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var123 = new i19(603, hi6.L0(2131748397), null, hi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var124 = new i19(604, hi6.L0(2131754113), null, hi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        i19 i19Var125 = new i19(605, hi6.L0(2131754118), null, hi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var126 = new i19(606, hi6.L0(2131748752), "largeEmojiRow", hi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        i19 i19Var127 = new i19(607, hi6.L0(2131748440), null, hi6.L0(2131746710), hi6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var128 = new i19(608, hi6.L0(2131751155), null, hi6.L0(2131744417), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        i19 i19Var129 = new i19(609, hi6.L0(2131743972), "suggestAnimatedEmojiRow", hi6.L0(2131744417), hi6.L0(2131751155), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        i19 i19Var130 = new i19(610, hi6.L0(2131750794), "featuredStickersHeaderRow", hi6.L0(2131744417), hi6.L0(2131751155), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                        if (dlc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new ko6(i3));
                }
            }
        });
        i19 i19Var131 = new i19(611, hi6.L0(2131751309), null, hi6.L0(2131744417), 2131232048, new h19(eVar, (byte) 2));
        i19Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        i19 i19Var132 = new i19(700, hi6.L0(2131750650), null, 2131232036, new hh0(eVar, (byte) 17));
        i19Var132.h = "tg://settings/folders";
        i19 i19Var133 = new i19(701, hi6.L0(2131751675), "createFilterRow", hi6.L0(2131750650), 2131232036, new Runnable() {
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
                        ps9.n(0, eVar2);
                        return;
                    case 3:
                        ps9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new lya());
                        return;
                    case 15:
                        eVar2.presentFragment(new lya());
                        return;
                    case 16:
                        eVar2.presentFragment(new lya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        return;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        return;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        return;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        return;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        return;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            i19Var5 = i19Var133;
            i19Var6 = i19Var124;
            i19Var7 = i19Var126;
            i19Var8 = i19Var128;
            i19Var9 = new i19(800, hi6.L0(2131743787), 2131232372, new Runnable() {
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
                            ps9.n(0, eVar2);
                            return;
                        case 3:
                            ps9.n(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new lya());
                            return;
                        case 15:
                            eVar2.presentFragment(new lya());
                            return;
                        case 16:
                            eVar2.presentFragment(new lya());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            lya lyaVar = new lya();
                            lyaVar.w = (byte) 6;
                            lyaVar.i0();
                            eVar2.presentFragment(lyaVar);
                            return;
                        case 19:
                            lya lyaVar2 = new lya();
                            lyaVar2.w = (byte) 2;
                            lyaVar2.i0();
                            eVar2.presentFragment(lyaVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            lya lyaVar3 = new lya();
                            lyaVar3.w = (byte) 1;
                            lyaVar3.i0();
                            eVar2.presentFragment(lyaVar3);
                            return;
                        case 22:
                            lya lyaVar4 = new lya();
                            lyaVar4.w = (byte) 4;
                            lyaVar4.i0();
                            eVar2.presentFragment(lyaVar4);
                            return;
                        case 23:
                            lya lyaVar5 = new lya();
                            lyaVar5.w = (byte) 3;
                            lyaVar5.i0();
                            eVar2.presentFragment(lyaVar5);
                            return;
                        case 24:
                            lya lyaVar6 = new lya();
                            lyaVar6.w = (byte) 10;
                            lyaVar6.i0();
                            eVar2.presentFragment(lyaVar6);
                            return;
                        case 25:
                            lya lyaVar7 = new lya();
                            lyaVar7.w = (byte) 11;
                            lyaVar7.i0();
                            eVar2.presentFragment(lyaVar7);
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
            i19Var5 = i19Var133;
            i19Var6 = i19Var124;
            i19Var7 = i19Var126;
            i19Var8 = i19Var128;
            i19Var9 = null;
        }
        if (F(currentAccount, 0)) {
            i19Var10 = new i19(801, hi6.L0(2131746642), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            i19Var11 = new i19(802, hi6.L0(2131746651), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            i19Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            i19Var12 = new i19(803, hi6.L0(2131746608), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            i19Var12 = null;
        }
        if (F(currentAccount, i2)) {
            i19Var13 = new i19(804, hi6.L0(2131746656), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var13 = null;
        }
        if (F(currentAccount, 8)) {
            i19Var14 = new i19(805, hi6.L0(2131746606), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var14 = null;
        }
        if (F(currentAccount, 3)) {
            i19Var15 = new i19(806, hi6.L0(2131746636), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var15 = null;
        }
        if (F(currentAccount, 4)) {
            i19Var16 = new i19(807, hi6.L0(2131746627), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var16 = null;
        }
        if (F(currentAccount, 5)) {
            i19Var17 = new i19(808, hi6.L0(2131746620), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var17 = null;
        }
        if (F(currentAccount, 9)) {
            i19Var18 = new i19(809, hi6.L0(2131746669), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var18 = null;
        }
        if (F(currentAccount, 6)) {
            i19Var19 = new i19(810, hi6.L0(2131746631), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var19 = null;
        }
        if (F(currentAccount, 7)) {
            i19Var20 = new i19(811, hi6.L0(2131746666), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var20 = null;
        }
        if (F(currentAccount, 10)) {
            i19Var21 = new i19(812, hi6.L0(2131746664), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var21 = null;
        }
        if (F(currentAccount, 12)) {
            i19Var22 = new i19(813, hi6.L0(2131746648), hi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            return;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            return;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            return;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            return;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            return;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            return;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            return;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            return;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            return;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            return;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            return;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            return;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            return;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            return;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            return;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            return;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            return;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            return;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i19Var22 = null;
        }
        i19 i19Var134 = new i19(900, hi6.L0(2131746710), null, 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var134.h = "tg://settings/power-saving";
        i19 i19Var135 = new i19(901, hi6.L0(2131748568), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var135.h = "tg://settings/power-saving/stickers";
        i19 i19Var136 = new i19(902, hi6.L0(2131748580), null, hi6.L0(2131746710), hi6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var137 = new i19(903, hi6.L0(2131748582), null, hi6.L0(2131746710), hi6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var138 = new i19(904, hi6.L0(2131748573), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var138.h = "tg://settings/power-saving/emoji";
        i19 i19Var139 = new i19(905, hi6.L0(2131748580), null, hi6.L0(2131746710), hi6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var140 = new i19(906, hi6.L0(2131748579), null, hi6.L0(2131746710), hi6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var141 = new i19(907, hi6.L0(2131748582), null, hi6.L0(2131746710), hi6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var142 = new i19(908, hi6.L0(2131748574), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var142.h = "tg://settings/power-saving/effects";
        i19 i19Var143 = new i19(909, hi6.L0(2131748577), null, hi6.L0(2131746710), hi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19Var143.h = "tg://settings/power-saving/background";
        i19 i19Var144 = new i19(910, hi6.L0(2131748565), null, hi6.L0(2131746710), hi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        i19 i19Var145 = new i19(911, hi6.L0(2131748569), null, hi6.L0(2131746710), hi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        return;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        return;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        return;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        return;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        return;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        return;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        return;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        return;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        return;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        return;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        return;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        return;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        return;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        return;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        return;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        return;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        return;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        return;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        return;
                }
            }
        });
        if (goa.e()) {
            i19Var23 = new i19(326, hi6.L0(2131748576), null, hi6.L0(2131746710), hi6.L0(2131748574), 2131232028, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.c0(360928);
                            gf6Var.b0(256);
                            return;
                        case 1:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(360928);
                            gf6Var2.b0(32768);
                            return;
                        case 2:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(1024);
                            return;
                        case 5:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.b0(2048);
                            return;
                        case 6:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            while (true) {
                                ArrayList arrayList = gf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((af6) arrayList.get(i3)).f) {
                                        gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(3);
                            gf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            qw8 qw8Var = new qw8();
                            qw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(qw8Var);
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
            i19Var23 = null;
        }
        i19 i19Var146 = new i19(912, hi6.L0(2131748570), null, hi6.L0(2131746710), hi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var147 = new i19(913, hi6.L0(2131748575), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var147.h = "tg://settings/power-saving/call-animations";
        i19 i19Var148 = new i19(214, hi6.L0(2131748578), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var148.h = "tg://settings/power-saving/videos";
        i19 i19Var149 = new i19(213, hi6.L0(2131748581), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var149.h = "tg://settings/power-saving/gifs";
        i19 i19Var150 = new i19(914, hi6.L0(2131748564), hi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var150.h = "tg://settings/power-saving/transitions";
        i19 i19Var151 = new i19(400, hi6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var151.h = "tg://settings/language";
        i19 i19Var152 = new i19(405, hi6.L0(2131744961), hi6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var152.h = "tg://settings/language/show-button";
        if (lj7.s1(currentAccount).l4.s()) {
            i19 i19Var153 = new i19(406, hi6.L0(2131751317), hi6.L0(2131748775), 2131232039, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.c0(360928);
                            gf6Var.b0(256);
                            return;
                        case 1:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(360928);
                            gf6Var2.b0(32768);
                            return;
                        case 2:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(1024);
                            return;
                        case 5:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.b0(2048);
                            return;
                        case 6:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            while (true) {
                                ArrayList arrayList = gf6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((af6) arrayList.get(i3)).f) {
                                        gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            return;
                        case 12:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(3);
                            gf6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            qw8 qw8Var = new qw8();
                            qw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(qw8Var);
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
            i19Var153.h = "tg://settings/language/do-not-translate";
            i19Var44 = i19Var153;
        }
        i19 i19Var154 = new i19(402, hi6.L0(2131753971), hi6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var154.h = "tg://settings/ask-question";
        i19 i19Var155 = new i19(403, hi6.L0(2131743798), hi6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var155.h = "tg://settings/faq";
        i19 i19Var156 = new i19(404, hi6.L0(2131746427), hi6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        return;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        return;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        return;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        return;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((af6) arrayList.get(i3)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i3, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        return;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var156.h = "tg://settings/privacy-policy";
        return new i19[]{i19Var24, i19Var25, i19Var26, i19Var27, i19Var28, i19Var29, i19Var30, i19Var31, i19Var32, i19Var33, i19Var34, i19Var35, i19Var36, i19Var37, i19Var38, i19Var39, i19Var40, i19Var, i19Var42, i19Var43, i19Var2, i19Var45, i19Var46, i19Var47, i19Var48, i19Var49, i19Var50, i19Var51, i19Var52, i19Var53, i19Var3, i19Var4, i19Var55, i19Var56, i19Var57, i19Var58, i19Var59, i19Var60, i19Var61, i19Var62, i19Var63, i19Var64, i19Var65, i19Var66, i19Var67, i19Var68, i19Var69, i19Var70, i19Var71, i19Var72, i19Var73, i19Var74, i19Var75, i19Var76, i19Var77, i19Var78, i19Var79, i19Var80, i19Var81, i19Var82, i19Var83, i19Var84, i19Var85, i19Var86, i19Var87, i19Var88, i19Var89, i19Var90, i19Var91, i19Var92, i19Var93, i19Var94, i19Var95, i19Var96, i19Var97, i19Var98, i19Var99, i19Var100, i19Var101, i19Var102, i19Var103, i19Var104, i19Var105, i19Var106, i19Var107, i19Var108, i19Var109, i19Var110, i19Var111, i19Var112, i19Var113, i19Var114, i19Var115, i19Var116, i19Var117, i19Var118, i19Var119, i19Var120, i19Var121, i19Var122, i19Var123, i19Var6, i19Var125, i19Var7, i19Var127, i19Var8, i19Var129, i19Var130, i19Var131, i19Var132, i19Var5, i19Var9, i19Var10, i19Var11, i19Var12, i19Var13, i19Var14, i19Var15, i19Var16, i19Var17, i19Var18, i19Var19, i19Var20, i19Var21, i19Var22, i19Var134, i19Var135, i19Var136, i19Var137, i19Var138, i19Var139, i19Var140, i19Var141, i19Var142, i19Var143, i19Var144, i19Var145, i19Var23, i19Var146, i19Var147, i19Var148, i19Var149, i19Var150, i19Var151, i19Var152, i19Var44, i19Var154, i19Var155, i19Var156};
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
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
            io4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof i19) {
                ((i19) obj2).g = i;
            } else if (obj2 instanceof xi7) {
                ((xi7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        lj7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = lj7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(lj7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = hi6.M0(2131743796, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new r75(this, (byte) 23));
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
                    ((ProfileActivity) this.e).P.d.setText(hi6.M0(2131745111, null));
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
            f();
            return;
        }
        sr3 sr3Var = Utilities.g;
        wz8 wz8Var = new wz8(this, str, (byte) 4);
        this.y = wz8Var;
        sr3Var.c(wz8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        i19 i19Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            i19[] i19VarArr = this.c;
            if (i >= i19VarArr.length) {
                break;
            }
            i19 i19Var2 = i19VarArr[i];
            if (i19Var2 != null) {
                hashMap.put(Integer.valueOf(i19Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = lj7.e1().getStringSet("settingsSearchRecent2", null);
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
                        xi7 xi7Var = new xi7(readString, strArr, serializedData.readString(false));
                        xi7Var.d = readInt32;
                        arrayList.add(xi7Var);
                    } else if (readInt322 == 1 && (i19Var = (i19) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, i19Var.f)) {
                        i19Var.g = readInt32;
                        arrayList.add(i19Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ns7(this, (byte) 11));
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        i19 i19Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((vl5) view).setText(hi6.M0(2131745103, null));
                    return;
                }
                return;
            }
            ((ub5) view).setText(hi6.M0(2131745116, null));
            return;
        }
        kla klaVar = (kla) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                i19 i19Var2 = (i19) arrayList.get(i);
                if (i > 0) {
                    i19Var = (i19) this.r.get(i - 1);
                }
                if (i19Var != null && i19Var.e == i19Var2.e) {
                    i2 = 0;
                } else {
                    i2 = i19Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = i19Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                klaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int i4 = zu2.i(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + i4);
            String[] strArr2 = ((xi7) this.s.get(i4)).b;
            if (i4 < this.r.size() - 1) {
                z2 = true;
            }
            klaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof i19) {
                i19 i19Var3 = (i19) obj;
                String str = i19Var3.a;
                String[] strArr3 = i19Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                klaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof xi7) {
                xi7 xi7Var = (xi7) obj;
                String str2 = xi7Var.a;
                String[] strArr4 = xi7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                klaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int i5 = zu2.i(1, i, arrayList2);
        xi7 xi7Var2 = (xi7) this.d.get(i5);
        String str3 = xi7Var2.a;
        String[] strArr5 = xi7Var2.b;
        if (i5 < arrayList2.size() - 1) {
            z2 = true;
        }
        klaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View klaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                klaVar = new vl5(context, 16);
            } else {
                klaVar = new ub5(context, null);
            }
        } else {
            klaVar = new kla(context);
        }
        klaVar.setLayoutParams(new qg9(-1, -2));
        return new eh9(klaVar);
    }
}
