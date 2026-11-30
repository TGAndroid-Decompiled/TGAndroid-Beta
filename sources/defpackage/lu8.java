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
public class lu8 extends k99 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public ku8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public wp8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public lu8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (ce7.s1(i).M3() && !pdc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && ce7.s1(i).E0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static ku8[] H(final e eVar) {
        ku8 ku8Var;
        ku8 ku8Var2;
        ku8 ku8Var3;
        ku8 ku8Var4;
        ku8 ku8Var5;
        ku8 ku8Var6;
        ku8 ku8Var7;
        ku8 ku8Var8;
        ku8 ku8Var9;
        ku8 ku8Var10;
        ku8 ku8Var11;
        ku8 ku8Var12;
        ku8 ku8Var13;
        ku8 ku8Var14;
        ku8 ku8Var15;
        ku8 ku8Var16;
        ku8 ku8Var17;
        ku8 ku8Var18;
        ku8 ku8Var19;
        ku8 ku8Var20;
        ku8 ku8Var21;
        ku8 ku8Var22;
        ku8 ku8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        ku8 ku8Var24 = new ku8(500, sc6.L0(2131751221), 0, new wp8(eVar, eVar.getResourceProvider(), (byte) 16));
        ku8 ku8Var25 = new ku8(501, sc6.L0(2131752510), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var25.h = "tg://settings/edit/change-number";
        ku8 ku8Var26 = new ku8(502, sc6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var26.h = "tg://settings/edit/add-account";
        ku8 ku8Var27 = new ku8(1, sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var27.h = "tg://settings/notifications";
        ku8 ku8Var28 = new ku8(2, sc6.L0(2131747597), sc6.L0(2131747641), 2131232270, new ju8(eVar, (byte) 3));
        ku8Var28.h = "tg://settings/notifications/private-chats";
        ku8 ku8Var29 = new ku8(3, sc6.L0(2131747626), sc6.L0(2131747641), 2131232270, new ju8(eVar, (byte) 15));
        ku8Var29.h = "tg://settings/notifications/groups";
        ku8 ku8Var30 = new ku8(4, sc6.L0(2131747640), sc6.L0(2131747641), 2131232270, new bw1(eVar, (byte) 11));
        ku8Var30.h = "tg://settings/notifications/channels";
        ku8 ku8Var31 = new ku8(5, sc6.L0(2131742923), "callsSectionRow", sc6.L0(2131747641), 2131232270, new bw1(eVar, (byte) 23));
        ku8 ku8Var32 = new ku8(6, sc6.L0(2131753718), "badgeNumberSection", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var33 = new ku8(7, sc6.L0(2131748965), "inappSectionRow", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var34 = new ku8(8, sc6.L0(2131751747), "contactJoinedRow", sc6.L0(2131747641), 2131232270, new bw1(eVar, (byte) 27));
        ku8Var34.h = "tg://settings/notifications/new-contacts";
        ku8 ku8Var35 = new ku8(9, sc6.L0(2131746947), "pinnedMessageRow", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var35.h = "tg://settings/notifications/pinned-messages";
        ku8 ku8Var36 = new ku8(10, sc6.L0(2131745831), "resetNotificationsRow", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var36.h = "tg://settings/notifications/reset";
        ku8 ku8Var37 = new ku8(11, sc6.L0(2131747595), "notificationsServiceRow", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var38 = new ku8(12, sc6.L0(2131747594), "notificationsServiceConnectionRow", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var39 = new ku8(13, sc6.L0(2131745994), "repeatRow", sc6.L0(2131747641), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var40 = new ku8(100, sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var40.h = "tg://settings/privacy";
        ku8 ku8Var41 = new ku8(109, sc6.L0(2131743585), sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var41.h = "tg://settings/privacy/2sv";
        ku8 ku8Var42 = new ku8(124, sc6.L0(2131753835), sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (pdc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w60());
                            return;
                        }
                        return;
                    default:
                        if (!pdc.h(i).p()) {
                            e31 b0 = e31.b0(eVar2);
                            b0.getClass();
                            d21 d21Var = new d21(b0.X(), null);
                            d21Var.h(2131624344, new String[0]);
                            String M0 = sc6.M0(2131746476, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new b31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            d21Var.b.setText(spannableStringBuilder);
                            d21Var.b.setSingleLine(false);
                            d21Var.b.setMaxLines(2);
                            b0.b(d21Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        ku8Var42.h = "tg://settings/privacy/auto-delete";
        ku8 ku8Var43 = new ku8(108, sc6.L0(2131747376), sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var43.h = "tg://settings/privacy/passcode";
        ku8 ku8Var44 = null;
        if (kha.i1) {
            ku8Var = ku8Var41;
            ku8Var2 = new ku8(125, sc6.L0(2131751159), "emailLoginRow", sc6.L0(2131746492), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            return;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            return;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            return;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            return;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            return;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            return;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            return;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            return;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            return;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i < arrayList.size()) {
                                    if (((n96) arrayList.get(i)).f) {
                                        t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            return;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            return;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var2.h = "tg://settings/privacy/login-email";
        } else {
            ku8Var = ku8Var41;
            ku8Var2 = null;
        }
        ku8 ku8Var45 = new ku8(101, sc6.L0(2131753666), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var45.h = "tg://settings/privacy/blocked";
        ku8 ku8Var46 = new ku8(110, sc6.L0(2131745271), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var46.h = "tg://settings/devices";
        ku8 ku8Var47 = new ku8(105, sc6.L0(2131746511), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var47.h = "tg://settings/privacy/phone-number/";
        ku8 ku8Var48 = new ku8(102, sc6.L0(2131746536), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var48.h = "tg://settings/privacy/last-seen";
        ku8 ku8Var49 = new ku8(103, sc6.L0(2131746498), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var49.h = "tg://settings/privacy/profile-photos";
        ku8 ku8Var50 = new ku8(104, sc6.L0(2131746558), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var50.h = "tg://settings/privacy/forwards";
        ku8 ku8Var51 = new ku8(122, sc6.L0(2131746521), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var51.h = "tg://settings/privacy/calls/p2p";
        ku8 ku8Var52 = new ku8(106, sc6.L0(2131752569), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var52.h = "tg://settings/privacy/calls";
        ku8 ku8Var53 = new ku8(107, sc6.L0(2131746538), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var53.h = "tg://settings/privacy/invites";
        ku8 ku8Var54 = new ku8(123, sc6.L0(2131746479), sc6.L0(2131746492), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (pdc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w60());
                            return;
                        }
                        return;
                    default:
                        if (!pdc.h(i).p()) {
                            e31 b0 = e31.b0(eVar2);
                            b0.getClass();
                            d21 d21Var = new d21(b0.X(), null);
                            d21Var.h(2131624344, new String[0]);
                            String M0 = sc6.M0(2131746476, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new b31(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            d21Var.b.setText(spannableStringBuilder);
                            d21Var.b.setSingleLine(false);
                            d21Var.b.setMaxLines(2);
                            b0.b(d21Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        ku8Var54.h = "tg://settings/privacy/voice";
        if (ce7.s1(currentAccount).l4.T0.f()) {
            ku8Var3 = ku8Var54;
            ku8Var4 = new ku8(121, sc6.L0(2131754156), "newChatsRow", sc6.L0(2131746492), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (pdc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
            ku8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            ku8Var3 = ku8Var54;
            ku8Var4 = null;
        }
        ku8 ku8Var55 = new ku8(112, sc6.L0(2131751553), "deleteAccountRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var55.h = "tg://settings/privacy/self-destruct";
        ku8 ku8Var56 = new ku8(113, sc6.L0(2131746518), "paymentsClearRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        ku8 ku8Var57 = new ku8(114, sc6.L0(2131742534), sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var57.h = "tg://settings/privacy/active-websites";
        ku8 ku8Var58 = new ku8(115, sc6.L0(2131743941), "contactsDeleteRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        ku8 ku8Var59 = new ku8(116, sc6.L0(2131743943), "contactsSyncRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        ku8 ku8Var60 = new ku8(117, sc6.L0(2131744057), "contactsSuggestRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        ku8 ku8Var61 = new ku8(118, sc6.L0(2131748435), "secretMapRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        ku8 ku8Var62 = new ku8(119, sc6.L0(2131745404), "secretWebpageRow", sc6.L0(2131746492), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        ku8 ku8Var63 = new ku8(120, sc6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var63.h = "tg://settings/devices";
        ku8 ku8Var64 = new ku8(121, sc6.L0(2131743853), "terminateAllSessionsRow", sc6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var64.h = "tg://settings/devices/terminate-sessions";
        ku8 ku8Var65 = new ku8(122, sc6.L0(2131748663), sc6.L0(2131751412), 2131232031, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var65.h = "tg://settings/devices/link-desktop";
        ku8 ku8Var66 = new ku8(200, sc6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var66.h = "tg://settings/privacy/data-settings";
        ku8 ku8Var67 = new ku8(201, sc6.L0(2131751633), "usageSectionRow", sc6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8 ku8Var68 = new ku8(202, sc6.L0(2131744465), sc6.L0(2131751634), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var68.h = "tg://settings/data/storage";
        ku8 ku8Var69 = new ku8(203, sc6.L0(2131748806), "keepMediaRow", sc6.L0(2131751634), sc6.L0(2131744465), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (pdc.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8 ku8Var70 = new ku8(204, sc6.L0(2131752032), "cacheRow", sc6.L0(2131751634), sc6.L0(2131744465), 2131232030, new ju8(eVar, (byte) 0));
        ku8 ku8Var71 = new ku8(205, sc6.L0(2131748520), "databaseRow", sc6.L0(2131751634), sc6.L0(2131744465), 2131232030, new ju8(eVar, (byte) 1));
        ku8 ku8Var72 = new ku8(206, sc6.L0(2131748044), sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 2));
        ku8Var72.h = "tg://settings/data/usage";
        ku8 ku8Var73 = new ku8(207, sc6.L0(2131753752), "mediaDownloadSectionRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 4));
        ku8 ku8Var74 = new ku8(208, sc6.L0(2131742507), sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 5));
        ku8 ku8Var75 = new ku8(209, sc6.L0(2131742509), sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 6));
        ku8 ku8Var76 = new ku8(210, sc6.L0(2131742508), sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 7));
        ku8 ku8Var77 = new ku8(211, sc6.L0(2131745830), "resetDownloadRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 8));
        ku8Var77.h = "tg://settings/data/auto-download/reset";
        ku8 ku8Var78 = new ku8(215, sc6.L0(2131744083), "streamSectionRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 9));
        ku8 ku8Var79 = new ku8(216, sc6.L0(2131751101), "enableStreamRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 11));
        ku8 ku8Var80 = new ku8(217, sc6.L0(2131752569), "callsSectionRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 12));
        ku8 ku8Var81 = new ku8(218, sc6.L0(2131742873), "useLessDataForCallsRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 13));
        ku8Var81.h = "tg://settings/data/use-less-data";
        ku8 ku8Var82 = new ku8(219, sc6.L0(2131742902), "quickRepliesRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 14));
        ku8 ku8Var83 = new ku8(220, sc6.L0(2131746320), sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 16));
        ku8Var83.h = "tg://settings/data/proxy";
        ku8 ku8Var84 = new ku8(111, sc6.L0(2131746562), "clearDraftsRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 17));
        ku8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        ku8 ku8Var85 = new ku8(222, sc6.L0(2131745649), "saveToGallerySectionRow", sc6.L0(2131751634), 2131232030, new ju8(eVar, (byte) 18));
        ku8 ku8Var86 = new ku8(223, sc6.L0(2131745639), "saveToGalleryPeerRow", sc6.L0(2131751634), sc6.L0(2131745649), 2131232030, new ju8(eVar, (byte) 19));
        ku8Var86.h = "tg://settings/data/save-to-photos/chats";
        ku8 ku8Var87 = new ku8(224, sc6.L0(2131745646), "saveToGalleryGroupsRow", sc6.L0(2131751634), sc6.L0(2131745649), 2131232030, new ju8(eVar, (byte) 20));
        ku8Var87.h = "tg://settings/data/save-to-photos/groups";
        ku8 ku8Var88 = new ku8(225, sc6.L0(2131745648), "saveToGalleryChannelsRow", sc6.L0(2131751634), sc6.L0(2131745649), 2131232030, new bw1(eVar, (byte) 6));
        ku8Var88.h = "tg://settings/data/save-to-photos/channels";
        ku8 ku8Var89 = new ku8(300, sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 7));
        ku8Var89.h = "tg://settings/appearance/themes";
        ku8 ku8Var90 = new ku8(301, sc6.L0(2131743836), "textSizeHeaderRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 8));
        ku8Var90.h = "tg://settings/appearance/text-size";
        ku8 ku8Var91 = new ku8(302, sc6.L0(2131752523), sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 9));
        ku8Var91.h = "tg://settings/appearance/wallpapers";
        ku8 ku8Var92 = new ku8(303, sc6.L0(2131745258), null, sc6.L0(2131752167), sc6.L0(2131752201), 2131232032, new bw1(eVar, (byte) 10));
        ku8 ku8Var93 = new ku8(304, sc6.L0(2131745827), "resetRow", sc6.L0(2131752167), sc6.L0(2131752201), 2131232032, new bw1(eVar, (byte) 12));
        ku8 ku8Var94 = new ku8(306, sc6.L0(2131751968), "themeHeaderRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 13));
        ku8 ku8Var95 = new ku8(319, sc6.L0(2131752851), null, sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 14));
        ku8 ku8Var96 = new ku8(320, sc6.L0(2131751669), "createNewThemeRow", sc6.L0(2131752167), sc6.L0(2131752851), 2131232032, new bw1(eVar, (byte) 15));
        ku8Var96.h = "tg://settings/appearance/themes/create";
        ku8 ku8Var97 = new ku8(321, sc6.L0(2131752813), "bubbleRadiusHeaderRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 17));
        ku8Var97.h = "tg://settings/appearance/message-corners";
        ku8 ku8Var98 = new ku8(322, sc6.L0(2131752182), "chatListHeaderRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 18));
        ku8 ku8Var99 = new ku8(323, sc6.L0(2131752179), "swipeGestureHeaderRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 19));
        ku8 ku8Var100 = new ku8(324, sc6.L0(2131754225), "appIconHeaderRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 20));
        ku8Var100.h = "tg://settings/appearance/app-icon";
        ku8 ku8Var101 = new ku8(305, sc6.L0(2131753769), sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 21));
        ku8 ku8Var102 = new ku8(328, sc6.L0(2131747972), "nextMediaTapRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 22));
        ku8Var102.h = "tg://settings/appearance/tap-for-next-media";
        ku8 ku8Var103 = new ku8(327, sc6.L0(2131746146), "raiseToListenRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 24));
        ku8Var103.h = "tg://settings/data/raise-to-listen";
        ku8 ku8Var104 = new ku8(310, sc6.L0(2131746144), "raiseToSpeakRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 25));
        ku8Var104.h = "tg://settings/data/raise-to-speak";
        ku8 ku8Var105 = new ku8(326, sc6.L0(2131747151), "pauseOnMediaRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 26));
        ku8Var105.h = "tg://settings/data/pause-music";
        ku8 ku8Var106 = new ku8(325, sc6.L0(2131748185), "bluetoothScoRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 28));
        ku8 ku8Var107 = new ku8(308, sc6.L0(2131751395), "directShareRow", sc6.L0(2131752167), 2131232032, new bw1(eVar, (byte) 29));
        ku8 ku8Var108 = new ku8(311, sc6.L0(2131745352), "sendByEnterRow", sc6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var109 = new ku8(318, sc6.L0(2131751324), "distanceRow", sc6.L0(2131752167), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var110 = new ku8(600, sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var110.h = "tg://settings/appearance/stickers-and-emoji";
        ku8 ku8Var111 = new ku8(601, sc6.L0(2131744047), "suggestRow", sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var112 = new ku8(602, sc6.L0(2131750790), "featuredStickersHeaderRow", sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var113 = new ku8(603, sc6.L0(2131748425), null, sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var114 = new ku8(604, sc6.L0(2131754113), null, sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var114.h = "tg://settings/appearance/stickers-and-emoji/archived";
        ku8 ku8Var115 = new ku8(605, sc6.L0(2131754118), null, sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var116 = new ku8(606, sc6.L0(2131748780), "largeEmojiRow", sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        ku8 ku8Var117 = new ku8(607, sc6.L0(2131748468), null, sc6.L0(2131746787), sc6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var118 = new ku8(608, sc6.L0(2131751153), null, sc6.L0(2131744506), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        ku8 ku8Var119 = new ku8(609, sc6.L0(2131744061), "suggestAnimatedEmojiRow", sc6.L0(2131744506), sc6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var119.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        ku8 ku8Var120 = new ku8(610, sc6.L0(2131750792), "featuredStickersHeaderRow", sc6.L0(2131744506), sc6.L0(2131751153), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var121 = new ku8(611, sc6.L0(2131751307), null, sc6.L0(2131744506), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var121.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        ku8 ku8Var122 = new ku8(700, sc6.L0(2131750648), null, 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var122.h = "tg://settings/folders";
        ku8 ku8Var123 = new ku8(701, sc6.L0(2131751673), "createFilterRow", sc6.L0(2131750648), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var123.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            ku8Var5 = ku8Var123;
            ku8Var6 = ku8Var114;
            ku8Var7 = ku8Var116;
            ku8Var8 = ku8Var118;
            ku8Var9 = new ku8(800, sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            return;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            return;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            return;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            return;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            return;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            return;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            return;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            return;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            return;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i < arrayList.size()) {
                                    if (((n96) arrayList.get(i)).f) {
                                        t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            return;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            return;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var5 = ku8Var123;
            ku8Var6 = ku8Var114;
            ku8Var7 = ku8Var116;
            ku8Var8 = ku8Var118;
            ku8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            ku8Var10 = new ku8(801, sc6.L0(2131746719), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            return;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            return;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            return;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            return;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            return;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            return;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            return;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            return;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            return;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i < arrayList.size()) {
                                    if (((n96) arrayList.get(i)).f) {
                                        t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            return;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            return;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            ku8Var11 = new ku8(802, sc6.L0(2131746728), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            return;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            return;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            return;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            return;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            return;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            return;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            return;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            return;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            return;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i < arrayList.size()) {
                                    if (((n96) arrayList.get(i)).f) {
                                        t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            return;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            return;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            ku8Var12 = new ku8(803, sc6.L0(2131746685), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (pdc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
        } else {
            ku8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            ku8Var13 = new ku8(804, sc6.L0(2131746733), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (pdc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
        } else {
            ku8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            ku8Var14 = new ku8(805, sc6.L0(2131746683), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (pdc.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
        } else {
            ku8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            ku8Var15 = new ku8(806, sc6.L0(2131746713), sc6.L0(2131743876), 2131232370, new ju8(eVar, (byte) 10));
        } else {
            ku8Var15 = null;
        }
        if (F(currentAccount, 4)) {
            ku8Var16 = new ku8(807, sc6.L0(2131746704), sc6.L0(2131743876), 2131232370, new ju8(eVar, (byte) 21));
        } else {
            ku8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            ku8Var17 = new ku8(808, sc6.L0(2131746697), sc6.L0(2131743876), 2131232370, new bw1(eVar, (byte) 16));
        } else {
            ku8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            ku8Var18 = new ku8(809, sc6.L0(2131746746), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            return;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            return;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            return;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new t96());
                            return;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            return;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            return;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            return;
                    }
                }
            });
        } else {
            ku8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            ku8Var19 = new ku8(810, sc6.L0(2131746708), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            return;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            return;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            return;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new t96());
                            return;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            return;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            return;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            return;
                    }
                }
            });
        } else {
            ku8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            ku8Var20 = new ku8(811, sc6.L0(2131746743), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            return;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            return;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            return;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new t96());
                            return;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            return;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            return;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            return;
                    }
                }
            });
        } else {
            ku8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            ku8Var21 = new ku8(812, sc6.L0(2131746741), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            return;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            return;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            return;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new t96());
                            return;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            return;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            return;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            return;
                    }
                }
            });
        } else {
            ku8Var21 = null;
        }
        if (F(currentAccount, 12)) {
            ku8Var22 = new ku8(813, sc6.L0(2131746725), sc6.L0(2131743876), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            return;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            return;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            return;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new t96());
                            return;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            return;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            return;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            return;
                    }
                }
            });
        } else {
            ku8Var22 = null;
        }
        ku8 ku8Var124 = new ku8(900, sc6.L0(2131746787), null, 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var124.h = "tg://settings/power-saving";
        ku8 ku8Var125 = new ku8(901, sc6.L0(2131748596), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var125.h = "tg://settings/power-saving/stickers";
        ku8 ku8Var126 = new ku8(902, sc6.L0(2131748608), null, sc6.L0(2131746787), sc6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var127 = new ku8(903, sc6.L0(2131748610), null, sc6.L0(2131746787), sc6.L0(2131748596), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var128 = new ku8(904, sc6.L0(2131748601), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8Var128.h = "tg://settings/power-saving/emoji";
        ku8 ku8Var129 = new ku8(905, sc6.L0(2131748608), null, sc6.L0(2131746787), sc6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        return;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        return;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        return;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new t96());
                        return;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        return;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        return;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        return;
                }
            }
        });
        ku8 ku8Var130 = new ku8(906, sc6.L0(2131748607), null, sc6.L0(2131746787), sc6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var131 = new ku8(907, sc6.L0(2131748610), null, sc6.L0(2131746787), sc6.L0(2131748601), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var132 = new ku8(908, sc6.L0(2131748602), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var132.h = "tg://settings/power-saving/effects";
        ku8 ku8Var133 = new ku8(909, sc6.L0(2131748605), null, sc6.L0(2131746787), sc6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var133.h = "tg://settings/power-saving/background";
        ku8 ku8Var134 = new ku8(910, sc6.L0(2131748593), null, sc6.L0(2131746787), sc6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var135 = new ku8(911, sc6.L0(2131748597), null, sc6.L0(2131746787), sc6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        if (kha.o() >= 1) {
            ku8Var23 = new ku8(326, sc6.L0(2131748604), null, sc6.L0(2131746787), sc6.L0(2131748602), 2131232026, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            return;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            return;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            return;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            return;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            return;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            return;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            return;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            return;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            return;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i < arrayList.size()) {
                                    if (((n96) arrayList.get(i)).f) {
                                        t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            return;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            return;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var23 = null;
        }
        ku8 ku8Var136 = new ku8(912, sc6.L0(2131748598), null, sc6.L0(2131746787), sc6.L0(2131748602), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var137 = new ku8(913, sc6.L0(2131748603), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var137.h = "tg://settings/power-saving/call-animations";
        ku8 ku8Var138 = new ku8(214, sc6.L0(2131748606), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var138.h = "tg://settings/power-saving/videos";
        ku8 ku8Var139 = new ku8(213, sc6.L0(2131748609), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var139.h = "tg://settings/power-saving/gifs";
        ku8 ku8Var140 = new ku8(914, sc6.L0(2131748592), sc6.L0(2131746787), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var140.h = "tg://settings/power-saving/transitions";
        ku8 ku8Var141 = new ku8(400, sc6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var141.h = "tg://settings/language";
        ku8 ku8Var142 = new ku8(405, sc6.L0(2131745047), sc6.L0(2131748800), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var142.h = "tg://settings/language/show-button";
        if (ce7.s1(currentAccount).j4.r()) {
            ku8 ku8Var143 = new ku8(406, sc6.L0(2131751315), sc6.L0(2131748800), 2131232037, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            return;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            return;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            return;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            return;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            return;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            return;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            return;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            return;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            return;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i < arrayList.size()) {
                                    if (((n96) arrayList.get(i)).f) {
                                        t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            return;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            return;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            return;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            return;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var143.h = "tg://settings/language/do-not-translate";
            ku8Var44 = ku8Var143;
        }
        ku8 ku8Var144 = new ku8(402, sc6.L0(2131753971), sc6.L0(2131745199), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var144.h = "tg://settings/ask-question";
        ku8 ku8Var145 = new ku8(403, sc6.L0(2131743887), sc6.L0(2131745199), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var145.h = "tg://settings/faq";
        ku8 ku8Var146 = new ku8(404, sc6.L0(2131746504), sc6.L0(2131745199), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        return;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        return;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        return;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        return;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        return;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        return;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        return;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        return;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        return;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i < arrayList.size()) {
                                if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        return;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        return;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        return;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        return;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var146.h = "tg://settings/privacy-policy";
        return new ku8[]{ku8Var24, ku8Var25, ku8Var26, ku8Var27, ku8Var28, ku8Var29, ku8Var30, ku8Var31, ku8Var32, ku8Var33, ku8Var34, ku8Var35, ku8Var36, ku8Var37, ku8Var38, ku8Var39, ku8Var40, ku8Var, ku8Var42, ku8Var43, ku8Var2, ku8Var45, ku8Var46, ku8Var47, ku8Var48, ku8Var49, ku8Var50, ku8Var51, ku8Var52, ku8Var53, ku8Var3, ku8Var4, ku8Var55, ku8Var56, ku8Var57, ku8Var58, ku8Var59, ku8Var60, ku8Var61, ku8Var62, ku8Var63, ku8Var64, ku8Var65, ku8Var66, ku8Var67, ku8Var68, ku8Var69, ku8Var70, ku8Var71, ku8Var72, ku8Var73, ku8Var74, ku8Var75, ku8Var76, ku8Var77, ku8Var78, ku8Var79, ku8Var80, ku8Var81, ku8Var82, ku8Var83, ku8Var84, ku8Var85, ku8Var86, ku8Var87, ku8Var88, ku8Var89, ku8Var90, ku8Var91, ku8Var92, ku8Var93, ku8Var94, ku8Var95, ku8Var96, ku8Var97, ku8Var98, ku8Var99, ku8Var100, ku8Var101, ku8Var102, ku8Var103, ku8Var104, ku8Var105, ku8Var106, ku8Var107, ku8Var108, ku8Var109, ku8Var110, ku8Var111, ku8Var112, ku8Var113, ku8Var6, ku8Var115, ku8Var7, ku8Var117, ku8Var8, ku8Var119, ku8Var120, ku8Var121, ku8Var122, ku8Var5, ku8Var9, ku8Var10, ku8Var11, ku8Var12, ku8Var13, ku8Var14, ku8Var15, ku8Var16, ku8Var17, ku8Var18, ku8Var19, ku8Var20, ku8Var21, ku8Var22, ku8Var124, ku8Var125, ku8Var126, ku8Var127, ku8Var128, ku8Var129, ku8Var130, ku8Var131, ku8Var132, ku8Var133, ku8Var134, ku8Var135, ku8Var23, ku8Var136, ku8Var137, ku8Var138, ku8Var139, ku8Var140, ku8Var141, ku8Var142, ku8Var44, ku8Var144, ku8Var145, ku8Var146};
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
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
            me4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof ku8) {
                ((ku8) obj2).g = i;
            } else if (obj2 instanceof pd7) {
                ((pd7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ce7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = ce7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ce7.s1(i).i2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = sc6.M0(2131743885, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new t25(this, (byte) 22));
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
                    ((ProfileActivity) this.e).P.d.setText(sc6.M0(2131745197, null));
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            f();
            return;
        }
        dp3 dp3Var = Utilities.g;
        wp8 wp8Var = new wp8(this, str, (byte) 18);
        this.y = wp8Var;
        dp3Var.d(wp8Var, 300L);
    }

    public final void J() {
        String[] strArr;
        ku8 ku8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            ku8[] ku8VarArr = this.c;
            if (i >= ku8VarArr.length) {
                break;
            }
            ku8 ku8Var2 = ku8VarArr[i];
            if (ku8Var2 != null) {
                hashMap.put(Integer.valueOf(ku8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ce7.e1().getStringSet("settingsSearchRecent2", null);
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
                        pd7 pd7Var = new pd7(readString, strArr, serializedData.readString(false));
                        pd7Var.d = readInt32;
                        arrayList.add(pd7Var);
                    } else if (readInt322 == 1 && (ku8Var = (ku8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        ku8Var.g = readInt32;
                        arrayList.add(ku8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new sn7(this, (byte) 10));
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
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3 = na9Var.f;
        View view = na9Var.a;
        ku8 ku8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((kg5) view).setText(sc6.M0(2131745189, null));
                    return;
                }
                return;
            }
            ((m65) view).setText(sc6.M0(2131745202, null));
            return;
        }
        rea reaVar = (rea) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                ku8 ku8Var2 = (ku8) arrayList.get(i);
                if (i > 0) {
                    ku8Var = (ku8) this.r.get(i - 1);
                }
                if (ku8Var != null && ku8Var.e == ku8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = ku8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = ku8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                reaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int k = ks2.k(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + k);
            String[] strArr2 = ((pd7) this.s.get(k)).b;
            if (k < this.r.size() - 1) {
                z2 = true;
            }
            reaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof ku8) {
                ku8 ku8Var3 = (ku8) obj;
                String str = ku8Var3.a;
                String[] strArr3 = ku8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                reaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof pd7) {
                pd7 pd7Var = (pd7) obj;
                String str2 = pd7Var.a;
                String[] strArr4 = pd7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                reaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int k2 = ks2.k(1, i, arrayList2);
        pd7 pd7Var2 = (pd7) this.d.get(k2);
        String str3 = pd7Var2.a;
        String[] strArr5 = pd7Var2.b;
        if (k2 < arrayList2.size() - 1) {
            z2 = true;
        }
        reaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View reaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                reaVar = new kg5(context, 16);
            } else {
                reaVar = new m65(context, null);
            }
        } else {
            reaVar = new rea(context);
        }
        reaVar.setLayoutParams(new z99(-1, -2));
        return new na9(reaVar);
    }
}
