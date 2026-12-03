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
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public class ox8 extends kc9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public nx8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public ms8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public ox8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (yg7.s1(i).L3() && !xgc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && yg7.s1(i).E0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static nx8[] H(final e eVar) {
        nx8 nx8Var;
        nx8 nx8Var2;
        nx8 nx8Var3;
        nx8 nx8Var4;
        nx8 nx8Var5;
        nx8 nx8Var6;
        nx8 nx8Var7;
        nx8 nx8Var8;
        nx8 nx8Var9;
        nx8 nx8Var10;
        nx8 nx8Var11;
        nx8 nx8Var12;
        nx8 nx8Var13;
        nx8 nx8Var14;
        nx8 nx8Var15;
        nx8 nx8Var16;
        nx8 nx8Var17;
        nx8 nx8Var18;
        nx8 nx8Var19;
        nx8 nx8Var20;
        nx8 nx8Var21;
        nx8 nx8Var22;
        nx8 nx8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        nx8 nx8Var24 = new nx8(500, of6.L0(2131751221), 0, new ms8(eVar, eVar.getResourceProvider(), (byte) 18));
        nx8 nx8Var25 = new nx8(501, of6.L0(2131752510), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var25.h = "tg://settings/edit/change-number";
        nx8 nx8Var26 = new nx8(502, of6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var26.h = "tg://settings/edit/add-account";
        nx8 nx8Var27 = new nx8(1, of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var27.h = "tg://settings/notifications";
        nx8 nx8Var28 = new nx8(2, of6.L0(2131747592), of6.L0(2131747636), 2131232270, new mx8(eVar, (byte) 3));
        nx8Var28.h = "tg://settings/notifications/private-chats";
        nx8 nx8Var29 = new nx8(3, of6.L0(2131747621), of6.L0(2131747636), 2131232270, new mx8(eVar, (byte) 15));
        nx8Var29.h = "tg://settings/notifications/groups";
        nx8 nx8Var30 = new nx8(4, of6.L0(2131747635), of6.L0(2131747636), 2131232270, new ax1(eVar, (byte) 11));
        nx8Var30.h = "tg://settings/notifications/channels";
        nx8 nx8Var31 = new nx8(5, of6.L0(2131742917), "callsSectionRow", of6.L0(2131747636), 2131232270, new ax1(eVar, (byte) 23));
        nx8 nx8Var32 = new nx8(6, of6.L0(2131753718), "badgeNumberSection", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var33 = new nx8(7, of6.L0(2131748965), "inappSectionRow", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var34 = new nx8(8, of6.L0(2131751747), "contactJoinedRow", of6.L0(2131747636), 2131232270, new ax1(eVar, (byte) 27));
        nx8Var34.h = "tg://settings/notifications/new-contacts";
        nx8 nx8Var35 = new nx8(9, of6.L0(2131746942), "pinnedMessageRow", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var35.h = "tg://settings/notifications/pinned-messages";
        nx8 nx8Var36 = new nx8(10, of6.L0(2131745826), "resetNotificationsRow", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var36.h = "tg://settings/notifications/reset";
        nx8 nx8Var37 = new nx8(11, of6.L0(2131747590), "notificationsServiceRow", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var38 = new nx8(12, of6.L0(2131747589), "notificationsServiceConnectionRow", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var39 = new nx8(13, of6.L0(2131745989), "repeatRow", of6.L0(2131747636), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var40 = new nx8(100, of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var40.h = "tg://settings/privacy";
        nx8 nx8Var41 = new nx8(109, of6.L0(2131743579), of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var41.h = "tg://settings/privacy/2sv";
        nx8 nx8Var42 = new nx8(124, of6.L0(2131753835), of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (xgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new t70());
                            return;
                        }
                        return;
                    default:
                        if (!xgc.h(i).p()) {
                            b41 b0 = b41.b0(eVar2);
                            b0.getClass();
                            a31 a31Var = new a31(b0.X(), null);
                            a31Var.h(2131624344, new String[0]);
                            String M0 = of6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new y31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            a31Var.b.setText(spannableStringBuilder);
                            a31Var.b.setSingleLine(false);
                            a31Var.b.setMaxLines(2);
                            b0.b(a31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        nx8Var42.h = "tg://settings/privacy/auto-delete";
        nx8 nx8Var43 = new nx8(108, of6.L0(2131747371), of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var43.h = "tg://settings/privacy/passcode";
        nx8 nx8Var44 = null;
        if (lka.h1) {
            nx8Var = nx8Var41;
            nx8Var2 = new nx8(125, of6.L0(2131751159), "emailLoginRow", of6.L0(2131746487), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            return;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            return;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            return;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            return;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            return;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            return;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            return;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            return;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            return;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((hc6) arrayList.get(i)).f) {
                                        nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            return;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            return;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
            nx8Var2.h = "tg://settings/privacy/login-email";
        } else {
            nx8Var = nx8Var41;
            nx8Var2 = null;
        }
        nx8 nx8Var45 = new nx8(101, of6.L0(2131753666), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var45.h = "tg://settings/privacy/blocked";
        nx8 nx8Var46 = new nx8(110, of6.L0(2131745266), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var46.h = "tg://settings/devices";
        nx8 nx8Var47 = new nx8(105, of6.L0(2131746506), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var47.h = "tg://settings/privacy/phone-number/";
        nx8 nx8Var48 = new nx8(102, of6.L0(2131746531), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var48.h = "tg://settings/privacy/last-seen";
        nx8 nx8Var49 = new nx8(103, of6.L0(2131746493), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var49.h = "tg://settings/privacy/profile-photos";
        nx8 nx8Var50 = new nx8(104, of6.L0(2131746553), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var50.h = "tg://settings/privacy/forwards";
        nx8 nx8Var51 = new nx8(122, of6.L0(2131746516), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var51.h = "tg://settings/privacy/calls/p2p";
        nx8 nx8Var52 = new nx8(106, of6.L0(2131752569), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var52.h = "tg://settings/privacy/calls";
        nx8 nx8Var53 = new nx8(107, of6.L0(2131746533), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var53.h = "tg://settings/privacy/invites";
        nx8 nx8Var54 = new nx8(123, of6.L0(2131746474), of6.L0(2131746487), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (xgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new t70());
                            return;
                        }
                        return;
                    default:
                        if (!xgc.h(i).p()) {
                            b41 b0 = b41.b0(eVar2);
                            b0.getClass();
                            a31 a31Var = new a31(b0.X(), null);
                            a31Var.h(2131624344, new String[0]);
                            String M0 = of6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new y31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            a31Var.b.setText(spannableStringBuilder);
                            a31Var.b.setSingleLine(false);
                            a31Var.b.setMaxLines(2);
                            b0.b(a31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        nx8Var54.h = "tg://settings/privacy/voice";
        if (yg7.s1(currentAccount).l4.V0.f()) {
            nx8Var3 = nx8Var54;
            nx8Var4 = new nx8(121, of6.L0(2131754156), "newChatsRow", of6.L0(2131746487), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (xgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
            nx8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            nx8Var3 = nx8Var54;
            nx8Var4 = null;
        }
        nx8 nx8Var55 = new nx8(112, of6.L0(2131751553), "deleteAccountRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var55.h = "tg://settings/privacy/self-destruct";
        nx8 nx8Var56 = new nx8(113, of6.L0(2131746513), "paymentsClearRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        nx8 nx8Var57 = new nx8(114, of6.L0(2131742455), of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var57.h = "tg://settings/privacy/active-websites";
        nx8 nx8Var58 = new nx8(115, of6.L0(2131743935), "contactsDeleteRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        nx8 nx8Var59 = new nx8(116, of6.L0(2131743937), "contactsSyncRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        nx8 nx8Var60 = new nx8(117, of6.L0(2131744051), "contactsSuggestRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        nx8 nx8Var61 = new nx8(118, of6.L0(2131748432), "secretMapRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        nx8 nx8Var62 = new nx8(119, of6.L0(2131745399), "secretWebpageRow", of6.L0(2131746487), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        nx8 nx8Var63 = new nx8(120, of6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var63.h = "tg://settings/devices";
        nx8 nx8Var64 = new nx8(121, of6.L0(2131743847), "terminateAllSessionsRow", of6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var64.h = "tg://settings/devices/terminate-sessions";
        nx8 nx8Var65 = new nx8(122, of6.L0(2131748660), of6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var65.h = "tg://settings/devices/link-desktop";
        nx8 nx8Var66 = new nx8(200, of6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var66.h = "tg://settings/privacy/data-settings";
        nx8 nx8Var67 = new nx8(201, of6.L0(2131751633), "usageSectionRow", of6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8 nx8Var68 = new nx8(202, of6.L0(2131744459), of6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var68.h = "tg://settings/data/storage";
        nx8 nx8Var69 = new nx8(203, of6.L0(2131748806), "keepMediaRow", of6.L0(2131751634), of6.L0(2131744459), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (xgc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8 nx8Var70 = new nx8(204, of6.L0(2131752032), "cacheRow", of6.L0(2131751634), of6.L0(2131744459), 2131232030, new mx8(eVar, (byte) 0));
        nx8 nx8Var71 = new nx8(205, of6.L0(2131748517), "databaseRow", of6.L0(2131751634), of6.L0(2131744459), 2131232030, new mx8(eVar, (byte) 1));
        nx8 nx8Var72 = new nx8(206, of6.L0(2131748041), of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 2));
        nx8Var72.h = "tg://settings/data/usage";
        nx8 nx8Var73 = new nx8(207, of6.L0(2131753752), "mediaDownloadSectionRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 4));
        nx8 nx8Var74 = new nx8(208, of6.L0(2131742428), of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 5));
        nx8 nx8Var75 = new nx8(209, of6.L0(2131742430), of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 6));
        nx8 nx8Var76 = new nx8(210, of6.L0(2131742429), of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 7));
        nx8 nx8Var77 = new nx8(211, of6.L0(2131745825), "resetDownloadRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 8));
        nx8Var77.h = "tg://settings/data/auto-download/reset";
        nx8 nx8Var78 = new nx8(215, of6.L0(2131744077), "streamSectionRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 9));
        nx8 nx8Var79 = new nx8(216, of6.L0(2131751101), "enableStreamRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 11));
        nx8 nx8Var80 = new nx8(217, of6.L0(2131752569), "callsSectionRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 12));
        nx8 nx8Var81 = new nx8(218, of6.L0(2131742867), "useLessDataForCallsRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 13));
        nx8Var81.h = "tg://settings/data/use-less-data";
        nx8 nx8Var82 = new nx8(219, of6.L0(2131742896), "quickRepliesRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 14));
        nx8 nx8Var83 = new nx8(220, of6.L0(2131746315), of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 16));
        nx8Var83.h = "tg://settings/data/proxy";
        nx8 nx8Var84 = new nx8(111, of6.L0(2131746557), "clearDraftsRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 17));
        nx8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        nx8 nx8Var85 = new nx8(222, of6.L0(2131745644), "saveToGallerySectionRow", of6.L0(2131751634), 2131232030, new mx8(eVar, (byte) 18));
        nx8 nx8Var86 = new nx8(223, of6.L0(2131745634), "saveToGalleryPeerRow", of6.L0(2131751634), of6.L0(2131745644), 2131232030, new mx8(eVar, (byte) 19));
        nx8Var86.h = "tg://settings/data/save-to-photos/chats";
        nx8 nx8Var87 = new nx8(224, of6.L0(2131745641), "saveToGalleryGroupsRow", of6.L0(2131751634), of6.L0(2131745644), 2131232030, new mx8(eVar, (byte) 20));
        nx8Var87.h = "tg://settings/data/save-to-photos/groups";
        nx8 nx8Var88 = new nx8(225, of6.L0(2131745643), "saveToGalleryChannelsRow", of6.L0(2131751634), of6.L0(2131745644), 2131232030, new ax1(eVar, (byte) 6));
        nx8Var88.h = "tg://settings/data/save-to-photos/channels";
        nx8 nx8Var89 = new nx8(300, of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 7));
        nx8Var89.h = "tg://settings/appearance/themes";
        nx8 nx8Var90 = new nx8(301, of6.L0(2131743830), "textSizeHeaderRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 8));
        nx8Var90.h = "tg://settings/appearance/text-size";
        nx8 nx8Var91 = new nx8(302, of6.L0(2131752523), of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 9));
        nx8Var91.h = "tg://settings/appearance/wallpapers";
        nx8 nx8Var92 = new nx8(303, of6.L0(2131745253), null, of6.L0(2131752167), of6.L0(2131752201), 2131232032, new ax1(eVar, (byte) 10));
        nx8 nx8Var93 = new nx8(304, of6.L0(2131745822), "resetRow", of6.L0(2131752167), of6.L0(2131752201), 2131232032, new ax1(eVar, (byte) 12));
        nx8 nx8Var94 = new nx8(306, of6.L0(2131751968), "themeHeaderRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 13));
        nx8 nx8Var95 = new nx8(319, of6.L0(2131752851), null, of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 14));
        nx8 nx8Var96 = new nx8(320, of6.L0(2131751669), "createNewThemeRow", of6.L0(2131752167), of6.L0(2131752851), 2131232032, new ax1(eVar, (byte) 15));
        nx8Var96.h = "tg://settings/appearance/themes/create";
        nx8 nx8Var97 = new nx8(321, of6.L0(2131752813), "bubbleRadiusHeaderRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 17));
        nx8Var97.h = "tg://settings/appearance/message-corners";
        nx8 nx8Var98 = new nx8(322, of6.L0(2131752182), "chatListHeaderRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 18));
        nx8 nx8Var99 = new nx8(323, of6.L0(2131752179), "swipeGestureHeaderRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 19));
        nx8 nx8Var100 = new nx8(324, of6.L0(2131754225), "appIconHeaderRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 20));
        nx8Var100.h = "tg://settings/appearance/app-icon";
        nx8 nx8Var101 = new nx8(305, of6.L0(2131753769), of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 21));
        nx8 nx8Var102 = new nx8(328, of6.L0(2131747967), "nextMediaTapRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 22));
        nx8Var102.h = "tg://settings/appearance/tap-for-next-media";
        nx8 nx8Var103 = new nx8(327, of6.L0(2131746141), "raiseToListenRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 24));
        nx8Var103.h = "tg://settings/data/raise-to-listen";
        nx8 nx8Var104 = new nx8(310, of6.L0(2131746139), "raiseToSpeakRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 25));
        nx8Var104.h = "tg://settings/data/raise-to-speak";
        nx8 nx8Var105 = new nx8(326, of6.L0(2131747146), "pauseOnMediaRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 26));
        nx8Var105.h = "tg://settings/data/pause-music";
        nx8 nx8Var106 = new nx8(325, of6.L0(2131748182), "bluetoothScoRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 28));
        nx8 nx8Var107 = new nx8(308, of6.L0(2131751395), "directShareRow", of6.L0(2131752167), 2131232032, new ax1(eVar, (byte) 29));
        nx8 nx8Var108 = new nx8(311, of6.L0(2131745347), "sendByEnterRow", of6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var109 = new nx8(318, of6.L0(2131751324), "distanceRow", of6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var110 = new nx8(600, of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var110.h = "tg://settings/appearance/stickers-and-emoji";
        nx8 nx8Var111 = new nx8(601, of6.L0(2131744041), "suggestRow", of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var112 = new nx8(602, of6.L0(2131750790), "featuredStickersHeaderRow", of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var113 = new nx8(603, of6.L0(2131748422), null, of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var114 = new nx8(604, of6.L0(2131754113), null, of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var114.h = "tg://settings/appearance/stickers-and-emoji/archived";
        nx8 nx8Var115 = new nx8(605, of6.L0(2131754118), null, of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var116 = new nx8(606, of6.L0(2131748777), "largeEmojiRow", of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        nx8 nx8Var117 = new nx8(607, of6.L0(2131748465), null, of6.L0(2131746782), of6.L0(2131748593), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var118 = new nx8(608, of6.L0(2131751153), null, of6.L0(2131744500), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        nx8 nx8Var119 = new nx8(609, of6.L0(2131744055), "suggestAnimatedEmojiRow", of6.L0(2131744500), of6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var119.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        nx8 nx8Var120 = new nx8(610, of6.L0(2131750792), "featuredStickersHeaderRow", of6.L0(2131744500), of6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var121 = new nx8(611, of6.L0(2131751307), null, of6.L0(2131744500), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var121.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        nx8 nx8Var122 = new nx8(700, of6.L0(2131750648), null, 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var122.h = "tg://settings/folders";
        nx8 nx8Var123 = new nx8(701, of6.L0(2131751673), "createFilterRow", of6.L0(2131750648), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var123.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            nx8Var5 = nx8Var123;
            nx8Var6 = nx8Var114;
            nx8Var7 = nx8Var116;
            nx8Var8 = nx8Var118;
            nx8Var9 = new nx8(800, of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            return;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            return;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            return;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            return;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            return;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            return;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            return;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            return;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            return;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((hc6) arrayList.get(i)).f) {
                                        nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            return;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            return;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            nx8Var5 = nx8Var123;
            nx8Var6 = nx8Var114;
            nx8Var7 = nx8Var116;
            nx8Var8 = nx8Var118;
            nx8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            nx8Var10 = new nx8(801, of6.L0(2131746714), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            return;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            return;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            return;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            return;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            return;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            return;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            return;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            return;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            return;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((hc6) arrayList.get(i)).f) {
                                        nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            return;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            return;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            nx8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            nx8Var11 = new nx8(802, of6.L0(2131746723), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            return;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            return;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            return;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            return;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            return;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            return;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            return;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            return;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            return;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((hc6) arrayList.get(i)).f) {
                                        nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            return;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            return;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            nx8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            nx8Var12 = new nx8(803, of6.L0(2131746680), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (xgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
        } else {
            nx8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            nx8Var13 = new nx8(804, of6.L0(2131746728), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (xgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
        } else {
            nx8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            nx8Var14 = new nx8(805, of6.L0(2131746678), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (xgc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
        } else {
            nx8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            nx8Var15 = new nx8(806, of6.L0(2131746708), of6.L0(2131743870), 2131232370, new mx8(eVar, (byte) 10));
        } else {
            nx8Var15 = null;
        }
        if (F(currentAccount, 4)) {
            nx8Var16 = new nx8(807, of6.L0(2131746699), of6.L0(2131743870), 2131232370, new mx8(eVar, (byte) 21));
        } else {
            nx8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            nx8Var17 = new nx8(808, of6.L0(2131746692), of6.L0(2131743870), 2131232370, new ax1(eVar, (byte) 16));
        } else {
            nx8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            nx8Var18 = new nx8(809, of6.L0(2131746741), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new v99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            return;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            return;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            return;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            return;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            nx8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            nx8Var19 = new nx8(810, of6.L0(2131746703), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new v99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            return;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            return;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            return;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            return;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            nx8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            nx8Var20 = new nx8(811, of6.L0(2131746738), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new v99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            return;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            return;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            return;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            return;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            nx8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            nx8Var21 = new nx8(812, of6.L0(2131746736), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new v99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            return;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            return;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            return;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            return;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            nx8Var21 = null;
        }
        if (F(currentAccount, 12)) {
            nx8Var22 = new nx8(813, of6.L0(2131746720), of6.L0(2131743870), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            return;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            return;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 15:
                            eVar2.presentFragment(new v99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            return;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            return;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            return;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            return;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            nx8Var22 = null;
        }
        nx8 nx8Var124 = new nx8(900, of6.L0(2131746782), null, 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var124.h = "tg://settings/power-saving";
        nx8 nx8Var125 = new nx8(901, of6.L0(2131748593), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var125.h = "tg://settings/power-saving/stickers";
        nx8 nx8Var126 = new nx8(902, of6.L0(2131748605), null, of6.L0(2131746782), of6.L0(2131748593), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var127 = new nx8(903, of6.L0(2131748607), null, of6.L0(2131746782), of6.L0(2131748593), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var128 = new nx8(904, of6.L0(2131748598), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8Var128.h = "tg://settings/power-saving/emoji";
        nx8 nx8Var129 = new nx8(905, of6.L0(2131748605), null, of6.L0(2131746782), of6.L0(2131748598), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        return;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        return;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 15:
                        eVar2.presentFragment(new v99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        return;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        return;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        return;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        return;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        return;
                }
            }
        });
        nx8 nx8Var130 = new nx8(906, of6.L0(2131748604), null, of6.L0(2131746782), of6.L0(2131748598), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var131 = new nx8(907, of6.L0(2131748607), null, of6.L0(2131746782), of6.L0(2131748598), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var132 = new nx8(908, of6.L0(2131748599), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var132.h = "tg://settings/power-saving/effects";
        nx8 nx8Var133 = new nx8(909, of6.L0(2131748602), null, of6.L0(2131746782), of6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var133.h = "tg://settings/power-saving/background";
        nx8 nx8Var134 = new nx8(910, of6.L0(2131748590), null, of6.L0(2131746782), of6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var135 = new nx8(911, of6.L0(2131748594), null, of6.L0(2131746782), of6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        if (lka.o() >= 1) {
            nx8Var23 = new nx8(326, of6.L0(2131748601), null, of6.L0(2131746782), of6.L0(2131748599), 2131232026, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            return;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            return;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            return;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            return;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            return;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            return;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            return;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            return;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            return;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((hc6) arrayList.get(i)).f) {
                                        nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            return;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            return;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
        } else {
            nx8Var23 = null;
        }
        nx8 nx8Var136 = new nx8(912, of6.L0(2131748595), null, of6.L0(2131746782), of6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8 nx8Var137 = new nx8(913, of6.L0(2131748600), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var137.h = "tg://settings/power-saving/call-animations";
        nx8 nx8Var138 = new nx8(214, of6.L0(2131748603), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var138.h = "tg://settings/power-saving/videos";
        nx8 nx8Var139 = new nx8(213, of6.L0(2131748606), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var139.h = "tg://settings/power-saving/gifs";
        nx8 nx8Var140 = new nx8(914, of6.L0(2131748589), of6.L0(2131746782), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var140.h = "tg://settings/power-saving/transitions";
        nx8 nx8Var141 = new nx8(400, of6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var141.h = "tg://settings/language";
        nx8 nx8Var142 = new nx8(405, of6.L0(2131745042), of6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var142.h = "tg://settings/language/show-button";
        if (yg7.s1(currentAccount).j4.r()) {
            nx8 nx8Var143 = new nx8(406, of6.L0(2131751315), of6.L0(2131748800), 2131232037, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            return;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            return;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            return;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            return;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            return;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            return;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            return;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            return;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            return;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((hc6) arrayList.get(i)).f) {
                                        nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                        return;
                                    }
                                    i++;
                                } else {
                                    return;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            return;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            return;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            return;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            return;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            return;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                    }
                }
            });
            nx8Var143.h = "tg://settings/language/do-not-translate";
            nx8Var44 = nx8Var143;
        }
        nx8 nx8Var144 = new nx8(402, of6.L0(2131753971), of6.L0(2131745194), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var144.h = "tg://settings/ask-question";
        nx8 nx8Var145 = new nx8(403, of6.L0(2131743881), of6.L0(2131745194), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var145.h = "tg://settings/faq";
        nx8 nx8Var146 = new nx8(404, of6.L0(2131746499), of6.L0(2131745194), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        return;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        return;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        return;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        return;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        return;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        return;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        return;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        return;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        return;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i < arrayList.size()) {
                                if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    return;
                                }
                                i++;
                            } else {
                                return;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        return;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        return;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        return;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        return;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        return;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                }
            }
        });
        nx8Var146.h = "tg://settings/privacy-policy";
        return new nx8[]{nx8Var24, nx8Var25, nx8Var26, nx8Var27, nx8Var28, nx8Var29, nx8Var30, nx8Var31, nx8Var32, nx8Var33, nx8Var34, nx8Var35, nx8Var36, nx8Var37, nx8Var38, nx8Var39, nx8Var40, nx8Var, nx8Var42, nx8Var43, nx8Var2, nx8Var45, nx8Var46, nx8Var47, nx8Var48, nx8Var49, nx8Var50, nx8Var51, nx8Var52, nx8Var53, nx8Var3, nx8Var4, nx8Var55, nx8Var56, nx8Var57, nx8Var58, nx8Var59, nx8Var60, nx8Var61, nx8Var62, nx8Var63, nx8Var64, nx8Var65, nx8Var66, nx8Var67, nx8Var68, nx8Var69, nx8Var70, nx8Var71, nx8Var72, nx8Var73, nx8Var74, nx8Var75, nx8Var76, nx8Var77, nx8Var78, nx8Var79, nx8Var80, nx8Var81, nx8Var82, nx8Var83, nx8Var84, nx8Var85, nx8Var86, nx8Var87, nx8Var88, nx8Var89, nx8Var90, nx8Var91, nx8Var92, nx8Var93, nx8Var94, nx8Var95, nx8Var96, nx8Var97, nx8Var98, nx8Var99, nx8Var100, nx8Var101, nx8Var102, nx8Var103, nx8Var104, nx8Var105, nx8Var106, nx8Var107, nx8Var108, nx8Var109, nx8Var110, nx8Var111, nx8Var112, nx8Var113, nx8Var6, nx8Var115, nx8Var7, nx8Var117, nx8Var8, nx8Var119, nx8Var120, nx8Var121, nx8Var122, nx8Var5, nx8Var9, nx8Var10, nx8Var11, nx8Var12, nx8Var13, nx8Var14, nx8Var15, nx8Var16, nx8Var17, nx8Var18, nx8Var19, nx8Var20, nx8Var21, nx8Var22, nx8Var124, nx8Var125, nx8Var126, nx8Var127, nx8Var128, nx8Var129, nx8Var130, nx8Var131, nx8Var132, nx8Var133, nx8Var134, nx8Var135, nx8Var23, nx8Var136, nx8Var137, nx8Var138, nx8Var139, nx8Var140, nx8Var141, nx8Var142, nx8Var44, nx8Var144, nx8Var145, nx8Var146};
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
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
            ig4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof nx8) {
                ((nx8) obj2).g = i;
            } else if (obj2 instanceof lg7) {
                ((lg7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        yg7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = yg7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(yg7.s1(i).i2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = of6.M0(2131743879, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new f55(this, (byte) 22));
        }
    }

    public final void I(String str) {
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
                    ((ProfileActivity) this.e).P.d.setText(of6.M0(2131745192, null));
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
            f();
            return;
        }
        uq3 uq3Var = Utilities.g;
        ms8 ms8Var = new ms8(this, str, (byte) 20);
        this.y = ms8Var;
        uq3Var.d(ms8Var, 300L);
    }

    public final void J() {
        String[] strArr;
        nx8 nx8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            nx8[] nx8VarArr = this.c;
            if (i >= nx8VarArr.length) {
                break;
            }
            nx8 nx8Var2 = nx8VarArr[i];
            if (nx8Var2 != null) {
                hashMap.put(Integer.valueOf(nx8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = yg7.e1().getStringSet("settingsSearchRecent2", null);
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
                        lg7 lg7Var = new lg7(readString, strArr, serializedData.readString(false));
                        lg7Var.d = readInt32;
                        arrayList.add(lg7Var);
                    } else if (readInt322 == 1 && (nx8Var = (nx8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        nx8Var.g = readInt32;
                        arrayList.add(nx8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new oq7(this, (byte) 10));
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
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3 = od9Var.f;
        View view = od9Var.a;
        nx8 nx8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((fj5) view).setText(of6.M0(2131745184, null));
                    return;
                }
                return;
            }
            ((g95) view).setText(of6.M0(2131745197, null));
            return;
        }
        qha qhaVar = (qha) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                nx8 nx8Var2 = (nx8) arrayList.get(i);
                if (i > 0) {
                    nx8Var = (nx8) this.r.get(i - 1);
                }
                if (nx8Var != null && nx8Var.e == nx8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = nx8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = nx8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                qhaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int k = wt2.k(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + k);
            String[] strArr2 = ((lg7) this.s.get(k)).b;
            if (k < this.r.size() - 1) {
                z2 = true;
            }
            qhaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof nx8) {
                nx8 nx8Var3 = (nx8) obj;
                String str = nx8Var3.a;
                String[] strArr3 = nx8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                qhaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof lg7) {
                lg7 lg7Var = (lg7) obj;
                String str2 = lg7Var.a;
                String[] strArr4 = lg7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                qhaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int k2 = wt2.k(1, i, arrayList2);
        lg7 lg7Var2 = (lg7) this.d.get(k2);
        String str3 = lg7Var2.a;
        String[] strArr5 = lg7Var2.b;
        if (k2 < arrayList2.size() - 1) {
            z2 = true;
        }
        qhaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View qhaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                qhaVar = new fj5(context, 16);
            } else {
                qhaVar = new g95(context, null);
            }
        } else {
            qhaVar = new qha(context);
        }
        qhaVar.setLayoutParams(new ad9(-1, -2));
        return new od9(qhaVar);
    }
}
