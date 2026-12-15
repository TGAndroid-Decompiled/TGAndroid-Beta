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
public class g19 extends zf9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public f19[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public j09 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public g19(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (ij7.s1(i).N3() && !wkc.h(i).p()) {
            return false;
        }
        if (i2 != -1 && ij7.s1(i).G0.get(i2, -1) == -1) {
            return false;
        }
        return true;
    }

    public static boolean G(int i, int i2) {
        if (i2 >= 1000 && i2 <= 1009) {
            if (DictationAsr.I(i)) {
                if (i2 == 1006 && !DictationAsr.m()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static f19[] I(final e eVar) {
        f19 f19Var;
        f19 f19Var2;
        f19 f19Var3;
        f19 f19Var4;
        f19 f19Var5;
        f19 f19Var6;
        f19 f19Var7;
        f19 f19Var8;
        f19 f19Var9;
        f19 f19Var10;
        int i;
        f19 f19Var11;
        int i2;
        f19 f19Var12;
        f19 f19Var13;
        f19 f19Var14;
        f19 f19Var15;
        f19 f19Var16;
        f19 f19Var17;
        f19 f19Var18;
        f19 f19Var19;
        f19 f19Var20;
        f19 f19Var21;
        f19 f19Var22;
        f19 f19Var23;
        final int currentAccount = eVar.getCurrentAccount();
        f19 f19Var24 = new f19(500, fi6.L0(2131751223), 0, new j09(eVar, eVar.getResourceProvider(), (byte) 1));
        f19 f19Var25 = new f19(501, fi6.L0(2131752512), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var25.h = "tg://settings/edit/change-number";
        f19 f19Var26 = new f19(502, fi6.L0(2131754461), 0, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var26.h = "tg://settings/edit/add-account";
        f19 f19Var27 = new f19(1, fi6.L0(2131747564), 2131232272, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var27.h = "tg://settings/notifications";
        f19 f19Var28 = new f19(2, fi6.L0(2131747520), fi6.L0(2131747564), 2131232272, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var28.h = "tg://settings/notifications/private-chats";
        f19 f19Var29 = new f19(3, fi6.L0(2131747549), fi6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 11));
        f19Var29.h = "tg://settings/notifications/groups";
        f19 f19Var30 = new f19(4, fi6.L0(2131747563), fi6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 23));
        f19Var30.h = "tg://settings/notifications/channels";
        f19 f19Var31 = new f19(5, fi6.L0(2131742833), "callsSectionRow", fi6.L0(2131747564), 2131232272, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var32 = new f19(6, fi6.L0(2131753719), "badgeNumberSection", fi6.L0(2131747564), 2131232272, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var33 = new f19(7, fi6.L0(2131748940), "inappSectionRow", fi6.L0(2131747564), 2131232272, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var34 = new f19(8, fi6.L0(2131751749), "contactJoinedRow", fi6.L0(2131747564), 2131232272, new hh0(eVar, (byte) 28));
        f19Var34.h = "tg://settings/notifications/new-contacts";
        f19 f19Var35 = new f19(9, fi6.L0(2131746870), "pinnedMessageRow", fi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var35.h = "tg://settings/notifications/pinned-messages";
        f19 f19Var36 = new f19(10, fi6.L0(2131745751), "resetNotificationsRow", fi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var36.h = "tg://settings/notifications/reset";
        f19 f19Var37 = new f19(11, fi6.L0(2131747518), "notificationsServiceRow", fi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var38 = new f19(12, fi6.L0(2131747517), "notificationsServiceConnectionRow", fi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var39 = new f19(13, fi6.L0(2131745915), "repeatRow", fi6.L0(2131747564), 2131232272, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var40 = new f19(100, fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var40.h = "tg://settings/privacy";
        f19 f19Var41 = new f19(109, fi6.L0(2131743496), fi6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var41.h = "tg://settings/privacy/2sv";
        f19 f19Var42 = new f19(124, fi6.L0(2131753836), fi6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (wkc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!wkc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = fi6.M0(2131746399, null);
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
        f19Var42.h = "tg://settings/privacy/auto-delete";
        f19 f19Var43 = new f19(108, fi6.L0(2131747299), fi6.L0(2131746415), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var43.h = "tg://settings/privacy/passcode";
        f19 f19Var44 = null;
        if (doa.i1) {
            f19Var = f19Var41;
            f19Var2 = new f19(125, fi6.L0(2131751161), "emailLoginRow", fi6.L0(2131746415), 2131232045, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.c0(360928);
                            ef6Var.b0(256);
                            return;
                        case 1:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(360928);
                            ef6Var2.b0(32768);
                            return;
                        case 2:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(1024);
                            return;
                        case 5:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.b0(2048);
                            return;
                        case 6:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            while (true) {
                                ArrayList arrayList = ef6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ye6) arrayList.get(i3)).f) {
                                        ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(3);
                            ef6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            nw8 nw8Var = new nw8();
                            nw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(nw8Var);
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
            f19Var2.h = "tg://settings/privacy/login-email";
        } else {
            f19Var = f19Var41;
            f19Var2 = null;
        }
        f19 f19Var45 = new f19(101, fi6.L0(2131753667), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var45.h = "tg://settings/privacy/blocked";
        f19 f19Var46 = new f19(110, fi6.L0(2131745185), 2131232045, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var46.h = "tg://settings/devices";
        f19 f19Var47 = new f19(105, fi6.L0(2131746434), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var47.h = "tg://settings/privacy/phone-number/";
        f19 f19Var48 = new f19(102, fi6.L0(2131746459), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var48.h = "tg://settings/privacy/last-seen";
        f19 f19Var49 = new f19(103, fi6.L0(2131746421), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var49.h = "tg://settings/privacy/profile-photos";
        f19 f19Var50 = new f19(104, fi6.L0(2131746481), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var50.h = "tg://settings/privacy/forwards";
        f19 f19Var51 = new f19(122, fi6.L0(2131746444), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var51.h = "tg://settings/privacy/calls/p2p";
        f19 f19Var52 = new f19(106, fi6.L0(2131752571), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var52.h = "tg://settings/privacy/calls";
        f19 f19Var53 = new f19(107, fi6.L0(2131746461), fi6.L0(2131746415), 2131232365, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var53.h = "tg://settings/privacy/invites";
        f19 f19Var54 = new f19(123, fi6.L0(2131746402), fi6.L0(2131746415), 2131232365, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (wkc.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            return;
                        }
                        return;
                    default:
                        if (!wkc.h(i3).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            l31Var.h(2131624345, new String[0]);
                            String M0 = fi6.M0(2131746399, null);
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
        f19Var54.h = "tg://settings/privacy/voice";
        if (ij7.s1(currentAccount).n4.U0.f()) {
            f19Var3 = f19Var54;
            f19Var4 = new f19(121, fi6.L0(2131754156), "newChatsRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                            if (wkc.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new io6(i3));
                    }
                }
            });
            f19Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            f19Var3 = f19Var54;
            f19Var4 = null;
        }
        f19 f19Var55 = new f19(112, fi6.L0(2131751555), "deleteAccountRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var55.h = "tg://settings/privacy/self-destruct";
        f19 f19Var56 = new f19(113, fi6.L0(2131746441), "paymentsClearRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        f19 f19Var57 = new f19(114, fi6.L0(2131742368), fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var57.h = "tg://settings/privacy/active-websites";
        f19 f19Var58 = new f19(115, fi6.L0(2131743852), "contactsDeleteRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        f19 f19Var59 = new f19(116, fi6.L0(2131743854), "contactsSyncRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        f19 f19Var60 = new f19(117, fi6.L0(2131743968), "contactsSuggestRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        f19 f19Var61 = new f19(118, fi6.L0(2131748407), "secretMapRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var61.h = "tg://settings/privacy/data-settings/map-provider";
        f19 f19Var62 = new f19(119, fi6.L0(2131745324), "secretWebpageRow", fi6.L0(2131746415), 2131232045, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var62.h = "tg://settings/privacy/data-settings/link-previews";
        f19 f19Var63 = new f19(120, fi6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var63.h = "tg://settings/devices";
        f19 f19Var64 = new f19(121, fi6.L0(2131743764), "terminateAllSessionsRow", fi6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var64.h = "tg://settings/devices/terminate-sessions";
        f19 f19Var65 = new f19(122, fi6.L0(2131748635), fi6.L0(2131751414), 2131232033, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var65.h = "tg://settings/devices/link-desktop";
        f19 f19Var66 = new f19(200, fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var66.h = "tg://settings/privacy/data-settings";
        f19 f19Var67 = new f19(201, fi6.L0(2131751635), "usageSectionRow", fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var68 = new f19(202, fi6.L0(2131744376), fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var68.h = "tg://settings/data/storage";
        f19 f19Var69 = new f19(203, fi6.L0(2131748781), "keepMediaRow", fi6.L0(2131751636), fi6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var70 = new f19(204, fi6.L0(2131752034), "cacheRow", fi6.L0(2131751636), fi6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var71 = new f19(205, fi6.L0(2131748492), "databaseRow", fi6.L0(2131751636), fi6.L0(2131744376), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var72 = new f19(206, fi6.L0(2131748009), fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var72.h = "tg://settings/data/usage";
        f19 f19Var73 = new f19(207, fi6.L0(2131753753), "mediaDownloadSectionRow", fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var74 = new f19(208, fi6.L0(2131742341), fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var75 = new f19(209, fi6.L0(2131742343), fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var76 = new f19(210, fi6.L0(2131742342), fi6.L0(2131751636), 2131232032, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var77 = new f19(211, fi6.L0(2131745750), "resetDownloadRow", fi6.L0(2131751636), 2131232032, new e19(eVar, (byte) 0));
        f19Var77.h = "tg://settings/data/auto-download/reset";
        f19 f19Var78 = new f19(215, fi6.L0(2131743994), "streamSectionRow", fi6.L0(2131751636), 2131232032, new e19(eVar, (byte) 1));
        f19 f19Var79 = new f19(216, fi6.L0(2131751103), "enableStreamRow", fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 7));
        f19 f19Var80 = new f19(217, fi6.L0(2131752571), "callsSectionRow", fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 8));
        f19 f19Var81 = new f19(218, fi6.L0(2131742783), "useLessDataForCallsRow", fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 9));
        f19Var81.h = "tg://settings/data/use-less-data";
        f19 f19Var82 = new f19(219, fi6.L0(2131742812), "quickRepliesRow", fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 10));
        f19 f19Var83 = new f19(220, fi6.L0(2131746243), fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 12));
        f19Var83.h = "tg://settings/data/proxy";
        f19 f19Var84 = new f19(111, fi6.L0(2131746485), "clearDraftsRow", fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 13));
        f19Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        f19 f19Var85 = new f19(222, fi6.L0(2131745569), "saveToGallerySectionRow", fi6.L0(2131751636), 2131232032, new hh0(eVar, (byte) 14));
        f19 f19Var86 = new f19(223, fi6.L0(2131745559), "saveToGalleryPeerRow", fi6.L0(2131751636), fi6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 15));
        f19Var86.h = "tg://settings/data/save-to-photos/chats";
        f19 f19Var87 = new f19(224, fi6.L0(2131745566), "saveToGalleryGroupsRow", fi6.L0(2131751636), fi6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 16));
        f19Var87.h = "tg://settings/data/save-to-photos/groups";
        f19 f19Var88 = new f19(225, fi6.L0(2131745568), "saveToGalleryChannelsRow", fi6.L0(2131751636), fi6.L0(2131745569), 2131232032, new hh0(eVar, (byte) 18));
        f19Var88.h = "tg://settings/data/save-to-photos/channels";
        f19 f19Var89 = new f19(300, fi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 19));
        f19Var89.h = "tg://settings/appearance/themes";
        f19 f19Var90 = new f19(301, fi6.L0(2131743747), "textSizeHeaderRow", fi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 20));
        f19Var90.h = "tg://settings/appearance/text-size";
        f19 f19Var91 = new f19(302, fi6.L0(2131752525), fi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 21));
        f19Var91.h = "tg://settings/appearance/wallpapers";
        f19 f19Var92 = new f19(303, fi6.L0(2131745172), null, fi6.L0(2131752169), fi6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 22));
        f19 f19Var93 = new f19(304, fi6.L0(2131745747), "resetRow", fi6.L0(2131752169), fi6.L0(2131752203), 2131232034, new hh0(eVar, (byte) 24));
        f19 f19Var94 = new f19(306, fi6.L0(2131751970), "themeHeaderRow", fi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 25));
        f19 f19Var95 = new f19(319, fi6.L0(2131752853), null, fi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 26));
        f19 f19Var96 = new f19(320, fi6.L0(2131751671), "createNewThemeRow", fi6.L0(2131752169), fi6.L0(2131752853), 2131232034, new hh0(eVar, (byte) 27));
        f19Var96.h = "tg://settings/appearance/themes/create";
        f19 f19Var97 = new f19(321, fi6.L0(2131752815), "bubbleRadiusHeaderRow", fi6.L0(2131752169), 2131232034, new hh0(eVar, (byte) 29));
        f19Var97.h = "tg://settings/appearance/message-corners";
        f19 f19Var98 = new f19(322, fi6.L0(2131752184), "chatListHeaderRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var99 = new f19(323, fi6.L0(2131752181), "swipeGestureHeaderRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var100 = new f19(324, fi6.L0(2131754225), "appIconHeaderRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var100.h = "tg://settings/appearance/app-icon";
        f19 f19Var101 = new f19(305, fi6.L0(2131753770), fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var102 = new f19(328, fi6.L0(2131747895), "nextMediaTapRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var102.h = "tg://settings/appearance/tap-for-next-media";
        f19 f19Var103 = new f19(327, fi6.L0(2131746069), "raiseToListenRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var103.h = "tg://settings/data/raise-to-listen";
        f19 f19Var104 = new f19(310, fi6.L0(2131746067), "raiseToSpeakRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var104.h = "tg://settings/data/raise-to-speak";
        f19 f19Var105 = new f19(326, fi6.L0(2131747074), "pauseOnMediaRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var105.h = "tg://settings/data/pause-music";
        f19 f19Var106 = new f19(325, fi6.L0(2131748150), "bluetoothScoRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var107 = new f19(308, fi6.L0(2131751397), "directShareRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var108 = new f19(311, fi6.L0(2131745266), "sendByEnterRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var109 = new f19(318, fi6.L0(2131751326), "distanceRow", fi6.L0(2131752169), 2131232034, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var110 = new f19(1000, fi6.L0(2131744864), fi6.L0(2131752169), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var111 = new f19(1001, fi6.L0(2131744861), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var112 = new f19(1002, fi6.L0(2131744895), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var113 = new f19(1003, fi6.L0(2131744869), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var114 = new f19(1004, fi6.L0(2131744877), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var115 = new f19(1005, fi6.L0(2131744896), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var116 = new f19(1006, fi6.L0(2131744894), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var117 = new f19(1007, fi6.L0(2131744838), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var118 = new f19(1008, fi6.L0(2131744836), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var119 = new f19(1009, fi6.L0(2131744840), null, fi6.L0(2131752169), fi6.L0(2131744864), 2131232047, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var120 = new f19(600, fi6.L0(2131744417), 2131232048, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var120.h = "tg://settings/appearance/stickers-and-emoji";
        f19 f19Var121 = new f19(601, fi6.L0(2131743958), "suggestRow", fi6.L0(2131744417), 2131232048, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var122 = new f19(602, fi6.L0(2131750792), "featuredStickersHeaderRow", fi6.L0(2131744417), 2131232048, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var123 = new f19(603, fi6.L0(2131748397), null, fi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var124 = new f19(604, fi6.L0(2131754113), null, fi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        f19 f19Var125 = new f19(605, fi6.L0(2131754118), null, fi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var126 = new f19(606, fi6.L0(2131748752), "largeEmojiRow", fi6.L0(2131744417), 2131232048, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        f19 f19Var127 = new f19(607, fi6.L0(2131748440), null, fi6.L0(2131746710), fi6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var128 = new f19(608, fi6.L0(2131751155), null, fi6.L0(2131744417), 2131231519, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        f19 f19Var129 = new f19(609, fi6.L0(2131743972), "suggestAnimatedEmojiRow", fi6.L0(2131744417), fi6.L0(2131751155), 2131231519, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        f19 f19Var130 = new f19(610, fi6.L0(2131750794), "featuredStickersHeaderRow", fi6.L0(2131744417), fi6.L0(2131751155), 2131231519, new Runnable() {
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
                        if (wkc.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new io6(i3));
                }
            }
        });
        f19 f19Var131 = new f19(611, fi6.L0(2131751309), null, fi6.L0(2131744417), 2131232048, new e19(eVar, (byte) 2));
        f19Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        f19 f19Var132 = new f19(700, fi6.L0(2131750650), null, 2131232036, new hh0(eVar, (byte) 17));
        f19Var132.h = "tg://settings/folders";
        f19 f19Var133 = new f19(701, fi6.L0(2131751675), "createFilterRow", fi6.L0(2131750650), 2131232036, new Runnable() {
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
                        ms9.n(0, eVar2);
                        return;
                    case 3:
                        ms9.n(1, eVar2);
                        return;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new iya());
                        return;
                    case 15:
                        eVar2.presentFragment(new iya());
                        return;
                    case 16:
                        eVar2.presentFragment(new iya());
                        return;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        return;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        return;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        return;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        return;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        return;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        return;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            f19Var5 = f19Var133;
            f19Var6 = f19Var124;
            f19Var7 = f19Var126;
            f19Var8 = f19Var128;
            f19Var9 = new f19(800, fi6.L0(2131743787), 2131232372, new Runnable() {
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
                            ms9.n(0, eVar2);
                            return;
                        case 3:
                            ms9.n(1, eVar2);
                            return;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new iya());
                            return;
                        case 15:
                            eVar2.presentFragment(new iya());
                            return;
                        case 16:
                            eVar2.presentFragment(new iya());
                            return;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 18:
                            iya iyaVar = new iya();
                            iyaVar.s = (byte) 6;
                            iyaVar.h0();
                            eVar2.presentFragment(iyaVar);
                            return;
                        case 19:
                            iya iyaVar2 = new iya();
                            iyaVar2.s = (byte) 2;
                            iyaVar2.h0();
                            eVar2.presentFragment(iyaVar2);
                            return;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 21:
                            iya iyaVar3 = new iya();
                            iyaVar3.s = (byte) 1;
                            iyaVar3.h0();
                            eVar2.presentFragment(iyaVar3);
                            return;
                        case 22:
                            iya iyaVar4 = new iya();
                            iyaVar4.s = (byte) 4;
                            iyaVar4.h0();
                            eVar2.presentFragment(iyaVar4);
                            return;
                        case 23:
                            iya iyaVar5 = new iya();
                            iyaVar5.s = (byte) 3;
                            iyaVar5.h0();
                            eVar2.presentFragment(iyaVar5);
                            return;
                        case 24:
                            iya iyaVar6 = new iya();
                            iyaVar6.s = (byte) 10;
                            iyaVar6.h0();
                            eVar2.presentFragment(iyaVar6);
                            return;
                        case 25:
                            iya iyaVar7 = new iya();
                            iyaVar7.s = (byte) 11;
                            iyaVar7.h0();
                            eVar2.presentFragment(iyaVar7);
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
            f19Var5 = f19Var133;
            f19Var6 = f19Var124;
            f19Var7 = f19Var126;
            f19Var8 = f19Var128;
            f19Var9 = null;
        }
        if (F(currentAccount, 0)) {
            f19Var10 = new f19(801, fi6.L0(2131746642), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var10 = null;
        }
        if (F(currentAccount, 11)) {
            i = 1;
            f19Var11 = new f19(802, fi6.L0(2131746651), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i = 1;
            f19Var11 = null;
        }
        if (F(currentAccount, i)) {
            i2 = 2;
            f19Var12 = new f19(803, fi6.L0(2131746608), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            i2 = 2;
            f19Var12 = null;
        }
        if (F(currentAccount, i2)) {
            f19Var13 = new f19(804, fi6.L0(2131746656), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var13 = null;
        }
        if (F(currentAccount, 8)) {
            f19Var14 = new f19(805, fi6.L0(2131746606), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var14 = null;
        }
        if (F(currentAccount, 3)) {
            f19Var15 = new f19(806, fi6.L0(2131746636), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var15 = null;
        }
        if (F(currentAccount, 4)) {
            f19Var16 = new f19(807, fi6.L0(2131746627), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var16 = null;
        }
        if (F(currentAccount, 5)) {
            f19Var17 = new f19(808, fi6.L0(2131746620), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var17 = null;
        }
        if (F(currentAccount, 9)) {
            f19Var18 = new f19(809, fi6.L0(2131746669), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var18 = null;
        }
        if (F(currentAccount, 6)) {
            f19Var19 = new f19(810, fi6.L0(2131746631), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var19 = null;
        }
        if (F(currentAccount, 7)) {
            f19Var20 = new f19(811, fi6.L0(2131746666), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var20 = null;
        }
        if (F(currentAccount, 10)) {
            f19Var21 = new f19(812, fi6.L0(2131746664), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var21 = null;
        }
        if (F(currentAccount, 12)) {
            f19Var22 = new f19(813, fi6.L0(2131746648), fi6.L0(2131743787), 2131232372, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            return;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            return;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            return;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            return;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            return;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            return;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            return;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            return;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            return;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            return;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            return;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            return;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            return;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            return;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            return;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            return;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            return;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            return;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            return;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            return;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            return;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            return;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            return;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            return;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            return;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            return;
                    }
                }
            });
        } else {
            f19Var22 = null;
        }
        f19 f19Var134 = new f19(900, fi6.L0(2131746710), null, 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var134.h = "tg://settings/power-saving";
        f19 f19Var135 = new f19(901, fi6.L0(2131748568), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var135.h = "tg://settings/power-saving/stickers";
        f19 f19Var136 = new f19(902, fi6.L0(2131748580), null, fi6.L0(2131746710), fi6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var137 = new f19(903, fi6.L0(2131748582), null, fi6.L0(2131746710), fi6.L0(2131748568), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var138 = new f19(904, fi6.L0(2131748573), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var138.h = "tg://settings/power-saving/emoji";
        f19 f19Var139 = new f19(905, fi6.L0(2131748580), null, fi6.L0(2131746710), fi6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var140 = new f19(906, fi6.L0(2131748579), null, fi6.L0(2131746710), fi6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var141 = new f19(907, fi6.L0(2131748582), null, fi6.L0(2131746710), fi6.L0(2131748573), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var142 = new f19(908, fi6.L0(2131748574), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var142.h = "tg://settings/power-saving/effects";
        f19 f19Var143 = new f19(909, fi6.L0(2131748577), null, fi6.L0(2131746710), fi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19Var143.h = "tg://settings/power-saving/background";
        f19 f19Var144 = new f19(910, fi6.L0(2131748565), null, fi6.L0(2131746710), fi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        f19 f19Var145 = new f19(911, fi6.L0(2131748569), null, fi6.L0(2131746710), fi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        return;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        return;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        return;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        return;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        return;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        return;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        return;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        return;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        return;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        return;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        return;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        return;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        return;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        return;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        return;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        return;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        return;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        return;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        return;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        return;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        return;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        return;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        return;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        return;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        return;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        return;
                }
            }
        });
        if (doa.e()) {
            f19Var23 = new f19(326, fi6.L0(2131748576), null, fi6.L0(2131746710), fi6.L0(2131748574), 2131232028, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.c0(360928);
                            ef6Var.b0(256);
                            return;
                        case 1:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(360928);
                            ef6Var2.b0(32768);
                            return;
                        case 2:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(1024);
                            return;
                        case 5:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.b0(2048);
                            return;
                        case 6:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            while (true) {
                                ArrayList arrayList = ef6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ye6) arrayList.get(i3)).f) {
                                        ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(3);
                            ef6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            nw8 nw8Var = new nw8();
                            nw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(nw8Var);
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
            f19Var23 = null;
        }
        f19 f19Var146 = new f19(912, fi6.L0(2131748570), null, fi6.L0(2131746710), fi6.L0(2131748574), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var147 = new f19(913, fi6.L0(2131748575), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var147.h = "tg://settings/power-saving/call-animations";
        f19 f19Var148 = new f19(214, fi6.L0(2131748578), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var148.h = "tg://settings/power-saving/videos";
        f19 f19Var149 = new f19(213, fi6.L0(2131748581), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var149.h = "tg://settings/power-saving/gifs";
        f19 f19Var150 = new f19(914, fi6.L0(2131748564), fi6.L0(2131746710), 2131232028, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var150.h = "tg://settings/power-saving/transitions";
        f19 f19Var151 = new f19(400, fi6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var151.h = "tg://settings/language";
        f19 f19Var152 = new f19(405, fi6.L0(2131744961), fi6.L0(2131748775), 2131232039, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var152.h = "tg://settings/language/show-button";
        if (ij7.s1(currentAccount).l4.s()) {
            f19 f19Var153 = new f19(406, fi6.L0(2131751317), fi6.L0(2131748775), 2131232039, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.c0(360928);
                            ef6Var.b0(256);
                            return;
                        case 1:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(360928);
                            ef6Var2.b0(32768);
                            return;
                        case 2:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.b0(512);
                            return;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 4:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(1024);
                            return;
                        case 5:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.b0(2048);
                            return;
                        case 6:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            while (true) {
                                ArrayList arrayList = ef6Var6.s;
                                if (i3 < arrayList.size()) {
                                    if (((ye6) arrayList.get(i3)).f) {
                                        ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                            return;
                        case 13:
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(3);
                            ef6Var7.b0(2);
                            return;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            return;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 22:
                            nw8 nw8Var = new nw8();
                            nw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(nw8Var);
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
            f19Var153.h = "tg://settings/language/do-not-translate";
            f19Var44 = f19Var153;
        }
        f19 f19Var154 = new f19(402, fi6.L0(2131753971), fi6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var154.h = "tg://settings/ask-question";
        f19 f19Var155 = new f19(403, fi6.L0(2131743798), fi6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var155.h = "tg://settings/faq";
        f19 f19Var156 = new f19(404, fi6.L0(2131746427), fi6.L0(2131745113), 2131232038, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        return;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        return;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        return;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        return;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        return;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i3 < arrayList.size()) {
                                if (((ye6) arrayList.get(i3)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i3, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        return;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        return;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        return;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var156.h = "tg://settings/privacy-policy";
        return new f19[]{f19Var24, f19Var25, f19Var26, f19Var27, f19Var28, f19Var29, f19Var30, f19Var31, f19Var32, f19Var33, f19Var34, f19Var35, f19Var36, f19Var37, f19Var38, f19Var39, f19Var40, f19Var, f19Var42, f19Var43, f19Var2, f19Var45, f19Var46, f19Var47, f19Var48, f19Var49, f19Var50, f19Var51, f19Var52, f19Var53, f19Var3, f19Var4, f19Var55, f19Var56, f19Var57, f19Var58, f19Var59, f19Var60, f19Var61, f19Var62, f19Var63, f19Var64, f19Var65, f19Var66, f19Var67, f19Var68, f19Var69, f19Var70, f19Var71, f19Var72, f19Var73, f19Var74, f19Var75, f19Var76, f19Var77, f19Var78, f19Var79, f19Var80, f19Var81, f19Var82, f19Var83, f19Var84, f19Var85, f19Var86, f19Var87, f19Var88, f19Var89, f19Var90, f19Var91, f19Var92, f19Var93, f19Var94, f19Var95, f19Var96, f19Var97, f19Var98, f19Var99, f19Var100, f19Var101, f19Var102, f19Var103, f19Var104, f19Var105, f19Var106, f19Var107, f19Var108, f19Var109, f19Var110, f19Var111, f19Var112, f19Var113, f19Var114, f19Var115, f19Var116, f19Var117, f19Var118, f19Var119, f19Var120, f19Var121, f19Var122, f19Var123, f19Var6, f19Var125, f19Var7, f19Var127, f19Var8, f19Var129, f19Var130, f19Var131, f19Var132, f19Var5, f19Var9, f19Var10, f19Var11, f19Var12, f19Var13, f19Var14, f19Var15, f19Var16, f19Var17, f19Var18, f19Var19, f19Var20, f19Var21, f19Var22, f19Var134, f19Var135, f19Var136, f19Var137, f19Var138, f19Var139, f19Var140, f19Var141, f19Var142, f19Var143, f19Var144, f19Var145, f19Var23, f19Var146, f19Var147, f19Var148, f19Var149, f19Var150, f19Var151, f19Var152, f19Var44, f19Var154, f19Var155, f19Var156};
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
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
            go4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof f19) {
                ((f19) obj2).g = i;
            } else if (obj2 instanceof ui7) {
                ((ui7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ij7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = ij7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ij7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = fi6.M0(2131743796, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new p75(this, (byte) 23));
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
                    ((ProfileActivity) this.e).P.d.setText(fi6.M0(2131745111, null));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            f();
            return;
        }
        qr3 qr3Var = Utilities.g;
        j09 j09Var = new j09(this, str, (byte) 3);
        this.y = j09Var;
        qr3Var.c(j09Var, 300L);
    }

    public final void K() {
        String[] strArr;
        f19 f19Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            f19[] f19VarArr = this.c;
            if (i >= f19VarArr.length) {
                break;
            }
            f19 f19Var2 = f19VarArr[i];
            if (f19Var2 != null) {
                hashMap.put(Integer.valueOf(f19Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ij7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ui7 ui7Var = new ui7(readString, strArr, serializedData.readString(false));
                        ui7Var.d = readInt32;
                        arrayList.add(ui7Var);
                    } else if (readInt322 == 1 && (f19Var = (f19) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, f19Var.f)) {
                        f19Var.g = readInt32;
                        arrayList.add(f19Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ks7(this, (byte) 11));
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        f19 f19Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((tl5) view).setText(fi6.M0(2131745103, null));
                    return;
                }
                return;
            }
            ((sb5) view).setText(fi6.M0(2131745116, null));
            return;
        }
        hla hlaVar = (hla) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                f19 f19Var2 = (f19) arrayList.get(i);
                if (i > 0) {
                    f19Var = (f19) this.r.get(i - 1);
                }
                if (f19Var != null && f19Var.e == f19Var2.e) {
                    i2 = 0;
                } else {
                    i2 = f19Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = f19Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                hlaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int i4 = zu2.i(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + i4);
            String[] strArr2 = ((ui7) this.s.get(i4)).b;
            if (i4 < this.r.size() - 1) {
                z2 = true;
            }
            hlaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof f19) {
                f19 f19Var3 = (f19) obj;
                String str = f19Var3.a;
                String[] strArr3 = f19Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                hlaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof ui7) {
                ui7 ui7Var = (ui7) obj;
                String str2 = ui7Var.a;
                String[] strArr4 = ui7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                hlaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int i5 = zu2.i(1, i, arrayList2);
        ui7 ui7Var2 = (ui7) this.d.get(i5);
        String str3 = ui7Var2.a;
        String[] strArr5 = ui7Var2.b;
        if (i5 < arrayList2.size() - 1) {
            z2 = true;
        }
        hlaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View hlaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                hlaVar = new tl5(context, 16);
            } else {
                hlaVar = new sb5(context, null);
            }
        } else {
            hlaVar = new hla(context);
        }
        hlaVar.setLayoutParams(new ng9(-1, -2));
        return new bh9(hlaVar);
    }
}
