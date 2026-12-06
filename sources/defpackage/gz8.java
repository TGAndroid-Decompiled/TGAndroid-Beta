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
public class gz8 extends be9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public fz8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public zy8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public gz8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (qh7.s1(i).N3() && !uic.h(i).p()) {
            return false;
        }
        if (i2 != -1 && qh7.s1(i).G0.get(i2, -1) == -1) {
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

    public static fz8[] I(final e eVar) {
        fz8 fz8Var;
        fz8 fz8Var2;
        fz8 fz8Var3;
        fz8 fz8Var4;
        fz8 fz8Var5;
        fz8 fz8Var6;
        fz8 fz8Var7;
        fz8 fz8Var8;
        fz8 fz8Var9;
        fz8 fz8Var10;
        fz8 fz8Var11;
        fz8 fz8Var12;
        fz8 fz8Var13;
        fz8 fz8Var14;
        int i;
        fz8 fz8Var15;
        fz8 fz8Var16;
        fz8 fz8Var17;
        fz8 fz8Var18;
        fz8 fz8Var19;
        fz8 fz8Var20;
        int i2;
        fz8 fz8Var21;
        fz8 fz8Var22;
        fz8 fz8Var23;
        final int currentAccount = eVar.getCurrentAccount();
        fz8 fz8Var24 = new fz8(500, fg6.L0(2131751222), 0, new yo8(eVar, eVar.getResourceProvider(), (byte) 28));
        fz8 fz8Var25 = new fz8(501, fg6.L0(2131752511), 0, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var25.h = "tg://settings/edit/change-number";
        fz8 fz8Var26 = new fz8(502, fg6.L0(2131754461), 0, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var26.h = "tg://settings/edit/add-account";
        fz8 fz8Var27 = new fz8(1, fg6.L0(2131747597), 2131232270, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var27.h = "tg://settings/notifications";
        fz8 fz8Var28 = new fz8(2, fg6.L0(2131747553), fg6.L0(2131747597), 2131232270, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var28.h = "tg://settings/notifications/private-chats";
        fz8 fz8Var29 = new fz8(3, fg6.L0(2131747582), fg6.L0(2131747597), 2131232270, new fx1(eVar, (byte) 10));
        fz8Var29.h = "tg://settings/notifications/groups";
        fz8 fz8Var30 = new fz8(4, fg6.L0(2131747596), fg6.L0(2131747597), 2131232270, new fx1(eVar, (byte) 22));
        fz8Var30.h = "tg://settings/notifications/channels";
        fz8 fz8Var31 = new fz8(5, fg6.L0(2131742873), "callsSectionRow", fg6.L0(2131747597), 2131232270, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var32 = new fz8(6, fg6.L0(2131753718), "badgeNumberSection", fg6.L0(2131747597), 2131232270, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var33 = new fz8(7, fg6.L0(2131748966), "inappSectionRow", fg6.L0(2131747597), 2131232270, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var34 = new fz8(8, fg6.L0(2131751748), "contactJoinedRow", fg6.L0(2131747597), 2131232270, new fx1(eVar, (byte) 27));
        fz8Var34.h = "tg://settings/notifications/new-contacts";
        fz8 fz8Var35 = new fz8(9, fg6.L0(2131746903), "pinnedMessageRow", fg6.L0(2131747597), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var35.h = "tg://settings/notifications/pinned-messages";
        fz8 fz8Var36 = new fz8(10, fg6.L0(2131745784), "resetNotificationsRow", fg6.L0(2131747597), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var36.h = "tg://settings/notifications/reset";
        fz8 fz8Var37 = new fz8(11, fg6.L0(2131747551), "notificationsServiceRow", fg6.L0(2131747597), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var38 = new fz8(12, fg6.L0(2131747550), "notificationsServiceConnectionRow", fg6.L0(2131747597), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var39 = new fz8(13, fg6.L0(2131745948), "repeatRow", fg6.L0(2131747597), 2131232270, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var40 = new fz8(100, fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var40.h = "tg://settings/privacy";
        fz8 fz8Var41 = new fz8(109, fg6.L0(2131743535), fg6.L0(2131746448), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var41.h = "tg://settings/privacy/2sv";
        fz8 fz8Var42 = new fz8(124, fg6.L0(2131753835), fg6.L0(2131746448), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (uic.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new z70());
                            return;
                        }
                        return;
                    default:
                        if (!uic.h(i3).p()) {
                            h41 b0 = h41.b0(eVar2);
                            b0.getClass();
                            g31 g31Var = new g31(b0.X(), null);
                            g31Var.h(2131624345, new String[0]);
                            String M0 = fg6.M0(2131746432, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new e41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            g31Var.b.setText(spannableStringBuilder);
                            g31Var.b.setSingleLine(false);
                            g31Var.b.setMaxLines(2);
                            b0.b(g31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        fz8Var42.h = "tg://settings/privacy/auto-delete";
        fz8 fz8Var43 = new fz8(108, fg6.L0(2131747332), fg6.L0(2131746448), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var43.h = "tg://settings/privacy/passcode";
        fz8 fz8Var44 = null;
        if (fma.h1) {
            fz8Var = fz8Var41;
            fz8Var2 = new fz8(125, fg6.L0(2131751160), "emailLoginRow", fg6.L0(2131746448), 2131232043, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.b0(360928);
                            ed6Var.a0(32768);
                            return;
                        case 1:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.a0(512);
                            return;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 3:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.a0(1024);
                            return;
                        case 4:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(2048);
                            return;
                        case 5:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            while (true) {
                                ArrayList arrayList = ed6Var5.s;
                                if (i3 < arrayList.size()) {
                                    if (((yc6) arrayList.get(i3)).f) {
                                        ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                            eVar2.showDialog(xj.R(eVar2, null));
                            return;
                        case 11:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                            return;
                        case 12:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(3);
                            ed6Var6.a0(2);
                            return;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            su8 su8Var = new su8();
                            su8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(su8Var);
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
            fz8Var2.h = "tg://settings/privacy/login-email";
        } else {
            fz8Var = fz8Var41;
            fz8Var2 = null;
        }
        fz8 fz8Var45 = new fz8(101, fg6.L0(2131753666), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var45.h = "tg://settings/privacy/blocked";
        fz8 fz8Var46 = new fz8(110, fg6.L0(2131745224), 2131232043, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var46.h = "tg://settings/devices";
        fz8 fz8Var47 = new fz8(105, fg6.L0(2131746467), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var47.h = "tg://settings/privacy/phone-number/";
        fz8 fz8Var48 = new fz8(102, fg6.L0(2131746492), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var48.h = "tg://settings/privacy/last-seen";
        fz8 fz8Var49 = new fz8(103, fg6.L0(2131746454), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var49.h = "tg://settings/privacy/profile-photos";
        fz8 fz8Var50 = new fz8(104, fg6.L0(2131746514), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var50.h = "tg://settings/privacy/forwards";
        fz8 fz8Var51 = new fz8(122, fg6.L0(2131746477), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var51.h = "tg://settings/privacy/calls/p2p";
        fz8 fz8Var52 = new fz8(106, fg6.L0(2131752570), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var52.h = "tg://settings/privacy/calls";
        fz8 fz8Var53 = new fz8(107, fg6.L0(2131746494), fg6.L0(2131746448), 2131232363, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var53.h = "tg://settings/privacy/invites";
        fz8 fz8Var54 = new fz8(123, fg6.L0(2131746435), fg6.L0(2131746448), 2131232363, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                e eVar2 = eVar;
                int i3 = currentAccount;
                switch (b) {
                    case 0:
                        if (uic.h(i3).q0 >= 0) {
                            eVar2.presentFragment(new z70());
                            return;
                        }
                        return;
                    default:
                        if (!uic.h(i3).p()) {
                            h41 b0 = h41.b0(eVar2);
                            b0.getClass();
                            g31 g31Var = new g31(b0.X(), null);
                            g31Var.h(2131624345, new String[0]);
                            String M0 = fg6.M0(2131746432, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new e41(b0, (byte) 0), indexOf, lastIndexOf - 1, 33);
                            }
                            g31Var.b.setText(spannableStringBuilder);
                            g31Var.b.setSingleLine(false);
                            g31Var.b.setMaxLines(2);
                            b0.b(g31Var, 2750).j();
                            return;
                        }
                        eVar2.presentFragment(new PrivacyControlActivity(8, true));
                        return;
                }
            }
        });
        fz8Var54.h = "tg://settings/privacy/voice";
        if (qh7.s1(currentAccount).n4.W0.f()) {
            fz8Var3 = fz8Var54;
            fz8Var4 = new fz8(121, fg6.L0(2131754156), "newChatsRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                            eVar2.presentFragment(new d81());
                            return;
                        case 19:
                            eVar2.presentFragment(new d81());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new d81());
                            return;
                        case 22:
                            eVar2.presentFragment(new d81());
                            return;
                        case 23:
                            eVar2.presentFragment(new eb3());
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
                            if (uic.h(i3).o()) {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 >= 0) {
                        eVar2.presentFragment(new im6(i3));
                    }
                }
            });
            fz8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            fz8Var3 = fz8Var54;
            fz8Var4 = null;
        }
        fz8 fz8Var55 = new fz8(112, fg6.L0(2131751554), "deleteAccountRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var55.h = "tg://settings/privacy/self-destruct";
        fz8 fz8Var56 = new fz8(113, fg6.L0(2131746474), "paymentsClearRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var56.h = "tg://settings/privacy/data-settings/clear-payment-info";
        fz8 fz8Var57 = new fz8(114, fg6.L0(2131742411), fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var57.h = "tg://settings/privacy/active-websites";
        fz8 fz8Var58 = new fz8(115, fg6.L0(2131743891), "contactsDeleteRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var58.h = "tg://settings/privacy/data-settings/delete-synced";
        fz8 fz8Var59 = new fz8(116, fg6.L0(2131743893), "contactsSyncRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var59.h = "tg://settings/privacy/data-settings/sync-contacts";
        fz8 fz8Var60 = new fz8(117, fg6.L0(2131744007), "contactsSuggestRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var60.h = "tg://settings/privacy/data-settings/suggest-contacts";
        fz8 fz8Var61 = new fz8(118, fg6.L0(2131748433), "secretMapRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var61.h = "tg://settings/privacy/data-settings/map-provider";
        fz8 fz8Var62 = new fz8(119, fg6.L0(2131745357), "secretWebpageRow", fg6.L0(2131746448), 2131232043, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var62.h = "tg://settings/privacy/data-settings/link-previews";
        fz8 fz8Var63 = new fz8(120, fg6.L0(2131751413), 2131232031, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var63.h = "tg://settings/devices";
        fz8 fz8Var64 = new fz8(121, fg6.L0(2131743803), "terminateAllSessionsRow", fg6.L0(2131751413), 2131232031, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var64.h = "tg://settings/devices/terminate-sessions";
        fz8 fz8Var65 = new fz8(122, fg6.L0(2131748661), fg6.L0(2131751413), 2131232031, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var65.h = "tg://settings/devices/link-desktop";
        fz8 fz8Var66 = new fz8(200, fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var66.h = "tg://settings/privacy/data-settings";
        fz8 fz8Var67 = new fz8(201, fg6.L0(2131751634), "usageSectionRow", fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var68 = new fz8(202, fg6.L0(2131744415), fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var68.h = "tg://settings/data/storage";
        fz8 fz8Var69 = new fz8(203, fg6.L0(2131748807), "keepMediaRow", fg6.L0(2131751635), fg6.L0(2131744415), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var70 = new fz8(204, fg6.L0(2131752033), "cacheRow", fg6.L0(2131751635), fg6.L0(2131744415), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var71 = new fz8(205, fg6.L0(2131748518), "databaseRow", fg6.L0(2131751635), fg6.L0(2131744415), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var72 = new fz8(206, fg6.L0(2131748042), fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var72.h = "tg://settings/data/usage";
        fz8 fz8Var73 = new fz8(207, fg6.L0(2131753752), "mediaDownloadSectionRow", fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var74 = new fz8(208, fg6.L0(2131742384), fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var75 = new fz8(209, fg6.L0(2131742386), fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var76 = new fz8(210, fg6.L0(2131742385), fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var77 = new fz8(211, fg6.L0(2131745783), "resetDownloadRow", fg6.L0(2131751635), 2131232030, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var77.h = "tg://settings/data/auto-download/reset";
        fz8 fz8Var78 = new fz8(215, fg6.L0(2131744033), "streamSectionRow", fg6.L0(2131751635), 2131232030, new ez8(eVar, (byte) 0));
        fz8 fz8Var79 = new fz8(216, fg6.L0(2131751102), "enableStreamRow", fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 6));
        fz8 fz8Var80 = new fz8(217, fg6.L0(2131752570), "callsSectionRow", fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 7));
        fz8 fz8Var81 = new fz8(218, fg6.L0(2131742823), "useLessDataForCallsRow", fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 8));
        fz8Var81.h = "tg://settings/data/use-less-data";
        fz8 fz8Var82 = new fz8(219, fg6.L0(2131742852), "quickRepliesRow", fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 9));
        fz8 fz8Var83 = new fz8(220, fg6.L0(2131746276), fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 11));
        fz8Var83.h = "tg://settings/data/proxy";
        fz8 fz8Var84 = new fz8(111, fg6.L0(2131746518), "clearDraftsRow", fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 12));
        fz8Var84.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        fz8 fz8Var85 = new fz8(222, fg6.L0(2131745602), "saveToGallerySectionRow", fg6.L0(2131751635), 2131232030, new fx1(eVar, (byte) 13));
        fz8 fz8Var86 = new fz8(223, fg6.L0(2131745592), "saveToGalleryPeerRow", fg6.L0(2131751635), fg6.L0(2131745602), 2131232030, new fx1(eVar, (byte) 14));
        fz8Var86.h = "tg://settings/data/save-to-photos/chats";
        fz8 fz8Var87 = new fz8(224, fg6.L0(2131745599), "saveToGalleryGroupsRow", fg6.L0(2131751635), fg6.L0(2131745602), 2131232030, new fx1(eVar, (byte) 15));
        fz8Var87.h = "tg://settings/data/save-to-photos/groups";
        fz8 fz8Var88 = new fz8(225, fg6.L0(2131745601), "saveToGalleryChannelsRow", fg6.L0(2131751635), fg6.L0(2131745602), 2131232030, new fx1(eVar, (byte) 17));
        fz8Var88.h = "tg://settings/data/save-to-photos/channels";
        fz8 fz8Var89 = new fz8(300, fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 18));
        fz8Var89.h = "tg://settings/appearance/themes";
        fz8 fz8Var90 = new fz8(301, fg6.L0(2131743786), "textSizeHeaderRow", fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 19));
        fz8Var90.h = "tg://settings/appearance/text-size";
        fz8 fz8Var91 = new fz8(302, fg6.L0(2131752524), fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 20));
        fz8Var91.h = "tg://settings/appearance/wallpapers";
        fz8 fz8Var92 = new fz8(303, fg6.L0(2131745211), null, fg6.L0(2131752168), fg6.L0(2131752202), 2131232032, new fx1(eVar, (byte) 21));
        fz8 fz8Var93 = new fz8(304, fg6.L0(2131745780), "resetRow", fg6.L0(2131752168), fg6.L0(2131752202), 2131232032, new fx1(eVar, (byte) 23));
        fz8 fz8Var94 = new fz8(306, fg6.L0(2131751969), "themeHeaderRow", fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 24));
        fz8 fz8Var95 = new fz8(319, fg6.L0(2131752852), null, fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 25));
        fz8 fz8Var96 = new fz8(320, fg6.L0(2131751670), "createNewThemeRow", fg6.L0(2131752168), fg6.L0(2131752852), 2131232032, new fx1(eVar, (byte) 26));
        fz8Var96.h = "tg://settings/appearance/themes/create";
        fz8 fz8Var97 = new fz8(321, fg6.L0(2131752814), "bubbleRadiusHeaderRow", fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 28));
        fz8Var97.h = "tg://settings/appearance/message-corners";
        fz8 fz8Var98 = new fz8(322, fg6.L0(2131752183), "chatListHeaderRow", fg6.L0(2131752168), 2131232032, new fx1(eVar, (byte) 29));
        fz8 fz8Var99 = new fz8(323, fg6.L0(2131752180), "swipeGestureHeaderRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var100 = new fz8(324, fg6.L0(2131754225), "appIconHeaderRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var100.h = "tg://settings/appearance/app-icon";
        fz8 fz8Var101 = new fz8(305, fg6.L0(2131753769), fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var102 = new fz8(328, fg6.L0(2131747928), "nextMediaTapRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var102.h = "tg://settings/appearance/tap-for-next-media";
        fz8 fz8Var103 = new fz8(327, fg6.L0(2131746102), "raiseToListenRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var103.h = "tg://settings/data/raise-to-listen";
        fz8 fz8Var104 = new fz8(310, fg6.L0(2131746100), "raiseToSpeakRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var104.h = "tg://settings/data/raise-to-speak";
        fz8 fz8Var105 = new fz8(326, fg6.L0(2131747107), "pauseOnMediaRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var105.h = "tg://settings/data/pause-music";
        fz8 fz8Var106 = new fz8(325, fg6.L0(2131748183), "bluetoothScoRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var107 = new fz8(308, fg6.L0(2131751396), "directShareRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var108 = new fz8(311, fg6.L0(2131745305), "sendByEnterRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var109 = new fz8(318, fg6.L0(2131751325), "distanceRow", fg6.L0(2131752168), 2131232032, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var110 = new fz8(1000, fg6.L0(2131744903), fg6.L0(2131752168), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var111 = new fz8(1001, fg6.L0(2131744900), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var112 = new fz8(1002, fg6.L0(2131744934), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var113 = new fz8(1003, fg6.L0(2131744908), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var114 = new fz8(1004, fg6.L0(2131744916), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var115 = new fz8(1005, fg6.L0(2131744935), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var116 = new fz8(1006, fg6.L0(2131744933), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var117 = new fz8(1007, fg6.L0(2131744877), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var118 = new fz8(1008, fg6.L0(2131744875), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var119 = new fz8(1009, fg6.L0(2131744879), null, fg6.L0(2131752168), fg6.L0(2131744903), 2131232045, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var120 = new fz8(600, fg6.L0(2131744456), 2131232046, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var120.h = "tg://settings/appearance/stickers-and-emoji";
        fz8 fz8Var121 = new fz8(601, fg6.L0(2131743997), "suggestRow", fg6.L0(2131744456), 2131232046, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var122 = new fz8(602, fg6.L0(2131750791), "featuredStickersHeaderRow", fg6.L0(2131744456), 2131232046, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8 fz8Var123 = new fz8(603, fg6.L0(2131748423), null, fg6.L0(2131744456), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var124 = new fz8(604, fg6.L0(2131754113), null, fg6.L0(2131744456), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var124.h = "tg://settings/appearance/stickers-and-emoji/archived";
        fz8 fz8Var125 = new fz8(605, fg6.L0(2131754118), null, fg6.L0(2131744456), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var126 = new fz8(606, fg6.L0(2131748778), "largeEmojiRow", fg6.L0(2131744456), 2131232046, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        fz8 fz8Var127 = new fz8(607, fg6.L0(2131748466), null, fg6.L0(2131746743), fg6.L0(2131748594), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var128 = new fz8(608, fg6.L0(2131751154), null, fg6.L0(2131744456), 2131231519, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        fz8 fz8Var129 = new fz8(609, fg6.L0(2131744011), "suggestAnimatedEmojiRow", fg6.L0(2131744456), fg6.L0(2131751154), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        fz8 fz8Var130 = new fz8(610, fg6.L0(2131750793), "featuredStickersHeaderRow", fg6.L0(2131744456), fg6.L0(2131751154), 2131231519, new Runnable() {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                        if (uic.h(i3).o()) {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                    }
                }
                if (i3 >= 0) {
                    eVar2.presentFragment(new im6(i3));
                }
            }
        });
        fz8 fz8Var131 = new fz8(611, fg6.L0(2131751308), null, fg6.L0(2131744456), 2131232046, new ez8(eVar, (byte) 1));
        fz8Var131.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        fz8 fz8Var132 = new fz8(700, fg6.L0(2131750649), null, 2131232034, new fx1(eVar, (byte) 16));
        fz8Var132.h = "tg://settings/folders";
        fz8 fz8Var133 = new fz8(701, fg6.L0(2131751674), "createFilterRow", fg6.L0(2131750649), 2131232034, new Runnable() {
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
                        to9.o(0, eVar2);
                        return;
                    case 2:
                        to9.o(1, eVar2);
                        return;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        return;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        return;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        return;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        return;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        return;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        return;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        return;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                }
            }
        });
        fz8Var133.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            fz8Var5 = fz8Var133;
            fz8Var6 = fz8Var124;
            fz8Var7 = fz8Var126;
            fz8Var8 = fz8Var128;
            fz8Var9 = new fz8(800, fg6.L0(2131743826), 2131232370, new Runnable() {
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
                            to9.o(0, eVar2);
                            return;
                        case 2:
                            to9.o(1, eVar2);
                            return;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new jwa());
                            return;
                        case 14:
                            eVar2.presentFragment(new jwa());
                            return;
                        case 15:
                            eVar2.presentFragment(new jwa());
                            return;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 17:
                            jwa jwaVar = new jwa();
                            jwaVar.s = (byte) 6;
                            jwaVar.g0();
                            eVar2.presentFragment(jwaVar);
                            return;
                        case 18:
                            jwa jwaVar2 = new jwa();
                            jwaVar2.s = (byte) 2;
                            jwaVar2.g0();
                            eVar2.presentFragment(jwaVar2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 20:
                            jwa jwaVar3 = new jwa();
                            jwaVar3.s = (byte) 1;
                            jwaVar3.g0();
                            eVar2.presentFragment(jwaVar3);
                            return;
                        case 21:
                            jwa jwaVar4 = new jwa();
                            jwaVar4.s = (byte) 4;
                            jwaVar4.g0();
                            eVar2.presentFragment(jwaVar4);
                            return;
                        case 22:
                            jwa jwaVar5 = new jwa();
                            jwaVar5.s = (byte) 3;
                            jwaVar5.g0();
                            eVar2.presentFragment(jwaVar5);
                            return;
                        case 23:
                            jwa jwaVar6 = new jwa();
                            jwaVar6.s = (byte) 10;
                            jwaVar6.g0();
                            eVar2.presentFragment(jwaVar6);
                            return;
                        case 24:
                            jwa jwaVar7 = new jwa();
                            jwaVar7.s = (byte) 11;
                            jwaVar7.g0();
                            eVar2.presentFragment(jwaVar7);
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
                            tr8 tr8Var = new tr8(eVar2, 0, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                    }
                }
            });
        } else {
            fz8Var5 = fz8Var133;
            fz8Var6 = fz8Var124;
            fz8Var7 = fz8Var126;
            fz8Var8 = fz8Var128;
            fz8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            fz8Var10 = new fz8(801, fg6.L0(2131746675), fg6.L0(2131743826), 2131232370, new Runnable() {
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
                            to9.o(0, eVar2);
                            return;
                        case 2:
                            to9.o(1, eVar2);
                            return;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new jwa());
                            return;
                        case 14:
                            eVar2.presentFragment(new jwa());
                            return;
                        case 15:
                            eVar2.presentFragment(new jwa());
                            return;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 17:
                            jwa jwaVar = new jwa();
                            jwaVar.s = (byte) 6;
                            jwaVar.g0();
                            eVar2.presentFragment(jwaVar);
                            return;
                        case 18:
                            jwa jwaVar2 = new jwa();
                            jwaVar2.s = (byte) 2;
                            jwaVar2.g0();
                            eVar2.presentFragment(jwaVar2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            return;
                        case 20:
                            jwa jwaVar3 = new jwa();
                            jwaVar3.s = (byte) 1;
                            jwaVar3.g0();
                            eVar2.presentFragment(jwaVar3);
                            return;
                        case 21:
                            jwa jwaVar4 = new jwa();
                            jwaVar4.s = (byte) 4;
                            jwaVar4.g0();
                            eVar2.presentFragment(jwaVar4);
                            return;
                        case 22:
                            jwa jwaVar5 = new jwa();
                            jwaVar5.s = (byte) 3;
                            jwaVar5.g0();
                            eVar2.presentFragment(jwaVar5);
                            return;
                        case 23:
                            jwa jwaVar6 = new jwa();
                            jwaVar6.s = (byte) 10;
                            jwaVar6.g0();
                            eVar2.presentFragment(jwaVar6);
                            return;
                        case 24:
                            jwa jwaVar7 = new jwa();
                            jwaVar7.s = (byte) 11;
                            jwaVar7.g0();
                            eVar2.presentFragment(jwaVar7);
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
                            tr8 tr8Var = new tr8(eVar2, 0, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                    }
                }
            });
        } else {
            fz8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            fz8Var11 = new fz8(802, fg6.L0(2131746684), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            fz8Var12 = new fz8(803, fg6.L0(2131746641), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            fz8Var13 = new fz8(804, fg6.L0(2131746689), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            fz8Var14 = new fz8(805, fg6.L0(2131746639), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var14 = null;
        }
        if (F(currentAccount, 3)) {
            i = 4;
            fz8Var15 = new fz8(806, fg6.L0(2131746669), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            i = 4;
            fz8Var15 = null;
        }
        if (F(currentAccount, i)) {
            fz8Var16 = new fz8(807, fg6.L0(2131746660), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var16 = null;
        }
        if (F(currentAccount, 5)) {
            fz8Var17 = new fz8(808, fg6.L0(2131746653), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var17 = null;
        }
        if (F(currentAccount, 9)) {
            fz8Var18 = new fz8(809, fg6.L0(2131746702), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var18 = null;
        }
        if (F(currentAccount, 6)) {
            fz8Var19 = new fz8(810, fg6.L0(2131746664), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var19 = null;
        }
        if (F(currentAccount, 7)) {
            fz8Var20 = new fz8(811, fg6.L0(2131746699), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var20 = null;
        }
        if (F(currentAccount, 10)) {
            i2 = 12;
            fz8Var21 = new fz8(812, fg6.L0(2131746697), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            i2 = 12;
            fz8Var21 = null;
        }
        if (F(currentAccount, i2)) {
            fz8Var22 = new fz8(813, fg6.L0(2131746681), fg6.L0(2131743826), 2131232370, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var22 = null;
        }
        fz8 fz8Var134 = new fz8(900, fg6.L0(2131746743), null, 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var134.h = "tg://settings/power-saving";
        fz8 fz8Var135 = new fz8(901, fg6.L0(2131748594), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var135.h = "tg://settings/power-saving/stickers";
        fz8 fz8Var136 = new fz8(902, fg6.L0(2131748606), null, fg6.L0(2131746743), fg6.L0(2131748594), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var137 = new fz8(903, fg6.L0(2131748608), null, fg6.L0(2131746743), fg6.L0(2131748594), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var138 = new fz8(904, fg6.L0(2131748599), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var138.h = "tg://settings/power-saving/emoji";
        fz8 fz8Var139 = new fz8(905, fg6.L0(2131748606), null, fg6.L0(2131746743), fg6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var140 = new fz8(906, fg6.L0(2131748605), null, fg6.L0(2131746743), fg6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var141 = new fz8(907, fg6.L0(2131748608), null, fg6.L0(2131746743), fg6.L0(2131748599), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var142 = new fz8(908, fg6.L0(2131748600), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var142.h = "tg://settings/power-saving/effects";
        fz8 fz8Var143 = new fz8(909, fg6.L0(2131748603), null, fg6.L0(2131746743), fg6.L0(2131748600), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8Var143.h = "tg://settings/power-saving/background";
        fz8 fz8Var144 = new fz8(910, fg6.L0(2131748591), null, fg6.L0(2131746743), fg6.L0(2131748600), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        fz8 fz8Var145 = new fz8(911, fg6.L0(2131748595), null, fg6.L0(2131746743), fg6.L0(2131748600), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        return;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        return;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        return;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        return;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        return;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        return;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        return;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        return;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        return;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        return;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        return;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        return;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        return;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        return;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        return;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        return;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        return;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        return;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        return;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        return;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        return;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        return;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        return;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        return;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        return;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        return;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        return;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        return;
                }
            }
        });
        if (fma.e()) {
            fz8Var23 = new fz8(326, fg6.L0(2131748602), null, fg6.L0(2131746743), fg6.L0(2131748600), 2131232026, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            return;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            return;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            return;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            return;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            return;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            return;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            return;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            return;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            return;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            return;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            return;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            return;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            return;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            return;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            return;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            return;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            return;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            return;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            return;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            return;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            return;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            return;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            return;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            return;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            return;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            return;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            return;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            return;
                    }
                }
            });
        } else {
            fz8Var23 = null;
        }
        fz8 fz8Var146 = new fz8(912, fg6.L0(2131748596), null, fg6.L0(2131746743), fg6.L0(2131748600), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var147 = new fz8(913, fg6.L0(2131748601), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var147.h = "tg://settings/power-saving/call-animations";
        fz8 fz8Var148 = new fz8(214, fg6.L0(2131748604), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var148.h = "tg://settings/power-saving/videos";
        fz8 fz8Var149 = new fz8(213, fg6.L0(2131748607), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var149.h = "tg://settings/power-saving/gifs";
        fz8 fz8Var150 = new fz8(914, fg6.L0(2131748590), fg6.L0(2131746743), 2131232026, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var150.h = "tg://settings/power-saving/transitions";
        fz8 fz8Var151 = new fz8(400, fg6.L0(2131748801), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var151.h = "tg://settings/language";
        fz8 fz8Var152 = new fz8(405, fg6.L0(2131745000), fg6.L0(2131748801), 2131232037, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var152.h = "tg://settings/language/show-button";
        if (qh7.s1(currentAccount).l4.s()) {
            fz8 fz8Var153 = new fz8(406, fg6.L0(2131751316), fg6.L0(2131748801), 2131232037, new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    int i3 = 0;
                    e eVar2 = eVar;
                    switch (b) {
                        case 0:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.b0(360928);
                            ed6Var.a0(32768);
                            return;
                        case 1:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.a0(512);
                            return;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 3:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.a0(1024);
                            return;
                        case 4:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(2048);
                            return;
                        case 5:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            while (true) {
                                ArrayList arrayList = ed6Var5.s;
                                if (i3 < arrayList.size()) {
                                    if (((yc6) arrayList.get(i3)).f) {
                                        ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                            eVar2.showDialog(xj.R(eVar2, null));
                            return;
                        case 11:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                            return;
                        case 12:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(3);
                            ed6Var6.a0(2);
                            return;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            su8 su8Var = new su8();
                            su8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(su8Var);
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
            fz8Var153.h = "tg://settings/language/do-not-translate";
            fz8Var44 = fz8Var153;
        }
        fz8 fz8Var154 = new fz8(402, fg6.L0(2131753971), fg6.L0(2131745152), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var154.h = "tg://settings/ask-question";
        fz8 fz8Var155 = new fz8(403, fg6.L0(2131743837), fg6.L0(2131745152), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var155.h = "tg://settings/faq";
        fz8 fz8Var156 = new fz8(404, fg6.L0(2131746460), fg6.L0(2131745152), 2131232036, new Runnable() {
            @Override
            public final void run() {
                byte b = r2;
                int i3 = 0;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        return;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        return;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        return;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        return;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i3 < arrayList.size()) {
                                if (((yc6) arrayList.get(i3)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i3, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        return;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        return;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        return;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var156.h = "tg://settings/privacy-policy";
        return new fz8[]{fz8Var24, fz8Var25, fz8Var26, fz8Var27, fz8Var28, fz8Var29, fz8Var30, fz8Var31, fz8Var32, fz8Var33, fz8Var34, fz8Var35, fz8Var36, fz8Var37, fz8Var38, fz8Var39, fz8Var40, fz8Var, fz8Var42, fz8Var43, fz8Var2, fz8Var45, fz8Var46, fz8Var47, fz8Var48, fz8Var49, fz8Var50, fz8Var51, fz8Var52, fz8Var53, fz8Var3, fz8Var4, fz8Var55, fz8Var56, fz8Var57, fz8Var58, fz8Var59, fz8Var60, fz8Var61, fz8Var62, fz8Var63, fz8Var64, fz8Var65, fz8Var66, fz8Var67, fz8Var68, fz8Var69, fz8Var70, fz8Var71, fz8Var72, fz8Var73, fz8Var74, fz8Var75, fz8Var76, fz8Var77, fz8Var78, fz8Var79, fz8Var80, fz8Var81, fz8Var82, fz8Var83, fz8Var84, fz8Var85, fz8Var86, fz8Var87, fz8Var88, fz8Var89, fz8Var90, fz8Var91, fz8Var92, fz8Var93, fz8Var94, fz8Var95, fz8Var96, fz8Var97, fz8Var98, fz8Var99, fz8Var100, fz8Var101, fz8Var102, fz8Var103, fz8Var104, fz8Var105, fz8Var106, fz8Var107, fz8Var108, fz8Var109, fz8Var110, fz8Var111, fz8Var112, fz8Var113, fz8Var114, fz8Var115, fz8Var116, fz8Var117, fz8Var118, fz8Var119, fz8Var120, fz8Var121, fz8Var122, fz8Var123, fz8Var6, fz8Var125, fz8Var7, fz8Var127, fz8Var8, fz8Var129, fz8Var130, fz8Var131, fz8Var132, fz8Var5, fz8Var9, fz8Var10, fz8Var11, fz8Var12, fz8Var13, fz8Var14, fz8Var15, fz8Var16, fz8Var17, fz8Var18, fz8Var19, fz8Var20, fz8Var21, fz8Var22, fz8Var134, fz8Var135, fz8Var136, fz8Var137, fz8Var138, fz8Var139, fz8Var140, fz8Var141, fz8Var142, fz8Var143, fz8Var144, fz8Var145, fz8Var23, fz8Var146, fz8Var147, fz8Var148, fz8Var149, fz8Var150, fz8Var151, fz8Var152, fz8Var44, fz8Var154, fz8Var155, fz8Var156};
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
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
            xg4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof fz8) {
                ((fz8) obj2).g = i;
            } else if (obj2 instanceof dh7) {
                ((dh7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        qh7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = qh7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(qh7.s1(i).k2);
        }
        if (this.F == null && !this.G) {
            this.G = true;
            TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
            tL_messages_getWebPage.url = fg6.M0(2131743835, null);
            tL_messages_getWebPage.hash = 0;
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new v55(this, (byte) 23));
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
                    ((ProfileActivity) this.e).P.d.setText(fg6.M0(2131745150, null));
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
            f();
            return;
        }
        ar3 ar3Var = Utilities.g;
        zy8 zy8Var = new zy8(this, str, (byte) 0);
        this.y = zy8Var;
        ar3Var.c(zy8Var, 300L);
    }

    public final void K() {
        String[] strArr;
        fz8 fz8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            fz8[] fz8VarArr = this.c;
            if (i >= fz8VarArr.length) {
                break;
            }
            fz8 fz8Var2 = fz8VarArr[i];
            if (fz8Var2 != null) {
                hashMap.put(Integer.valueOf(fz8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = qh7.e1().getStringSet("settingsSearchRecent2", null);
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
                        dh7 dh7Var = new dh7(readString, strArr, serializedData.readString(false));
                        dh7Var.d = readInt32;
                        arrayList.add(dh7Var);
                    } else if (readInt322 == 1 && (fz8Var = (fz8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, fz8Var.f)) {
                        fz8Var.g = readInt32;
                        arrayList.add(fz8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ir7(this, (byte) 10));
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        fz8 fz8Var = null;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ((vj5) view).setText(fg6.M0(2131745142, null));
                    return;
                }
                return;
            }
            ((w95) view).setText(fg6.M0(2131745155, null));
            return;
        }
        jja jjaVar = (jja) view;
        boolean z2 = false;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i < size) {
                fz8 fz8Var2 = (fz8) arrayList.get(i);
                if (i > 0) {
                    fz8Var = (fz8) this.r.get(i - 1);
                }
                if (fz8Var != null && fz8Var.e == fz8Var2.e) {
                    i2 = 0;
                } else {
                    i2 = fz8Var2.e;
                }
                CharSequence charSequence = (CharSequence) this.n.get(i);
                String[] strArr = fz8Var2.d;
                if (i >= this.r.size() - 1) {
                    z = false;
                }
                jjaVar.b(charSequence, strArr, i2, z);
                return;
            }
            int j = gu2.j(1, i, arrayList);
            CharSequence charSequence2 = (CharSequence) this.n.get(this.r.size() + j);
            String[] strArr2 = ((dh7) this.s.get(j)).b;
            if (j < this.r.size() - 1) {
                z2 = true;
            }
            jjaVar.a(charSequence2, strArr2, true, z2);
            return;
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            if (obj instanceof fz8) {
                fz8 fz8Var3 = (fz8) obj;
                String str = fz8Var3.a;
                String[] strArr3 = fz8Var3.d;
                if (i >= arrayList2.size() - 1) {
                    z = false;
                }
                jjaVar.a(str, strArr3, false, z);
                return;
            } else if (obj instanceof dh7) {
                dh7 dh7Var = (dh7) obj;
                String str2 = dh7Var.a;
                String[] strArr4 = dh7Var.b;
                if (i < arrayList2.size() - 1) {
                    z2 = true;
                }
                jjaVar.a(str2, strArr4, true, z2);
                return;
            } else {
                return;
            }
        }
        int j2 = gu2.j(1, i, arrayList2);
        dh7 dh7Var2 = (dh7) this.d.get(j2);
        String str3 = dh7Var2.a;
        String[] strArr5 = dh7Var2.b;
        if (j2 < arrayList2.size() - 1) {
            z2 = true;
        }
        jjaVar.a(str3, strArr5, true, z2);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View jjaVar;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                jjaVar = new vj5(context, 16);
            } else {
                jjaVar = new w95(context, null);
            }
        } else {
            jjaVar = new jja(context);
        }
        jjaVar.setLayoutParams(new qe9(-1, -2));
        return new ef9(jjaVar);
    }
}
