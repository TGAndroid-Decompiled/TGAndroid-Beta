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
public class uu8 extends t99 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public tu8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public lr8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public uu8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (ye7.t1(i).N3() && !aec.h(i).p()) {
            return false;
        }
        if (i2 != -1 && ye7.t1(i).E0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static tu8[] H(final e eVar) {
        tu8 tu8Var;
        tu8 tu8Var2;
        tu8 tu8Var3;
        tu8 tu8Var4;
        tu8 tu8Var5;
        tu8 tu8Var6;
        tu8 tu8Var7;
        tu8 tu8Var8;
        tu8 tu8Var9;
        tu8 tu8Var10;
        tu8 tu8Var11;
        tu8 tu8Var12;
        tu8 tu8Var13;
        tu8 tu8Var14;
        tu8 tu8Var15;
        tu8 tu8Var16;
        tu8 tu8Var17;
        tu8 tu8Var18;
        tu8 tu8Var19;
        tu8 tu8Var20;
        tu8 tu8Var21;
        tu8 tu8Var22;
        tu8 tu8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        tu8 tu8Var24 = new tu8(500, nd6.L0(2131751197), 0, new lr8(eVar, eVar.getResourceProvider(), (byte) 14));
        tu8 tu8Var25 = new tu8(501, nd6.L0(2131752486), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var25.h = "tg://settings/edit/change-number";
        tu8 tu8Var26 = new tu8(502, nd6.L0(2131754461), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var26.h = "tg://settings/edit/add-account";
        tu8 tu8Var27 = new tu8(1, nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var27.h = "tg://settings/notifications";
        tu8 tu8Var28 = new tu8(2, nd6.L0(2131747573), nd6.L0(2131747617), 2131232268, new su8(eVar, (byte) 3));
        tu8Var28.h = "tg://settings/notifications/private-chats";
        tu8 tu8Var29 = new tu8(3, nd6.L0(2131747602), nd6.L0(2131747617), 2131232268, new su8(eVar, (byte) 15));
        tu8Var29.h = "tg://settings/notifications/groups";
        tu8 tu8Var30 = new tu8(4, nd6.L0(2131747616), nd6.L0(2131747617), 2131232268, new bx1(eVar, (byte) 11));
        tu8Var30.h = "tg://settings/notifications/channels";
        tu8 tu8Var31 = new tu8(5, nd6.L0(2131742899), "callsSectionRow", nd6.L0(2131747617), 2131232268, new bx1(eVar, (byte) 23));
        tu8 tu8Var32 = new tu8(6, nd6.L0(2131753694), "badgeNumberSection", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var33 = new tu8(7, nd6.L0(2131748941), "inappSectionRow", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var34 = new tu8(8, nd6.L0(2131751723), "contactJoinedRow", nd6.L0(2131747617), 2131232268, new bx1(eVar, (byte) 27));
        tu8Var34.h = "tg://settings/notifications/new-contacts";
        tu8 tu8Var35 = new tu8(9, nd6.L0(2131746923), "pinnedMessageRow", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var35.h = "tg://settings/notifications/pinned-messages";
        tu8 tu8Var36 = new tu8(10, nd6.L0(2131745807), "resetNotificationsRow", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var36.h = "tg://settings/notifications/reset";
        tu8 tu8Var37 = new tu8(11, nd6.L0(2131747571), "notificationsServiceRow", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var38 = new tu8(12, nd6.L0(2131747570), "notificationsServiceConnectionRow", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var39 = new tu8(13, nd6.L0(2131745970), "repeatRow", nd6.L0(2131747617), 2131232268, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var40 = new tu8(100, nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var40.h = "tg://settings/privacy";
        tu8 tu8Var41 = new tu8(109, nd6.L0(2131743561), nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var41.h = "tg://settings/privacy/2sv";
        tu8 tu8Var42 = new tu8(124, nd6.L0(2131753811), nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (aec.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w70());
                            return;
                        }
                        return;
                    default:
                        if (!aec.h(i).p()) {
                            d41 b0 = d41.b0(eVar2);
                            b0.getClass();
                            c31 c31Var = new c31(b0.X(), null);
                            c31Var.h(2131624342, new String[0]);
                            String M0 = nd6.M0(2131746452, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            c31Var.b.setText(spannableStringBuilder);
                            c31Var.b.setSingleLine(false);
                            c31Var.b.setMaxLines(2);
                            b0.b(c31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        tu8Var42.h = "tg://settings/privacy/auto-delete";
        tu8 tu8Var43 = new tu8(108, nd6.L0(2131747352), nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var43.h = "tg://settings/privacy/passcode";
        tu8 tu8Var44 = null;
        if (rha.i1) {
            tu8Var = tu8Var41;
            tu8Var2 = new tu8(125, nd6.L0(2131751135), "emailLoginRow", nd6.L0(2131746468), 2131232041, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            return;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            return;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            return;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            return;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            return;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            return;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            return;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            return;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            return;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ia6) arrayList.get(i)).f) {
                                        oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            return;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            return;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var2.h = "tg://settings/privacy/login-email";
        } else {
            tu8Var = tu8Var41;
            tu8Var2 = null;
        }
        tu8 tu8Var45 = new tu8(101, nd6.L0(2131753642), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var45.h = "tg://settings/privacy/blocked";
        tu8 tu8Var46 = new tu8(110, nd6.L0(2131745247), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var46.h = "tg://settings/devices";
        tu8 tu8Var47 = new tu8(105, nd6.L0(2131746487), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var47.h = "tg://settings/privacy/phone-number/";
        tu8 tu8Var48 = new tu8(102, nd6.L0(2131746512), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var48.h = "tg://settings/privacy/last-seen";
        tu8 tu8Var49 = new tu8(103, nd6.L0(2131746474), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var49.h = "tg://settings/privacy/profile-photos";
        tu8 tu8Var50 = new tu8(104, nd6.L0(2131746534), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var50.h = "tg://settings/privacy/forwards";
        tu8 tu8Var51 = new tu8(122, nd6.L0(2131746497), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var51.h = "tg://settings/privacy/calls/p2p";
        tu8 tu8Var52 = new tu8(106, nd6.L0(2131752545), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var52.h = "tg://settings/privacy/calls";
        tu8 tu8Var53 = new tu8(107, nd6.L0(2131746514), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var53.h = "tg://settings/privacy/invites";
        tu8 tu8Var54 = new tu8(123, nd6.L0(2131746455), nd6.L0(2131746468), 2131232361, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b) {
                    case 0:
                        if (aec.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w70());
                            return;
                        }
                        return;
                    default:
                        if (!aec.h(i).p()) {
                            d41 b0 = d41.b0(eVar2);
                            b0.getClass();
                            c31 c31Var = new c31(b0.X(), null);
                            c31Var.h(2131624342, new String[0]);
                            String M0 = nd6.M0(2131746452, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            c31Var.b.setText(spannableStringBuilder);
                            c31Var.b.setSingleLine(false);
                            c31Var.b.setMaxLines(2);
                            b0.b(c31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        tu8Var54.h = "tg://settings/privacy/voice";
        if (ye7.t1(currentAccount).m4.T0.f()) {
            tu8Var3 = tu8Var54;
            tu8Var4 = new tu8(121, nd6.L0(2131754132), "newChatsRow", nd6.L0(2131746468), 2131232041, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (aec.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
            tu8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            tu8Var3 = tu8Var54;
            tu8Var4 = null;
        }
        tu8 tu8Var55 = new tu8(112, nd6.L0(2131751529), "deleteAccountRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var55.h = "tg://settings/privacy/self-destruct";
        tu8 tu8Var56 = new tu8(113, nd6.L0(2131746494), "paymentsClearRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        tu8 tu8Var57 = new tu8(114, nd6.L0(2131742510), nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var57.h = "tg://settings/privacy/active-websites";
        tu8 tu8Var58 = new tu8(115, nd6.L0(2131743917), "contactsDeleteRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        tu8 tu8Var59 = new tu8(116, nd6.L0(2131743919), "contactsSyncRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        tu8 tu8Var60 = new tu8(117, nd6.L0(2131744033), "contactsSuggestRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        tu8 tu8Var61 = new tu8(118, nd6.L0(2131748411), "secretMapRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        tu8 tu8Var62 = new tu8(119, nd6.L0(2131745380), "secretWebpageRow", nd6.L0(2131746468), 2131232041, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        tu8 tu8Var63 = new tu8(120, nd6.L0(2131751388), 2131232029, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var63.h = "tg://settings/devices";
        tu8 tu8Var64 = new tu8(121, nd6.L0(2131743829), "terminateAllSessionsRow", nd6.L0(2131751388), 2131232029, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var64.h = "tg://settings/devices/terminate-sessions";
        tu8 tu8Var65 = new tu8(122, nd6.L0(2131748639), nd6.L0(2131751388), 2131232029, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var65.h = "tg://settings/devices/link-desktop";
        tu8 tu8Var66 = new tu8(200, nd6.L0(2131751610), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var66.h = "tg://settings/privacy/data-settings";
        tu8 tu8Var67 = new tu8(201, nd6.L0(2131751609), "usageSectionRow", nd6.L0(2131751610), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8 tu8Var68 = new tu8(202, nd6.L0(2131744441), nd6.L0(2131751610), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var68.h = "tg://settings/data/storage";
        tu8 tu8Var69 = new tu8(203, nd6.L0(2131748782), "keepMediaRow", nd6.L0(2131751610), nd6.L0(2131744441), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i < 4) {
                        if (aec.h(i).o()) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8 tu8Var70 = new tu8(204, nd6.L0(2131752008), "cacheRow", nd6.L0(2131751610), nd6.L0(2131744441), 2131232028, new su8(eVar, (byte) 0));
        tu8 tu8Var71 = new tu8(205, nd6.L0(2131748496), "databaseRow", nd6.L0(2131751610), nd6.L0(2131744441), 2131232028, new su8(eVar, (byte) 1));
        tu8 tu8Var72 = new tu8(206, nd6.L0(2131748020), nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 2));
        tu8Var72.h = "tg://settings/data/usage";
        tu8 tu8Var73 = new tu8(207, nd6.L0(2131753728), "mediaDownloadSectionRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 4));
        tu8 tu8Var74 = new tu8(208, nd6.L0(2131742483), nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 5));
        tu8 tu8Var75 = new tu8(209, nd6.L0(2131742485), nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 6));
        tu8 tu8Var76 = new tu8(210, nd6.L0(2131742484), nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 7));
        tu8 tu8Var77 = new tu8(211, nd6.L0(2131745806), "resetDownloadRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 8));
        tu8Var77.h = "tg://settings/data/auto-download/reset";
        tu8 tu8Var78 = new tu8(215, nd6.L0(2131744059), "streamSectionRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 9));
        tu8 tu8Var79 = new tu8(216, nd6.L0(2131751077), "enableStreamRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 11));
        tu8 tu8Var80 = new tu8(217, nd6.L0(2131752545), "callsSectionRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 12));
        tu8 tu8Var81 = new tu8(218, nd6.L0(2131742849), "useLessDataForCallsRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 13));
        tu8Var81.h = "tg://settings/data/use-less-data";
        tu8 tu8Var82 = new tu8(219, nd6.L0(2131742878), "quickRepliesRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 14));
        tu8 tu8Var83 = new tu8(220, nd6.L0(2131746296), nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 16));
        tu8Var83.h = "tg://settings/data/proxy";
        tu8 tu8Var84 = new tu8(111, nd6.L0(2131746538), "clearDraftsRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 17));
        tu8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        tu8 tu8Var85 = new tu8(222, nd6.L0(2131745625), "saveToGallerySectionRow", nd6.L0(2131751610), 2131232028, new su8(eVar, (byte) 18));
        tu8 tu8Var86 = new tu8(223, nd6.L0(2131745615), "saveToGalleryPeerRow", nd6.L0(2131751610), nd6.L0(2131745625), 2131232028, new su8(eVar, (byte) 19));
        tu8Var86.h = "tg://settings/data/save-to-photos/chats";
        tu8 tu8Var87 = new tu8(224, nd6.L0(2131745622), "saveToGalleryGroupsRow", nd6.L0(2131751610), nd6.L0(2131745625), 2131232028, new su8(eVar, (byte) 20));
        tu8Var87.h = "tg://settings/data/save-to-photos/groups";
        tu8 tu8Var88 = new tu8(225, nd6.L0(2131745624), "saveToGalleryChannelsRow", nd6.L0(2131751610), nd6.L0(2131745625), 2131232028, new bx1(eVar, (byte) 6));
        tu8Var88.h = "tg://settings/data/save-to-photos/channels";
        tu8 tu8Var89 = new tu8(300, nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 7));
        tu8Var89.h = "tg://settings/appearance/themes";
        tu8 tu8Var90 = new tu8(301, nd6.L0(2131743812), "textSizeHeaderRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 8));
        tu8Var90.h = "tg://settings/appearance/text-size";
        tu8 tu8Var91 = new tu8(302, nd6.L0(2131752499), nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 9));
        tu8Var91.h = "tg://settings/appearance/wallpapers";
        tu8 tu8Var92 = new tu8(303, nd6.L0(2131745234), null, nd6.L0(2131752143), nd6.L0(2131752177), 2131232030, new bx1(eVar, (byte) 10));
        tu8 tu8Var93 = new tu8(304, nd6.L0(2131745803), "resetRow", nd6.L0(2131752143), nd6.L0(2131752177), 2131232030, new bx1(eVar, (byte) 12));
        tu8 tu8Var94 = new tu8(306, nd6.L0(2131751944), "themeHeaderRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 13));
        tu8 tu8Var95 = new tu8(319, nd6.L0(2131752827), null, nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 14));
        tu8 tu8Var96 = new tu8(320, nd6.L0(2131751645), "createNewThemeRow", nd6.L0(2131752143), nd6.L0(2131752827), 2131232030, new bx1(eVar, (byte) 15));
        tu8Var96.h = "tg://settings/appearance/themes/create";
        tu8 tu8Var97 = new tu8(321, nd6.L0(2131752789), "bubbleRadiusHeaderRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 17));
        tu8Var97.h = "tg://settings/appearance/message-corners";
        tu8 tu8Var98 = new tu8(322, nd6.L0(2131752158), "chatListHeaderRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 18));
        tu8 tu8Var99 = new tu8(323, nd6.L0(2131752155), "swipeGestureHeaderRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 19));
        tu8 tu8Var100 = new tu8(324, nd6.L0(2131754201), "appIconHeaderRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 20));
        tu8Var100.h = "tg://settings/appearance/app-icon";
        tu8 tu8Var101 = new tu8(305, nd6.L0(2131753745), nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 21));
        tu8 tu8Var102 = new tu8(328, nd6.L0(2131747948), "nextMediaTapRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 22));
        tu8Var102.h = "tg://settings/appearance/tap-for-next-media";
        tu8 tu8Var103 = new tu8(327, nd6.L0(2131746122), "raiseToListenRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 24));
        tu8Var103.h = "tg://settings/data/raise-to-listen";
        tu8 tu8Var104 = new tu8(310, nd6.L0(2131746120), "raiseToSpeakRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 25));
        tu8Var104.h = "tg://settings/data/raise-to-speak";
        tu8 tu8Var105 = new tu8(326, nd6.L0(2131747127), "pauseOnMediaRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 26));
        tu8Var105.h = "tg://settings/data/pause-music";
        tu8 tu8Var106 = new tu8(325, nd6.L0(2131748161), "bluetoothScoRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 28));
        tu8 tu8Var107 = new tu8(308, nd6.L0(2131751371), "directShareRow", nd6.L0(2131752143), 2131232030, new bx1(eVar, (byte) 29));
        tu8 tu8Var108 = new tu8(311, nd6.L0(2131745328), "sendByEnterRow", nd6.L0(2131752143), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var109 = new tu8(318, nd6.L0(2131751300), "distanceRow", nd6.L0(2131752143), 2131232030, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var110 = new tu8(600, nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var110.h = "tg://settings/appearance/stickers-and-emoji";
        tu8 tu8Var111 = new tu8(601, nd6.L0(2131744023), "suggestRow", nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var112 = new tu8(602, nd6.L0(2131750766), "featuredStickersHeaderRow", nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var113 = new tu8(603, nd6.L0(2131748401), null, nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var114 = new tu8(604, nd6.L0(2131754089), null, nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var114.h = "tg://settings/appearance/stickers-and-emoji/archived";
        tu8 tu8Var115 = new tu8(605, nd6.L0(2131754094), null, nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var116 = new tu8(606, nd6.L0(2131748756), "largeEmojiRow", nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        tu8 tu8Var117 = new tu8(607, nd6.L0(2131748444), null, nd6.L0(2131746763), nd6.L0(2131748572), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var118 = new tu8(608, nd6.L0(2131751129), null, nd6.L0(2131744482), 2131231517, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        tu8 tu8Var119 = new tu8(609, nd6.L0(2131744037), "suggestAnimatedEmojiRow", nd6.L0(2131744482), nd6.L0(2131751129), 2131231517, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var119.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        tu8 tu8Var120 = new tu8(610, nd6.L0(2131750768), "featuredStickersHeaderRow", nd6.L0(2131744482), nd6.L0(2131751129), 2131231517, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var121 = new tu8(611, nd6.L0(2131751283), null, nd6.L0(2131744482), 2131232044, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var121.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        tu8 tu8Var122 = new tu8(700, nd6.L0(2131750624), null, 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var122.h = "tg://settings/folders";
        tu8 tu8Var123 = new tu8(701, nd6.L0(2131751649), "createFilterRow", nd6.L0(2131750624), 2131232032, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var123.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            tu8Var5 = tu8Var123;
            tu8Var6 = tu8Var114;
            tu8Var7 = tu8Var116;
            tu8Var8 = tu8Var118;
            tu8Var9 = new tu8(800, nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            return;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            return;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            return;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            return;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            return;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            return;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            return;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            return;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            return;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ia6) arrayList.get(i)).f) {
                                        oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            return;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            return;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var5 = tu8Var123;
            tu8Var6 = tu8Var114;
            tu8Var7 = tu8Var116;
            tu8Var8 = tu8Var118;
            tu8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            tu8Var10 = new tu8(801, nd6.L0(2131746695), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            return;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            return;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            return;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            return;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            return;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            return;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            return;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            return;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            return;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ia6) arrayList.get(i)).f) {
                                        oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            return;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            return;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            tu8Var11 = new tu8(802, nd6.L0(2131746704), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            return;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            return;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            return;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            return;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            return;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            return;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            return;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            return;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            return;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ia6) arrayList.get(i)).f) {
                                        oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            return;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            return;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            tu8Var12 = new tu8(803, nd6.L0(2131746661), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (aec.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
        } else {
            tu8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            tu8Var13 = new tu8(804, nd6.L0(2131746709), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (aec.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
        } else {
            tu8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            tu8Var14 = new tu8(805, nd6.L0(2131746659), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i < 4) {
                            if (aec.h(i).o()) {
                                i++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
        } else {
            tu8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            tu8Var15 = new tu8(806, nd6.L0(2131746689), nd6.L0(2131743852), 2131232368, new su8(eVar, (byte) 10));
        } else {
            tu8Var15 = null;
        }
        if (F(currentAccount, 4)) {
            tu8Var16 = new tu8(807, nd6.L0(2131746680), nd6.L0(2131743852), 2131232368, new su8(eVar, (byte) 21));
        } else {
            tu8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            tu8Var17 = new tu8(808, nd6.L0(2131746673), nd6.L0(2131743852), 2131232368, new bx1(eVar, (byte) 16));
        } else {
            tu8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            tu8Var18 = new tu8(809, nd6.L0(2131746722), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            return;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            return;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            return;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            return;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            return;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            tu8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            tu8Var19 = new tu8(810, nd6.L0(2131746684), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            return;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            return;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            return;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            return;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            return;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            tu8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            tu8Var20 = new tu8(811, nd6.L0(2131746719), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            return;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            return;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            return;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            return;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            return;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            tu8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            tu8Var21 = new tu8(812, nd6.L0(2131746717), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            return;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            return;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            return;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            return;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            return;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            tu8Var21 = null;
        }
        if (F(currentAccount, 12)) {
            tu8Var22 = new tu8(813, nd6.L0(2131746701), nd6.L0(2131743852), 2131232368, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            return;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            return;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            return;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            return;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            return;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            return;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            return;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            return;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            return;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            return;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            return;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            return;
                    }
                }
            });
        } else {
            tu8Var22 = null;
        }
        tu8 tu8Var124 = new tu8(900, nd6.L0(2131746763), null, 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var124.h = "tg://settings/power-saving";
        tu8 tu8Var125 = new tu8(901, nd6.L0(2131748572), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var125.h = "tg://settings/power-saving/stickers";
        tu8 tu8Var126 = new tu8(902, nd6.L0(2131748584), null, nd6.L0(2131746763), nd6.L0(2131748572), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var127 = new tu8(903, nd6.L0(2131748586), null, nd6.L0(2131746763), nd6.L0(2131748572), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var128 = new tu8(904, nd6.L0(2131748577), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8Var128.h = "tg://settings/power-saving/emoji";
        tu8 tu8Var129 = new tu8(905, nd6.L0(2131748584), null, nd6.L0(2131746763), nd6.L0(2131748577), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        return;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        return;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        return;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        return;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        return;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        return;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        return;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        return;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        return;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        return;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        return;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        return;
                }
            }
        });
        tu8 tu8Var130 = new tu8(906, nd6.L0(2131748583), null, nd6.L0(2131746763), nd6.L0(2131748577), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var131 = new tu8(907, nd6.L0(2131748586), null, nd6.L0(2131746763), nd6.L0(2131748577), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var132 = new tu8(908, nd6.L0(2131748578), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var132.h = "tg://settings/power-saving/effects";
        tu8 tu8Var133 = new tu8(909, nd6.L0(2131748581), null, nd6.L0(2131746763), nd6.L0(2131748578), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var133.h = "tg://settings/power-saving/background";
        tu8 tu8Var134 = new tu8(910, nd6.L0(2131748569), null, nd6.L0(2131746763), nd6.L0(2131748578), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var135 = new tu8(911, nd6.L0(2131748573), null, nd6.L0(2131746763), nd6.L0(2131748578), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        if (rha.o() >= 1) {
            tu8Var23 = new tu8(326, nd6.L0(2131748580), null, nd6.L0(2131746763), nd6.L0(2131748578), 2131232024, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            return;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            return;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            return;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            return;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            return;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            return;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            return;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            return;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            return;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ia6) arrayList.get(i)).f) {
                                        oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            return;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            return;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var23 = null;
        }
        tu8 tu8Var136 = new tu8(912, nd6.L0(2131748574), null, nd6.L0(2131746763), nd6.L0(2131748578), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var137 = new tu8(913, nd6.L0(2131748579), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var137.h = "tg://settings/power-saving/call-animations";
        tu8 tu8Var138 = new tu8(214, nd6.L0(2131748582), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var138.h = "tg://settings/power-saving/videos";
        tu8 tu8Var139 = new tu8(213, nd6.L0(2131748585), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var139.h = "tg://settings/power-saving/gifs";
        tu8 tu8Var140 = new tu8(914, nd6.L0(2131748568), nd6.L0(2131746763), 2131232024, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var140.h = "tg://settings/power-saving/transitions";
        tu8 tu8Var141 = new tu8(400, nd6.L0(2131748776), 2131232035, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var141.h = "tg://settings/language";
        tu8 tu8Var142 = new tu8(405, nd6.L0(2131745023), nd6.L0(2131748776), 2131232035, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var142.h = "tg://settings/language/show-button";
        if (ye7.t1(currentAccount).j4.r()) {
            tu8 tu8Var143 = new tu8(406, nd6.L0(2131751291), nd6.L0(2131748776), 2131232035, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            return;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            return;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            return;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            return;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            return;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            return;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            return;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            return;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            return;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            return;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            return;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i < arrayList.size()) {
                                    if (((ia6) arrayList.get(i)).f) {
                                        oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            return;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            return;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            return;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var143.h = "tg://settings/language/do-not-translate";
            tu8Var44 = tu8Var143;
        }
        tu8 tu8Var144 = new tu8(402, nd6.L0(2131753947), nd6.L0(2131745175), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var144.h = "tg://settings/ask-question";
        tu8 tu8Var145 = new tu8(403, nd6.L0(2131743863), nd6.L0(2131745175), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var145.h = "tg://settings/faq";
        tu8 tu8Var146 = new tu8(404, nd6.L0(2131746480), nd6.L0(2131745175), 2131232034, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        return;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        return;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        return;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        return;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        return;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        return;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        return;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        return;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        return;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        return;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        return;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i < arrayList.size()) {
                                if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        return;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        return;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        return;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var146.h = "tg://settings/privacy-policy";
        return new tu8[]{tu8Var24, tu8Var25, tu8Var26, tu8Var27, tu8Var28, tu8Var29, tu8Var30, tu8Var31, tu8Var32, tu8Var33, tu8Var34, tu8Var35, tu8Var36, tu8Var37, tu8Var38, tu8Var39, tu8Var40, tu8Var, tu8Var42, tu8Var43, tu8Var2, tu8Var45, tu8Var46, tu8Var47, tu8Var48, tu8Var49, tu8Var50, tu8Var51, tu8Var52, tu8Var53, tu8Var3, tu8Var4, tu8Var55, tu8Var56, tu8Var57, tu8Var58, tu8Var59, tu8Var60, tu8Var61, tu8Var62, tu8Var63, tu8Var64, tu8Var65, tu8Var66, tu8Var67, tu8Var68, tu8Var69, tu8Var70, tu8Var71, tu8Var72, tu8Var73, tu8Var74, tu8Var75, tu8Var76, tu8Var77, tu8Var78, tu8Var79, tu8Var80, tu8Var81, tu8Var82, tu8Var83, tu8Var84, tu8Var85, tu8Var86, tu8Var87, tu8Var88, tu8Var89, tu8Var90, tu8Var91, tu8Var92, tu8Var93, tu8Var94, tu8Var95, tu8Var96, tu8Var97, tu8Var98, tu8Var99, tu8Var100, tu8Var101, tu8Var102, tu8Var103, tu8Var104, tu8Var105, tu8Var106, tu8Var107, tu8Var108, tu8Var109, tu8Var110, tu8Var111, tu8Var112, tu8Var113, tu8Var6, tu8Var115, tu8Var7, tu8Var117, tu8Var8, tu8Var119, tu8Var120, tu8Var121, tu8Var122, tu8Var5, tu8Var9, tu8Var10, tu8Var11, tu8Var12, tu8Var13, tu8Var14, tu8Var15, tu8Var16, tu8Var17, tu8Var18, tu8Var19, tu8Var20, tu8Var21, tu8Var22, tu8Var124, tu8Var125, tu8Var126, tu8Var127, tu8Var128, tu8Var129, tu8Var130, tu8Var131, tu8Var132, tu8Var133, tu8Var134, tu8Var135, tu8Var23, tu8Var136, tu8Var137, tu8Var138, tu8Var139, tu8Var140, tu8Var141, tu8Var142, tu8Var44, tu8Var144, tu8Var145, tu8Var146};
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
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
            te4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof tu8) {
                ((tu8) obj2).g = i;
            } else if (obj2 instanceof le7) {
                ((le7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ye7.f1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = ye7.t1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ye7.t1(i).i2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = nd6.M0(2131743861, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new o35(this, (byte) 22));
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
                    ((ProfileActivity) this.e).P.d.setText(nd6.M0(2131745173, null));
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
            f();
            return;
        }
        aq3 aq3Var = Utilities.g;
        lr8 lr8Var = new lr8(this, str, (byte) 16);
        this.y = lr8Var;
        aq3Var.d(lr8Var, 300L);
    }

    public final void J() {
        String[] strArr;
        tu8 tu8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            tu8[] tu8VarArr = this.c;
            if (i >= tu8VarArr.length) {
                break;
            }
            tu8 tu8Var2 = tu8VarArr[i];
            if (tu8Var2 != null) {
                hashMap.put(Integer.valueOf(tu8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ye7.f1().getStringSet("settingsSearchRecent2", null);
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
                        le7 le7Var = new le7(readString, strArr, serializedData.readString(false));
                        le7Var.d = readInt32;
                        arrayList.add(le7Var);
                    } else if (readInt322 == 1 && (tu8Var = (tu8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        tu8Var.g = readInt32;
                        arrayList.add(tu8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new jo7(this, (byte) 10));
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        tu8 tu8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((fh5) view).setText(nd6.M0(2131745165, null));
                    return;
                }
                return;
            }
            ((h75) view).setText(nd6.M0(2131745178, null));
            return;
        }
        xea xeaVar = (xea) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                tu8 tu8Var2 = (tu8) arrayList.get(i);
                if (i > 0) {
                    tu8Var = (tu8) this.r.get(i - 1);
                }
                if (tu8Var != null && tu8Var.e == tu8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = tu8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = tu8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                xeaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int k = ht2.k(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + k);
            String[] strArr2 = ((le7) this.s.get(k)).b;
            if (k < this.r.size() - 1) {
                z2 = true;
            }
            xeaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof tu8) {
                tu8 tu8Var3 = (tu8) obj;
                String str = tu8Var3.a;
                String[] strArr3 = tu8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                xeaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof le7) {
                le7 le7Var = (le7) obj;
                String str2 = le7Var.a;
                String[] strArr4 = le7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                xeaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int k2 = ht2.k(1, i, arrayList2);
        le7 le7Var2 = (le7) this.d.get(k2);
        String str3 = le7Var2.a;
        String[] strArr5 = le7Var2.b;
        if (k2 < arrayList2.size() - 1) {
            z2 = true;
        }
        xeaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View xeaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                xeaVar = new fh5(context, 16);
            } else {
                xeaVar = new h75(context, null);
            }
        } else {
            xeaVar = new xea(context);
        }
        xeaVar.setLayoutParams(new ja9(-1, -2));
        return new xa9(xeaVar);
    }
}
