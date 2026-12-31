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
import org.telegram.tgnet.TLMethod;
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
public class gx8 extends qb9 {
    public String H;
    public tcd I;
    public boolean J;
    public fx8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public as8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public gx8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (gg7.w1(i).R3() && !zhf.h(i).p()) {
            return false;
        }
        if (i2 != -1 && gg7.w1(i).J0.get(i2, -1) == -1) {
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

    public static fx8[] I(final e eVar) {
        fx8 fx8Var;
        fx8 fx8Var2;
        fx8 fx8Var3;
        fx8 fx8Var4;
        fx8 fx8Var5;
        fx8 fx8Var6;
        fx8 fx8Var7;
        fx8 fx8Var8;
        fx8 fx8Var9;
        fx8 fx8Var10;
        int i;
        fx8 fx8Var11;
        int i2;
        fx8 fx8Var12;
        fx8 fx8Var13;
        fx8 fx8Var14;
        fx8 fx8Var15;
        fx8 fx8Var16;
        fx8 fx8Var17;
        fx8 fx8Var18;
        fx8 fx8Var19;
        fx8 fx8Var20;
        fx8 fx8Var21;
        fx8 fx8Var22;
        fx8 fx8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        fx8 fx8Var24 = new fx8(500, rf6.L0(2131751187), 0, new as8(eVar, eVar.getResourceProvider(), (byte) 21));
        fx8 fx8Var25 = new fx8(501, rf6.L0(2131752480), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var25.h = "tg://settings/edit/change-number";
        fx8 fx8Var26 = new fx8(502, rf6.L0(2131754461), 0, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var26.h = "tg://settings/edit/add-account";
        fx8 fx8Var27 = new fx8(1, rf6.L0(2131747454), 2131232277, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var27.h = "tg://settings/notifications";
        fx8 fx8Var28 = new fx8(2, rf6.L0(2131747410), rf6.L0(2131747454), 2131232277, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var28.h = "tg://settings/notifications/private-chats";
        fx8 fx8Var29 = new fx8(3, rf6.L0(2131747439), rf6.L0(2131747454), 2131232277, new rh0(eVar, (byte) 11));
        fx8Var29.h = "tg://settings/notifications/groups";
        fx8 fx8Var30 = new fx8(4, rf6.L0(2131747453), rf6.L0(2131747454), 2131232277, new rh0(eVar, (byte) 23));
        fx8Var30.h = "tg://settings/notifications/channels";
        fx8 fx8Var31 = new fx8(5, rf6.L0(2131742687), "callsSectionRow", rf6.L0(2131747454), 2131232277, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var32 = new fx8(6, rf6.L0(2131753687), "badgeNumberSection", rf6.L0(2131747454), 2131232277, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var33 = new fx8(7, rf6.L0(2131748861), "inappSectionRow", rf6.L0(2131747454), 2131232277, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var34 = new fx8(8, rf6.L0(2131751713), "contactJoinedRow", rf6.L0(2131747454), 2131232277, new rh0(eVar, (byte) 28));
        fx8Var34.h = "tg://settings/notifications/new-contacts";
        fx8 fx8Var35 = new fx8(9, rf6.L0(2131746759), "pinnedMessageRow", rf6.L0(2131747454), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var35.h = "tg://settings/notifications/pinned-messages";
        fx8 fx8Var36 = new fx8(10, rf6.L0(2131745640), "resetNotificationsRow", rf6.L0(2131747454), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var36.h = "tg://settings/notifications/reset";
        fx8 fx8Var37 = new fx8(11, rf6.L0(2131747408), "notificationsServiceRow", rf6.L0(2131747454), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8 fx8Var38 = new fx8(12, rf6.L0(2131747407), "notificationsServiceConnectionRow", rf6.L0(2131747454), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8 fx8Var39 = new fx8(13, rf6.L0(2131745804), "repeatRow", rf6.L0(2131747454), 2131232277, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8 fx8Var40 = new fx8(100, rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var40.h = "tg://settings/privacy";
        fx8 fx8Var41 = new fx8(109, rf6.L0(2131743351), rf6.L0(2131746304), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var41.h = "tg://settings/privacy/2sv";
        fx8 fx8Var42 = new fx8(124, rf6.L0(2131753804), rf6.L0(2131746304), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (zhf.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new t80());
                            return;
                        }
                        return;
                    default:
                        if (!zhf.h(i3).p()) {
                            j41 b0 = j41.b0(eVar2);
                            b0.getClass();
                            j31 j31Var = new j31(b0.X(), null);
                            j31Var.h(2131624362, new String[0]);
                            String M0 = rf6.M0(2131746288, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new g41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            j31Var.b.setText(spannableStringBuilder);
                            j31Var.b.setSingleLine(false);
                            j31Var.b.setMaxLines(2);
                            b0.b(j31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        fx8Var42.h = "tg://settings/privacy/auto-delete";
        fx8 fx8Var43 = new fx8(108, rf6.L0(2131747189), rf6.L0(2131746304), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var43.h = "tg://settings/privacy/passcode";
        fx8 fx8Var44 = null;
        if (oia.i1) {
            fx8Var = fx8Var41;
            fx8Var2 = new fx8(125, rf6.L0(2131751125), "emailLoginRow", rf6.L0(2131746304), 2131232050, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.i0(360928);
                            ac6Var.f0(256);
                            return;
                        case 1:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(360928);
                            ac6Var2.f0(32768);
                            return;
                        case 2:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.f0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(1024);
                            return;
                        case 5:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.f0(2048);
                            return;
                        case 6:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            while (true) {
                                ArrayList arrayList = ac6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ub6) arrayList.get(i3)).f) {
                                        ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                            ute uteVar = new ute();
                            uteVar.n = (byte) 4;
                            uteVar.k0();
                            eVar2.presentFragment(uteVar);
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(sk.R(eVar2, null));
                            return;
                        case 12:
                            j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                            return;
                        case 13:
                            j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(3);
                            ac6Var7.f0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            xs8 xs8Var = new xs8();
                            xs8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(xs8Var);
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
            fx8Var2.h = "tg://settings/privacy/login-email";
        } else {
            fx8Var = fx8Var41;
            fx8Var2 = null;
        }
        fx8 fx8Var45 = new fx8(101, rf6.L0(2131753635), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var45.h = "tg://settings/privacy/blocked";
        fx8 fx8Var46 = new fx8(110, rf6.L0(2131745074), 2131232050, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var46.h = "tg://settings/devices";
        fx8 fx8Var47 = new fx8(105, rf6.L0(2131746323), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var47.h = "tg://settings/privacy/phone-number/";
        fx8 fx8Var48 = new fx8(102, rf6.L0(2131746348), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var48.h = "tg://settings/privacy/last-seen";
        fx8 fx8Var49 = new fx8(103, rf6.L0(2131746310), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var49.h = "tg://settings/privacy/profile-photos";
        fx8 fx8Var50 = new fx8(104, rf6.L0(2131746370), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var50.h = "tg://settings/privacy/forwards";
        fx8 fx8Var51 = new fx8(122, rf6.L0(2131746333), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var51.h = "tg://settings/privacy/calls/p2p";
        fx8 fx8Var52 = new fx8(106, rf6.L0(2131752539), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var52.h = "tg://settings/privacy/calls";
        fx8 fx8Var53 = new fx8(107, rf6.L0(2131746350), rf6.L0(2131746304), 2131232370, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var53.h = "tg://settings/privacy/invites";
        fx8 fx8Var54 = new fx8(123, rf6.L0(2131746291), rf6.L0(2131746304), 2131232370, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (zhf.h(i3).t0 >= 0) {
                            eVar2.presentFragment(new t80());
                            return;
                        }
                        return;
                    default:
                        if (!zhf.h(i3).p()) {
                            j41 b0 = j41.b0(eVar2);
                            b0.getClass();
                            j31 j31Var = new j31(b0.X(), null);
                            j31Var.h(2131624362, new String[0]);
                            String M0 = rf6.M0(2131746288, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new g41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            j31Var.b.setText(spannableStringBuilder);
                            j31Var.b.setSingleLine(false);
                            j31Var.b.setMaxLines(2);
                            b0.b(j31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        fx8Var54.h = "tg://settings/privacy/voice";
        if (gg7.w1(currentAccount).r4.d1.f()) {
            fx8Var3 = fx8Var54;
            fx8Var4 = new fx8(121, rf6.L0(2131754124), "newChatsRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                            eVar2.presentFragment(new h81());
                            return;
                        case 20:
                            eVar2.presentFragment(new h81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new h81());
                            return;
                        case 23:
                            eVar2.presentFragment(new h81());
                            return;
                        case 24:
                            eVar2.presentFragment(new n93());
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
                            if (zhf.h(i3).o()) {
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
            fx8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            fx8Var3 = fx8Var54;
            fx8Var4 = null;
        }
        fx8 fx8Var55 = new fx8(112, rf6.L0(2131751519), "deleteAccountRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var55.h = "tg://settings/privacy/self-destruct";
        fx8 fx8Var56 = new fx8(113, rf6.L0(2131746330), "paymentsClearRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        fx8 fx8Var57 = new fx8(114, rf6.L0(2131742220), rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var57.h = "tg://settings/privacy/active-websites";
        fx8 fx8Var58 = new fx8(115, rf6.L0(2131743709), "contactsDeleteRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        fx8 fx8Var59 = new fx8(116, rf6.L0(2131743711), "contactsSyncRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        fx8 fx8Var60 = new fx8(117, rf6.L0(2131743825), "contactsSuggestRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        fx8 fx8Var61 = new fx8(118, rf6.L0(2131748295), "secretMapRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        fx8 fx8Var62 = new fx8(119, rf6.L0(2131745213), "secretWebpageRow", rf6.L0(2131746304), 2131232050, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        fx8 fx8Var63 = new fx8(120, rf6.L0(2131751378), 2131232038, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var63.h = "tg://settings/devices";
        fx8 fx8Var64 = new fx8(121, rf6.L0(2131743621), "terminateAllSessionsRow", rf6.L0(2131751378), 2131232038, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var64.h = "tg://settings/devices/terminate-sessions";
        fx8 fx8Var65 = new fx8(122, rf6.L0(2131748553), rf6.L0(2131751378), 2131232038, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var65.h = "tg://settings/devices/link-desktop";
        fx8 fx8Var66 = new fx8(200, rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var66.h = "tg://settings/privacy/data-settings";
        fx8 fx8Var67 = new fx8(201, rf6.L0(2131751599), "usageSectionRow", rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var68 = new fx8(202, rf6.L0(2131744234), rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var68.h = "tg://settings/data/storage";
        fx8 fx8Var69 = new fx8(203, rf6.L0(2131748702), "keepMediaRow", rf6.L0(2131751600), rf6.L0(2131744234), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var70 = new fx8(204, rf6.L0(2131751998), "cacheRow", rf6.L0(2131751600), rf6.L0(2131744234), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var71 = new fx8(205, rf6.L0(2131748410), "databaseRow", rf6.L0(2131751600), rf6.L0(2131744234), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var72 = new fx8(206, rf6.L0(2131747899), rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var72.h = "tg://settings/data/usage";
        fx8 fx8Var73 = new fx8(207, rf6.L0(2131753721), "mediaDownloadSectionRow", rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var74 = new fx8(208, rf6.L0(2131742193), rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var75 = new fx8(209, rf6.L0(2131742195), rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var76 = new fx8(210, rf6.L0(2131742194), rf6.L0(2131751600), 2131232037, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var77 = new fx8(211, rf6.L0(2131745639), "resetDownloadRow", rf6.L0(2131751600), 2131232037, new ex8(eVar, (byte) 0));
        fx8Var77.h = "tg://settings/data/auto-download/reset";
        fx8 fx8Var78 = new fx8(215, rf6.L0(2131743851), "streamSectionRow", rf6.L0(2131751600), 2131232037, new ex8(eVar, (byte) 1));
        fx8 fx8Var79 = new fx8(216, rf6.L0(2131751067), "enableStreamRow", rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 7));
        fx8 fx8Var80 = new fx8(217, rf6.L0(2131752539), "callsSectionRow", rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 8));
        fx8 fx8Var81 = new fx8(218, rf6.L0(2131742637), "useLessDataForCallsRow", rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 9));
        fx8Var81.h = "tg://settings/data/use-less-data";
        fx8 fx8Var82 = new fx8(219, rf6.L0(2131742666), "quickRepliesRow", rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 10));
        fx8 fx8Var83 = new fx8(220, rf6.L0(2131746132), rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 12));
        fx8Var83.h = "tg://settings/data/proxy";
        fx8 fx8Var84 = new fx8(111, rf6.L0(2131746374), "clearDraftsRow", rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 13));
        fx8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        fx8 fx8Var85 = new fx8(222, rf6.L0(2131745458), "saveToGallerySectionRow", rf6.L0(2131751600), 2131232037, new rh0(eVar, (byte) 14));
        fx8 fx8Var86 = new fx8(223, rf6.L0(2131745448), "saveToGalleryPeerRow", rf6.L0(2131751600), rf6.L0(2131745458), 2131232037, new rh0(eVar, (byte) 15));
        fx8Var86.h = "tg://settings/data/save-to-photos/chats";
        fx8 fx8Var87 = new fx8(224, rf6.L0(2131745455), "saveToGalleryGroupsRow", rf6.L0(2131751600), rf6.L0(2131745458), 2131232037, new rh0(eVar, (byte) 16));
        fx8Var87.h = "tg://settings/data/save-to-photos/groups";
        fx8 fx8Var88 = new fx8(225, rf6.L0(2131745457), "saveToGalleryChannelsRow", rf6.L0(2131751600), rf6.L0(2131745458), 2131232037, new rh0(eVar, (byte) 18));
        fx8Var88.h = "tg://settings/data/save-to-photos/channels";
        fx8 fx8Var89 = new fx8(300, rf6.L0(2131752134), 2131232039, new rh0(eVar, (byte) 19));
        fx8Var89.h = "tg://settings/appearance/themes";
        fx8 fx8Var90 = new fx8(301, rf6.L0(2131743604), "textSizeHeaderRow", rf6.L0(2131752134), 2131232039, new rh0(eVar, (byte) 20));
        fx8Var90.h = "tg://settings/appearance/text-size";
        fx8 fx8Var91 = new fx8(302, rf6.L0(2131752493), rf6.L0(2131752134), 2131232039, new rh0(eVar, (byte) 21));
        fx8Var91.h = "tg://settings/appearance/wallpapers";
        fx8 fx8Var92 = new fx8(303, rf6.L0(2131745061), null, rf6.L0(2131752134), rf6.L0(2131752168), 2131232039, new rh0(eVar, (byte) 22));
        fx8 fx8Var93 = new fx8(304, rf6.L0(2131745636), "resetRow", rf6.L0(2131752134), rf6.L0(2131752168), 2131232039, new rh0(eVar, (byte) 24));
        fx8 fx8Var94 = new fx8(306, rf6.L0(2131751934), "themeHeaderRow", rf6.L0(2131752134), 2131232039, new rh0(eVar, (byte) 25));
        fx8 fx8Var95 = new fx8(319, rf6.L0(2131752821), null, rf6.L0(2131752134), 2131232039, new rh0(eVar, (byte) 26));
        fx8 fx8Var96 = new fx8(320, rf6.L0(2131751635), "createNewThemeRow", rf6.L0(2131752134), rf6.L0(2131752821), 2131232039, new rh0(eVar, (byte) 27));
        fx8Var96.h = "tg://settings/appearance/themes/create";
        fx8 fx8Var97 = new fx8(321, rf6.L0(2131752783), "bubbleRadiusHeaderRow", rf6.L0(2131752134), 2131232039, new rh0(eVar, (byte) 29));
        fx8Var97.h = "tg://settings/appearance/message-corners";
        fx8 fx8Var98 = new fx8(322, rf6.L0(2131752149), "chatListHeaderRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var99 = new fx8(323, rf6.L0(2131752146), "swipeGestureHeaderRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var100 = new fx8(324, rf6.L0(2131754193), "appIconHeaderRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var100.h = "tg://settings/appearance/app-icon";
        fx8 fx8Var101 = new fx8(305, rf6.L0(2131753738), rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var102 = new fx8(328, rf6.L0(2131747785), "nextMediaTapRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var102.h = "tg://settings/appearance/tap-for-next-media";
        fx8 fx8Var103 = new fx8(327, rf6.L0(2131745958), "raiseToListenRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var103.h = "tg://settings/data/raise-to-listen";
        fx8 fx8Var104 = new fx8(310, rf6.L0(2131745956), "raiseToSpeakRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var104.h = "tg://settings/data/raise-to-speak";
        fx8 fx8Var105 = new fx8(326, rf6.L0(2131746964), "pauseOnMediaRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var105.h = "tg://settings/data/pause-music";
        fx8 fx8Var106 = new fx8(325, rf6.L0(2131748040), "bluetoothScoRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var107 = new fx8(308, rf6.L0(2131751361), "directShareRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var108 = new fx8(311, rf6.L0(2131745155), "sendByEnterRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var109 = new fx8(318, rf6.L0(2131751290), "distanceRow", rf6.L0(2131752134), 2131232039, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var110 = new fx8(1000, rf6.L0(2131744722), rf6.L0(2131752134), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var111 = new fx8(1001, rf6.L0(2131744719), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var112 = new fx8(1002, rf6.L0(2131744753), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var113 = new fx8(1003, rf6.L0(2131744727), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var114 = new fx8(1004, rf6.L0(2131744735), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var115 = new fx8(1005, rf6.L0(2131744754), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var116 = new fx8(1006, rf6.L0(2131744752), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var117 = new fx8(1007, rf6.L0(2131744696), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var118 = new fx8(1008, rf6.L0(2131744694), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var119 = new fx8(1009, rf6.L0(2131744698), null, rf6.L0(2131752134), rf6.L0(2131744722), 2131232052, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var120 = new fx8(600, rf6.L0(2131744275), 2131232053, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var120.h = "tg://settings/appearance/stickers-and-emoji";
        fx8 fx8Var121 = new fx8(601, rf6.L0(2131743815), "suggestRow", rf6.L0(2131744275), 2131232053, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var122 = new fx8(602, rf6.L0(2131750756), "featuredStickersHeaderRow", rf6.L0(2131744275), 2131232053, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8 fx8Var123 = new fx8(603, rf6.L0(2131748285), null, rf6.L0(2131744275), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var124 = new fx8(604, rf6.L0(2131754081), null, rf6.L0(2131744275), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        fx8 fx8Var125 = new fx8(605, rf6.L0(2131754086), null, rf6.L0(2131744275), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var126 = new fx8(606, rf6.L0(2131748670), "largeEmojiRow", rf6.L0(2131744275), 2131232053, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        fx8 fx8Var127 = new fx8(607, rf6.L0(2131748328), null, rf6.L0(2131746599), rf6.L0(2131748486), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8 fx8Var128 = new fx8(608, rf6.L0(2131751119), null, rf6.L0(2131744275), 2131231522, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        fx8 fx8Var129 = new fx8(609, rf6.L0(2131743829), "suggestAnimatedEmojiRow", rf6.L0(2131744275), rf6.L0(2131751119), 2131231522, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        fx8 fx8Var130 = new fx8(610, rf6.L0(2131750758), "featuredStickersHeaderRow", rf6.L0(2131744275), rf6.L0(2131751119), 2131231522, new Runnable() {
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
                        eVar2.presentFragment(new h81());
                        return;
                    case 20:
                        eVar2.presentFragment(new h81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new h81());
                        return;
                    case 23:
                        eVar2.presentFragment(new h81());
                        return;
                    case 24:
                        eVar2.presentFragment(new n93());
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
                        if (zhf.h(i3).o()) {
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
        fx8 fx8Var131 = new fx8(611, rf6.L0(2131751273), null, rf6.L0(2131744275), 2131232053, new ex8(eVar, (byte) 2));
        fx8Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        fx8 fx8Var132 = new fx8(700, rf6.L0(2131750614), null, 2131232041, new rh0(eVar, (byte) 17));
        fx8Var132.h = "tg://settings/folders";
        fx8 fx8Var133 = new fx8(701, rf6.L0(2131751639), "createFilterRow", rf6.L0(2131750614), 2131232041, new Runnable() {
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
                        loa.s(0, eVar2);
                        return;
                    case 3:
                        loa.s(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new asa());
                        return;
                    case 15:
                        eVar2.presentFragment(new asa());
                        return;
                    case 16:
                        eVar2.presentFragment(new asa());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        asa asaVar = new asa();
                        asaVar.w = (byte) 6;
                        asaVar.o0();
                        eVar2.presentFragment(asaVar);
                        return;
                    case 19:
                        asa asaVar2 = new asa();
                        asaVar2.w = (byte) 2;
                        asaVar2.o0();
                        eVar2.presentFragment(asaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        asa asaVar3 = new asa();
                        asaVar3.w = (byte) 1;
                        asaVar3.o0();
                        eVar2.presentFragment(asaVar3);
                        return;
                    case 22:
                        asa asaVar4 = new asa();
                        asaVar4.w = (byte) 4;
                        asaVar4.o0();
                        eVar2.presentFragment(asaVar4);
                        return;
                    case 23:
                        asa asaVar5 = new asa();
                        asaVar5.w = (byte) 3;
                        asaVar5.o0();
                        eVar2.presentFragment(asaVar5);
                        return;
                    case 24:
                        asa asaVar6 = new asa();
                        asaVar6.w = (byte) 10;
                        asaVar6.o0();
                        eVar2.presentFragment(asaVar6);
                        return;
                    case 25:
                        asa asaVar7 = new asa();
                        asaVar7.w = (byte) 11;
                        asaVar7.o0();
                        eVar2.presentFragment(asaVar7);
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
        fx8Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            fx8Var5 = fx8Var133;
            fx8Var6 = fx8Var124;
            fx8Var7 = fx8Var126;
            fx8Var8 = fx8Var128;
            fx8Var9 = new fx8(800, rf6.L0(2131743644), 2131232377, new Runnable() {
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
                            loa.s(0, eVar2);
                            return;
                        case 3:
                            loa.s(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new asa());
                            return;
                        case 15:
                            eVar2.presentFragment(new asa());
                            return;
                        case 16:
                            eVar2.presentFragment(new asa());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            asa asaVar = new asa();
                            asaVar.w = (byte) 6;
                            asaVar.o0();
                            eVar2.presentFragment(asaVar);
                            return;
                        case 19:
                            asa asaVar2 = new asa();
                            asaVar2.w = (byte) 2;
                            asaVar2.o0();
                            eVar2.presentFragment(asaVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            asa asaVar3 = new asa();
                            asaVar3.w = (byte) 1;
                            asaVar3.o0();
                            eVar2.presentFragment(asaVar3);
                            return;
                        case 22:
                            asa asaVar4 = new asa();
                            asaVar4.w = (byte) 4;
                            asaVar4.o0();
                            eVar2.presentFragment(asaVar4);
                            return;
                        case 23:
                            asa asaVar5 = new asa();
                            asaVar5.w = (byte) 3;
                            asaVar5.o0();
                            eVar2.presentFragment(asaVar5);
                            return;
                        case 24:
                            asa asaVar6 = new asa();
                            asaVar6.w = (byte) 10;
                            asaVar6.o0();
                            eVar2.presentFragment(asaVar6);
                            return;
                        case 25:
                            asa asaVar7 = new asa();
                            asaVar7.w = (byte) 11;
                            asaVar7.o0();
                            eVar2.presentFragment(asaVar7);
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
            fx8Var5 = fx8Var133;
            fx8Var6 = fx8Var124;
            fx8Var7 = fx8Var126;
            fx8Var8 = fx8Var128;
            fx8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            fx8Var10 = new fx8(801, rf6.L0(2131746531), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            fx8Var11 = new fx8(802, rf6.L0(2131746540), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            fx8Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            fx8Var12 = new fx8(803, rf6.L0(2131746497), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            fx8Var12 = null;
        }
        if (F(currentAccount, i2)) {
            fx8Var13 = new fx8(804, rf6.L0(2131746545), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            fx8Var14 = new fx8(805, rf6.L0(2131746495), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            fx8Var15 = new fx8(806, rf6.L0(2131746525), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var15 = null;
        }
        if (F(currentAccount, 4)) {
            fx8Var16 = new fx8(807, rf6.L0(2131746516), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            fx8Var17 = new fx8(808, rf6.L0(2131746509), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            fx8Var18 = new fx8(809, rf6.L0(2131746558), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            fx8Var19 = new fx8(810, rf6.L0(2131746520), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            fx8Var20 = new fx8(811, rf6.L0(2131746555), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            fx8Var21 = new fx8(812, rf6.L0(2131746553), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var21 = null;
        }
        if (F(currentAccount, 12)) {
            fx8Var22 = new fx8(813, rf6.L0(2131746537), rf6.L0(2131743644), 2131232377, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            gq8 gq8Var = new gq8(eVar2, 0, false);
                            gq8Var.A0();
                            eVar2.showDialog(gq8Var);
                            return;
                        case 1:
                            gq8 gq8Var2 = new gq8(eVar2, 11, false);
                            gq8Var2.A0();
                            eVar2.showDialog(gq8Var2);
                            return;
                        case 2:
                            gq8 gq8Var3 = new gq8(eVar2, 1, false);
                            gq8Var3.A0();
                            eVar2.showDialog(gq8Var3);
                            return;
                        case 3:
                            gq8 gq8Var4 = new gq8(eVar2, 2, false);
                            gq8Var4.A0();
                            eVar2.showDialog(gq8Var4);
                            return;
                        case 4:
                            gq8 gq8Var5 = new gq8(eVar2, 8, false);
                            gq8Var5.A0();
                            eVar2.showDialog(gq8Var5);
                            return;
                        case 5:
                            gq8 gq8Var6 = new gq8(eVar2, 3, false);
                            gq8Var6.A0();
                            eVar2.showDialog(gq8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            gq8 gq8Var7 = new gq8(eVar2, 4, false);
                            gq8Var7.A0();
                            eVar2.showDialog(gq8Var7);
                            return;
                        case 8:
                            gq8 gq8Var8 = new gq8(eVar2, 5, false);
                            gq8Var8.A0();
                            eVar2.showDialog(gq8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            gq8 gq8Var9 = new gq8(eVar2, 9, false);
                            gq8Var9.A0();
                            eVar2.showDialog(gq8Var9);
                            return;
                        case 11:
                            gq8 gq8Var10 = new gq8(eVar2, 6, false);
                            gq8Var10.A0();
                            eVar2.showDialog(gq8Var10);
                            return;
                        case 12:
                            gq8 gq8Var11 = new gq8(eVar2, 7, false);
                            gq8Var11.A0();
                            eVar2.showDialog(gq8Var11);
                            return;
                        case 13:
                            gq8 gq8Var12 = new gq8(eVar2, 10, false);
                            gq8Var12.A0();
                            eVar2.showDialog(gq8Var12);
                            return;
                        case 14:
                            gq8 gq8Var13 = new gq8(eVar2, 12, false);
                            gq8Var13.A0();
                            eVar2.showDialog(gq8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ac6());
                            return;
                        case 16:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.f0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            return;
                        case 18:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(3);
                            ac6Var2.f0(1);
                            return;
                        case 19:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.i0(3);
                            ac6Var3.f0(2);
                            return;
                        case 20:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.i0(28700);
                            ac6Var5.f0(16388);
                            return;
                        case 23:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            ac6Var6.i0(28700);
                            ac6Var6.f0(8200);
                            return;
                        case 24:
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(28700);
                            ac6Var7.f0(4112);
                            return;
                        case 25:
                            ac6 ac6Var8 = new ac6();
                            eVar2.presentFragment(ac6Var8);
                            ac6Var8.f0(360928);
                            return;
                        case 26:
                            ac6 ac6Var9 = new ac6();
                            eVar2.presentFragment(ac6Var9);
                            ac6Var9.i0(360928);
                            ac6Var9.f0(32);
                            return;
                        case 27:
                            ac6 ac6Var10 = new ac6();
                            eVar2.presentFragment(ac6Var10);
                            ac6Var10.i0(360928);
                            ac6Var10.f0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            return;
                        default:
                            ac6 ac6Var11 = new ac6();
                            eVar2.presentFragment(ac6Var11);
                            ac6Var11.i0(360928);
                            ac6Var11.f0(128);
                            return;
                    }
                }
            });
        } else {
            fx8Var22 = null;
        }
        fx8 fx8Var134 = new fx8(900, rf6.L0(2131746599), null, 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var134.h = "tg://settings/power-saving";
        fx8 fx8Var135 = new fx8(901, rf6.L0(2131748486), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var135.h = "tg://settings/power-saving/stickers";
        fx8 fx8Var136 = new fx8(902, rf6.L0(2131748498), null, rf6.L0(2131746599), rf6.L0(2131748486), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var137 = new fx8(903, rf6.L0(2131748500), null, rf6.L0(2131746599), rf6.L0(2131748486), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var138 = new fx8(904, rf6.L0(2131748491), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var138.h = "tg://settings/power-saving/emoji";
        fx8 fx8Var139 = new fx8(905, rf6.L0(2131748498), null, rf6.L0(2131746599), rf6.L0(2131748491), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var140 = new fx8(906, rf6.L0(2131748497), null, rf6.L0(2131746599), rf6.L0(2131748491), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var141 = new fx8(907, rf6.L0(2131748500), null, rf6.L0(2131746599), rf6.L0(2131748491), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var142 = new fx8(908, rf6.L0(2131748492), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var142.h = "tg://settings/power-saving/effects";
        fx8 fx8Var143 = new fx8(909, rf6.L0(2131748495), null, rf6.L0(2131746599), rf6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8Var143.h = "tg://settings/power-saving/background";
        fx8 fx8Var144 = new fx8(910, rf6.L0(2131748483), null, rf6.L0(2131746599), rf6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        fx8 fx8Var145 = new fx8(911, rf6.L0(2131748487), null, rf6.L0(2131746599), rf6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gq8 gq8Var = new gq8(eVar2, 0, false);
                        gq8Var.A0();
                        eVar2.showDialog(gq8Var);
                        return;
                    case 1:
                        gq8 gq8Var2 = new gq8(eVar2, 11, false);
                        gq8Var2.A0();
                        eVar2.showDialog(gq8Var2);
                        return;
                    case 2:
                        gq8 gq8Var3 = new gq8(eVar2, 1, false);
                        gq8Var3.A0();
                        eVar2.showDialog(gq8Var3);
                        return;
                    case 3:
                        gq8 gq8Var4 = new gq8(eVar2, 2, false);
                        gq8Var4.A0();
                        eVar2.showDialog(gq8Var4);
                        return;
                    case 4:
                        gq8 gq8Var5 = new gq8(eVar2, 8, false);
                        gq8Var5.A0();
                        eVar2.showDialog(gq8Var5);
                        return;
                    case 5:
                        gq8 gq8Var6 = new gq8(eVar2, 3, false);
                        gq8Var6.A0();
                        eVar2.showDialog(gq8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        gq8 gq8Var7 = new gq8(eVar2, 4, false);
                        gq8Var7.A0();
                        eVar2.showDialog(gq8Var7);
                        return;
                    case 8:
                        gq8 gq8Var8 = new gq8(eVar2, 5, false);
                        gq8Var8.A0();
                        eVar2.showDialog(gq8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        gq8 gq8Var9 = new gq8(eVar2, 9, false);
                        gq8Var9.A0();
                        eVar2.showDialog(gq8Var9);
                        return;
                    case 11:
                        gq8 gq8Var10 = new gq8(eVar2, 6, false);
                        gq8Var10.A0();
                        eVar2.showDialog(gq8Var10);
                        return;
                    case 12:
                        gq8 gq8Var11 = new gq8(eVar2, 7, false);
                        gq8Var11.A0();
                        eVar2.showDialog(gq8Var11);
                        return;
                    case 13:
                        gq8 gq8Var12 = new gq8(eVar2, 10, false);
                        gq8Var12.A0();
                        eVar2.showDialog(gq8Var12);
                        return;
                    case 14:
                        gq8 gq8Var13 = new gq8(eVar2, 12, false);
                        gq8Var13.A0();
                        eVar2.showDialog(gq8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ac6());
                        return;
                    case 16:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.f0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        return;
                    case 18:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(3);
                        ac6Var2.f0(1);
                        return;
                    case 19:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.i0(3);
                        ac6Var3.f0(2);
                        return;
                    case 20:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.i0(28700);
                        ac6Var5.f0(16388);
                        return;
                    case 23:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        ac6Var6.i0(28700);
                        ac6Var6.f0(8200);
                        return;
                    case 24:
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(28700);
                        ac6Var7.f0(4112);
                        return;
                    case 25:
                        ac6 ac6Var8 = new ac6();
                        eVar2.presentFragment(ac6Var8);
                        ac6Var8.f0(360928);
                        return;
                    case 26:
                        ac6 ac6Var9 = new ac6();
                        eVar2.presentFragment(ac6Var9);
                        ac6Var9.i0(360928);
                        ac6Var9.f0(32);
                        return;
                    case 27:
                        ac6 ac6Var10 = new ac6();
                        eVar2.presentFragment(ac6Var10);
                        ac6Var10.i0(360928);
                        ac6Var10.f0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        return;
                    default:
                        ac6 ac6Var11 = new ac6();
                        eVar2.presentFragment(ac6Var11);
                        ac6Var11.i0(360928);
                        ac6Var11.f0(128);
                        return;
                }
            }
        });
        if (oia.e()) {
            fx8Var23 = new fx8(326, rf6.L0(2131748494), null, rf6.L0(2131746599), rf6.L0(2131748492), 2131232033, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.i0(360928);
                            ac6Var.f0(256);
                            return;
                        case 1:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(360928);
                            ac6Var2.f0(32768);
                            return;
                        case 2:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.f0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(1024);
                            return;
                        case 5:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.f0(2048);
                            return;
                        case 6:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            while (true) {
                                ArrayList arrayList = ac6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ub6) arrayList.get(i3)).f) {
                                        ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                            ute uteVar = new ute();
                            uteVar.n = (byte) 4;
                            uteVar.k0();
                            eVar2.presentFragment(uteVar);
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(sk.R(eVar2, null));
                            return;
                        case 12:
                            j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                            return;
                        case 13:
                            j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(3);
                            ac6Var7.f0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            xs8 xs8Var = new xs8();
                            xs8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(xs8Var);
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
            fx8Var23 = null;
        }
        fx8 fx8Var146 = new fx8(912, rf6.L0(2131748488), null, rf6.L0(2131746599), rf6.L0(2131748492), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8 fx8Var147 = new fx8(913, rf6.L0(2131748493), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var147.h = "tg://settings/power-saving/call-animations";
        fx8 fx8Var148 = new fx8(214, rf6.L0(2131748496), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var148.h = "tg://settings/power-saving/videos";
        fx8 fx8Var149 = new fx8(213, rf6.L0(2131748499), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var149.h = "tg://settings/power-saving/gifs";
        fx8 fx8Var150 = new fx8(914, rf6.L0(2131748482), rf6.L0(2131746599), 2131232033, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var150.h = "tg://settings/power-saving/transitions";
        fx8 fx8Var151 = new fx8(400, rf6.L0(2131748696), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var151.h = "tg://settings/language";
        fx8 fx8Var152 = new fx8(405, rf6.L0(2131744850), rf6.L0(2131748696), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var152.h = "tg://settings/language/show-button";
        if (gg7.w1(currentAccount).o4.w()) {
            fx8 fx8Var153 = new fx8(406, rf6.L0(2131751281), rf6.L0(2131748696), 2131232044, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ac6 ac6Var = new ac6();
                            eVar2.presentFragment(ac6Var);
                            ac6Var.i0(360928);
                            ac6Var.f0(256);
                            return;
                        case 1:
                            ac6 ac6Var2 = new ac6();
                            eVar2.presentFragment(ac6Var2);
                            ac6Var2.i0(360928);
                            ac6Var2.f0(32768);
                            return;
                        case 2:
                            ac6 ac6Var3 = new ac6();
                            eVar2.presentFragment(ac6Var3);
                            ac6Var3.f0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ac6 ac6Var4 = new ac6();
                            eVar2.presentFragment(ac6Var4);
                            ac6Var4.f0(1024);
                            return;
                        case 5:
                            ac6 ac6Var5 = new ac6();
                            eVar2.presentFragment(ac6Var5);
                            ac6Var5.f0(2048);
                            return;
                        case 6:
                            ac6 ac6Var6 = new ac6();
                            eVar2.presentFragment(ac6Var6);
                            while (true) {
                                ArrayList arrayList = ac6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ub6) arrayList.get(i3)).f) {
                                        ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                            ute uteVar = new ute();
                            uteVar.n = (byte) 4;
                            uteVar.k0();
                            eVar2.presentFragment(uteVar);
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 11:
                            eVar2.showDialog(sk.R(eVar2, null));
                            return;
                        case 12:
                            j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                            return;
                        case 13:
                            j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                            ac6 ac6Var7 = new ac6();
                            eVar2.presentFragment(ac6Var7);
                            ac6Var7.i0(3);
                            ac6Var7.f0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            xs8 xs8Var = new xs8();
                            xs8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(xs8Var);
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
            fx8Var153.h = "tg://settings/language/do-not-translate";
            fx8Var44 = fx8Var153;
        }
        fx8 fx8Var154 = new fx8(402, rf6.L0(2131753939), rf6.L0(2131745002), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var154.h = "tg://settings/ask-question";
        fx8 fx8Var155 = new fx8(403, rf6.L0(2131743655), rf6.L0(2131745002), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var155.h = "tg://settings/faq";
        fx8 fx8Var156 = new fx8(404, rf6.L0(2131746316), rf6.L0(2131745002), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ac6 ac6Var = new ac6();
                        eVar2.presentFragment(ac6Var);
                        ac6Var.i0(360928);
                        ac6Var.f0(256);
                        return;
                    case 1:
                        ac6 ac6Var2 = new ac6();
                        eVar2.presentFragment(ac6Var2);
                        ac6Var2.i0(360928);
                        ac6Var2.f0(32768);
                        return;
                    case 2:
                        ac6 ac6Var3 = new ac6();
                        eVar2.presentFragment(ac6Var3);
                        ac6Var3.f0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ac6 ac6Var4 = new ac6();
                        eVar2.presentFragment(ac6Var4);
                        ac6Var4.f0(1024);
                        return;
                    case 5:
                        ac6 ac6Var5 = new ac6();
                        eVar2.presentFragment(ac6Var5);
                        ac6Var5.f0(2048);
                        return;
                    case 6:
                        ac6 ac6Var6 = new ac6();
                        eVar2.presentFragment(ac6Var6);
                        while (true) {
                            ArrayList arrayList = ac6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ub6) arrayList.get(i3)).f) {
                                    ac6Var6.b.k1(new qi(ac6Var6, i3, (byte) 11));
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
                        ute uteVar = new ute();
                        uteVar.n = (byte) 4;
                        uteVar.k0();
                        eVar2.presentFragment(uteVar);
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        return;
                    case 12:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131743653, null));
                        return;
                    case 13:
                        j4h.u(eVar2.getParentActivity(), rf6.M0(2131746314, null));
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
                        ac6 ac6Var7 = new ac6();
                        eVar2.presentFragment(ac6Var7);
                        ac6Var7.i0(3);
                        ac6Var7.f0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        xs8 xs8Var = new xs8();
                        xs8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xs8Var);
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
        fx8Var156.h = "tg://settings/privacy-policy";
        return new fx8[]{fx8Var24, fx8Var25, fx8Var26, fx8Var27, fx8Var28, fx8Var29, fx8Var30, fx8Var31, fx8Var32, fx8Var33, fx8Var34, fx8Var35, fx8Var36, fx8Var37, fx8Var38, fx8Var39, fx8Var40, fx8Var, fx8Var42, fx8Var43, fx8Var2, fx8Var45, fx8Var46, fx8Var47, fx8Var48, fx8Var49, fx8Var50, fx8Var51, fx8Var52, fx8Var53, fx8Var3, fx8Var4, fx8Var55, fx8Var56, fx8Var57, fx8Var58, fx8Var59, fx8Var60, fx8Var61, fx8Var62, fx8Var63, fx8Var64, fx8Var65, fx8Var66, fx8Var67, fx8Var68, fx8Var69, fx8Var70, fx8Var71, fx8Var72, fx8Var73, fx8Var74, fx8Var75, fx8Var76, fx8Var77, fx8Var78, fx8Var79, fx8Var80, fx8Var81, fx8Var82, fx8Var83, fx8Var84, fx8Var85, fx8Var86, fx8Var87, fx8Var88, fx8Var89, fx8Var90, fx8Var91, fx8Var92, fx8Var93, fx8Var94, fx8Var95, fx8Var96, fx8Var97, fx8Var98, fx8Var99, fx8Var100, fx8Var101, fx8Var102, fx8Var103, fx8Var104, fx8Var105, fx8Var106, fx8Var107, fx8Var108, fx8Var109, fx8Var110, fx8Var111, fx8Var112, fx8Var113, fx8Var114, fx8Var115, fx8Var116, fx8Var117, fx8Var118, fx8Var119, fx8Var120, fx8Var121, fx8Var122, fx8Var123, fx8Var6, fx8Var125, fx8Var7, fx8Var127, fx8Var8, fx8Var129, fx8Var130, fx8Var131, fx8Var132, fx8Var5, fx8Var9, fx8Var10, fx8Var11, fx8Var12, fx8Var13, fx8Var14, fx8Var15, fx8Var16, fx8Var17, fx8Var18, fx8Var19, fx8Var20, fx8Var21, fx8Var22, fx8Var134, fx8Var135, fx8Var136, fx8Var137, fx8Var138, fx8Var139, fx8Var140, fx8Var141, fx8Var142, fx8Var143, fx8Var144, fx8Var145, fx8Var23, fx8Var146, fx8Var147, fx8Var148, fx8Var149, fx8Var150, fx8Var151, fx8Var152, fx8Var44, fx8Var154, fx8Var155, fx8Var156};
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f == 0) {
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
            of4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof fx8) {
                ((fx8) obj2).g = i;
            } else if (obj2 instanceof tf7) {
                ((tf7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        gg7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        tcd tcdVar = gg7.w1(i).o2;
        this.I = tcdVar;
        if (tcdVar != null) {
            this.d.addAll(gg7.w1(i).n2);
        }
        if (this.I == null && !this.J) {
            this.J = true;
            ?? tLMethod = new TLMethod();
            tLMethod.url = rf6.M0(2131743653, null);
            tLMethod.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zg5(this, (byte) 20));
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
                    ((ProfileActivity) eVar).S.b.getImageReceiver().u0(false);
                    ((ProfileActivity) this.e).S.d.setText(rf6.M0(2131745000, null));
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            f();
            return;
        }
        tq3 tq3Var = Utilities.g;
        as8 as8Var = new as8(this, str, (byte) 23);
        this.y = as8Var;
        tq3Var.c(as8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        fx8 fx8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            fx8[] fx8VarArr = this.c;
            if (i >= fx8VarArr.length) {
                break;
            }
            fx8 fx8Var2 = fx8VarArr[i];
            if (fx8Var2 != null) {
                hashMap.put(Integer.valueOf(fx8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = gg7.g1().getStringSet("settingsSearchRecent2", null);
        ArrayList arrayList = this.w;
        if (stringSet != null) {
            for (String str : stringSet) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(str));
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
                        tf7 tf7Var = new tf7(readString, strArr, serializedData.readString(false));
                        tf7Var.d = readInt32;
                        arrayList.add(tf7Var);
                    } else if (readInt322 == 1 && (fx8Var = (fx8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, fx8Var.f)) {
                        fx8Var.g = readInt32;
                        arrayList.add(fx8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new eh7(this, (byte) 16));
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
    public final void t(rc9 rc9Var, int i) {
        int i2;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        fx8 fx8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((xi5) view).setText(rf6.M0(2131744992, null));
                    return;
                }
                return;
            }
            ((qa5) view).setText(rf6.M0(2131745005, null));
            return;
        }
        ufa ufaVar = (ufa) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                fx8 fx8Var2 = (fx8) arrayList.get(i);
                if (i > 0) {
                    fx8Var = (fx8) this.r.get(i - 1);
                }
                if (fx8Var != null && fx8Var.e == fx8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = fx8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = fx8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                ufaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int l = os2.l(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + l);
            String[] strArr2 = ((tf7) this.s.get(l)).b;
            if (l < this.r.size() - 1) {
                z2 = true;
            }
            ufaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof fx8) {
                fx8 fx8Var3 = (fx8) obj;
                String str = fx8Var3.a;
                String[] strArr3 = fx8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                ufaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof tf7) {
                tf7 tf7Var = (tf7) obj;
                String str2 = tf7Var.a;
                String[] strArr4 = tf7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                ufaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int l2 = os2.l(1, i, arrayList2);
        tf7 tf7Var2 = (tf7) this.d.get(l2);
        String str3 = tf7Var2.a;
        String[] strArr5 = tf7Var2.b;
        if (l2 < arrayList2.size() - 1) {
            z2 = true;
        }
        ufaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View ufaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                ufaVar = new xi5(context, 16);
            } else {
                ufaVar = new qa5(context, null);
            }
        } else {
            ufaVar = new ufa(context);
        }
        ufaVar.setLayoutParams(new dc9(-1, -2));
        return new rc9(ufaVar);
    }
}
