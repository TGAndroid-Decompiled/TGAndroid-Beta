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
public class uw8 extends pb9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public tw8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public fs8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public uw8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (fg7.s1(i).M3() && !yfc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && fg7.s1(i).E0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static tw8[] H(final e eVar) {
        tw8 tw8Var;
        tw8 tw8Var2;
        tw8 tw8Var3;
        tw8 tw8Var4;
        tw8 tw8Var5;
        tw8 tw8Var6;
        tw8 tw8Var7;
        tw8 tw8Var8;
        tw8 tw8Var9;
        tw8 tw8Var10;
        tw8 tw8Var11;
        tw8 tw8Var12;
        tw8 tw8Var13;
        tw8 tw8Var14;
        tw8 tw8Var15;
        tw8 tw8Var16;
        tw8 tw8Var17;
        tw8 tw8Var18;
        tw8 tw8Var19;
        tw8 tw8Var20;
        tw8 tw8Var21;
        tw8 tw8Var22;
        tw8 tw8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        tw8 tw8Var24 = new tw8(500, ue6.L0(2131751221), 0, new fs8(eVar, eVar.getResourceProvider(), (byte) 17));
        tw8 tw8Var25 = new tw8(501, ue6.L0(2131752510), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var25.h = "tg://settings/edit/change-number";
        tw8 tw8Var26 = new tw8(502, ue6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var26.h = "tg://settings/edit/add-account";
        tw8 tw8Var27 = new tw8(1, ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var27.h = "tg://settings/notifications";
        tw8 tw8Var28 = new tw8(2, ue6.L0(2131747597), ue6.L0(2131747641), 2131232270, new sw8(eVar, (byte) 3));
        tw8Var28.h = "tg://settings/notifications/private-chats";
        tw8 tw8Var29 = new tw8(3, ue6.L0(2131747626), ue6.L0(2131747641), 2131232270, new sw8(eVar, (byte) 15));
        tw8Var29.h = "tg://settings/notifications/groups";
        tw8 tw8Var30 = new tw8(4, ue6.L0(2131747640), ue6.L0(2131747641), 2131232270, new nw1(eVar, (byte) 11));
        tw8Var30.h = "tg://settings/notifications/channels";
        tw8 tw8Var31 = new tw8(5, ue6.L0(2131742923), "callsSectionRow", ue6.L0(2131747641), 2131232270, new nw1(eVar, (byte) 23));
        tw8 tw8Var32 = new tw8(6, ue6.L0(2131753718), "badgeNumberSection", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var33 = new tw8(7, ue6.L0(2131748965), "inappSectionRow", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var34 = new tw8(8, ue6.L0(2131751747), "contactJoinedRow", ue6.L0(2131747641), 2131232270, new nw1(eVar, (byte) 27));
        tw8Var34.h = "tg://settings/notifications/new-contacts";
        tw8 tw8Var35 = new tw8(9, ue6.L0(2131746947), "pinnedMessageRow", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var35.h = "tg://settings/notifications/pinned-messages";
        tw8 tw8Var36 = new tw8(10, ue6.L0(2131745831), "resetNotificationsRow", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var36.h = "tg://settings/notifications/reset";
        tw8 tw8Var37 = new tw8(11, ue6.L0(2131747595), "notificationsServiceRow", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var38 = new tw8(12, ue6.L0(2131747594), "notificationsServiceConnectionRow", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var39 = new tw8(13, ue6.L0(2131745994), "repeatRow", ue6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var40 = new tw8(100, ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var40.h = "tg://settings/privacy";
        tw8 tw8Var41 = new tw8(109, ue6.L0(2131743585), ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var41.h = "tg://settings/privacy/2sv";
        tw8 tw8Var42 = new tw8(124, ue6.L0(2131753835), ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (yfc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            return;
                        }
                        return;
                    default:
                        if (!yfc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            o21Var.h(2131624344, new String[0]);
                            String M0 = ue6.M0(2131746476, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new m31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            o21Var.b.setText(spannableStringBuilder);
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setMaxLines(2);
                            b0.b(o21Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        tw8Var42.h = "tg://settings/privacy/auto-delete";
        tw8 tw8Var43 = new tw8(108, ue6.L0(2131747376), ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var43.h = "tg://settings/privacy/passcode";
        tw8 tw8Var44 = null;
        if (sja.i1) {
            tw8Var = tw8Var41;
            tw8Var2 = new tw8(125, ue6.L0(2131751159), "emailLoginRow", ue6.L0(2131746492), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                            kp8 kp8Var = new kp8(eVar2, 0, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            return;
                        case 27:
                            kp8 kp8Var2 = new kp8(eVar2, 11, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
            tw8Var2.h = "tg://settings/privacy/login-email";
        } else {
            tw8Var = tw8Var41;
            tw8Var2 = null;
        }
        tw8 tw8Var45 = new tw8(101, ue6.L0(2131753666), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var45.h = "tg://settings/privacy/blocked";
        tw8 tw8Var46 = new tw8(110, ue6.L0(2131745271), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var46.h = "tg://settings/devices";
        tw8 tw8Var47 = new tw8(105, ue6.L0(2131746511), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var47.h = "tg://settings/privacy/phone-number/";
        tw8 tw8Var48 = new tw8(102, ue6.L0(2131746536), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var48.h = "tg://settings/privacy/last-seen";
        tw8 tw8Var49 = new tw8(103, ue6.L0(2131746498), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var49.h = "tg://settings/privacy/profile-photos";
        tw8 tw8Var50 = new tw8(104, ue6.L0(2131746558), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var50.h = "tg://settings/privacy/forwards";
        tw8 tw8Var51 = new tw8(122, ue6.L0(2131746521), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var51.h = "tg://settings/privacy/calls/p2p";
        tw8 tw8Var52 = new tw8(106, ue6.L0(2131752569), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var52.h = "tg://settings/privacy/calls";
        tw8 tw8Var53 = new tw8(107, ue6.L0(2131746538), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var53.h = "tg://settings/privacy/invites";
        tw8 tw8Var54 = new tw8(123, ue6.L0(2131746479), ue6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (yfc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            return;
                        }
                        return;
                    default:
                        if (!yfc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            o21Var.h(2131624344, new String[0]);
                            String M0 = ue6.M0(2131746476, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new m31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            o21Var.b.setText(spannableStringBuilder);
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setMaxLines(2);
                            b0.b(o21Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        tw8Var54.h = "tg://settings/privacy/voice";
        if (fg7.s1(currentAccount).l4.U0.f()) {
            tw8Var3 = tw8Var54;
            tw8Var4 = new tw8(121, ue6.L0(2131754156), "newChatsRow", ue6.L0(2131746492), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ks8 ks8Var = new ks8();
                            ks8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ks8Var);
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
                            kp8 kp8Var = new kp8(eVar2, 1, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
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
                            kp8 kp8Var2 = new kp8(eVar2, 2, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            kp8 kp8Var3 = new kp8(eVar2, 8, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (yfc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
            tw8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            tw8Var3 = tw8Var54;
            tw8Var4 = null;
        }
        tw8 tw8Var55 = new tw8(112, ue6.L0(2131751553), "deleteAccountRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var55.h = "tg://settings/privacy/self-destruct";
        tw8 tw8Var56 = new tw8(113, ue6.L0(2131746518), "paymentsClearRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        tw8 tw8Var57 = new tw8(114, ue6.L0(2131742461), ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var57.h = "tg://settings/privacy/active-websites";
        tw8 tw8Var58 = new tw8(115, ue6.L0(2131743941), "contactsDeleteRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        tw8 tw8Var59 = new tw8(116, ue6.L0(2131743943), "contactsSyncRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        tw8 tw8Var60 = new tw8(117, ue6.L0(2131744057), "contactsSuggestRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        tw8 tw8Var61 = new tw8(118, ue6.L0(2131748435), "secretMapRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        tw8 tw8Var62 = new tw8(119, ue6.L0(2131745404), "secretWebpageRow", ue6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        tw8 tw8Var63 = new tw8(120, ue6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var63.h = "tg://settings/devices";
        tw8 tw8Var64 = new tw8(121, ue6.L0(2131743853), "terminateAllSessionsRow", ue6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var64.h = "tg://settings/devices/terminate-sessions";
        tw8 tw8Var65 = new tw8(122, ue6.L0(2131748663), ue6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var65.h = "tg://settings/devices/link-desktop";
        tw8 tw8Var66 = new tw8(200, ue6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var66.h = "tg://settings/privacy/data-settings";
        tw8 tw8Var67 = new tw8(201, ue6.L0(2131751633), "usageSectionRow", ue6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8 tw8Var68 = new tw8(202, ue6.L0(2131744465), ue6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8Var68.h = "tg://settings/data/storage";
        tw8 tw8Var69 = new tw8(203, ue6.L0(2131748806), "keepMediaRow", ue6.L0(2131751634), ue6.L0(2131744465), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ks8 ks8Var = new ks8();
                        ks8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ks8Var);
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
                        kp8 kp8Var = new kp8(eVar2, 1, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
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
                        kp8 kp8Var2 = new kp8(eVar2, 2, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        kp8 kp8Var3 = new kp8(eVar2, 8, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (yfc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        tw8 tw8Var70 = new tw8(204, ue6.L0(2131752032), "cacheRow", ue6.L0(2131751634), ue6.L0(2131744465), 2131232030, new sw8(eVar, (byte) 0));
        tw8 tw8Var71 = new tw8(205, ue6.L0(2131748520), "databaseRow", ue6.L0(2131751634), ue6.L0(2131744465), 2131232030, new sw8(eVar, (byte) 1));
        tw8 tw8Var72 = new tw8(206, ue6.L0(2131748044), ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 2));
        tw8Var72.h = "tg://settings/data/usage";
        tw8 tw8Var73 = new tw8(207, ue6.L0(2131753752), "mediaDownloadSectionRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 4));
        tw8 tw8Var74 = new tw8(208, ue6.L0(2131742434), ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 5));
        tw8 tw8Var75 = new tw8(209, ue6.L0(2131742436), ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 6));
        tw8 tw8Var76 = new tw8(210, ue6.L0(2131742435), ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 7));
        tw8 tw8Var77 = new tw8(211, ue6.L0(2131745830), "resetDownloadRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 8));
        tw8Var77.h = "tg://settings/data/auto-download/reset";
        tw8 tw8Var78 = new tw8(215, ue6.L0(2131744083), "streamSectionRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 9));
        tw8 tw8Var79 = new tw8(216, ue6.L0(2131751101), "enableStreamRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 11));
        tw8 tw8Var80 = new tw8(217, ue6.L0(2131752569), "callsSectionRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 12));
        tw8 tw8Var81 = new tw8(218, ue6.L0(2131742873), "useLessDataForCallsRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 13));
        tw8Var81.h = "tg://settings/data/use-less-data";
        tw8 tw8Var82 = new tw8(219, ue6.L0(2131742902), "quickRepliesRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 14));
        tw8 tw8Var83 = new tw8(220, ue6.L0(2131746320), ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 16));
        tw8Var83.h = "tg://settings/data/proxy";
        tw8 tw8Var84 = new tw8(111, ue6.L0(2131746562), "clearDraftsRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 17));
        tw8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        tw8 tw8Var85 = new tw8(222, ue6.L0(2131745649), "saveToGallerySectionRow", ue6.L0(2131751634), 2131232030, new sw8(eVar, (byte) 18));
        tw8 tw8Var86 = new tw8(223, ue6.L0(2131745639), "saveToGalleryPeerRow", ue6.L0(2131751634), ue6.L0(2131745649), 2131232030, new sw8(eVar, (byte) 19));
        tw8Var86.h = "tg://settings/data/save-to-photos/chats";
        tw8 tw8Var87 = new tw8(224, ue6.L0(2131745646), "saveToGalleryGroupsRow", ue6.L0(2131751634), ue6.L0(2131745649), 2131232030, new sw8(eVar, (byte) 20));
        tw8Var87.h = "tg://settings/data/save-to-photos/groups";
        tw8 tw8Var88 = new tw8(225, ue6.L0(2131745648), "saveToGalleryChannelsRow", ue6.L0(2131751634), ue6.L0(2131745649), 2131232030, new nw1(eVar, (byte) 6));
        tw8Var88.h = "tg://settings/data/save-to-photos/channels";
        tw8 tw8Var89 = new tw8(300, ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 7));
        tw8Var89.h = "tg://settings/appearance/themes";
        tw8 tw8Var90 = new tw8(301, ue6.L0(2131743836), "textSizeHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 8));
        tw8Var90.h = "tg://settings/appearance/text-size";
        tw8 tw8Var91 = new tw8(302, ue6.L0(2131752523), ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 9));
        tw8Var91.h = "tg://settings/appearance/wallpapers";
        tw8 tw8Var92 = new tw8(303, ue6.L0(2131745258), null, ue6.L0(2131752167), ue6.L0(2131752201), 2131232032, new nw1(eVar, (byte) 10));
        tw8 tw8Var93 = new tw8(304, ue6.L0(2131745827), "resetRow", ue6.L0(2131752167), ue6.L0(2131752201), 2131232032, new nw1(eVar, (byte) 12));
        tw8 tw8Var94 = new tw8(306, ue6.L0(2131751968), "themeHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 13));
        tw8 tw8Var95 = new tw8(319, ue6.L0(2131752851), null, ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 14));
        tw8 tw8Var96 = new tw8(320, ue6.L0(2131751669), "createNewThemeRow", ue6.L0(2131752167), ue6.L0(2131752851), 2131232032, new nw1(eVar, (byte) 15));
        tw8Var96.h = "tg://settings/appearance/themes/create";
        tw8 tw8Var97 = new tw8(321, ue6.L0(2131752813), "bubbleRadiusHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 17));
        tw8Var97.h = "tg://settings/appearance/message-corners";
        tw8 tw8Var98 = new tw8(322, ue6.L0(2131752182), "chatListHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 18));
        tw8 tw8Var99 = new tw8(323, ue6.L0(2131752179), "swipeGestureHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 19));
        tw8 tw8Var100 = new tw8(324, ue6.L0(2131754225), "appIconHeaderRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 20));
        tw8Var100.h = "tg://settings/appearance/app-icon";
        tw8 tw8Var101 = new tw8(305, ue6.L0(2131753769), ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 21));
        tw8 tw8Var102 = new tw8(328, ue6.L0(2131747972), "nextMediaTapRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 22));
        tw8Var102.h = "tg://settings/appearance/tap-for-next-media";
        tw8 tw8Var103 = new tw8(327, ue6.L0(2131746146), "raiseToListenRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 24));
        tw8Var103.h = "tg://settings/data/raise-to-listen";
        tw8 tw8Var104 = new tw8(310, ue6.L0(2131746144), "raiseToSpeakRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 25));
        tw8Var104.h = "tg://settings/data/raise-to-speak";
        tw8 tw8Var105 = new tw8(326, ue6.L0(2131747151), "pauseOnMediaRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 26));
        tw8Var105.h = "tg://settings/data/pause-music";
        tw8 tw8Var106 = new tw8(325, ue6.L0(2131748185), "bluetoothScoRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 28));
        tw8 tw8Var107 = new tw8(308, ue6.L0(2131751395), "directShareRow", ue6.L0(2131752167), 2131232032, new nw1(eVar, (byte) 29));
        tw8 tw8Var108 = new tw8(311, ue6.L0(2131745352), "sendByEnterRow", ue6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var109 = new tw8(318, ue6.L0(2131751324), "distanceRow", ue6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var110 = new tw8(600, ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var110.h = "tg://settings/appearance/stickers-and-emoji";
        tw8 tw8Var111 = new tw8(601, ue6.L0(2131744047), "suggestRow", ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var112 = new tw8(602, ue6.L0(2131750790), "featuredStickersHeaderRow", ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var113 = new tw8(603, ue6.L0(2131748425), null, ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var114 = new tw8(604, ue6.L0(2131754113), null, ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var114.h = "tg://settings/appearance/stickers-and-emoji/archived";
        tw8 tw8Var115 = new tw8(605, ue6.L0(2131754118), null, ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var116 = new tw8(606, ue6.L0(2131748780), "largeEmojiRow", ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        tw8 tw8Var117 = new tw8(607, ue6.L0(2131748468), null, ue6.L0(2131746787), ue6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var118 = new tw8(608, ue6.L0(2131751153), null, ue6.L0(2131744506), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        tw8 tw8Var119 = new tw8(609, ue6.L0(2131744061), "suggestAnimatedEmojiRow", ue6.L0(2131744506), ue6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var119.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        tw8 tw8Var120 = new tw8(610, ue6.L0(2131750792), "featuredStickersHeaderRow", ue6.L0(2131744506), ue6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var121 = new tw8(611, ue6.L0(2131751307), null, ue6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var121.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        tw8 tw8Var122 = new tw8(700, ue6.L0(2131750648), null, 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var122.h = "tg://settings/folders";
        tw8 tw8Var123 = new tw8(701, ue6.L0(2131751673), "createFilterRow", ue6.L0(2131750648), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var123.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            tw8Var5 = tw8Var123;
            tw8Var6 = tw8Var114;
            tw8Var7 = tw8Var116;
            tw8Var8 = tw8Var118;
            tw8Var9 = new tw8(800, ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                            kp8 kp8Var = new kp8(eVar2, 0, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            return;
                        case 27:
                            kp8 kp8Var2 = new kp8(eVar2, 11, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
            tw8Var5 = tw8Var123;
            tw8Var6 = tw8Var114;
            tw8Var7 = tw8Var116;
            tw8Var8 = tw8Var118;
            tw8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            tw8Var10 = new tw8(801, ue6.L0(2131746719), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                            kp8 kp8Var = new kp8(eVar2, 0, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            return;
                        case 27:
                            kp8 kp8Var2 = new kp8(eVar2, 11, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
            tw8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            tw8Var11 = new tw8(802, ue6.L0(2131746728), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                            kp8 kp8Var = new kp8(eVar2, 0, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            return;
                        case 27:
                            kp8 kp8Var2 = new kp8(eVar2, 11, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
            tw8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            tw8Var12 = new tw8(803, ue6.L0(2131746685), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ks8 ks8Var = new ks8();
                            ks8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ks8Var);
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
                            kp8 kp8Var = new kp8(eVar2, 1, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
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
                            kp8 kp8Var2 = new kp8(eVar2, 2, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            kp8 kp8Var3 = new kp8(eVar2, 8, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (yfc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            tw8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            tw8Var13 = new tw8(804, ue6.L0(2131746733), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ks8 ks8Var = new ks8();
                            ks8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ks8Var);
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
                            kp8 kp8Var = new kp8(eVar2, 1, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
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
                            kp8 kp8Var2 = new kp8(eVar2, 2, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            kp8 kp8Var3 = new kp8(eVar2, 8, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (yfc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            tw8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            tw8Var14 = new tw8(805, ue6.L0(2131746683), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ks8 ks8Var = new ks8();
                            ks8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ks8Var);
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
                            kp8 kp8Var = new kp8(eVar2, 1, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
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
                            kp8 kp8Var2 = new kp8(eVar2, 2, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            kp8 kp8Var3 = new kp8(eVar2, 8, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (yfc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            tw8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            tw8Var15 = new tw8(806, ue6.L0(2131746713), ue6.L0(2131743876), 2131232370, new sw8(eVar, (byte) 10));
        } else {
            tw8Var15 = null;
        }
        if (F(currentAccount, 4)) {
            tw8Var16 = new tw8(807, ue6.L0(2131746704), ue6.L0(2131743876), 2131232370, new sw8(eVar, (byte) 21));
        } else {
            tw8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            tw8Var17 = new tw8(808, ue6.L0(2131746697), ue6.L0(2131743876), 2131232370, new nw1(eVar, (byte) 16));
        } else {
            tw8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            tw8Var18 = new tw8(809, ue6.L0(2131746746), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            jm9.n(0, eVar2);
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
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            kp8 kp8Var = new kp8(eVar2, 9, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new b99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            kp8 kp8Var2 = new kp8(eVar2, 6, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
                            return;
                        case 19:
                            kp8 kp8Var3 = new kp8(eVar2, 7, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                        case 20:
                            kp8 kp8Var4 = new kp8(eVar2, 10, false);
                            kp8Var4.A0();
                            eVar2.showDialog(kp8Var4);
                            return;
                        case 21:
                            kp8 kp8Var5 = new kp8(eVar2, 12, false);
                            kp8Var5.A0();
                            eVar2.showDialog(kp8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            return;
                    }
                }
            });
        } else {
            tw8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            tw8Var19 = new tw8(810, ue6.L0(2131746708), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            jm9.n(0, eVar2);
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
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            kp8 kp8Var = new kp8(eVar2, 9, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new b99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            kp8 kp8Var2 = new kp8(eVar2, 6, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
                            return;
                        case 19:
                            kp8 kp8Var3 = new kp8(eVar2, 7, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                        case 20:
                            kp8 kp8Var4 = new kp8(eVar2, 10, false);
                            kp8Var4.A0();
                            eVar2.showDialog(kp8Var4);
                            return;
                        case 21:
                            kp8 kp8Var5 = new kp8(eVar2, 12, false);
                            kp8Var5.A0();
                            eVar2.showDialog(kp8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            return;
                    }
                }
            });
        } else {
            tw8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            tw8Var20 = new tw8(811, ue6.L0(2131746743), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            jm9.n(0, eVar2);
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
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            kp8 kp8Var = new kp8(eVar2, 9, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new b99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            kp8 kp8Var2 = new kp8(eVar2, 6, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
                            return;
                        case 19:
                            kp8 kp8Var3 = new kp8(eVar2, 7, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                        case 20:
                            kp8 kp8Var4 = new kp8(eVar2, 10, false);
                            kp8Var4.A0();
                            eVar2.showDialog(kp8Var4);
                            return;
                        case 21:
                            kp8 kp8Var5 = new kp8(eVar2, 12, false);
                            kp8Var5.A0();
                            eVar2.showDialog(kp8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            return;
                    }
                }
            });
        } else {
            tw8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            tw8Var21 = new tw8(812, ue6.L0(2131746741), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            jm9.n(0, eVar2);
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
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            kp8 kp8Var = new kp8(eVar2, 9, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new b99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            kp8 kp8Var2 = new kp8(eVar2, 6, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
                            return;
                        case 19:
                            kp8 kp8Var3 = new kp8(eVar2, 7, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                        case 20:
                            kp8 kp8Var4 = new kp8(eVar2, 10, false);
                            kp8Var4.A0();
                            eVar2.showDialog(kp8Var4);
                            return;
                        case 21:
                            kp8 kp8Var5 = new kp8(eVar2, 12, false);
                            kp8Var5.A0();
                            eVar2.showDialog(kp8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            return;
                    }
                }
            });
        } else {
            tw8Var21 = null;
        }
        if (F(currentAccount, 12)) {
            tw8Var22 = new tw8(813, ue6.L0(2131746725), ue6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            jm9.n(0, eVar2);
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
                            eVar2.presentFragment(new gs(0));
                            return;
                        case 8:
                            kp8 kp8Var = new kp8(eVar2, 9, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new b99());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            kp8 kp8Var2 = new kp8(eVar2, 6, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
                            return;
                        case 19:
                            kp8 kp8Var3 = new kp8(eVar2, 7, false);
                            kp8Var3.A0();
                            eVar2.showDialog(kp8Var3);
                            return;
                        case 20:
                            kp8 kp8Var4 = new kp8(eVar2, 10, false);
                            kp8Var4.A0();
                            eVar2.showDialog(kp8Var4);
                            return;
                        case 21:
                            kp8 kp8Var5 = new kp8(eVar2, 12, false);
                            kp8Var5.A0();
                            eVar2.showDialog(kp8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            return;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            return;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            return;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            return;
                    }
                }
            });
        } else {
            tw8Var22 = null;
        }
        tw8 tw8Var124 = new tw8(900, ue6.L0(2131746787), null, 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var124.h = "tg://settings/power-saving";
        tw8 tw8Var125 = new tw8(901, ue6.L0(2131748596), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var125.h = "tg://settings/power-saving/stickers";
        tw8 tw8Var126 = new tw8(902, ue6.L0(2131748608), null, ue6.L0(2131746787), ue6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var127 = new tw8(903, ue6.L0(2131748610), null, ue6.L0(2131746787), ue6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var128 = new tw8(904, ue6.L0(2131748601), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8Var128.h = "tg://settings/power-saving/emoji";
        tw8 tw8Var129 = new tw8(905, ue6.L0(2131748608), null, ue6.L0(2131746787), ue6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        jm9.n(0, eVar2);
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
                        eVar2.presentFragment(new gs(0));
                        return;
                    case 8:
                        kp8 kp8Var = new kp8(eVar2, 9, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new b99());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        kp8 kp8Var2 = new kp8(eVar2, 6, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
                        return;
                    case 19:
                        kp8 kp8Var3 = new kp8(eVar2, 7, false);
                        kp8Var3.A0();
                        eVar2.showDialog(kp8Var3);
                        return;
                    case 20:
                        kp8 kp8Var4 = new kp8(eVar2, 10, false);
                        kp8Var4.A0();
                        eVar2.showDialog(kp8Var4);
                        return;
                    case 21:
                        kp8 kp8Var5 = new kp8(eVar2, 12, false);
                        kp8Var5.A0();
                        eVar2.showDialog(kp8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        return;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        return;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        return;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        return;
                }
            }
        });
        tw8 tw8Var130 = new tw8(906, ue6.L0(2131748607), null, ue6.L0(2131746787), ue6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var131 = new tw8(907, ue6.L0(2131748610), null, ue6.L0(2131746787), ue6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var132 = new tw8(908, ue6.L0(2131748602), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var132.h = "tg://settings/power-saving/effects";
        tw8 tw8Var133 = new tw8(909, ue6.L0(2131748605), null, ue6.L0(2131746787), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var133.h = "tg://settings/power-saving/background";
        tw8 tw8Var134 = new tw8(910, ue6.L0(2131748593), null, ue6.L0(2131746787), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var135 = new tw8(911, ue6.L0(2131748597), null, ue6.L0(2131746787), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        if (sja.o() >= 1) {
            tw8Var23 = new tw8(326, ue6.L0(2131748604), null, ue6.L0(2131746787), ue6.L0(2131748602), 2131232026, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                            kp8 kp8Var = new kp8(eVar2, 0, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            return;
                        case 27:
                            kp8 kp8Var2 = new kp8(eVar2, 11, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
            tw8Var23 = null;
        }
        tw8 tw8Var136 = new tw8(912, ue6.L0(2131748598), null, ue6.L0(2131746787), ue6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8 tw8Var137 = new tw8(913, ue6.L0(2131748603), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var137.h = "tg://settings/power-saving/call-animations";
        tw8 tw8Var138 = new tw8(214, ue6.L0(2131748606), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var138.h = "tg://settings/power-saving/videos";
        tw8 tw8Var139 = new tw8(213, ue6.L0(2131748609), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var139.h = "tg://settings/power-saving/gifs";
        tw8 tw8Var140 = new tw8(914, ue6.L0(2131748592), ue6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var140.h = "tg://settings/power-saving/transitions";
        tw8 tw8Var141 = new tw8(400, ue6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var141.h = "tg://settings/language";
        tw8 tw8Var142 = new tw8(405, ue6.L0(2131745047), ue6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var142.h = "tg://settings/language/show-button";
        if (fg7.s1(currentAccount).j4.r()) {
            tw8 tw8Var143 = new tw8(406, ue6.L0(2131751315), ue6.L0(2131748800), 2131232037, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            return;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            return;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            return;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            return;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            return;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            return;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            return;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            return;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
                            return;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ob6) arrayList.get(i)).f) {
                                        ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                            kp8 kp8Var = new kp8(eVar2, 0, false);
                            kp8Var.A0();
                            eVar2.showDialog(kp8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                            return;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            return;
                        case 27:
                            kp8 kp8Var2 = new kp8(eVar2, 11, false);
                            kp8Var2.A0();
                            eVar2.showDialog(kp8Var2);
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
            tw8Var143.h = "tg://settings/language/do-not-translate";
            tw8Var44 = tw8Var143;
        }
        tw8 tw8Var144 = new tw8(402, ue6.L0(2131753971), ue6.L0(2131745199), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var144.h = "tg://settings/ask-question";
        tw8 tw8Var145 = new tw8(403, ue6.L0(2131743887), ue6.L0(2131745199), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var145.h = "tg://settings/faq";
        tw8 tw8Var146 = new tw8(404, ue6.L0(2131746504), ue6.L0(2131745199), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        return;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        return;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        return;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        return;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        return;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        return;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        return;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        return;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
                        return;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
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
                        kp8 kp8Var = new kp8(eVar2, 0, false);
                        kp8Var.A0();
                        eVar2.showDialog(kp8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743885, null));
                        return;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        return;
                    case 27:
                        kp8 kp8Var2 = new kp8(eVar2, 11, false);
                        kp8Var2.A0();
                        eVar2.showDialog(kp8Var2);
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
        tw8Var146.h = "tg://settings/privacy-policy";
        return new tw8[]{tw8Var24, tw8Var25, tw8Var26, tw8Var27, tw8Var28, tw8Var29, tw8Var30, tw8Var31, tw8Var32, tw8Var33, tw8Var34, tw8Var35, tw8Var36, tw8Var37, tw8Var38, tw8Var39, tw8Var40, tw8Var, tw8Var42, tw8Var43, tw8Var2, tw8Var45, tw8Var46, tw8Var47, tw8Var48, tw8Var49, tw8Var50, tw8Var51, tw8Var52, tw8Var53, tw8Var3, tw8Var4, tw8Var55, tw8Var56, tw8Var57, tw8Var58, tw8Var59, tw8Var60, tw8Var61, tw8Var62, tw8Var63, tw8Var64, tw8Var65, tw8Var66, tw8Var67, tw8Var68, tw8Var69, tw8Var70, tw8Var71, tw8Var72, tw8Var73, tw8Var74, tw8Var75, tw8Var76, tw8Var77, tw8Var78, tw8Var79, tw8Var80, tw8Var81, tw8Var82, tw8Var83, tw8Var84, tw8Var85, tw8Var86, tw8Var87, tw8Var88, tw8Var89, tw8Var90, tw8Var91, tw8Var92, tw8Var93, tw8Var94, tw8Var95, tw8Var96, tw8Var97, tw8Var98, tw8Var99, tw8Var100, tw8Var101, tw8Var102, tw8Var103, tw8Var104, tw8Var105, tw8Var106, tw8Var107, tw8Var108, tw8Var109, tw8Var110, tw8Var111, tw8Var112, tw8Var113, tw8Var6, tw8Var115, tw8Var7, tw8Var117, tw8Var8, tw8Var119, tw8Var120, tw8Var121, tw8Var122, tw8Var5, tw8Var9, tw8Var10, tw8Var11, tw8Var12, tw8Var13, tw8Var14, tw8Var15, tw8Var16, tw8Var17, tw8Var18, tw8Var19, tw8Var20, tw8Var21, tw8Var22, tw8Var124, tw8Var125, tw8Var126, tw8Var127, tw8Var128, tw8Var129, tw8Var130, tw8Var131, tw8Var132, tw8Var133, tw8Var134, tw8Var135, tw8Var23, tw8Var136, tw8Var137, tw8Var138, tw8Var139, tw8Var140, tw8Var141, tw8Var142, tw8Var44, tw8Var144, tw8Var145, tw8Var146};
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 0) {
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
            nf4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof tw8) {
                ((tw8) obj2).g = i;
            } else if (obj2 instanceof sf7) {
                ((sf7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        fg7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = fg7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(fg7.s1(i).i2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = ue6.M0(2131743885, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new l45(this, (byte) 22));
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
                    ((ProfileActivity) this.e).P.d.setText(ue6.M0(2131745197, null));
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
            f();
            return;
        }
        zp3 zp3Var = Utilities.g;
        fs8 fs8Var = new fs8(this, str, (byte) 19);
        this.y = fs8Var;
        zp3Var.d(fs8Var, 300L);
    }

    public final void J() {
        String[] strArr;
        tw8 tw8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            tw8[] tw8VarArr = this.c;
            if (i >= tw8VarArr.length) {
                break;
            }
            tw8 tw8Var2 = tw8VarArr[i];
            if (tw8Var2 != null) {
                hashMap.put(Integer.valueOf(tw8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = fg7.e1().getStringSet("settingsSearchRecent2", null);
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
                        sf7 sf7Var = new sf7(readString, strArr, serializedData.readString(false));
                        sf7Var.d = readInt32;
                        arrayList.add(sf7Var);
                    } else if (readInt322 == 1 && (tw8Var = (tw8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        tw8Var.g = readInt32;
                        arrayList.add(tw8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new wp7(this, (byte) 10));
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
    public final void t(vc9 vc9Var, int i) {
        int i2;
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        tw8 tw8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((li5) view).setText(ue6.M0(2131745189, null));
                    return;
                }
                return;
            }
            ((m85) view).setText(ue6.M0(2131745202, null));
            return;
        }
        yga ygaVar = (yga) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                tw8 tw8Var2 = (tw8) arrayList.get(i);
                if (i > 0) {
                    tw8Var = (tw8) this.r.get(i - 1);
                }
                if (tw8Var != null && tw8Var.e == tw8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = tw8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = tw8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                ygaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int k = et2.k(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + k);
            String[] strArr2 = ((sf7) this.s.get(k)).b;
            if (k < this.r.size() - 1) {
                z2 = true;
            }
            ygaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof tw8) {
                tw8 tw8Var3 = (tw8) obj;
                String str = tw8Var3.a;
                String[] strArr3 = tw8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                ygaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof sf7) {
                sf7 sf7Var = (sf7) obj;
                String str2 = sf7Var.a;
                String[] strArr4 = sf7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                ygaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int k2 = et2.k(1, i, arrayList2);
        sf7 sf7Var2 = (sf7) this.d.get(k2);
        String str3 = sf7Var2.a;
        String[] strArr5 = sf7Var2.b;
        if (k2 < arrayList2.size() - 1) {
            z2 = true;
        }
        ygaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View ygaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                ygaVar = new li5(context, 16);
            } else {
                ygaVar = new m85(context, null);
            }
        } else {
            ygaVar = new yga(context);
        }
        ygaVar.setLayoutParams(new hc9(-1, -2));
        return new vc9(ygaVar);
    }
}
