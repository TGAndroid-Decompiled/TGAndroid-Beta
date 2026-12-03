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
public class qx8 extends lc9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public px8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public ns8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public qx8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (ah7.s1(i).N3() && !ygc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && ah7.s1(i).G0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.F(i)) {
                if (i2 == 1006 && !DictationAsr.l()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static px8[] I(final e eVar) {
        px8 px8Var;
        px8 px8Var2;
        px8 px8Var3;
        px8 px8Var4;
        px8 px8Var5;
        px8 px8Var6;
        px8 px8Var7;
        px8 px8Var8;
        px8 px8Var9;
        px8 px8Var10;
        px8 px8Var11;
        px8 px8Var12;
        px8 px8Var13;
        px8 px8Var14;
        int i;
        px8 px8Var15;
        px8 px8Var16;
        px8 px8Var17;
        px8 px8Var18;
        px8 px8Var19;
        px8 px8Var20;
        int i2;
        px8 px8Var21;
        px8 px8Var22;
        px8 px8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        px8 px8Var24 = new px8(500, qf6.L0(2131751221), 0, new ns8(eVar, eVar.getResourceProvider(), (byte) 18));
        px8 px8Var25 = new px8(501, qf6.L0(2131752510), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var25.h = "tg://settings/edit/change-number";
        px8 px8Var26 = new px8(502, qf6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var26.h = "tg://settings/edit/add-account";
        px8 px8Var27 = new px8(1, qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var27.h = "tg://settings/notifications";
        px8 px8Var28 = new px8(2, qf6.L0(2131747592), qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var28.h = "tg://settings/notifications/private-chats";
        px8 px8Var29 = new px8(3, qf6.L0(2131747621), qf6.L0(2131747636), 2131232270, new bx1(eVar, (byte) 10));
        px8Var29.h = "tg://settings/notifications/groups";
        px8 px8Var30 = new px8(4, qf6.L0(2131747635), qf6.L0(2131747636), 2131232270, new bx1(eVar, (byte) 22));
        px8Var30.h = "tg://settings/notifications/channels";
        px8 px8Var31 = new px8(5, qf6.L0(2131742914), "callsSectionRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var32 = new px8(6, qf6.L0(2131753718), "badgeNumberSection", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var33 = new px8(7, qf6.L0(2131748965), "inappSectionRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var34 = new px8(8, qf6.L0(2131751747), "contactJoinedRow", qf6.L0(2131747636), 2131232270, new bx1(eVar, (byte) 27));
        px8Var34.h = "tg://settings/notifications/new-contacts";
        px8 px8Var35 = new px8(9, qf6.L0(2131746942), "pinnedMessageRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var35.h = "tg://settings/notifications/pinned-messages";
        px8 px8Var36 = new px8(10, qf6.L0(2131745823), "resetNotificationsRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var36.h = "tg://settings/notifications/reset";
        px8 px8Var37 = new px8(11, qf6.L0(2131747590), "notificationsServiceRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8 px8Var38 = new px8(12, qf6.L0(2131747589), "notificationsServiceConnectionRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8 px8Var39 = new px8(13, qf6.L0(2131745987), "repeatRow", qf6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8 px8Var40 = new px8(100, qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var40.h = "tg://settings/privacy";
        px8 px8Var41 = new px8(109, qf6.L0(2131743576), qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var41.h = "tg://settings/privacy/2sv";
        px8 px8Var42 = new px8(124, qf6.L0(2131753835), qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (ygc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new u70());
                            return;
                        }
                        return;
                    default:
                        if (!ygc.h(i3).p()) {
                            c41 b0 = c41.b0(eVar2);
                            b0.getClass();
                            b31 b31Var = new b31(b0.X(), null);
                            b31Var.h(2131624344, new String[0]);
                            String M0 = qf6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new z31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            b31Var.b.setText(spannableStringBuilder);
                            b31Var.b.setSingleLine(false);
                            b31Var.b.setMaxLines(2);
                            b0.b(b31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        px8Var42.h = "tg://settings/privacy/auto-delete";
        px8 px8Var43 = new px8(108, qf6.L0(2131747371), qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var43.h = "tg://settings/privacy/passcode";
        px8 px8Var44 = null;
        if (mka.h1) {
            px8Var = px8Var41;
            px8Var2 = new px8(125, qf6.L0(2131751159), "emailLoginRow", qf6.L0(2131746487), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.b0(360928);
                            pc6Var.a0(32768);
                            return;
                        case 1:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.a0(512);
                            return;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 3:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.a0(1024);
                            return;
                        case 4:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(2048);
                            return;
                        case 5:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            while (true) {
                                ArrayList arrayList = pc6Var5.s;
                                if (i3 < arrayList.size()) {
                                    if (((jc6) arrayList.get(i3)).f) {
                                        pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 6:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 9:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 10:
                            eVar2.showDialog(rj.R(eVar2, null));
                            return;
                        case 11:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                            return;
                        case 12:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 18:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(3);
                            pc6Var6.a0(2);
                            return;
                        case 19:
                            eVar2.presentFragment(new u8(3));
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        default:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                    }
                }
            });
            px8Var2.h = "tg://settings/privacy/login-email";
        } else {
            px8Var = px8Var41;
            px8Var2 = null;
        }
        px8 px8Var45 = new px8(101, qf6.L0(2131753666), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var45.h = "tg://settings/privacy/blocked";
        px8 px8Var46 = new px8(110, qf6.L0(2131745263), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var46.h = "tg://settings/devices";
        px8 px8Var47 = new px8(105, qf6.L0(2131746506), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var47.h = "tg://settings/privacy/phone-number/";
        px8 px8Var48 = new px8(102, qf6.L0(2131746531), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var48.h = "tg://settings/privacy/last-seen";
        px8 px8Var49 = new px8(103, qf6.L0(2131746493), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var49.h = "tg://settings/privacy/profile-photos";
        px8 px8Var50 = new px8(104, qf6.L0(2131746553), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var50.h = "tg://settings/privacy/forwards";
        px8 px8Var51 = new px8(122, qf6.L0(2131746516), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var51.h = "tg://settings/privacy/calls/p2p";
        px8 px8Var52 = new px8(106, qf6.L0(2131752569), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var52.h = "tg://settings/privacy/calls";
        px8 px8Var53 = new px8(107, qf6.L0(2131746533), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var53.h = "tg://settings/privacy/invites";
        px8 px8Var54 = new px8(123, qf6.L0(2131746474), qf6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (ygc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new u70());
                            return;
                        }
                        return;
                    default:
                        if (!ygc.h(i3).p()) {
                            c41 b0 = c41.b0(eVar2);
                            b0.getClass();
                            b31 b31Var = new b31(b0.X(), null);
                            b31Var.h(2131624344, new String[0]);
                            String M0 = qf6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new z31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            b31Var.b.setText(spannableStringBuilder);
                            b31Var.b.setSingleLine(false);
                            b31Var.b.setMaxLines(2);
                            b0.b(b31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        px8Var54.h = "tg://settings/privacy/voice";
        if (ah7.s1(currentAccount).n4.V0.f()) {
            px8Var3 = px8Var54;
            px8Var4 = new px8(121, qf6.L0(2131754156), "newChatsRow", qf6.L0(2131746487), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 1:
                            break;
                        case 2:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 5:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 15:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 16:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new y71());
                            return;
                        case 19:
                            eVar2.presentFragment(new y71());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new y71());
                            return;
                        case 22:
                            eVar2.presentFragment(new y71());
                            return;
                        case 23:
                            eVar2.presentFragment(new ab3());
                            return;
                        case 24:
                            eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataAutoDownloadActivity(0));
                            return;
                        case 27:
                            eVar2.presentFragment(new DataAutoDownloadActivity(1));
                            return;
                        case 28:
                            eVar2.presentFragment(new DataAutoDownloadActivity(2));
                            return;
                        default:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                    }
                    while (true) {
                        if (i3 < 4) {
                            if (ygc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new tl6(i3));
                    }
                }
            });
            px8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            px8Var3 = px8Var54;
            px8Var4 = null;
        }
        px8 px8Var55 = new px8(112, qf6.L0(2131751553), "deleteAccountRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var55.h = "tg://settings/privacy/self-destruct";
        px8 px8Var56 = new px8(113, qf6.L0(2131746513), "paymentsClearRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        px8 px8Var57 = new px8(114, qf6.L0(2131742452), qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var57.h = "tg://settings/privacy/active-websites";
        px8 px8Var58 = new px8(115, qf6.L0(2131743932), "contactsDeleteRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        px8 px8Var59 = new px8(116, qf6.L0(2131743934), "contactsSyncRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        px8 px8Var60 = new px8(117, qf6.L0(2131744048), "contactsSuggestRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        px8 px8Var61 = new px8(118, qf6.L0(2131748432), "secretMapRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        px8 px8Var62 = new px8(119, qf6.L0(2131745396), "secretWebpageRow", qf6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        px8 px8Var63 = new px8(120, qf6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var63.h = "tg://settings/devices";
        px8 px8Var64 = new px8(121, qf6.L0(2131743844), "terminateAllSessionsRow", qf6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var64.h = "tg://settings/devices/terminate-sessions";
        px8 px8Var65 = new px8(122, qf6.L0(2131748660), qf6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var65.h = "tg://settings/devices/link-desktop";
        px8 px8Var66 = new px8(200, qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var66.h = "tg://settings/privacy/data-settings";
        px8 px8Var67 = new px8(201, qf6.L0(2131751633), "usageSectionRow", qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var68 = new px8(202, qf6.L0(2131744456), qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var68.h = "tg://settings/data/storage";
        px8 px8Var69 = new px8(203, qf6.L0(2131748806), "keepMediaRow", qf6.L0(2131751634), qf6.L0(2131744456), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var70 = new px8(204, qf6.L0(2131752032), "cacheRow", qf6.L0(2131751634), qf6.L0(2131744456), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var71 = new px8(205, qf6.L0(2131748517), "databaseRow", qf6.L0(2131751634), qf6.L0(2131744456), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var72 = new px8(206, qf6.L0(2131748041), qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var72.h = "tg://settings/data/usage";
        px8 px8Var73 = new px8(207, qf6.L0(2131753752), "mediaDownloadSectionRow", qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var74 = new px8(208, qf6.L0(2131742425), qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var75 = new px8(209, qf6.L0(2131742427), qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var76 = new px8(210, qf6.L0(2131742426), qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var77 = new px8(211, qf6.L0(2131745822), "resetDownloadRow", qf6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var77.h = "tg://settings/data/auto-download/reset";
        px8 px8Var78 = new px8(215, qf6.L0(2131744074), "streamSectionRow", qf6.L0(2131751634), 2131232030, new ox8(eVar, (byte) 0));
        px8 px8Var79 = new px8(216, qf6.L0(2131751101), "enableStreamRow", qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 6));
        px8 px8Var80 = new px8(217, qf6.L0(2131752569), "callsSectionRow", qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 7));
        px8 px8Var81 = new px8(218, qf6.L0(2131742864), "useLessDataForCallsRow", qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 8));
        px8Var81.h = "tg://settings/data/use-less-data";
        px8 px8Var82 = new px8(219, qf6.L0(2131742893), "quickRepliesRow", qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 9));
        px8 px8Var83 = new px8(220, qf6.L0(2131746315), qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 11));
        px8Var83.h = "tg://settings/data/proxy";
        px8 px8Var84 = new px8(111, qf6.L0(2131746557), "clearDraftsRow", qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 12));
        px8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        px8 px8Var85 = new px8(222, qf6.L0(2131745641), "saveToGallerySectionRow", qf6.L0(2131751634), 2131232030, new bx1(eVar, (byte) 13));
        px8 px8Var86 = new px8(223, qf6.L0(2131745631), "saveToGalleryPeerRow", qf6.L0(2131751634), qf6.L0(2131745641), 2131232030, new bx1(eVar, (byte) 14));
        px8Var86.h = "tg://settings/data/save-to-photos/chats";
        px8 px8Var87 = new px8(224, qf6.L0(2131745638), "saveToGalleryGroupsRow", qf6.L0(2131751634), qf6.L0(2131745641), 2131232030, new bx1(eVar, (byte) 15));
        px8Var87.h = "tg://settings/data/save-to-photos/groups";
        px8 px8Var88 = new px8(225, qf6.L0(2131745640), "saveToGalleryChannelsRow", qf6.L0(2131751634), qf6.L0(2131745641), 2131232030, new bx1(eVar, (byte) 17));
        px8Var88.h = "tg://settings/data/save-to-photos/channels";
        px8 px8Var89 = new px8(300, qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 18));
        px8Var89.h = "tg://settings/appearance/themes";
        px8 px8Var90 = new px8(301, qf6.L0(2131743827), "textSizeHeaderRow", qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 19));
        px8Var90.h = "tg://settings/appearance/text-size";
        px8 px8Var91 = new px8(302, qf6.L0(2131752523), qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 20));
        px8Var91.h = "tg://settings/appearance/wallpapers";
        px8 px8Var92 = new px8(303, qf6.L0(2131745250), null, qf6.L0(2131752167), qf6.L0(2131752201), 2131232032, new bx1(eVar, (byte) 21));
        px8 px8Var93 = new px8(304, qf6.L0(2131745819), "resetRow", qf6.L0(2131752167), qf6.L0(2131752201), 2131232032, new bx1(eVar, (byte) 23));
        px8 px8Var94 = new px8(306, qf6.L0(2131751968), "themeHeaderRow", qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 24));
        px8 px8Var95 = new px8(319, qf6.L0(2131752851), null, qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 25));
        px8 px8Var96 = new px8(320, qf6.L0(2131751669), "createNewThemeRow", qf6.L0(2131752167), qf6.L0(2131752851), 2131232032, new bx1(eVar, (byte) 26));
        px8Var96.h = "tg://settings/appearance/themes/create";
        px8 px8Var97 = new px8(321, qf6.L0(2131752813), "bubbleRadiusHeaderRow", qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 28));
        px8Var97.h = "tg://settings/appearance/message-corners";
        px8 px8Var98 = new px8(322, qf6.L0(2131752182), "chatListHeaderRow", qf6.L0(2131752167), 2131232032, new bx1(eVar, (byte) 29));
        px8 px8Var99 = new px8(323, qf6.L0(2131752179), "swipeGestureHeaderRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var100 = new px8(324, qf6.L0(2131754225), "appIconHeaderRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var100.h = "tg://settings/appearance/app-icon";
        px8 px8Var101 = new px8(305, qf6.L0(2131753769), qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var102 = new px8(328, qf6.L0(2131747967), "nextMediaTapRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var102.h = "tg://settings/appearance/tap-for-next-media";
        px8 px8Var103 = new px8(327, qf6.L0(2131746141), "raiseToListenRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var103.h = "tg://settings/data/raise-to-listen";
        px8 px8Var104 = new px8(310, qf6.L0(2131746139), "raiseToSpeakRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var104.h = "tg://settings/data/raise-to-speak";
        px8 px8Var105 = new px8(326, qf6.L0(2131747146), "pauseOnMediaRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var105.h = "tg://settings/data/pause-music";
        px8 px8Var106 = new px8(325, qf6.L0(2131748182), "bluetoothScoRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var107 = new px8(308, qf6.L0(2131751395), "directShareRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var108 = new px8(311, qf6.L0(2131745344), "sendByEnterRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var109 = new px8(318, qf6.L0(2131751324), "distanceRow", qf6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var110 = new px8(1000, qf6.L0(2131744942), qf6.L0(2131752167), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var111 = new px8(1001, qf6.L0(2131744941), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var112 = new px8(1002, qf6.L0(2131744973), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var113 = new px8(1003, qf6.L0(2131744947), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var114 = new px8(1004, qf6.L0(2131744955), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var115 = new px8(1005, qf6.L0(2131744974), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var116 = new px8(1006, qf6.L0(2131744972), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var117 = new px8(1007, qf6.L0(2131744918), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var118 = new px8(1008, qf6.L0(2131744916), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var119 = new px8(1009, qf6.L0(2131744920), null, qf6.L0(2131752167), qf6.L0(2131744942), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var120 = new px8(600, qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var120.h = "tg://settings/appearance/stickers-and-emoji";
        px8 px8Var121 = new px8(601, qf6.L0(2131744038), "suggestRow", qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var122 = new px8(602, qf6.L0(2131750790), "featuredStickersHeaderRow", qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8 px8Var123 = new px8(603, qf6.L0(2131748422), null, qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var124 = new px8(604, qf6.L0(2131754113), null, qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        px8 px8Var125 = new px8(605, qf6.L0(2131754118), null, qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var126 = new px8(606, qf6.L0(2131748777), "largeEmojiRow", qf6.L0(2131744497), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        px8 px8Var127 = new px8(607, qf6.L0(2131748465), null, qf6.L0(2131746782), qf6.L0(2131748593), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8 px8Var128 = new px8(608, qf6.L0(2131751153), null, qf6.L0(2131744497), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        px8 px8Var129 = new px8(609, qf6.L0(2131744052), "suggestAnimatedEmojiRow", qf6.L0(2131744497), qf6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        px8 px8Var130 = new px8(610, qf6.L0(2131750792), "featuredStickersHeaderRow", qf6.L0(2131744497), qf6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i3 < 4) {
                        if (ygc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new tl6(i3));
                }
            }
        });
        px8 px8Var131 = new px8(611, qf6.L0(2131751307), null, qf6.L0(2131744497), 2131232046, new ox8(eVar, (byte) 1));
        px8Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        px8 px8Var132 = new px8(700, qf6.L0(2131750648), null, 2131232034, new bx1(eVar, (byte) 16));
        px8Var132.h = "tg://settings/folders";
        px8 px8Var133 = new px8(701, qf6.L0(2131751673), "createFilterRow", qf6.L0(2131750648), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        return;
                    case 2:
                        ep9.n(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new oua());
                        return;
                    case 14:
                        eVar2.presentFragment(new oua());
                        return;
                    case 15:
                        eVar2.presentFragment(new oua());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        return;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        return;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        return;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        return;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        return;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        return;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                }
            }
        });
        px8Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            px8Var5 = px8Var133;
            px8Var6 = px8Var124;
            px8Var7 = px8Var126;
            px8Var8 = px8Var128;
            px8Var9 = new px8(800, qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            ep9.n(0, eVar2);
                            return;
                        case 2:
                            ep9.n(1, eVar2);
                            return;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new oua());
                            return;
                        case 14:
                            eVar2.presentFragment(new oua());
                            return;
                        case 15:
                            eVar2.presentFragment(new oua());
                            return;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 17:
                            oua ouaVar = new oua();
                            ouaVar.s = (byte) 6;
                            ouaVar.g0();
                            eVar2.presentFragment(ouaVar);
                            return;
                        case 18:
                            oua ouaVar2 = new oua();
                            ouaVar2.s = (byte) 2;
                            ouaVar2.g0();
                            eVar2.presentFragment(ouaVar2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 20:
                            oua ouaVar3 = new oua();
                            ouaVar3.s = (byte) 1;
                            ouaVar3.g0();
                            eVar2.presentFragment(ouaVar3);
                            return;
                        case 21:
                            oua ouaVar4 = new oua();
                            ouaVar4.s = (byte) 4;
                            ouaVar4.g0();
                            eVar2.presentFragment(ouaVar4);
                            return;
                        case 22:
                            oua ouaVar5 = new oua();
                            ouaVar5.s = (byte) 3;
                            ouaVar5.g0();
                            eVar2.presentFragment(ouaVar5);
                            return;
                        case 23:
                            oua ouaVar6 = new oua();
                            ouaVar6.s = (byte) 10;
                            ouaVar6.g0();
                            eVar2.presentFragment(ouaVar6);
                            return;
                        case 24:
                            oua ouaVar7 = new oua();
                            ouaVar7.s = (byte) 11;
                            ouaVar7.g0();
                            eVar2.presentFragment(ouaVar7);
                            return;
                        case 25:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                    }
                }
            });
        } else {
            px8Var5 = px8Var133;
            px8Var6 = px8Var124;
            px8Var7 = px8Var126;
            px8Var8 = px8Var128;
            px8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            px8Var10 = new px8(801, qf6.L0(2131746714), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            ep9.n(0, eVar2);
                            return;
                        case 2:
                            ep9.n(1, eVar2);
                            return;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new oua());
                            return;
                        case 14:
                            eVar2.presentFragment(new oua());
                            return;
                        case 15:
                            eVar2.presentFragment(new oua());
                            return;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 17:
                            oua ouaVar = new oua();
                            ouaVar.s = (byte) 6;
                            ouaVar.g0();
                            eVar2.presentFragment(ouaVar);
                            return;
                        case 18:
                            oua ouaVar2 = new oua();
                            ouaVar2.s = (byte) 2;
                            ouaVar2.g0();
                            eVar2.presentFragment(ouaVar2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 20:
                            oua ouaVar3 = new oua();
                            ouaVar3.s = (byte) 1;
                            ouaVar3.g0();
                            eVar2.presentFragment(ouaVar3);
                            return;
                        case 21:
                            oua ouaVar4 = new oua();
                            ouaVar4.s = (byte) 4;
                            ouaVar4.g0();
                            eVar2.presentFragment(ouaVar4);
                            return;
                        case 22:
                            oua ouaVar5 = new oua();
                            ouaVar5.s = (byte) 3;
                            ouaVar5.g0();
                            eVar2.presentFragment(ouaVar5);
                            return;
                        case 23:
                            oua ouaVar6 = new oua();
                            ouaVar6.s = (byte) 10;
                            ouaVar6.g0();
                            eVar2.presentFragment(ouaVar6);
                            return;
                        case 24:
                            oua ouaVar7 = new oua();
                            ouaVar7.s = (byte) 11;
                            ouaVar7.g0();
                            eVar2.presentFragment(ouaVar7);
                            return;
                        case 25:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                    }
                }
            });
        } else {
            px8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            px8Var11 = new px8(802, qf6.L0(2131746723), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            px8Var12 = new px8(803, qf6.L0(2131746680), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            px8Var13 = new px8(804, qf6.L0(2131746728), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            px8Var14 = new px8(805, qf6.L0(2131746678), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            i = 4;
            px8Var15 = new px8(806, qf6.L0(2131746708), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            i = 4;
            px8Var15 = null;
        }
        if (F(currentAccount, i)) {
            px8Var16 = new px8(807, qf6.L0(2131746699), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            px8Var17 = new px8(808, qf6.L0(2131746692), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            px8Var18 = new px8(809, qf6.L0(2131746741), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            px8Var19 = new px8(810, qf6.L0(2131746703), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            px8Var20 = new px8(811, qf6.L0(2131746738), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            i2 = 12;
            px8Var21 = new px8(812, qf6.L0(2131746736), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            i2 = 12;
            px8Var21 = null;
        }
        if (F(currentAccount, i2)) {
            px8Var22 = new px8(813, qf6.L0(2131746720), qf6.L0(2131743867), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var22 = null;
        }
        px8 px8Var134 = new px8(900, qf6.L0(2131746782), null, 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var134.h = "tg://settings/power-saving";
        px8 px8Var135 = new px8(901, qf6.L0(2131748593), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var135.h = "tg://settings/power-saving/stickers";
        px8 px8Var136 = new px8(902, qf6.L0(2131748605), null, qf6.L0(2131746782), qf6.L0(2131748593), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var137 = new px8(903, qf6.L0(2131748607), null, qf6.L0(2131746782), qf6.L0(2131748593), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var138 = new px8(904, qf6.L0(2131748598), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var138.h = "tg://settings/power-saving/emoji";
        px8 px8Var139 = new px8(905, qf6.L0(2131748605), null, qf6.L0(2131746782), qf6.L0(2131748598), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var140 = new px8(906, qf6.L0(2131748604), null, qf6.L0(2131746782), qf6.L0(2131748598), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var141 = new px8(907, qf6.L0(2131748607), null, qf6.L0(2131746782), qf6.L0(2131748598), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var142 = new px8(908, qf6.L0(2131748599), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var142.h = "tg://settings/power-saving/effects";
        px8 px8Var143 = new px8(909, qf6.L0(2131748602), null, qf6.L0(2131746782), qf6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8Var143.h = "tg://settings/power-saving/background";
        px8 px8Var144 = new px8(910, qf6.L0(2131748590), null, qf6.L0(2131746782), qf6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        px8 px8Var145 = new px8(911, qf6.L0(2131748594), null, qf6.L0(2131746782), qf6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        return;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        return;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        return;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        return;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        return;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        return;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        return;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        return;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        return;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        return;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        return;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        return;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        return;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        return;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        return;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        return;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        return;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        return;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        return;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        return;
                }
            }
        });
        if (mka.o() >= 1) {
            px8Var23 = new px8(326, qf6.L0(2131748601), null, qf6.L0(2131746782), qf6.L0(2131748599), 2131232026, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            return;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            return;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            return;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            return;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            return;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            return;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            return;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            return;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            return;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            return;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            return;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            return;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            return;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            return;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            return;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            return;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            return;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            return;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            return;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            px8Var23 = null;
        }
        px8 px8Var146 = new px8(912, qf6.L0(2131748595), null, qf6.L0(2131746782), qf6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8 px8Var147 = new px8(913, qf6.L0(2131748600), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var147.h = "tg://settings/power-saving/call-animations";
        px8 px8Var148 = new px8(214, qf6.L0(2131748603), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var148.h = "tg://settings/power-saving/videos";
        px8 px8Var149 = new px8(213, qf6.L0(2131748606), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var149.h = "tg://settings/power-saving/gifs";
        px8 px8Var150 = new px8(914, qf6.L0(2131748589), qf6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var150.h = "tg://settings/power-saving/transitions";
        px8 px8Var151 = new px8(400, qf6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var151.h = "tg://settings/language";
        px8 px8Var152 = new px8(405, qf6.L0(2131745039), qf6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var152.h = "tg://settings/language/show-button";
        if (ah7.s1(currentAccount).l4.r()) {
            px8 px8Var153 = new px8(406, qf6.L0(2131751315), qf6.L0(2131748800), 2131232037, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.b0(360928);
                            pc6Var.a0(32768);
                            return;
                        case 1:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.a0(512);
                            return;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 3:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.a0(1024);
                            return;
                        case 4:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(2048);
                            return;
                        case 5:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            while (true) {
                                ArrayList arrayList = pc6Var5.s;
                                if (i3 < arrayList.size()) {
                                    if (((jc6) arrayList.get(i3)).f) {
                                        pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                        return;
                                    }
                                    i3++;
                                } else {
                                    return;
                                }
                            }
                        case 6:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 9:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 10:
                            eVar2.showDialog(rj.R(eVar2, null));
                            return;
                        case 11:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                            return;
                        case 12:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 18:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(3);
                            pc6Var6.a0(2);
                            return;
                        case 19:
                            eVar2.presentFragment(new u8(3));
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        default:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                    }
                }
            });
            px8Var153.h = "tg://settings/language/do-not-translate";
            px8Var44 = px8Var153;
        }
        px8 px8Var154 = new px8(402, qf6.L0(2131753971), qf6.L0(2131745191), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var154.h = "tg://settings/ask-question";
        px8 px8Var155 = new px8(403, qf6.L0(2131743878), qf6.L0(2131745191), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var155.h = "tg://settings/faq";
        px8 px8Var156 = new px8(404, qf6.L0(2131746499), qf6.L0(2131745191), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        return;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        return;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        return;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((jc6) arrayList.get(i3)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i3, (byte) 11));
                                    return;
                                }
                                i3++;
                            } else {
                                return;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        return;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743876, null));
                        return;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                }
            }
        });
        px8Var156.h = "tg://settings/privacy-policy";
        return new px8[]{px8Var24, px8Var25, px8Var26, px8Var27, px8Var28, px8Var29, px8Var30, px8Var31, px8Var32, px8Var33, px8Var34, px8Var35, px8Var36, px8Var37, px8Var38, px8Var39, px8Var40, px8Var, px8Var42, px8Var43, px8Var2, px8Var45, px8Var46, px8Var47, px8Var48, px8Var49, px8Var50, px8Var51, px8Var52, px8Var53, px8Var3, px8Var4, px8Var55, px8Var56, px8Var57, px8Var58, px8Var59, px8Var60, px8Var61, px8Var62, px8Var63, px8Var64, px8Var65, px8Var66, px8Var67, px8Var68, px8Var69, px8Var70, px8Var71, px8Var72, px8Var73, px8Var74, px8Var75, px8Var76, px8Var77, px8Var78, px8Var79, px8Var80, px8Var81, px8Var82, px8Var83, px8Var84, px8Var85, px8Var86, px8Var87, px8Var88, px8Var89, px8Var90, px8Var91, px8Var92, px8Var93, px8Var94, px8Var95, px8Var96, px8Var97, px8Var98, px8Var99, px8Var100, px8Var101, px8Var102, px8Var103, px8Var104, px8Var105, px8Var106, px8Var107, px8Var108, px8Var109, px8Var110, px8Var111, px8Var112, px8Var113, px8Var114, px8Var115, px8Var116, px8Var117, px8Var118, px8Var119, px8Var120, px8Var121, px8Var122, px8Var123, px8Var6, px8Var125, px8Var7, px8Var127, px8Var8, px8Var129, px8Var130, px8Var131, px8Var132, px8Var5, px8Var9, px8Var10, px8Var11, px8Var12, px8Var13, px8Var14, px8Var15, px8Var16, px8Var17, px8Var18, px8Var19, px8Var20, px8Var21, px8Var22, px8Var134, px8Var135, px8Var136, px8Var137, px8Var138, px8Var139, px8Var140, px8Var141, px8Var142, px8Var143, px8Var144, px8Var145, px8Var23, px8Var146, px8Var147, px8Var148, px8Var149, px8Var150, px8Var151, px8Var152, px8Var44, px8Var154, px8Var155, px8Var156};
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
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
            en4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof px8) {
                ((px8) obj2).g = i;
            } else if (obj2 instanceof ng7) {
                ((ng7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ah7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = ah7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ah7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = qf6.M0(2131743876, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new h55(this, (byte) 22));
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
                    ((ProfileActivity) this.e).P.d.setText(qf6.M0(2131745189, null));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            f();
            return;
        }
        vq3 vq3Var = Utilities.g;
        ns8 ns8Var = new ns8(this, str, (byte) 20);
        this.y = ns8Var;
        vq3Var.c(ns8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        px8 px8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            px8[] px8VarArr = this.c;
            if (i >= px8VarArr.length) {
                break;
            }
            px8 px8Var2 = px8VarArr[i];
            if (px8Var2 != null) {
                hashMap.put(Integer.valueOf(px8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ah7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ng7 ng7Var = new ng7(readString, strArr, serializedData.readString(false));
                        ng7Var.d = readInt32;
                        arrayList.add(ng7Var);
                    } else if (readInt322 == 1 && (px8Var = (px8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, px8Var.f)) {
                        px8Var.g = readInt32;
                        arrayList.add(px8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new pq7(this, (byte) 10));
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        px8 px8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((hj5) view).setText(qf6.M0(2131745181, null));
                    return;
                }
                return;
            }
            ((i95) view).setText(qf6.M0(2131745194, null));
            return;
        }
        rha rhaVar = (rha) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                px8 px8Var2 = (px8) arrayList.get(i);
                if (i > 0) {
                    px8Var = (px8) this.r.get(i - 1);
                }
                if (px8Var != null && px8Var.e == px8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = px8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = px8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                rhaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int j = zt2.j(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + j);
            String[] strArr2 = ((ng7) this.s.get(j)).b;
            if (j < this.r.size() - 1) {
                z2 = true;
            }
            rhaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof px8) {
                px8 px8Var3 = (px8) obj;
                String str = px8Var3.a;
                String[] strArr3 = px8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                rhaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof ng7) {
                ng7 ng7Var = (ng7) obj;
                String str2 = ng7Var.a;
                String[] strArr4 = ng7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                rhaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int j2 = zt2.j(1, i, arrayList2);
        ng7 ng7Var2 = (ng7) this.d.get(j2);
        String str3 = ng7Var2.a;
        String[] strArr5 = ng7Var2.b;
        if (j2 < arrayList2.size() - 1) {
            z2 = true;
        }
        rhaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View rhaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                rhaVar = new hj5(context, 16);
            } else {
                rhaVar = new i95(context, null);
            }
        } else {
            rhaVar = new rha(context);
        }
        rhaVar.setLayoutParams(new bd9(-1, -2));
        return new pd9(rhaVar);
    }
}
